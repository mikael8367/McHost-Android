package io.github.ladysnake.impersonate.impl.mixin;

import io.github.ladysnake.impersonate.impl.RecipientAwareText;
import io.github.ladysnake.impersonate.impl.RecipientAwareTextContent;
import net.minecraft.class_2165;
import net.minecraft.class_2588;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/mixin/TranslatableTextContentMixin.class */
@Mixin({class_2588.class})
public abstract class TranslatableTextContentMixin implements RecipientAwareTextContent {
    @Shadow
    public abstract Object[] method_11023();

    @Override // io.github.ladysnake.impersonate.impl.RecipientAwareTextContent
    public void impersonateResolve(class_2165 recipient) {
        for (Object arg : method_11023()) {
            if (arg instanceof RecipientAwareText) {
                RecipientAwareText txt = (RecipientAwareText) arg;
                txt.impersonateResolve(recipient);
            }
        }
    }
}
