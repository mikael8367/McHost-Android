package dev.mrsterner.besmirchment.common;

import dev.mrsterner.besmirchment.client.packet.FamiliarAbilityPacket;
import dev.mrsterner.besmirchment.client.packet.WerepyreJumpPacket;
import dev.mrsterner.besmirchment.common.entity.WerepyreEntity;
import dev.mrsterner.besmirchment.common.entity.interfaces.DyeableEntity;
import dev.mrsterner.besmirchment.common.packet.SparklePacket;
import dev.mrsterner.besmirchment.common.registry.BSMBlockEntityTypes;
import dev.mrsterner.besmirchment.common.registry.BSMConditions;
import dev.mrsterner.besmirchment.common.registry.BSMContracts;
import dev.mrsterner.besmirchment.common.registry.BSMEntityTypes;
import dev.mrsterner.besmirchment.common.registry.BSMObjects;
import dev.mrsterner.besmirchment.common.registry.BSMRitualFunctions;
import dev.mrsterner.besmirchment.common.registry.BSMSounds;
import dev.mrsterner.besmirchment.common.registry.BSMStatusEffects;
import dev.mrsterner.besmirchment.common.registry.BSMTransformations;
import dev.mrsterner.besmirchment.common.transformation.LichAccessor;
import dev.mrsterner.besmirchment.common.transformation.WerepyreAccessor;
import eu.midnightdust.lib.config.MidnightConfig;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import moriyashiine.bewitchment.api.component.BloodComponent;
import moriyashiine.bewitchment.api.component.TransformationComponent;
import moriyashiine.bewitchment.api.event.AllowVampireBurn;
import moriyashiine.bewitchment.api.event.BloodSuckEvents;
import moriyashiine.bewitchment.api.event.ReviveEvents;
import moriyashiine.bewitchment.api.registry.Transformation;
import moriyashiine.bewitchment.client.packet.SpawnSmokeParticlesPacket;
import moriyashiine.bewitchment.common.BWConfig;
import moriyashiine.bewitchment.common.entity.living.VampireEntity;
import moriyashiine.bewitchment.common.entity.living.util.BWHostileEntity;
import moriyashiine.bewitchment.common.registry.BWComponents;
import moriyashiine.bewitchment.common.registry.BWCurses;
import moriyashiine.bewitchment.common.registry.BWDamageSources;
import moriyashiine.bewitchment.common.registry.BWSoundEvents;
import moriyashiine.bewitchment.common.registry.BWTags;
import moriyashiine.bewitchment.common.registry.BWTransformations;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_1429;
import net.minecraft.class_1657;
import net.minecraft.class_2960;
import net.minecraft.class_3417;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/Besmirchment.class */
public class Besmirchment implements ModInitializer {
    public static final String MODID = "besmirchment";

    public void onInitialize() {
        MidnightConfig.init(MODID, BSMConfig.class);
        BSMConditions.init();
        BSMContracts.init();
        BSMEntityTypes.init();
        BSMObjects.init();
        BSMBlockEntityTypes.init();
        BSMStatusEffects.init();
        BSMTransformations.init();
        BSMSounds.init();
        BSMRitualFunctions.init();
        ServerPlayNetworking.registerGlobalReceiver(FamiliarAbilityPacket.ID, FamiliarAbilityPacket::handle);
        ServerPlayNetworking.registerGlobalReceiver(WerepyreJumpPacket.ID, WerepyreJumpPacket::handle);
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            if (handler.field_14140 instanceof LichAccessor) {
                handler.field_14140.updateCachedSouls();
            }
        });
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, b10) -> {
            ((LichAccessor) newPlayer).updateCachedSouls();
            ((WerepyreAccessor) newPlayer).setWerepyreVariant(((WerepyreAccessor) oldPlayer).getWerepyreVariant());
            ((DyeableEntity) newPlayer).setColor(((DyeableEntity) oldPlayer).getColor());
        });
        UseEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            int toGive;
            if ((entity instanceof class_1309) && hand == class_1268.field_5808 && player.method_5715() && entity.method_5805() && BSMTransformations.isWerepyre(player, true) && player.method_5998(hand).method_7960()) {
                if (entity.method_5864().method_20210(BWTags.HAS_BLOOD)) {
                    toGive = 5;
                } else {
                    toGive = entity instanceof class_1429 ? 1 : 0;
                }
                int toGive2 = ((BloodSuckEvents.SetBloodAmount) BloodSuckEvents.BLOOD_AMOUNT.invoker()).onBloodSuck(player, (class_1309) entity, toGive);
                if (toGive2 > 0) {
                    BloodComponent playerBlood = BWComponents.BLOOD_COMPONENT.get(player);
                    BloodComponent entityBlood = BWComponents.BLOOD_COMPONENT.get((class_1309) entity);
                    if (playerBlood.fillBlood(toGive2, true) && entityBlood.drainBlood(10, true)) {
                        if (!world.field_9236 && ((class_1309) entity).field_6235 == 0) {
                            ((BloodSuckEvents.OnBloodSuck) BloodSuckEvents.ON_BLOOD_SUCK.invoker()).onBloodSuck(player, (class_1309) entity, toGive2);
                            world.method_8396((class_1657) null, player.method_24515(), class_3417.field_20615, player.method_5634(), 1.0f, 0.5f);
                            if (!((class_1309) entity).method_6113() || entityBlood.getBlood() < 100 / 2) {
                                entity.method_5643(BWDamageSources.create(world, BWDamageSources.VAMPIRE), 2.0f);
                            }
                            playerBlood.fillBlood(toGive2, false);
                            entityBlood.drainBlood(10, false);
                        }
                        return class_1269.method_29236(world.field_9236);
                    }
                }
            }
            return class_1269.field_5811;
        });
        AllowVampireBurn.EVENT.register(playerEntity -> {
            if (playerEntity.method_6059(BSMStatusEffects.SUNSCREEN)) {
                if (playerEntity.field_6012 % 20 == 0) {
                    playerEntity.method_6092(new class_1293(class_1294.field_5911, 100, 1, true, true));
                    SparklePacket.send(playerEntity);
                    return false;
                }
                return false;
            }
            return true;
        });
        ReviveEvents.ON_REVIVE.register((playerEntity2, source, itemStack) -> {
            if (BWComponents.CURSES_COMPONENT.get(playerEntity2).hasCurse(BWCurses.SUSCEPTIBILITY) || !BWConfig.enableCurses) {
                TransformationComponent transformationComponent = BWComponents.TRANSFORMATION_COMPONENT.get(playerEntity2);
                Transformation transformation = transformationComponent.getTransformation();
                if (transformation == BWTransformations.WEREWOLF || transformation == BWTransformations.HUMAN) {
                    boolean sourceVampire = (source.method_5526() instanceof VampireEntity) || (BewitchmentAPI.isVampire(source.method_5526(), true) && (source.method_5526() instanceof class_1657) && BewitchmentAPI.isPledged(source.method_5526(), "pledge.bewitchment.lilith"));
                    boolean sourceWerepyre = (source.method_5526() instanceof WerepyreEntity) || (BSMTransformations.isWerepyre(source.method_5526(), true) && BSMTransformations.hasWerepyrePledge(source.method_5526()));
                    if ((transformation == BWTransformations.WEREWOLF && sourceVampire) || (transformation == BWTransformations.HUMAN && sourceWerepyre)) {
                        transformationComponent.getTransformation().onRemoved(playerEntity2);
                        transformationComponent.setTransformation(BSMTransformations.WEREPYRE);
                        transformationComponent.getTransformation().onAdded(playerEntity2);
                        PlayerLookup.tracking(playerEntity2).forEach(foundPlayer -> {
                            SpawnSmokeParticlesPacket.send(foundPlayer, playerEntity2);
                        });
                        SpawnSmokeParticlesPacket.send(playerEntity2, playerEntity2);
                        playerEntity2.method_37908().method_8396((class_1657) null, playerEntity2.method_24515(), BWSoundEvents.ENTITY_GENERIC_CURSE, playerEntity2.method_5634(), 1.0f, 1.0f);
                        int variant = -1;
                        if (source.method_5526() instanceof WerepyreEntity) {
                            variant = ((Integer) source.method_5526().method_5841().method_12789(BWHostileEntity.VARIANT)).intValue();
                        } else if ((source.method_5526() instanceof WerepyreAccessor) && BSMTransformations.hasWerepyrePledge(source.method_5526())) {
                            variant = source.method_5526().getWerepyreVariant();
                        }
                        if (variant > -1) {
                            ((WerepyreAccessor) playerEntity2).setWerepyreVariant(variant);
                        }
                    }
                }
            }
        });
    }

    public static class_2960 id(String path) {
        return new class_2960(MODID, path);
    }
}
