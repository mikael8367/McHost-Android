package dev.onyxstudios.cca.mixin.entity.common;

import dev.onyxstudios.cca.api.v3.entity.PlayerSyncCallback;
import net.minecraft.class_2535;
import net.minecraft.class_3222;
import net.minecraft.class_3324;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/MixinPlayerManager.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/MixinPlayerManager.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-entity-5.2.1.jar:dev/onyxstudios/cca/mixin/entity/common/MixinPlayerManager.class */
@Mixin({class_3324.class})
public abstract class MixinPlayerManager {
    @Inject(method = {"onPlayerConnect"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/server/network/ServerPlayerEntity;getStatusEffects()Ljava/util/Collection;")})
    private void onPlayerLogIn(class_2535 connection, class_3222 player, CallbackInfo ci2) {
        ((PlayerSyncCallback) PlayerSyncCallback.EVENT.invoker()).onPlayerSync(player);
    }

    @Inject(method = {"sendPlayerStatus"}, at = {@At("RETURN")})
    private void sendPlayerStatus(class_3222 player, CallbackInfo info) {
        ((PlayerSyncCallback) PlayerSyncCallback.EVENT.invoker()).onPlayerSync(player);
    }

    @Inject(method = {"respawnPlayer"}, at = {@At("RETURN")})
    private void respawnPlayer(class_3222 player, boolean end, CallbackInfoReturnable<class_3222> cir) {
        ((PlayerSyncCallback) PlayerSyncCallback.EVENT.invoker()).onPlayerSync((class_3222) cir.getReturnValue());
    }
}
