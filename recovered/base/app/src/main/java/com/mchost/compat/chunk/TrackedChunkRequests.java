package com.mchost.compat.chunk;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/chunk-requests-1201-lithium0114.jar:com/mchost/compat/chunk/TrackedChunkRequests.class
  base.apk:mchost-compat/chunk-requests-1201-loader0172.jar:com/mchost/compat/chunk/TrackedChunkRequests.class
  base.apk:mchost-compat/chunk-requests-1201.jar:com/mchost/compat/chunk/TrackedChunkRequests.class
  base.apk:mchost-compat/chunk-requests-canary-1201.jar:com/mchost/compat/chunk/TrackedChunkRequests.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/chunk-requests-1201-lithium0114.jar:com/mchost/compat/chunk/TrackedChunkRequests.class */
public final class TrackedChunkRequests {
    private final Object lock = new Object();
    private final Set<CompletableFuture<?>> pending = new HashSet();
    private boolean closed;
    private static final int MAX_PENDING = 1024;

    public <T> CompletableFuture<T> request(Supplier<T> supplier, Executor executor) {
        if (supplier == null || executor == null) {
            throw new NullPointerException("Missing chunk request");
        }
        CompletableFuture<T> completableFuture = new CompletableFuture<>();
        synchronized (this.lock) {
            if (this.closed) {
                completableFuture.cancel(false);
                return completableFuture;
            }
            if (this.pending.size() >= MAX_PENDING) {
                throw new RejectedExecutionException("Chunk request budget exceeded");
            }
            this.pending.add(completableFuture);
            completableFuture.whenComplete((BiConsumer) (obj, th2) -> {
                synchronized (this.lock) {
                    this.pending.remove(completableFuture);
                }
            });
            try {
                executor.execute(() -> {
                    if (completableFuture.isDone()) {
                        return;
                    }
                    try {
                        completableFuture.complete(supplier.get());
                    } catch (Throwable th3) {
                        completableFuture.completeExceptionally(th3);
                    }
                });
                return completableFuture;
            } catch (Error | RuntimeException e10) {
                completableFuture.completeExceptionally(e10);
                throw e10;
            }
        }
    }

    public void close() {
        synchronized (this.lock) {
            if (this.closed) {
                return;
            }
            this.closed = true;
            CompletableFuture[] completableFutureArr = (CompletableFuture[]) this.pending.toArray(new CompletableFuture[0]);
            this.pending.clear();
            for (CompletableFuture completableFuture : completableFutureArr) {
                completableFuture.cancel(false);
            }
        }
    }

    public int pendingCount() {
        int size;
        synchronized (this.lock) {
            size = this.pending.size();
        }
        return size;
    }
}
