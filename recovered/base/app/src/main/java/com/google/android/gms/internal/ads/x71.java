package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x71 extends b71 {
    public static final Object[] E;
    public static final x71 F;
    public final transient int C;
    public final transient int D;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f14478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f14479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object[] f14480f;

    static {
        Object[] objArr = new Object[0];
        E = objArr;
        F = new x71(0, 0, 0, objArr, objArr);
    }

    public x71(int i4, int i10, int i11, Object[] objArr, Object[] objArr2) {
        this.f14478d = objArr;
        this.f14479e = i4;
        this.f14480f = objArr2;
        this.C = i10;
        this.D = i11;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final e81 a() {
        return f().listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final Object[] b() {
        return this.f14478d;
    }

    @Override // com.google.android.gms.internal.ads.q61, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f14480f;
            if (objArr.length != 0) {
                int iP = tt.p(obj);
                while (true) {
                    int i4 = iP & this.C;
                    Object obj2 = objArr[i4];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iP = i4 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final int d() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final int e() {
        return this.D;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final boolean g() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final int h(Object[] objArr, int i4) {
        Object[] objArr2 = this.f14478d;
        int i10 = this.D;
        System.arraycopy(objArr2, 0, objArr, i4, i10);
        return i4 + i10;
    }

    @Override // com.google.android.gms.internal.ads.b71, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f14479e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.b71
    public final v61 l() {
        return v61.p(this.f14478d, this.D);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.D;
    }
}
