package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r71 extends v61 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r71 f12346e = new r71(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f12347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f12348d;

    public r71(Object[] objArr, int i4) {
        this.f12347c = objArr;
        this.f12348d = i4;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final Object[] b() {
        return this.f12347c;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final int d() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final int e() {
        return this.f12348d;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final boolean g() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        iz.U(i4, this.f12348d);
        Object obj = this.f12347c[i4];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.ads.v61, com.google.android.gms.internal.ads.q61
    public final int h(Object[] objArr, int i4) {
        Object[] objArr2 = this.f12347c;
        int i10 = this.f12348d;
        System.arraycopy(objArr2, 0, objArr, i4, i10);
        return i4 + i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f12348d;
    }
}
