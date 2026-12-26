package com.mchost.compat.asteor;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Set;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/server-player-selector153.jar:com/mchost/compat/asteor/ServerSelectorPlugin.class */
public final class ServerSelectorPlugin implements IMixinConfigPlugin {
    private static boolean server() {
        return MixinEnvironment.getCurrentEnvironment().getSide() == MixinEnvironment.Side.SERVER;
    }

    public void onLoad(String str) {
    }

    public String getRefMapperConfig() {
        return null;
    }

    public boolean shouldApplyMixin(String str, String str2) {
        return server();
    }

    public void acceptTargets(Set<String> set, Set<String> set2) {
    }

    public List<String> getMixins() {
        return null;
    }

    public void preApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
        if (!server() || !str.equals(ServerPlayerSelectorAdapter.OWNER.replace('/', '.'))) {
            throw new IllegalStateException("Unreviewed server selector target/side");
        }
        try {
            InputStream resourceAsStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("com/afoxxvi/asteorbar/network/NetworkHandler.class");
            try {
                if (resourceAsStream == null) {
                    throw new IllegalStateException("Original selector resource unavailable");
                }
                byte[] nBytes = resourceAsStream.readNBytes(1048577);
                if (nBytes.length > 1048576 || !ServerPlayerSelectorAdapter.CLASS_SHA256.equals(ServerPlayerSelectorAdapter.hash(nBytes))) {
                    throw new IllegalStateException("Original selector checksum changed");
                }
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
                ServerPlayerSelectorAdapter.apply(classNode, true);
                System.out.println("[McHost] Preserved server statistics/networking; separated dedicated-server sender selection from client player linkage.");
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
        } catch (IOException e10) {
            throw new IllegalStateException("Cannot verify original selector resource", e10);
        }
    }

    public void postApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
    }
}
