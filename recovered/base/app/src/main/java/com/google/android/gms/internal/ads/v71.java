package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v71 extends v61 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f13820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f13821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f13822e;

    public v71(Object[] objArr, int i4, int i10) {
        this.f13820c = objArr;
        this.f13821d = i4;
        this.f13822e = i10;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        iz.U(i4, this.f13822e);
        Object obj = this.f13820c[i4 + i4 + this.f13821d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f13822e;
    }
}
