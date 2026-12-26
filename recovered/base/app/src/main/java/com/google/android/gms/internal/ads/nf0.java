package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nf0 implements gf0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wy0 f10884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final eq0 f10885c;

    public nf0(long j, Context context, wy0 wy0Var, q20 q20Var, String str) {
        this.f10883a = j;
        this.f10884b = wy0Var;
        this.f10885c = (eq0) ((mt1) new zu(q20Var.f11837b, context, str).f15779b).zzb();
    }

    @Override // com.google.android.gms.internal.ads.gf0
    public final void a(v7.b3 b3Var) {
        try {
            this.f10885c.c2(b3Var, new lf0(this));
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.gf0
    public final void zzb() {
        try {
            eq0 eq0Var = this.f10885c;
            eq0Var.l0(new mf0(this));
            eq0Var.v0(new e9.b(null));
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.gf0
    public final void zzc() {
    }
}
