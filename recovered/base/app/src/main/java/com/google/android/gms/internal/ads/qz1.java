package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qz1 extends oh {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x4 f12199b;

    public qz1(x4 x4Var) {
        this.f12199b = x4Var;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final int a() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final zg b(int i4, zg zgVar, long j) {
        Object obj = zg.f15654m;
        zgVar.a(this.f12199b, false, true, null, -9223372036854775807L);
        zgVar.f15664i = true;
        return zgVar;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final int c() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final og d(int i4, og ogVar, boolean z2) {
        Integer num = z2 ? 0 : null;
        Object obj = z2 ? pz1.f11801e : null;
        ku kuVar = ku.f9913b;
        ogVar.a(num, obj, 0, -9223372036854775807L, true);
        return ogVar;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final int e(Object obj) {
        return obj == pz1.f11801e ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final Object f(int i4) {
        return pz1.f11801e;
    }
}
