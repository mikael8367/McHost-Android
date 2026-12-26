package com.google.android.gms.internal.consent_sdk;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f16046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16047b;

    public o0(Object obj) {
        this.f16046a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f16047b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f16047b) {
            throw new NoSuchElementException();
        }
        this.f16047b = true;
        return this.f16046a;
    }
}
