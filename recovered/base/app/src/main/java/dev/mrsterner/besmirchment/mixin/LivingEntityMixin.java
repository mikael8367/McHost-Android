package dev.mrsterner.besmirchment.mixin;

import dev.mrsterner.besmirchment.client.renderer.LichRollAccessor;
import dev.mrsterner.besmirchment.common.block.entity.PhylacteryBlockEntity;
import dev.mrsterner.besmirchment.common.entity.LichGemItem;
import dev.mrsterner.besmirchment.common.entity.WerepyreEntity;
import dev.mrsterner.besmirchment.common.registry.BSMContracts;
import dev.mrsterner.besmirchment.common.registry.BSMObjects;
import dev.mrsterner.besmirchment.common.registry.BSMTags;
import dev.mrsterner.besmirchment.common.registry.BSMTransformations;
import dev.mrsterner.besmirchment.common.transformation.LichAccessor;
import dev.mrsterner.besmirchment.common.transformation.LichLogic;
import dev.mrsterner.besmirchment.common.transformation.WerepyreAccessor;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import moriyashiine.bewitchment.api.component.ContractsComponent;
import moriyashiine.bewitchment.api.component.TransformationComponent;
import moriyashiine.bewitchment.api.registry.Transformation;
import moriyashiine.bewitchment.client.packet.SpawnSmokeParticlesPacket;
import moriyashiine.bewitchment.common.BWConfig;
import moriyashiine.bewitchment.common.entity.living.VampireEntity;
import moriyashiine.bewitchment.common.entity.living.util.BWHostileEntity;
import moriyashiine.bewitchment.common.packet.TransformationAbilityPacket;
import moriyashiine.bewitchment.common.registry.BWComponents;
import moriyashiine.bewitchment.common.registry.BWCurses;
import moriyashiine.bewitchment.common.registry.BWDamageSources;
import moriyashiine.bewitchment.common.registry.BWObjects;
import moriyashiine.bewitchment.common.registry.BWSoundEvents;
import moriyashiine.bewitchment.common.registry.BWTags;
import moriyashiine.bewitchment.common.registry.BWTransformations;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.minecraft.class_1268;
import net.minecraft.class_1282;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1310;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2390;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_3218;
import net.minecraft.class_3532;
import net.minecraft.class_3545;
import net.minecraft.class_8103;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/LivingEntityMixin.class */
@Mixin(value = {class_1309.class}, priority = 999)
public abstract class LivingEntityMixin extends class_1297 implements LichRollAccessor, LichAccessor {
    private int bsm_lastRevive;
    private int bsm_cachedSouls;
    private int bsm_lastRoll;

    @Shadow
    protected abstract float method_6107();

    @Shadow
    protected abstract float method_6017();

    @Shadow
    public abstract boolean method_6082(double d10, double d11, double d12, boolean z2);

    @Shadow
    public abstract void method_6033(float f10);

    @Shadow
    public abstract boolean method_6012();

    @Shadow
    public abstract boolean method_6092(class_1293 class_1293Var);

    @Shadow
    public abstract float method_6063();

    @Shadow
    public abstract boolean method_5805();

    @Shadow
    public abstract float method_5705(float f10);

    @Shadow
    public abstract boolean method_6059(class_1291 class_1291Var);

    @Shadow
    public abstract boolean method_6113();

    public LivingEntityMixin(class_1299<?> type, class_1937 world) {
        super(type, world);
        this.bsm_lastRevive = 0;
        this.bsm_cachedSouls = 0;
        this.bsm_lastRoll = 100;
    }

    @ModifyVariable(method = {"applyArmorToDamage"}, at = @At("HEAD"))
    private float modifyDamage1(float amount, class_1282 source) {
        if (source.method_48789(class_8103.field_42247)) {
            class_1657 class_1657VarMethod_5529 = source.method_5529();
            if (class_1657VarMethod_5529 instanceof class_1657) {
                class_1657 player = class_1657VarMethod_5529;
                ContractsComponent accessor = BWComponents.CONTRACTS_COMPONENT.get(player);
                if (accessor.hasContract(BSMContracts.CONQUEST)) {
                    return amount * 2.0f;
                }
            }
        }
        return amount;
    }

    @Inject(method = {"tick"}, at = {@At("TAIL")})
    private void tick(CallbackInfo ci2) {
        if (!method_37908().field_9236) {
            if (this.bsm_lastRevive < 1000 && method_5805()) {
                this.bsm_lastRevive++;
            }
            class_1309 livingEntity = (class_1309) this;
            int damage = 0;
            if (livingEntity.method_6047().method_7909() == BWObjects.GARLIC && BSMTransformations.isWerepyre(this, true)) {
                damage = 0 + 1;
            }
            if (livingEntity.method_6079().method_7909() == BWObjects.GARLIC && BSMTransformations.isWerepyre(this, true)) {
                damage++;
            }
            if (damage > 0) {
                method_5643(BWDamageSources.create(method_37908(), BWDamageSources.MAGIC_COPY), damage);
            }
            if (method_5864().method_20210(BWTags.HAS_BLOOD) && BSMTransformations.isWerepyre(this, true)) {
                if (this.field_5974.method_43057() < (method_6113() ? 0.02f : 0.002f)) {
                    BWComponents.BLOOD_COMPONENT.get(livingEntity).drainBlood(1, false);
                }
            }
        }
    }

    @Inject(method = {"onKilledBy"}, at = {@At("RETURN")})
    private void onKilledBy(class_1309 adversary, CallbackInfo ci2) {
        if (method_5864().method_20210(BSMTags.PURE_SOULS) && adversary != null && adversary.method_24518(BSMObjects.LICH_GEM)) {
            for (class_1799 itemStack : adversary.method_5743()) {
                if (itemStack.method_7909().equals(BSMObjects.LICH_GEM) && !LichGemItem.isSouled(itemStack)) {
                    LichGemItem.setSouled(itemStack, true);
                    method_5783(BWSoundEvents.ENTITY_GENERIC_PLING, 0.5f, class_3532.method_15344(this.field_5974, 0.7f, 1.5f));
                    return;
                }
            }
        }
    }

    @Inject(method = {"eatFood"}, at = {@At("HEAD")})
    private void eatFood(class_1937 world, class_1799 stack, CallbackInfoReturnable<class_1799> cir) {
        class_1657 class_1657Var = (class_1309) this;
        if (class_1657Var instanceof class_1657) {
            class_1657 player = class_1657Var;
            if (BSMTransformations.isLich(this, false) && method_6059(class_1294.field_5911) && stack.method_7909().equals(class_1802.field_8463)) {
                method_5783(BWSoundEvents.ENTITY_GENERIC_TRANSFORM, 1.0f, 1.0f);
                BWComponents.TRANSFORMATION_COMPONENT.get(player).setAlternateForm(false);
                BWComponents.TRANSFORMATION_COMPONENT.get(player).getTransformation().onRemoved((class_1657) this);
                BWComponents.TRANSFORMATION_COMPONENT.get(player).setTransformation(BWTransformations.HUMAN);
                BWComponents.TRANSFORMATION_COMPONENT.get(player).getTransformation().onAdded((class_1657) this);
                if (world.field_9236) {
                    for (int i4 = 0; i4 < 20; i4++) {
                        class_243 v2 = class_243.method_24457(16711680);
                        Vector3f vecf = new Vector3f((float) v2.field_1352, (float) v2.field_1351, (float) v2.field_1350);
                        world.method_8406(new class_2390(vecf, 1.0f), method_23322(1.0d), method_23319(), method_23325(1.0d), 0.0d, 0.0d, 0.0d);
                    }
                }
            }
        }
    }

    @Inject(method = {"tryUseTotem"}, at = {@At("RETURN")}, cancellable = true)
    private void tryUseTotem(class_1282 source, CallbackInfoReturnable<Boolean> cir) {
        if (!((Boolean) cir.getReturnValue()).booleanValue() && BSMTransformations.isLich(this, false)) {
            if (LichLogic.revive((class_1309) this, source, this.bsm_lastRevive)) {
                cir.setReturnValue(true);
                this.bsm_lastRevive = 0;
            }
            updateCachedSouls();
        }
        if (!method_37908().field_9236 && ((Boolean) cir.getReturnValue()).booleanValue() && (this instanceof class_1657)) {
            WerepyreAccessor werepyreAccessor = (class_1657) this;
            if (BWComponents.CURSES_COMPONENT.get(werepyreAccessor).hasCurse(BWCurses.SUSCEPTIBILITY) || !BWConfig.enableCurses) {
                TransformationComponent transformationComponent = BWComponents.TRANSFORMATION_COMPONENT.get(werepyreAccessor);
                Transformation transformation = transformationComponent.getTransformation();
                if (transformation == BWTransformations.WEREWOLF || transformation == BWTransformations.HUMAN) {
                    boolean sourceVampire = (source.method_5526() instanceof VampireEntity) || (BewitchmentAPI.isVampire(source.method_5526(), true) && (source.method_5526() instanceof class_1657) && BewitchmentAPI.isPledged(source.method_5526(), "pledge.bewitchment.lilith"));
                    boolean sourceWerepyre = (source.method_5526() instanceof WerepyreEntity) || (BSMTransformations.isWerepyre(source.method_5526(), true) && BSMTransformations.hasWerepyrePledge(source.method_5526()));
                    if ((transformation == BWTransformations.WEREWOLF && sourceVampire) || (transformation == BWTransformations.HUMAN && sourceWerepyre)) {
                        transformationComponent.getTransformation().onRemoved(werepyreAccessor);
                        transformationComponent.setTransformation(BSMTransformations.WEREPYRE);
                        transformationComponent.getTransformation().onAdded(werepyreAccessor);
                        PlayerLookup.tracking(werepyreAccessor).forEach(foundPlayer -> {
                            SpawnSmokeParticlesPacket.send(foundPlayer, werepyreAccessor);
                        });
                        SpawnSmokeParticlesPacket.send(werepyreAccessor, werepyreAccessor);
                        werepyreAccessor.method_37908().method_8396((class_1657) null, werepyreAccessor.method_24515(), BWSoundEvents.ENTITY_GENERIC_CURSE, werepyreAccessor.method_5634(), 1.0f, 1.0f);
                        int variant = -1;
                        if (source.method_5526() instanceof WerepyreEntity) {
                            variant = ((Integer) source.method_5526().method_5841().method_12789(BWHostileEntity.VARIANT)).intValue();
                        } else if ((source.method_5526() instanceof WerepyreAccessor) && BSMTransformations.hasWerepyrePledge(source.method_5526())) {
                            variant = source.method_5526().getWerepyreVariant();
                        }
                        if (variant > -1) {
                            werepyreAccessor.setWerepyreVariant(variant);
                        }
                    }
                }
            }
        }
    }

    @Inject(method = {"isInSwimmingPose"}, at = {@At("HEAD")}, cancellable = true)
    private void isInSwimmingPose(CallbackInfoReturnable<Boolean> cir) {
        if (BSMTransformations.isLich(this, true)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = {"swingHand(Lnet/minecraft/util/Hand;)V"}, at = {@At("HEAD")}, cancellable = true)
    private void swingHand(class_1268 hand, CallbackInfo ci2) {
        if (BSMTransformations.isLich(this, true)) {
            ci2.cancel();
            if (method_37908().field_9236 && this.bsm_lastRoll >= 20) {
                this.bsm_lastRoll = 0;
            }
        }
    }

    @Inject(method = {"tickMovement"}, at = {@At("TAIL")})
    private void tickMovement(CallbackInfo ci2) {
        if (method_37908().field_9236) {
            this.bsm_lastRoll++;
        }
    }

    @Override // dev.mrsterner.besmirchment.client.renderer.LichRollAccessor
    public int getLastRollTicks() {
        return this.bsm_lastRoll;
    }

    @Override // dev.mrsterner.besmirchment.common.transformation.LichAccessor
    public int getCachedSouls() {
        return this.bsm_cachedSouls;
    }

    @Override // dev.mrsterner.besmirchment.common.transformation.LichAccessor
    public void updateCachedSouls() {
        class_3545<class_3218, PhylacteryBlockEntity> phylactery = LichLogic.getPhylactery((class_1309) this);
        if (phylactery != null) {
            this.bsm_cachedSouls = ((PhylacteryBlockEntity) phylactery.method_15441()).souls;
        } else {
            this.bsm_cachedSouls = 0;
        }
        if (BSMTransformations.isLich(this, false) && (this instanceof class_1657)) {
            LichLogic.addAttributes((class_1309) this, this.bsm_cachedSouls);
        }
        if (BSMTransformations.isLich(this, true)) {
            TransformationAbilityPacket.useAbility((class_1657) this, true);
        }
    }

    @Inject(method = {"getGroup"}, at = {@At("HEAD")}, cancellable = true)
    private void getGroup(CallbackInfoReturnable<class_1310> cir) {
        if (BSMTransformations.isLich(this, false)) {
            cir.setReturnValue(class_1310.field_6289);
        }
    }

    @Inject(method = {"handleFallDamage"}, at = {@At("HEAD")}, cancellable = true)
    private void handleFallDamage(float fallDistance, float damageMultiplier, class_1282 damageSource, CallbackInfoReturnable<Boolean> callbackInfo) {
        if (BSMTransformations.isWerepyre(this, false) && fallDistance <= 12.0f) {
            callbackInfo.setReturnValue(false);
        }
    }

    @Inject(method = {"writeCustomDataToNbt"}, at = {@At("TAIL")})
    private void writeCustomDataToTag(class_2487 tag, CallbackInfo ci2) {
        tag.method_10569("BSMLastRevive", this.bsm_lastRevive);
        tag.method_10569("BSMSoulCache", this.bsm_cachedSouls);
    }

    @Inject(method = {"readCustomDataFromNbt"}, at = {@At("TAIL")})
    private void readCustomDataFromTag(class_2487 tag, CallbackInfo ci2) {
        this.bsm_lastRevive = tag.method_10550("BSMLastRevive");
        this.bsm_cachedSouls = tag.method_10550("BSMSoulCache");
        if (method_37908() instanceof class_3218) {
            updateCachedSouls();
        }
    }
}
