package com.llamalad7.mixinextras.sugar.impl;

import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AnnotationNode;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:META-INF/jars/mixinextras-fabric-0.2.0-beta.5.jar:com/llamalad7/mixinextras/sugar/impl/SugarParameter.class */
public class SugarParameter {
    public final AnnotationNode sugar;
    public final Type type;
    public final Type genericType;
    public final int lvtIndex;
    public final int paramIndex;

    SugarParameter(AnnotationNode sugar, Type type, Type genericType, int lvtIndex, int paramIndex) {
        this.sugar = sugar;
        this.type = type;
        this.genericType = genericType;
        this.lvtIndex = lvtIndex;
        this.paramIndex = paramIndex;
    }
}
