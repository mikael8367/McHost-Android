package com.mchost.compat.cbc;

import java.util.List;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/cbc-server-visual-510.jar:com/mchost/compat/cbc/CbcVisualPlugin.class */
public final class CbcVisualPlugin implements IMixinConfigPlugin {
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
            throw new IllegalStateException("CBC client visual adapter must never run on a client");
        }
        if (CbcClientVisualPruner.OWNER.equals(classNode.name)) {
            CbcClientVisualPruner.apply(classNode);
        } else {
            if (!CbcEntityClientVisualPruner.OWNER.equals(classNode.name)) {
                throw new IllegalStateException("Unreviewed CBC visual target");
            }
            CbcEntityClientVisualPruner.apply(classNode);
        }
        System.out.println("[McHost] Preserved cannon block/entity registrations; excluded client-only visual setup from dedicated-server linkage.");
    }

    public void postApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
    }
}
