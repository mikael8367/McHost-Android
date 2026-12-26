package com.llamalad7.mixinextras.sugar.impl;

import org.spongepowered.asm.mixin.throwables.MixinException;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:META-INF/jars/mixinextras-fabric-0.2.0-beta.5.jar:com/llamalad7/mixinextras/sugar/impl/SugarApplicationException.class */
public class SugarApplicationException extends MixinException {
    public SugarApplicationException(String message) {
        super(message);
    }

    public SugarApplicationException(String message, Throwable cause) {
        super(message, cause);
    }
}
