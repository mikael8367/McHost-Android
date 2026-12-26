package com.mchost.compat.mana;

import java.util.List;
import java.util.Set;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/mana-optional-integration-103.jar:com/mchost/compat/mana/ManaOptionalPlugin.class */
public final class ManaOptionalPlugin implements IMixinConfigPlugin {
    public void onLoad(String str) {
    }

    public String getRefMapperConfig() {
        return null;
    }

    public boolean shouldApplyMixin(String str, String str2) {
        return FMLEnvironment.dist.isDedicatedServer();
    }

    public void acceptTargets(Set<String> set, Set<String> set2) {
    }

    public List<String> getMixins() {
        return null;
    }

    public void preApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
        if (!FMLEnvironment.dist.isDedicatedServer()) {
            throw new IllegalStateException("Optional integration guard is server-only");
        }
        ManaOptionalIntegrationGuard.apply(classNode);
        System.out.println("[McHost] Preserved mana integration; require its genuine optional spell provider before evaluating spell attributes.");
    }

    public void postApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
    }
}
