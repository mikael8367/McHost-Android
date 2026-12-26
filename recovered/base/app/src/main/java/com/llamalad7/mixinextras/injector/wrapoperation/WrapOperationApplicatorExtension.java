package com.llamalad7.mixinextras.injector.wrapoperation;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.spongepowered.asm.mixin.transformer.ext.IExtension;
import org.spongepowered.asm.mixin.transformer.ext.ITargetClassContext;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/MixinExtras-0.1.1.jar:com/llamalad7/mixinextras/injector/wrapoperation/WrapOperationApplicatorExtension.class
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:META-INF/jars/mixinextras-fabric-0.2.0-beta.5.jar:com/llamalad7/mixinextras/injector/wrapoperation/WrapOperationApplicatorExtension.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/MixinExtras-0.1.1.jar:com/llamalad7/mixinextras/injector/wrapoperation/WrapOperationApplicatorExtension.class */
public class WrapOperationApplicatorExtension implements IExtension {
    static Map<ITargetClassContext, List<WrapOperationInjectionInfo>> QUEUED_INJECTIONS = Collections.synchronizedMap(new WeakHashMap());

    public boolean checkActive(MixinEnvironment environment) {
        return true;
    }

    public void preApply(ITargetClassContext context) {
    }

    public void postApply(ITargetClassContext context) {
        List<WrapOperationInjectionInfo> queuedInjections = QUEUED_INJECTIONS.get(context);
        if (queuedInjections != null) {
            for (WrapOperationInjectionInfo injection : queuedInjections) {
                injection.lateApply();
            }
        }
    }

    public void export(MixinEnvironment env, String name, boolean force, ClassNode classNode) {
    }
}
