package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kz1 implements t02 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t02 f9989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v61 f9990b;

    public kz1(t02 t02Var, List list) {
        this.f9989a = t02Var;
        this.f9990b = v61.n(list);
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final void a(long j) {
        this.f9989a.a(j);
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final boolean h(hv1 hv1Var) {
        return this.f9989a.h(hv1Var);
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final long zzb() {
        return this.f9989a.zzb();
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final long zzc() {
        return this.f9989a.zzc();
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final boolean zze() {
        return this.f9989a.zze();
    }
}
