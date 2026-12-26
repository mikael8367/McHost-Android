package com.llamalad7.mixinextras.sugar.impl.ref;

import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.mixin.transformer.SyntheticClassInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:META-INF/jars/mixinextras-fabric-0.2.0-beta.5.jar:com/llamalad7/mixinextras/sugar/impl/ref/LocalRefClassInfo.class */
public class LocalRefClassInfo extends SyntheticClassInfo {
    private final String interfaceName;
    private final String desc;
    private boolean isLoaded;

    LocalRefClassInfo(IMixinInfo mixin, Class<?> refInterface, String desc) {
        super(mixin, refInterface.getName().replace('.', '/') + "Impl");
        this.interfaceName = refInterface.getName().replace('.', '/');
        this.desc = desc;
    }

    void markAsLoaded() {
        this.isLoaded = true;
    }

    public boolean isLoaded() {
        return this.isLoaded;
    }

    String getInterfaceName() {
        return this.interfaceName;
    }

    String getDesc() {
        return this.desc;
    }
}
