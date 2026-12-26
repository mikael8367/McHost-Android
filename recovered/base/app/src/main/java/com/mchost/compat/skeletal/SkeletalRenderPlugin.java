package com.mchost.compat.skeletal;

import java.util.List;
import java.util.Set;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/skeletal-server-render-133.jar:com/mchost/compat/skeletal/SkeletalRenderPlugin.class */
public final class SkeletalRenderPlugin implements IMixinConfigPlugin {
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
            throw new IllegalStateException("Skeletal rendering adapter must never run on a client");
        }
        if (!SkeletalRenderRole.OWNER.equals(classNode.name)) {
            throw new IllegalStateException("Unreviewed skeletal target");
        }
        SkeletalRenderRole.apply(classNode);
        System.out.println("[McHost] Preserved four Skeletal Remains spawn registrations and gameplay; omitted only client bow rendering on dedicated server.");
    }

    public void postApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
    }
}
