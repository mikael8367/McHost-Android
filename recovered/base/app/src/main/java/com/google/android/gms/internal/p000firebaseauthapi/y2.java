package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y2 extends h0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y2 f16968e = new y2(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f16969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f16970d;

    public y2(Object[] objArr, int i4) {
        this.f16969c = objArr;
        this.f16970d = i4;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.b0
    public final int a() {
        return this.f16970d;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.h0, com.google.android.gms.internal.p000firebaseauthapi.b0
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.f16969c;
        int i4 = this.f16970d;
        System.arraycopy(objArr2, 0, objArr, 0, i4);
        return i4;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.b0
    public final int d() {
        return 0;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.b0
    public final Object[] e() {
        return this.f16969c;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        b8.F(i4, this.f16970d);
        Object obj = this.f16969c[i4];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f16970d;
    }
}
