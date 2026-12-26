package com.google.android.gms.internal.ads;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ry1 f14370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f14371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z0 f14372c;

    public x0(z0 z0Var, ry1 ry1Var, int i4, long j) {
        this.f14370a = ry1Var;
        this.f14371b = i4;
        this.f14372c = z0Var;
    }

    public final void a() {
        z0 z0Var = this.f14372c;
        z0Var.getClass();
        Trace.beginSection("dropVideoBuffer");
        this.f14370a.h(this.f14371b);
        Trace.endSection();
        z0Var.u0(0, 1);
    }
}
