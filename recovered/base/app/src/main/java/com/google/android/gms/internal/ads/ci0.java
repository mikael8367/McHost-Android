package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ci0 implements b80, n70 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f6894c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f6895d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z7.b0 f6896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fi0 f6897b;

    public ci0(fi0 fi0Var, z7.b0 b0Var) {
        this.f6897b = fi0Var;
        this.f6896a = b0Var;
    }

    public final void a(boolean z2) {
        int i4;
        int iIntValue;
        ul ulVar = yl.f15231u7;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && !this.f6896a.t()) {
            Object obj = f6894c;
            synchronized (obj) {
                i4 = f6895d;
                iIntValue = ((Integer) rVar.f34169c.a(yl.f15247v7)).intValue();
            }
            if (i4 < iIntValue) {
                fi0 fi0Var = this.f6897b;
                bs0 bs0VarI = fi0Var.f8017e.i(new Bundle());
                bs0VarI.a(new ka1(0, bs0VarI, new ab.g(2, fi0Var, z2)), ky.f9970h);
                synchronized (obj) {
                    f6895d++;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.n70
    public final void m(v7.z1 z1Var) {
        a(false);
    }

    @Override // com.google.android.gms.internal.ads.b80
    public final void zzg() {
        a(true);
    }
}
