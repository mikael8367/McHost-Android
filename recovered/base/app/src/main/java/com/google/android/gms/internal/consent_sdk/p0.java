package com.google.android.gms.internal.consent_sdk;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p0 extends m0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p0 f16055e = new p0(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f16056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f16057d;

    public p0(Object[] objArr, int i4) {
        this.f16056c = objArr;
        this.f16057d = i4;
    }

    @Override // com.google.android.gms.internal.consent_sdk.m0, com.google.android.gms.internal.consent_sdk.j0
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f16056c;
        int i4 = this.f16057d;
        System.arraycopy(objArr2, 0, objArr, 0, i4);
        return i4;
    }

    @Override // com.google.android.gms.internal.consent_sdk.j0
    public final int b() {
        return this.f16057d;
    }

    @Override // com.google.android.gms.internal.consent_sdk.j0
    public final int d() {
        return 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.j0
    public final Object[] e() {
        return this.f16056c;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        h0.b(i4, this.f16057d);
        Object obj = this.f16056c[i4];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f16057d;
    }
}
