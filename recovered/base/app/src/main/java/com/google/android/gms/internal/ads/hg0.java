package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hg0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e20 f8651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k20 f8652c;

    public /* synthetic */ hg0(e20 e20Var, k20 k20Var, int i4) {
        this.f8650a = i4;
        this.f8651b = e20Var;
        this.f8652c = k20Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        int i4 = this.f8650a;
        k20 k20Var = this.f8652c;
        e20 e20Var = this.f8651b;
        switch (i4) {
            case 0:
                return new ig0(e20Var.a(), k20Var.a());
            case 1:
                Context contextA = e20Var.a();
                a8.a aVarA = k20Var.a();
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new tg0(contextA, aVarA, jyVar);
            default:
                Context contextA2 = e20Var.a();
                ul ulVar = yl.f14888a;
                return new h8.b(contextA2, v7.r.f34166e.f34167a.w(), k20Var.a());
        }
    }
}
