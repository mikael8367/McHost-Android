package com.terraformersmc.terraform.wood.block;

import java.util.function.Supplier;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_2465;
import net.minecraft.class_2498;
import net.minecraft.class_3620;
import net.minecraft.class_4970;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/wood/block/StrippableLogBlock.class */
@Deprecated(forRemoval = true, since = "6.1.0")
public class StrippableLogBlock extends class_2465 {
    public StrippableLogBlock(Supplier<class_2248> stripped, class_3620 top, class_4970.class_2251 settings) {
        super(settings);
        if (stripped != null) {
            StrippableBlockRegistry.register(this, stripped.get());
        }
    }

    public static class_2465 of(class_3620 color) {
        return new class_2465(class_4970.class_2251.method_9637().method_31710(color).method_9632(2.0f).method_9626(class_2498.field_11547).method_50013());
    }

    public static class_2465 of(class_3620 wood, class_3620 bark) {
        return new class_2465(class_4970.class_2251.method_9637().method_51520(state -> {
            return class_2350.class_2351.field_11052.equals(state.method_11654(class_2465.field_11459)) ? wood : bark;
        }).method_9632(2.0f).method_9626(class_2498.field_11547).method_50013());
    }
}
