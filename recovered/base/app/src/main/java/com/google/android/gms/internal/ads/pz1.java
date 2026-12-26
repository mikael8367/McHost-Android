package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pz1 extends mz1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f11801e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f11802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f11803d;

    public pz1(oh ohVar, Object obj, Object obj2) {
        super(ohVar);
        this.f11802c = obj;
        this.f11803d = obj2;
    }

    @Override // com.google.android.gms.internal.ads.mz1, com.google.android.gms.internal.ads.oh
    public final zg b(int i4, zg zgVar, long j) {
        this.f10727b.b(i4, zgVar, j);
        if (Objects.equals(zgVar.f15656a, this.f11802c)) {
            zgVar.f15656a = zg.f15654m;
        }
        return zgVar;
    }

    @Override // com.google.android.gms.internal.ads.mz1, com.google.android.gms.internal.ads.oh
    public final og d(int i4, og ogVar, boolean z2) {
        this.f10727b.d(i4, ogVar, z2);
        if (Objects.equals(ogVar.f11310b, this.f11803d) && z2) {
            ogVar.f11310b = f11801e;
        }
        return ogVar;
    }

    @Override // com.google.android.gms.internal.ads.mz1, com.google.android.gms.internal.ads.oh
    public final int e(Object obj) {
        Object obj2;
        if (f11801e.equals(obj) && (obj2 = this.f11803d) != null) {
            obj = obj2;
        }
        return this.f10727b.e(obj);
    }

    @Override // com.google.android.gms.internal.ads.mz1, com.google.android.gms.internal.ads.oh
    public final Object f(int i4) {
        Object objF = this.f10727b.f(i4);
        return Objects.equals(objF, this.f11803d) ? f11801e : objF;
    }
}
