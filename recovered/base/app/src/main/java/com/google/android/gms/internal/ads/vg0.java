package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vg0 implements r80, z90, b80, t70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final se0 f13892b;

    public vg0(Context context, se0 se0Var) {
        this.f13891a = context;
        this.f13892b = se0Var;
    }

    @Override // com.google.android.gms.internal.ads.z90
    public final void a(h8.m mVar) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.S5)).booleanValue()) {
            b(this.f13891a);
        }
    }

    public final void b(Context context) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.P5)).booleanValue()) {
            ky.f9963a.execute(new pa.k0(23, this, context));
        }
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void g(qv qvVar) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.R5)).booleanValue()) {
            b(this.f13891a);
        }
    }

    @Override // com.google.android.gms.internal.ads.t70
    public final void x() {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.U5)).booleanValue()) {
            b(this.f13891a);
        }
    }

    @Override // com.google.android.gms.internal.ads.b80
    public final void zzg() {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.T5)).booleanValue()) {
            b(this.f13891a);
        }
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void h(nq0 nq0Var) {
    }

    @Override // com.google.android.gms.internal.ads.z90
    public final void n(String str) {
    }
}
