package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g02 implements l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r02 f8146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r02 f8147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n2 f8148c = new n2();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f8149d = new AtomicBoolean(false);

    public g02(r02 r02Var) {
        this.f8146a = r02Var;
        this.f8147b = r02Var;
    }

    @Override // com.google.android.gms.internal.ads.l3
    public final void a(int i4, bn0 bn0Var) {
        g().a(i4, bn0Var);
    }

    @Override // com.google.android.gms.internal.ads.l3
    public final void b(jy1 jy1Var) {
        this.f8146a.b(jy1Var);
    }

    @Override // com.google.android.gms.internal.ads.l3
    public final int c(zt1 zt1Var, int i4, boolean z2) {
        return g().c(zt1Var, i4, z2);
    }

    @Override // com.google.android.gms.internal.ads.l3
    public final int d(zt1 zt1Var, int i4, boolean z2) {
        return g().d(zt1Var, i4, z2);
    }

    @Override // com.google.android.gms.internal.ads.l3
    public final void e(long j, int i4, int i10, int i11, j3 j3Var) {
        g().e(j, i4, i10, i11, j3Var);
    }

    @Override // com.google.android.gms.internal.ads.l3
    public final void f(bn0 bn0Var, int i4, int i10) {
        g().f(bn0Var, i4, i10);
    }

    public final l3 g() {
        return this.f8149d.get() ? this.f8148c : this.f8147b;
    }
}
