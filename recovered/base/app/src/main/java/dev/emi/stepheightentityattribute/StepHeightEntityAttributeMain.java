package dev.emi.stepheightentityattribute;

import net.minecraft.class_1309;
import net.minecraft.class_1320;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/step-height-entity-attribute-25dabcdad7.jar:dev/emi/stepheightentityattribute/StepHeightEntityAttributeMain.class */
public class StepHeightEntityAttributeMain {
    public static class_1320 STEP_HEIGHT;

    public static float getStepHeight(float baseStepHeight, class_1309 entity) {
        return baseStepHeight + ((float) entity.method_5996(STEP_HEIGHT).method_6194());
    }
}
