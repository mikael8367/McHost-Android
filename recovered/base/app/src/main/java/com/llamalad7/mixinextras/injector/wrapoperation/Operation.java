package com.llamalad7.mixinextras.injector.wrapoperation;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/MixinExtras-0.1.1.jar:com/llamalad7/mixinextras/injector/wrapoperation/Operation.class
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:META-INF/jars/mixinextras-fabric-0.2.0-beta.5.jar:com/llamalad7/mixinextras/injector/wrapoperation/Operation.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/MixinExtras-0.1.1.jar:com/llamalad7/mixinextras/injector/wrapoperation/Operation.class */
@FunctionalInterface
public interface Operation<R> {
    R call(Object... objArr);
}
