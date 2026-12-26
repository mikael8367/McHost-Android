package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pd0 implements fq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y70 f11622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ew f11623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f11625d;

    public pd0(y70 y70Var, hq0 hq0Var) {
        this.f11622a = y70Var;
        this.f11623b = hq0Var.f8748l;
        this.f11624c = hq0Var.j;
        this.f11625d = hq0Var.f8746k;
    }

    @Override // com.google.android.gms.internal.ads.fq
    public final void c() {
        this.f11622a.v1(x70.f14473c);
    }

    @Override // com.google.android.gms.internal.ads.fq
    public final void l() {
        this.f11622a.v1(x70.f14474d);
    }

    @Override // com.google.android.gms.internal.ads.fq
    public final void t(ew ewVar) {
        int i4;
        String str;
        ew ewVar2 = this.f11623b;
        if (ewVar2 != null) {
            ewVar = ewVar2;
        }
        if (ewVar != null) {
            str = ewVar.f7749a;
            i4 = ewVar.f7750b;
        } else {
            i4 = 1;
            str = "";
        }
        vv vvVar = new vv(str, i4);
        y70 y70Var = this.f11622a;
        y70Var.getClass();
        y70Var.v1(new zq0(14, vvVar, this.f11624c, this.f11625d));
    }
}
