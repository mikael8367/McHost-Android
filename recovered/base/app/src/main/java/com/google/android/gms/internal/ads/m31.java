package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m31 implements l31 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jt1 f10456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a41 f10457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10458c;

    public m31(jt1 jt1Var, a41 a41Var, long j) {
        this.f10456a = jt1Var;
        this.f10457b = a41Var;
        this.f10458c = j;
    }

    @Override // com.google.android.gms.internal.ads.l31
    public final boolean a(h01 h01Var) {
        a41 a41Var = this.f10457b;
        if (h01Var == null || h01Var.equals(h01.G())) {
            a41Var.b(15102);
            return false;
        }
        if (h01Var.B() == this.f10456a.zzb()) {
            return true;
        }
        a41Var.b(15103);
        return false;
    }

    @Override // com.google.android.gms.internal.ads.l31
    public final boolean b(h01 h01Var) {
        a41 a41Var = this.f10457b;
        if (h01Var == null || h01Var.equals(h01.G())) {
            a41Var.b(15104);
            return true;
        }
        if (h01Var.B() != this.f10456a.zzb()) {
            a41Var.b(15105);
            return true;
        }
        boolean z2 = (h01Var.z().B() * 1000) - System.currentTimeMillis() <= this.f10458c;
        if (z2) {
            a41Var.b(15106);
        }
        return z2;
    }
}
