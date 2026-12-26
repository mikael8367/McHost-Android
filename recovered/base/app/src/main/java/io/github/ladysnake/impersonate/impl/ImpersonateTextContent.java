package io.github.ladysnake.impersonate.impl;

import io.github.ladysnake.impersonate.Impersonator;
import java.util.Optional;
import net.minecraft.class_1657;
import net.minecraft.class_2165;
import net.minecraft.class_2583;
import net.minecraft.class_3222;
import net.minecraft.class_5348;
import net.minecraft.class_7417;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/ImpersonateTextContent.class */
public class ImpersonateTextContent implements RecipientAwareTextContent {
    private final String trueText;
    private final String fakedText;
    private boolean revealed;

    public static class_7417 get(class_1657 player) {
        return get(player, false);
    }

    public static class_7417 get(class_1657 player, boolean reveal) {
        Impersonator impersonator = Impersonator.get(player);
        String fakeName = impersonator.getEditedProfile().getName();
        String trueText = String.format("%s(%s)", fakeName, player.method_7334().getName());
        return new ImpersonateTextContent(trueText, fakeName, reveal);
    }

    private ImpersonateTextContent(String trueText, String fakedText, boolean revealed) {
        this.trueText = trueText;
        this.fakedText = fakedText;
        this.revealed = revealed;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0014  */
    @Override // io.github.ladysnake.impersonate.impl.RecipientAwareTextContent
    public void impersonateResolve(class_2165 recipient) {
        boolean z2;
        if (recipient instanceof class_1657) {
            class_1657 player = (class_1657) recipient;
            if (shouldBeRevealedBy(player)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = true;
        }
        this.revealed = z2;
    }

    public boolean isRevealed() {
        return this.revealed;
    }

    public static boolean shouldBeRevealedBy(class_1657 player) {
        return (player instanceof class_3222) && player.method_37908().method_8450().method_8355(ImpersonateGamerules.OP_REVEAL_IMPERSONATIONS) && ((class_3222) player).field_13995.method_3760().method_14569(player.method_7334());
    }

    public <T> Optional<T> method_27660(class_5348.class_5246<T> visitor, class_2583 style) {
        return visitor.accept(style, getString());
    }

    public <T> Optional<T> method_27659(class_5348.class_5245<T> visitor) {
        return visitor.accept(getString());
    }

    public String getString() {
        return this.revealed ? this.trueText : this.fakedText;
    }

    public String toString() {
        return "impersonate:literal{" + this.fakedText + "/" + this.trueText + ", revealed=" + this.revealed + "}";
    }
}
