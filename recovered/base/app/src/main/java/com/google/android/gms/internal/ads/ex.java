package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ex {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z7.b0 f7756a;

    public ex(z7.b0 b0Var) {
        this.f7756a = b0Var;
    }

    public final void a(int i4, long j) {
        long j10;
        ul ulVar = yl.f15077l1;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            return;
        }
        z7.b0 b0Var = this.f7756a;
        b0Var.i();
        synchronized (b0Var.f36945a) {
            j10 = b0Var.D;
        }
        if (j - j10 < 0) {
            z7.z.k("Receiving npa decision in the past, ignoring.");
            return;
        }
        if (((Boolean) rVar.f34169c.a(yl.f15095m1)).booleanValue()) {
            b0Var.c(i4);
            b0Var.d(j);
        } else {
            b0Var.c(-1);
            b0Var.d(j);
        }
    }
}
