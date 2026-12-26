package com.jamieswhiteshirt.reachentityattributes.mixin.client;

import com.jamieswhiteshirt.reachentityattributes.ReachEntityAttributes;
import net.minecraft.class_310;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/reach-entity-attributes-2.4.0.jar:com/jamieswhiteshirt/reachentityattributes/mixin/client/ClientPlayerInteractionManagerMixin.class */
@Mixin({class_636.class})
abstract class ClientPlayerInteractionManagerMixin {

    @Shadow
    @Final
    private class_310 field_3712;

    ClientPlayerInteractionManagerMixin() {
    }

    @ModifyConstant(method = {"getReachDistance()F"}, require = 2, allow = 2, constant = {@Constant(floatValue = 5.0f), @Constant(floatValue = 4.5f)})
    private float getActualReachDistance(final float reachDistance) {
        if (this.field_3712.field_1724 != null) {
            return (float) ReachEntityAttributes.getReachDistance(this.field_3712.field_1724, reachDistance);
        }
        return reachDistance;
    }
}
