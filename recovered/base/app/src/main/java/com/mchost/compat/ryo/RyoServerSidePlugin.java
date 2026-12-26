package com.mchost.compat.ryo;

import java.util.List;
import java.util.Set;
import net.minecraftforge.fml.loading.FMLLoader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/ryo-server-side-023.jar:com/mchost/compat/ryo/RyoServerSidePlugin.class */
public final class RyoServerSidePlugin implements IMixinConfigPlugin {
    public void onLoad(String str) {
    }

    public String getRefMapperConfig() {
        return null;
    }

    public boolean shouldApplyMixin(String str, String str2) {
        return FMLLoader.getDist().isDedicatedServer();
    }

    public void acceptTargets(Set<String> set, Set<String> set2) {
    }

    public List<String> getMixins() {
        return null;
    }

    public void preApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
    }

    public void postApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
        if (!FMLLoader.getDist().isDedicatedServer()) {
            throw new IllegalStateException("Client linkage adapter must never run on a client");
        }
        RyoServerUiPruner.apply(classNode);
        System.out.println("[McHost] Preserved original server constructor; excluded unreachable client GUI signatures.");
    }
}
