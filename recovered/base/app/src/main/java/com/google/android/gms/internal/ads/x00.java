package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x00 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14373a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f14374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14375c;

    public /* synthetic */ x00(o10 o10Var, long j) {
        this.f14375c = o10Var;
        this.f14374b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14373a) {
            case 0:
                ((o10) this.f14375c).f11094a.P0(true, this.f14374b);
                break;
            case 1:
                ((x9.z) this.f14375c).E(this.f14374b);
                break;
            default:
                x9.u2 u2Var = (x9.u2) this.f14375c;
                x9.z zVar = ((x9.j1) u2Var.f20791a).J;
                x9.j1.g(zVar);
                zVar.A(this.f14374b);
                u2Var.f35771e = null;
                break;
        }
    }

    public x00(x9.z zVar, long j) {
        this.f14374b = j;
        Objects.requireNonNull(zVar);
        this.f14375c = zVar;
    }

    public x00(x9.u2 u2Var, long j) {
        this.f14374b = j;
        Objects.requireNonNull(u2Var);
        this.f14375c = u2Var;
    }
}
