package com.mchost.compat;

import com.electronwill.nightconfig.core.file.FileWatcher;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/core38-watcher-shutdown.jar:com/mchost/compat/ReviewedWatcherShutdown.class
  base.apk:mchost-compat/reviewed-config-watcher-1211.jar:com/mchost/compat/ReviewedWatcherShutdown.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/core38-watcher-shutdown.jar:com/mchost/compat/ReviewedWatcherShutdown.class */
public final class ReviewedWatcherShutdown implements ModInitializer {
    private static final String EXPECTED = "f1db94cc6167ef091ace2b46a56d2b06083d1c5cf53388f5739a42e9b05fe598";

    public void onInitialize() {
        try {
            InputStream resourceAsStream = getClass().getClassLoader().getResourceAsStream("com/electronwill/nightconfig/core/file/FileWatcher.class");
            try {
                if (resourceAsStream == null) {
                    throw new IllegalStateException("Missing reviewed watcher");
                }
                byte[] nBytes = resourceAsStream.readNBytes(65537);
                if (nBytes.length > 65536 || !EXPECTED.equals(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(nBytes)))) {
                    throw new IllegalStateException("Unreviewed watcher implementation");
                }
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
                FileWatcher fileWatcherDefaultInstance = FileWatcher.defaultInstance();
                ServerLifecycleEvents.SERVER_STOPPED.register(minecraftServer -> {
                    try {
                        fileWatcherDefaultInstance.stopFuture().get(5L, TimeUnit.SECONDS);
                        System.out.println("[McHost QA] REVIEWED_CONFIG_WATCHER_STOPPED");
                    } catch (InterruptedException e10) {
                        Thread.currentThread().interrupt();
                        throw new IllegalStateException("Watcher shutdown interrupted", e10);
                    } catch (ExecutionException | TimeoutException e11) {
                        throw new IllegalStateException("Watcher shutdown incomplete", e11);
                    }
                });
            } catch (Throwable th2) {
                if (resourceAsStream != null) {
                    try {
                        resourceAsStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IOException | NoSuchAlgorithmException e10) {
            throw new IllegalStateException("Cannot validate watcher", e10);
        }
    }
}
