package io.github.ladysnake.impersonate.impl;

import net.minecraft.class_2165;
import net.minecraft.class_2561;
import net.minecraft.class_7417;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/RecipientAwareText.class */
public interface RecipientAwareText {
    class_2561 impersonateResolveAll(class_2165 class_2165Var);

    default void impersonateResolve(class_2165 recipient) {
        class_7417 class_7417VarMethod_10851 = ((class_2561) this).method_10851();
        if (class_7417VarMethod_10851 instanceof RecipientAwareTextContent) {
            RecipientAwareTextContent txt = (RecipientAwareTextContent) class_7417VarMethod_10851;
            txt.impersonateResolve(recipient);
        }
    }
}
