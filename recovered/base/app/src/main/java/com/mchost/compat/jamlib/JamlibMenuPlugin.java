package com.mchost.compat.jamlib;

import java.util.List;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/jamlib-server-menu-107.jar:com/mchost/compat/jamlib/JamlibMenuPlugin.class */
public final class JamlibMenuPlugin implements IMixinConfigPlugin {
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
            throw new IllegalStateException("JamLib server menu adapter must never run on a client");
        }
        if (!JamlibServerMenuPruner.OWNER.equals(classNode.name)) {
            throw new IllegalStateException("Unreviewed JamLib menu target");
        }
        JamlibServerMenuPruner.apply(classNode);
        System.out.println("[McHost] Preserved config registration, defaults and disk persistence; excluded client-only menu notification on dedicated server.");
    }

    public void postApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
    }
}
