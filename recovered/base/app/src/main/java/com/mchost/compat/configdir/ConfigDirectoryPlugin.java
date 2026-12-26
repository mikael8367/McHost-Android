package com.mchost.compat.configdir;

import java.util.List;
import java.util.Set;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/skeleton-server-config-path-101.jar:com/mchost/compat/configdir/ConfigDirectoryPlugin.class */
public final class ConfigDirectoryPlugin implements IMixinConfigPlugin {
    public void onLoad(String str) {
    }

    public String getRefMapperConfig() {
        return null;
    }

    public boolean shouldApplyMixin(String str, String str2) {
        return FMLEnvironment.dist == Dist.DEDICATED_SERVER;
    }

    public void acceptTargets(Set<String> set, Set<String> set2) {
    }

    public List<String> getMixins() {
        return null;
    }

    public void preApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
        if (FMLEnvironment.dist != Dist.DEDICATED_SERVER) {
            throw new IllegalStateException("Server directory adapter must never run on a client");
        }
        if (!ConfigDirectoryRole.OWNER.equals(classNode.name)) {
            throw new IllegalStateException("Unreviewed config directory target");
        }
        ConfigDirectoryRole.apply(classNode);
        System.out.println("[McHost] Preserved configuration IO and gameplay; bound only the game-directory lookup to the real dedicated-server API.");
    }

    public void postApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
    }
}
