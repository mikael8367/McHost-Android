package com.mchost.compat.lan;

import java.util.List;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/lan-client-methods-176.jar:com/mchost/compat/lan/LanClientMethodsPlugin.class */
public final class LanClientMethodsPlugin implements IMixinConfigPlugin {
    public void onLoad(String str) {
    }

    public String getRefMapperConfig() {
        return null;
    }

    public boolean shouldApplyMixin(String str, String str2) {
        return FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER;
    }

    public void acceptTargets(Set<String> set, Set<String> set2) {
    }

    public List<String> getMixins() {
        return null;
    }

    public void preApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
        if (FabricLoader.getInstance().getEnvironmentType() != EnvType.SERVER) {
            throw new IllegalStateException("LAN server menu adapter must never run on a client");
        }
        if (!"io/github/satxm/mcwifipnp/MCWiFiPnPUnit".equals(classNode.name)) {
            throw new IllegalStateException("Unreviewed LAN menu target");
        }
        LanClientMethodsPruner.apply(classNode);
        System.out.println("[McHost] Preserved LAN config storage, lifecycle and common commands; excluded only client GUI/clipboard bodies on dedicated server.");
    }

    public void postApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
    }
}
