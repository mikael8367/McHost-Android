package net.devtech.stacc.mixin;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1263;
import net.minecraft.class_1715;
import org.spongepowered.asm.mixin.Mixin;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/stacc-1.5.3-pre.1.jar:net/devtech/stacc/mixin/CraftingInventoryMixin_LimitStackSize.class */
@Mixin({class_1715.class})
public abstract class CraftingInventoryMixin_LimitStackSize implements class_1263 {
    private static final int STACC_SIZE_LIMIT;

    static {
        if (FabricLoader.getInstance().isModLoaded("fastbench")) {
            STACC_SIZE_LIMIT = 1000000;
        } else {
            STACC_SIZE_LIMIT = 1000;
        }
    }

    public int method_5444() {
        return STACC_SIZE_LIMIT;
    }
}
