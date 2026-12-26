package com.google.android.gms.internal.consent_sdk;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s0 extends n0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object f16083c;

    public s0(Object obj) {
        this.f16083c = obj;
    }

    @Override // com.google.android.gms.internal.consent_sdk.j0
    public final int a(Object[] objArr) {
        objArr[0] = this.f16083c;
        return 1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.j0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f16083c.equals(obj);
    }

    @Override // com.google.android.gms.internal.consent_sdk.n0, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f16083c.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new o0(this.f16083c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return s.f0.o("[", this.f16083c.toString(), "]");
    }
}
