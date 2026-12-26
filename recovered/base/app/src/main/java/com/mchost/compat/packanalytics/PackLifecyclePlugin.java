package com.mchost.compat.packanalytics;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.List;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/pack-scheduler-1211.jar:com/mchost/compat/packanalytics/PackLifecyclePlugin.class */
public final class PackLifecyclePlugin implements IMixinConfigPlugin {
    private static final String SHA512 = "4d62d8f0e52e760d39225d23938cfed7c9b850341ae715c83f6825a9fb6fa8d3cd01af2689e403ecea4228c8864080d8dea72541cb4fac3e4e1cfd7dbf54d242";
    private byte[] original;

    public void onLoad(String str) {
        try {
            FabricLoader fabricLoader = FabricLoader.getInstance();
            if (fabricLoader.getEnvironmentType() != EnvType.SERVER) {
                throw new IllegalStateException("Dedicated server only");
            }
            if (!"1.21.1".equals(((ModContainer) fabricLoader.getModContainer("minecraft").orElseThrow()).getMetadata().getVersion().getFriendlyString()) || !"0.16.14".equals(((ModContainer) fabricLoader.getModContainer("fabricloader").orElseThrow()).getMetadata().getVersion().getFriendlyString())) {
                throw new IllegalStateException("Unreviewed scheduler platform");
            }
            ModContainer modContainer = (ModContainer) fabricLoader.getModContainer("packanalytics").orElseThrow();
            if (!"1.0.3".equals(modContainer.getMetadata().getVersion().getFriendlyString())) {
                throw new IllegalStateException("Unreviewed scheduler version");
            }
            List paths = modContainer.getOrigin().getPaths();
            if (paths.size() != 1 || Files.isSymbolicLink((Path) paths.get(0)) || !Files.isRegularFile((Path) paths.get(0), new LinkOption[0]) || Files.size((Path) paths.get(0)) != 1300132) {
                throw new IllegalStateException("Unreviewed scheduler origin");
            }
            byte[] bArrDigest = MessageDigest.getInstance("SHA-512").digest(Files.readAllBytes((Path) paths.get(0)));
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb2.append(String.format("%02x", Integer.valueOf(b10 & 255)));
            }
            if (!SHA512.equals(sb2.toString())) {
                throw new IllegalStateException("Original scheduler artifact changed");
            }
            Path path = (Path) modContainer.findPath("toni/packanalytics/PackAnalytics.class").orElseThrow();
            if (Files.size(path) > 65536) {
                throw new IllegalStateException("Scheduler class exceeds budget");
            }
            this.original = Files.readAllBytes(path);
        } catch (Exception e10) {
            throw new IllegalStateException("Scheduler lifecycle binding rejected", e10);
        }
    }

    public void preApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
        if (!PackLifecycleRole.TARGET.replace('/', '.').equals(str) || !"com.mchost.compat.packanalytics.mixin.PackLifecycleMixin".equals(str2)) {
            throw new IllegalStateException("Unexpected scheduler target");
        }
        try {
            PackLifecycleRole.apply(classNode, this.original);
            System.out.println("[McHost] PACK_SCHEDULER_BINDING original callbacks and periodic work retained");
        } catch (Exception e10) {
            throw new IllegalStateException("Scheduler call-site shape rejected", e10);
        }
    }

    public String getRefMapperConfig() {
        return null;
    }

    public boolean shouldApplyMixin(String str, String str2) {
        return true;
    }

    public void acceptTargets(Set<String> set, Set<String> set2) {
    }

    public List<String> getMixins() {
        return null;
    }

    public void postApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
    }
}
