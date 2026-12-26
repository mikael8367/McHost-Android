package io.github.ladysnake.impersonate.impl.mixin;

import io.github.ladysnake.impersonate.impl.RecipientAwareText;
import net.minecraft.class_2165;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import org.spongepowered.asm.mixin.Mixin;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/mixin/MutableTextMixin.class */
@Mixin({class_5250.class})
public abstract class MutableTextMixin implements class_2561, RecipientAwareText {
    @Override // io.github.ladysnake.impersonate.impl.RecipientAwareText
    public class_2561 impersonateResolveAll(class_2165 recipient) {
        impersonateResolve(recipient);
        method_10855().replaceAll(text -> {
            return ((RecipientAwareText) text).impersonateResolveAll(recipient);
        });
        return this;
    }
}
