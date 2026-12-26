package com.llamalad7.mixinextras.utils;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.spongepowered.asm.mixin.transformer.IMixinTransformer;
import org.spongepowered.asm.mixin.transformer.ext.Extensions;
import org.spongepowered.asm.mixin.transformer.ext.IExtension;
import org.spongepowered.asm.mixin.transformer.ext.ITargetClassContext;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:META-INF/jars/mixinextras-fabric-0.2.0-beta.5.jar:com/llamalad7/mixinextras/utils/BlackboardMarkerExtension.class */
class BlackboardMarkerExtension implements IExtension, Supplier<Map<String, Object>> {
    private final Map<String, Object> map = new HashMap();

    BlackboardMarkerExtension() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.function.Supplier
    public Map<String, Object> get() {
        return this.map;
    }

    public boolean checkActive(MixinEnvironment environment) {
        return false;
    }

    public void preApply(ITargetClassContext context) {
    }

    public void postApply(ITargetClassContext context) {
    }

    public void export(MixinEnvironment env, String name, boolean force, ClassNode classNode) {
    }

    static Map<String, Object> getImpl() {
        IMixinTransformer transformer = (IMixinTransformer) MixinEnvironment.getDefaultEnvironment().getActiveTransformer();
        Extensions extensions = transformer.getExtensions();
        for (Supplier supplier : extensions.getExtensions()) {
            if (supplier.getClass().getName().endsWith(".BlackboardMarkerExtension")) {
                return (Map) supplier.get();
            }
        }
        BlackboardMarkerExtension newImpl = new BlackboardMarkerExtension();
        extensions.add(newImpl);
        return newImpl.get();
    }
}
