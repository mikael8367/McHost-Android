package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i21 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l31 f8885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u21 f8886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d31 f8887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a41 f8888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final oz0 f8889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f8891g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f8892h;

    public i21(l31 l31Var, u21 u21Var, d31 d31Var, a41 a41Var, oz0 oz0Var, boolean z2, long j, long j10) {
        this.f8885a = l31Var;
        this.f8886b = u21Var;
        this.f8887c = d31Var;
        this.f8888d = a41Var;
        this.f8889e = oz0Var;
        this.f8890f = z2;
        this.f8891g = j;
        this.f8892h = j10;
    }

    public final ga1 a() {
        ga1 ga1VarS = ga1.s(this.f8887c.zzb());
        k6 k6Var = k6.A;
        da1 da1Var = da1.f7227a;
        x81 x81VarN = r41.N(ga1VarS, Throwable.class, k6Var, da1Var);
        l31 l31Var = this.f8885a;
        Objects.requireNonNull(l31Var);
        return r41.T(r41.V(x81VarN, new pv(l31Var, 10), da1Var), new e21(this, 0), da1Var);
    }

    public final ga1 b(final int i4) {
        ga1 ga1VarS = ga1.s(this.f8886b.zza());
        pv pvVar = new pv(this, 11);
        da1 da1Var = da1.f7227a;
        x81 x81VarN = r41.N(r41.N(r41.N(r41.V(r41.T(r41.V(ga1VarS, pvVar, da1Var), new e21(this, 1), da1Var), k6.B, da1Var), c21.class, f21.f7833b, da1Var), d21.class, f21.f7834c, da1Var), b21.class, new y41() { // from class: com.google.android.gms.internal.ads.g21
            @Override // com.google.android.gms.internal.ads.y41
            public final /* synthetic */ Object apply(Object obj) {
                i21 i21Var = this.f8160a;
                if (i21Var.f8890f) {
                    int i10 = i4;
                    if (i10 < i21Var.f8891g) {
                        i21Var.f8889e.a(new b3.a(i21Var, i10, 7), i21Var.f8892h * ((long) Math.pow(2.0d, i10)));
                    }
                }
                return h21.f8518f;
            }
        }, da1Var);
        this.f8888d.e(1002, x81VarN);
        return x81VarN;
    }
}
