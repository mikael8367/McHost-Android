package io.gitlab.jfronny.libjf.mainhttp.impl.mixin;

import io.gitlab.jfronny.libjf.mainhttp.impl.MainHttp;
import io.gitlab.jfronny.libjf.mainhttp.impl.util.ClaimPool;
import java.net.InetAddress;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.class_3242;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-mainhttp-317.jar:io/gitlab/jfronny/libjf/mainhttp/impl/mixin/ServerNetworkIoMixin.class */
@Mixin({class_3242.class})
public class ServerNetworkIoMixin {

    @Unique
    private final Set<ClaimPool<Integer>.Claim> libjf$portClaim = new HashSet();

    @Inject(method = {"bind(Ljava/net/InetAddress;I)V"}, at = {@At("HEAD")})
    void onBind(InetAddress address, int port, CallbackInfo ci2) {
        this.libjf$portClaim.add(MainHttp.GAME_PORT.claim(Integer.valueOf(port)));
        ((Runnable) MainHttp.ON_ACTIVATE.invoker()).run();
    }

    @Inject(method = {"stop()V"}, at = {@At("HEAD")})
    void onStop(CallbackInfo ci2) {
        for (ClaimPool<Integer>.Claim claim : this.libjf$portClaim) {
            claim.release();
        }
    }
}
