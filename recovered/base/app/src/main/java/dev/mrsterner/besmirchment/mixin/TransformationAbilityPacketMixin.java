package dev.mrsterner.besmirchment.mixin;

import dev.mrsterner.besmirchment.common.registry.BSMEntityTypes;
import dev.mrsterner.besmirchment.common.registry.BSMTransformations;
import dev.mrsterner.besmirchment.common.transformation.LichAccessor;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import moriyashiine.bewitchment.client.packet.SpawnSmokeParticlesPacket;
import moriyashiine.bewitchment.common.packet.TransformationAbilityPacket;
import moriyashiine.bewitchment.common.registry.BWComponents;
import moriyashiine.bewitchment.common.registry.BWScaleTypes;
import moriyashiine.bewitchment.common.registry.BWSoundEvents;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.minecraft.class_1294;
import net.minecraft.class_1299;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import virtuoel.pehkui.api.ScaleData;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/TransformationAbilityPacketMixin.class */
@Mixin(value = {TransformationAbilityPacket.class}, remap = false)
public class TransformationAbilityPacketMixin {
    private static final float WEREPYRE_WIDTH = BSMEntityTypes.WEREPYRE.method_17685() / class_1299.field_6097.method_17685();
    private static final float WEREPYRE_HEIGHT = BSMEntityTypes.WEREPYRE.method_17686() / class_1299.field_6097.method_17686();

    @Inject(method = {"canUseAbility"}, at = {@At("HEAD")}, cancellable = true)
    private static void canUseAbility(class_1657 player, CallbackInfoReturnable<Boolean> cir) {
        if (BSMTransformations.isWerepyre(player, true)) {
            cir.setReturnValue(true);
        }
        if (BSMTransformations.isLich(player, false)) {
            if (BWComponents.TRANSFORMATION_COMPONENT.get(player).isAlternateForm()) {
                cir.setReturnValue(true);
            } else {
                ((LichAccessor) player).updateCachedSouls();
                cir.setReturnValue(Boolean.valueOf(((LichAccessor) player).getCachedSouls() >= 6));
            }
        }
    }

    @Inject(method = {"useAbility"}, at = {@At("HEAD")}, cancellable = true)
    private static void useAbility(class_1657 player, boolean forced, CallbackInfo ci2) {
        if (BWComponents.TRANSFORMATION_COMPONENT.get(player).getTransformation() == BSMTransformations.LICH) {
            class_1937 world = player.method_37908();
            boolean isInAlternateForm = BWComponents.TRANSFORMATION_COMPONENT.get(player).isAlternateForm();
            if (isInAlternateForm || BewitchmentAPI.drainMagic(player, 10, true)) {
                world.method_8396((class_1657) null, player.method_24515(), BWSoundEvents.ENTITY_GENERIC_TRANSFORM, player.method_5634(), 1.0f, 1.0f);
                BWComponents.TRANSFORMATION_COMPONENT.get(player).setAlternateForm(!isInAlternateForm);
                ci2.cancel();
            }
        }
        if (BWComponents.TRANSFORMATION_COMPONENT.get(player).getTransformation() == BSMTransformations.WEREPYRE) {
            if (forced || BSMTransformations.hasWerepyrePledge(player)) {
                class_1937 world2 = player.method_37908();
                boolean isInAlternateForm2 = BWComponents.TRANSFORMATION_COMPONENT.get(player).isAlternateForm();
                ScaleData width = BWScaleTypes.MODIFY_WIDTH_TYPE.getScaleData(player);
                ScaleData height = BWScaleTypes.MODIFY_HEIGHT_TYPE.getScaleData(player);
                PlayerLookup.tracking(player).forEach(foundPlayer -> {
                    SpawnSmokeParticlesPacket.send(foundPlayer, player);
                });
                SpawnSmokeParticlesPacket.send(player, player);
                world2.method_8396((class_1657) null, player.method_24515(), BWSoundEvents.ENTITY_GENERIC_TRANSFORM, player.method_5634(), 1.0f, 1.0f);
                BWComponents.TRANSFORMATION_COMPONENT.get(player).setAlternateForm(!isInAlternateForm2);
                if (isInAlternateForm2) {
                    width.setScale(width.getScale() / WEREPYRE_WIDTH);
                    height.setScale(height.getScale() / WEREPYRE_HEIGHT);
                    if (player.method_6059(class_1294.field_5925) && player.method_6112(class_1294.field_5925).method_5591()) {
                        player.method_6016(class_1294.field_5925);
                    }
                } else {
                    width.setScale(width.getScale() * WEREPYRE_WIDTH);
                    height.setScale(height.getScale() * WEREPYRE_HEIGHT);
                }
                ci2.cancel();
            }
        }
    }
}
