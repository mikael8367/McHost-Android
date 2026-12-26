package com.mchost.compat;

import com.unity3d.services.core.fid.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-worldedit-watcher-12111.jar:com/mchost/compat/ReviewedWorldEditShutdown.class */
public final class ReviewedWorldEditShutdown implements ModInitializer {
    public void onInitialize() {
        try {
            for (String[] strArr : new String[][]{new String[]{"com/sk89q/worldedit/WorldEdit.class", "d93c93ed775699347b191cc3bc71c774d3c98f3023c966ce27b9ee3395a26ebe"}, new String[]{"com/sk89q/worldedit/internal/schematic/SchematicsManager.class", "86d77d4e8008dab9614d1b9618151b5240c567e5df1fd0fe260f6d4d6ce60341"}, new String[]{"com/sk89q/worldedit/internal/schematic/backends/FileWatcherSchematicsBackend.class", "0209dd70911449c9d2d7f279090f1f0ec66d31c65b664188efb88bd2e775fe41"}, new String[]{"com/sk89q/worldedit/internal/util/RecursiveDirectoryWatcher.class", "a0a3372b1881dd72a4c6f1f6b7bc5930b4db389e5142db1a339f23f1de4289c5"}}) {
                InputStream resourceAsStream = getClass().getClassLoader().getResourceAsStream(strArr[0]);
                if (resourceAsStream == null) {
                    throw new IllegalStateException("Missing reviewed WorldEdit class");
                }
                try {
                    byte[] nBytes = resourceAsStream.readNBytes(262145);
                    if (nBytes.length > 262144 || !HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(nBytes)).equals(strArr[1])) {
                        throw new IllegalStateException("Unreviewed WorldEdit lifecycle implementation");
                    }
                    if (resourceAsStream != null) {
                        resourceAsStream.close();
                    }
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
            }
            ServerLifecycleEvents.SERVER_STOPPED.register(minecraftServer -> {
                try {
                    Class<?> cls = Class.forName("com.sk89q.worldedit.WorldEdit");
                    Object objInvoke = cls.getMethod("getSchematicsManager", new Class[0]).invoke(cls.getMethod(Constants.GET_INSTANCE, new Class[0]).invoke(null, new Object[0]), new Object[0]);
                    objInvoke.getClass().getMethod("uninit", new Class[0]).invoke(objInvoke, new Object[0]);
                    System.out.println("[McHost QA] REVIEWED_WORLDEDIT_SCHEMATIC_WATCHER_STOPPED");
                } catch (ReflectiveOperationException e10) {
                    throw new IllegalStateException("WorldEdit schematic watcher shutdown failed", e10);
                }
            });
        } catch (IOException | NoSuchAlgorithmException e10) {
            throw new IllegalStateException("WorldEdit lifecycle validation failed", e10);
        }
    }
}
