package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o31 implements l31 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a41 f11167a;

    public o31(a41 a41Var) {
        this.f11167a = a41Var;
    }

    @Override // com.google.android.gms.internal.ads.l31
    public final boolean a(h01 h01Var) {
        a41 a41Var = this.f11167a;
        if (h01Var == null || h01Var.equals(h01.G())) {
            a41Var.b(20204);
            return false;
        }
        if (iz.n((short) h01Var.A().z().z(), h01Var.A().z().A(), s80.s())) {
            return true;
        }
        a41Var.b(20206);
        return false;
    }

    @Override // com.google.android.gms.internal.ads.l31
    public final boolean b(h01 h01Var) {
        return false;
    }
}
