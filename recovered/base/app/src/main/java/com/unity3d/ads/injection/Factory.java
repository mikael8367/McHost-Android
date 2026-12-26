package com.unity3d.ads.injection;

import kg.a;
import kotlin.jvm.internal.m;
import vf.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Factory<T> implements d {
    private final a initializer;

    public Factory(a initializer) {
        m.f(initializer, "initializer");
        this.initializer = initializer;
    }

    @Override // vf.d
    public T getValue() {
        return (T) this.initializer.invoke();
    }

    public boolean isInitialized() {
        return false;
    }
}
