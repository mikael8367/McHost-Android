package io.gitlab.jfronny.libjf.mainhttp.impl.mixin;

import java.util.List;
import java.util.Set;
import mchost.compat.ReviewedMainHttpHandlers;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-mainhttp-317.jar:io/gitlab/jfronny/libjf/mainhttp/impl/mixin/JfMainHTTPMixinPlugin.class */
public class JfMainHTTPMixinPlugin implements IMixinConfigPlugin {
    private static final String MIXIN_PACKAGE = "io.gitlab.jfronny.libjf.mainhttp.impl.mixin.";

    public void onLoad(String mixinPackage) {
    }

    public String getRefMapperConfig() {
        return null;
    }

    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        switch (mixinClassName) {
            case "io.gitlab.jfronny.libjf.mainhttp.impl.mixin.ServerNetworkIoMixin":
            case "io.gitlab.jfronny.libjf.mainhttp.impl.mixin.ServerNetworkIo$1Mixin":
                return ReviewedMainHttpHandlers.isEnabled();
            default:
                throw new IllegalArgumentException("Unexpected mixin: " + mixinClassName);
        }
    }

    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    public List<String> getMixins() {
        return null;
    }

    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }
}
