package dev.emi.stepheightentityattribute.mixin;

import dev.emi.stepheightentityattribute.StepHeightEntityAttributeMain;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_5132;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/step-height-entity-attribute-25dabcdad7.jar:dev/emi/stepheightentityattribute/mixin/LivingEntityMixin.class */
@Mixin({class_1309.class})
public abstract class LivingEntityMixin extends class_1297 {
    public LivingEntityMixin(class_1299<?> type, class_1937 world) {
        super(type, world);
    }

    @Inject(at = {@At("RETURN")}, method = {"createLivingAttributes"})
    private static void createLivingAttributes(CallbackInfoReturnable<class_5132.class_5133> info) {
        ((class_5132.class_5133) info.getReturnValue()).method_26867(StepHeightEntityAttributeMain.STEP_HEIGHT);
    }
}
