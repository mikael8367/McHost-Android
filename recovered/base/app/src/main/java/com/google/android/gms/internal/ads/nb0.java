package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nb0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g70 f10836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f10837c;

    public nb0(e20 e20Var, g70 g70Var) {
        this.f10835a = 0;
        this.f10837c = e20Var;
        this.f10836b = g70Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f10835a) {
            case 0:
                return new ix(((e20) this.f10837c).a(), this.f10836b.a().f12493g);
            case 1:
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                rq0 rq0VarA = this.f10836b.a();
                return new hm0(jyVar, rq0VarA, 0);
            default:
                jy jyVar2 = ky.f9963a;
                nn1.c(jyVar2);
                return new jm0(1, jyVar2, this.f10836b.a(), ((l20) this.f10837c).zzb());
        }
    }

    public /* synthetic */ nb0(g70 g70Var, rt1 rt1Var, int i4) {
        this.f10835a = i4;
        this.f10836b = g70Var;
        this.f10837c = rt1Var;
    }
}
