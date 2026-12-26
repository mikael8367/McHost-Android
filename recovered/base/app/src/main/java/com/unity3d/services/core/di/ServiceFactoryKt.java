package com.unity3d.services.core.di;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ServiceFactoryKt {
    public static final <T> vf.d factoryOf(kg.a initializer) {
        m.f(initializer, "initializer");
        return new Factory(initializer);
    }
}
