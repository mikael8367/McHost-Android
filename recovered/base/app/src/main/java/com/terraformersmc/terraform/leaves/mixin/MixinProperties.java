package com.terraformersmc.terraform.leaves.mixin;

import net.minecraft.class_2741;
import net.minecraft.class_2758;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/leaves/mixin/MixinProperties.class */
@Mixin({class_2741.class})
public class MixinProperties {

    @Shadow
    @Mutable
    @Final
    public static class_2758 field_12541 = class_2758.method_11867("distance", 1, 14);
}
