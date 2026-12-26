package dev.mrsterner.besmirchment.mixin;

import dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/MobEntityMixin.class */
@Mixin({class_1308.class})
public abstract class MobEntityMixin {
    @Shadow
    @Nullable
    public abstract class_1309 method_5968();

    /* JADX WARN: Multi-variable type inference failed */
    @Inject(method = {"handleStatus"}, at = {@At("HEAD")})
    public void handleStatus(byte status, CallbackInfo ci2) {
        if (this instanceof TameableDemon) {
            if (status == 7) {
                ((TameableDemon) this).showEmoteParticle(true);
            } else if (status == 6) {
                ((TameableDemon) this).showEmoteParticle(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Inject(method = {"canTarget"}, at = {@At("HEAD")}, cancellable = true)
    public void canTarget(class_1299<?> type, CallbackInfoReturnable<Boolean> cir) {
        if (this instanceof TameableDemon) {
            TameableDemon tameableDemon = (TameableDemon) this;
            if (tameableDemon.isOwner(method_5968()) && method_5968() != null) {
                cir.setReturnValue(false);
            }
        }
    }
}
