package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o60 implements r80, z90 {
    public final gg0 C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rq0 f11212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a8.a f11213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z7.b0 f11214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final sf0 f11215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final rs0 f11216f;

    public o60(Context context, rq0 rq0Var, a8.a aVar, z7.b0 b0Var, sf0 sf0Var, rs0 rs0Var, gg0 gg0Var) {
        this.f11211a = context;
        this.f11212b = rq0Var;
        this.f11213c = aVar;
        this.f11214d = b0Var;
        this.f11215e = sf0Var;
        this.f11216f = rs0Var;
        this.C = gg0Var;
    }

    @Override // com.google.android.gms.internal.ads.z90
    public final void a(h8.m mVar) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15046j5)).booleanValue()) {
            b();
        }
    }

    public final void b() {
        String str;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15031i5)).booleanValue()) {
            String str2 = this.f11212b.f12493g;
            ay ayVarN = this.f11214d.n();
            h3 h3Var = u7.k.C.f33317l;
            boolean zF = this.C.f();
            if (ayVarN != null) {
                h3Var.getClass();
                str = ayVarN.f6374d;
            } else {
                str = null;
            }
            h3Var.g(this.f11211a, this.f11213c, false, ayVarN, str, str2, null, this.f11216f, null, null, zF);
        }
        this.f11215e.a();
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void g(qv qvVar) {
        b();
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void h(nq0 nq0Var) {
    }

    @Override // com.google.android.gms.internal.ads.z90
    public final void n(String str) {
    }
}
