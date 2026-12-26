package io.github.ladysnake.impersonate.impl.mixin;

import com.mojang.authlib.GameProfile;
import io.github.ladysnake.impersonate.Impersonate;
import io.github.ladysnake.impersonate.Impersonator;
import java.util.UUID;
import net.minecraft.class_2561;
import net.minecraft.class_2588;
import net.minecraft.class_3078;
import net.minecraft.class_3222;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/mixin/ListCommandMixin.class */
@Mixin({class_3078.class})
public abstract class ListCommandMixin {
    @Inject(method = {"method_30310"}, at = {@At("RETURN")})
    @Dynamic("Lambda method in executeUuids(ServerCommandSource), argument to execute(ServerCommandSource, Function)")
    private static void fakeNameAndUuid(class_3222 player, CallbackInfoReturnable<class_2561> cir) {
        GameProfile impersonatedProfile;
        class_2588 class_2588Var = (class_2561) cir.getReturnValue();
        if (class_2588Var instanceof class_2588) {
            class_2588 cnt = class_2588Var;
            Object[] args = cnt.method_11023();
            if (args.length == 2 && (args[0] instanceof class_2561) && (args[1] instanceof UUID) && (impersonatedProfile = ((Impersonator) Impersonate.IMPERSONATION.get(player)).getImpersonatedProfile()) != null) {
                args[1] = impersonatedProfile.getId();
            }
        }
    }
}
