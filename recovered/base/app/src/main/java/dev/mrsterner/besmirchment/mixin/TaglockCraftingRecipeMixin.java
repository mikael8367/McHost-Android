package dev.mrsterner.besmirchment.mixin;

import dev.mrsterner.besmirchment.common.registry.BSMObjects;
import moriyashiine.bewitchment.common.item.TaglockItem;
import moriyashiine.bewitchment.common.recipe.TaglockCraftingRecipe;
import net.minecraft.class_1799;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/TaglockCraftingRecipeMixin.class */
@Mixin({TaglockCraftingRecipe.class})
public class TaglockCraftingRecipeMixin {
    @Inject(method = {"isTaglockCraftable"}, at = {@At("HEAD")}, cancellable = true, remap = false)
    private static void isTaglockCraftable(class_1799 stack, CallbackInfoReturnable<Boolean> cir) {
        if (stack.method_7909() == BSMObjects.DEMONIC_DEED) {
            cir.setReturnValue(Boolean.valueOf(TaglockItem.getTaglockUUID(stack) == null));
        }
    }
}
