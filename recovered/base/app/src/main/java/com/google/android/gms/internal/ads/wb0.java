package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wb0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14150a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f14151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wa0 f14152c;

    public wb0(wa0 wa0Var, mt1 mt1Var) {
        this.f14152c = wa0Var;
        this.f14151b = mt1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f14150a) {
            case 0:
                kd0 kd0Var = (kd0) this.f14152c.f14148b.f8822c;
                nn1.c(kd0Var);
                return new vb0(kd0Var, (b9.a) this.f14151b.zzb());
            default:
                yd0 yd0Var = (yd0) this.f14151b.zzb();
                kd0 kd0Var2 = (kd0) this.f14152c.f14148b.f8822c;
                nn1.c(kd0Var2);
                return new cc0(yd0Var, kd0Var2);
        }
    }

    public wb0(mt1 mt1Var, wa0 wa0Var) {
        this.f14151b = mt1Var;
        this.f14152c = wa0Var;
    }
}
