package com.mchost.compat.chunk.mixin;

import com.mchost.compat.chunk.ChunkRequestLifecycle;
import com.mchost.compat.chunk.TrackedChunkRequests;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Supplier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/chunk-requests-1201-lithium0114.jar:com/mchost/compat/chunk/mixin/ChunkRequestMixin.class
  base.apk:mchost-compat/chunk-requests-1201-loader0172.jar:com/mchost/compat/chunk/mixin/ChunkRequestMixin.class
  base.apk:mchost-compat/chunk-requests-1201.jar:com/mchost/compat/chunk/mixin/ChunkRequestMixin.class
  base.apk:mchost-compat/chunk-requests-canary-1201.jar:com/mchost/compat/chunk/mixin/ChunkRequestMixin.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/chunk-requests-1201-lithium0114.jar:com/mchost/compat/chunk/mixin/ChunkRequestMixin.class */
@Mixin(targets = {"net.minecraft.class_3215"}, remap = false, priority = 1100)
public abstract class ChunkRequestMixin {

    @Unique
    private final TrackedChunkRequests mchost$requests = ChunkRequestLifecycle.create();

    @Redirect(method = {"getChunkOffThread(IILnet/minecraft/class_2806;Z)Lnet/minecraft/class_2791;"}, at = {@At(value = "INVOKE", target = "Ljava/util/concurrent/CompletableFuture;supplyAsync(Ljava/util/function/Supplier;Ljava/util/concurrent/Executor;)Ljava/util/concurrent/CompletableFuture;", remap = false)}, remap = false, require = 1, expect = 1, allow = 1)
    private <T> CompletableFuture<T> mchost$track(Supplier<T> supplier, Executor executor) {
        return this.mchost$requests.request(supplier, executor);
    }
}
