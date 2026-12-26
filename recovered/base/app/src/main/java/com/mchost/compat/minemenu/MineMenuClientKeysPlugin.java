package com.mchost.compat.minemenu;

import java.util.List;
import java.util.Set;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/minemenu-client-keys-1123.jar:com/mchost/compat/minemenu/MineMenuClientKeysPlugin.class */
public final class MineMenuClientKeysPlugin implements IMixinConfigPlugin {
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
            throw new IllegalStateException("MineMenu key reflection adapter must never run on a client");
        }
        if (!MineMenuClientKeysRole.OWNER.equals(classNode.name)) {
            throw new IllegalStateException("Unreviewed MineMenu target");
        }
        MineMenuClientKeysRole.apply(classNode);
        System.out.println("[McHost] Preserved MineMenu packet registration and common configuration; omitted only client key reflection on dedicated server.");
    }

    public void postApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
    }
}
