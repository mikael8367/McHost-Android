package dev.emi.stepheightentityattribute.mixin;

import dev.emi.stepheightentityattribute.StepHeightEntityAttributeMain;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/step-height-entity-attribute-25dabcdad7.jar:dev/emi/stepheightentityattribute/mixin/EntityMixin.class */
@Mixin({class_1297.class})
public abstract class EntityMixin {
    @Inject(method = {"getStepHeight"}, at = {@At("TAIL")}, cancellable = true)
    public void getStepHeight(CallbackInfoReturnable<Float> cir) {
        if (this instanceof class_1309) {
            float baseStepHeight = ((Float) cir.getReturnValue()).floatValue();
            cir.setReturnValue(Float.valueOf(StepHeightEntityAttributeMain.getStepHeight(baseStepHeight, (class_1309) this)));
        }
    }
}
