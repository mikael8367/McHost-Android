package dev.mrsterner.besmirchment.mixin;

import dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon;
import dev.mrsterner.besmirchment.common.registry.BSMTags;
import dev.mrsterner.besmirchment.common.registry.BSMTransformations;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_247;
import net.minecraft.class_259;
import net.minecraft.class_2680;
import net.minecraft.class_270;
import net.minecraft.class_4048;
import net.minecraft.class_4050;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/EntityMixin.class */
@Mixin({class_1297.class})
public class EntityMixin {

    @Shadow
    private class_4048 field_18065;

    @Inject(method = {"isInsideWall"}, at = {@At("HEAD")}, cancellable = true)
    private void isLichInsideWall(CallbackInfoReturnable<Boolean> cir) {
        class_1297 entity = (class_1297) class_1297.class.cast(this);
        if (entity instanceof class_1309) {
            class_1309 livingEntity = (class_1309) entity;
            boolean bl = BSMTransformations.isLich(livingEntity, true);
            boolean bl2 = getState(livingEntity, this.field_18065.field_18067 * 0.8f);
            if (bl && bl2) {
                cir.setReturnValue(false);
            }
        }
    }

    private boolean getState(class_1309 livingEntity, float width) {
        class_238 box = class_238.method_30048(livingEntity.method_33571(), width, 1.0E-6d, width);
        return class_2338.method_29715(box).anyMatch(pos -> {
            class_2680 blockState = livingEntity.method_37908().method_8320(pos);
            return !blockState.method_26164(BSMTags.GHOST_IMPASSABLE) && !blockState.method_26215() && blockState.method_26228(livingEntity.method_37908(), pos) && class_259.method_1074(blockState.method_26220(livingEntity.method_37908(), pos).method_1096((double) pos.method_10263(), (double) pos.method_10264(), (double) pos.method_10260()), class_259.method_1078(box), class_247.field_16896) && blockState.method_26164(BSMTags.GHOST_WHITELIST);
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Inject(method = {"getScoreboardTeam"}, at = {@At("HEAD")}, cancellable = true)
    public void getScoreboardTeam(CallbackInfoReturnable<class_270> cir) {
        class_1309 livingEntity;
        if ((this instanceof TameableDemon) && ((TameableDemon) this).isTamed() && (livingEntity = ((TameableDemon) this).getOwner()) != null) {
            cir.setReturnValue(livingEntity.method_5781());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Inject(method = {"isTeammate"}, at = {@At("HEAD")}, cancellable = true)
    public void isTeammate(class_1297 other, CallbackInfoReturnable<Boolean> cir) {
        if ((this instanceof TameableDemon) && ((TameableDemon) this).isTamed()) {
            class_1309 livingEntity = ((TameableDemon) this).getOwner();
            if (other == livingEntity) {
                cir.setReturnValue(true);
            } else if (livingEntity != null) {
                cir.setReturnValue(Boolean.valueOf(livingEntity.method_5722(other)));
            }
        }
    }

    @ModifyVariable(method = {"setPose"}, at = @At("HEAD"))
    private class_4050 setPose(class_4050 pose) {
        if ((this instanceof class_1657) && BSMTransformations.isWerepyre((class_1297) this, false) && (pose == class_4050.field_18077 || pose == class_4050.field_18079)) {
            return class_4050.field_18076;
        }
        return pose;
    }

    @Inject(method = {"isFireImmune"}, at = {@At("RETURN")}, cancellable = true)
    private void isFireImmune(CallbackInfoReturnable<Boolean> callbackInfo) {
        if (((Boolean) callbackInfo.getReturnValue()).booleanValue() && BSMTransformations.isWerepyre((class_1297) this, true)) {
            callbackInfo.setReturnValue(false);
        }
    }
}
