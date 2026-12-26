package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tt1 implements rt1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f13316c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile nt1 f13317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f13318b;

    public static rt1 a(nt1 nt1Var) {
        if ((nt1Var instanceof tt1) || (nt1Var instanceof mt1)) {
            return nt1Var;
        }
        tt1 tt1Var = new tt1();
        tt1Var.f13318b = f13316c;
        tt1Var.f13317a = nt1Var;
        return tt1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        Object obj = this.f13318b;
        if (obj != f13316c) {
            return obj;
        }
        nt1 nt1Var = this.f13317a;
        if (nt1Var == null) {
            return this.f13318b;
        }
        Object objZzb = nt1Var.zzb();
        this.f13318b = objZzb;
        this.f13317a = null;
        return objZzb;
    }
}
