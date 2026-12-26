package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y40 implements v80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14762b;

    public /* synthetic */ y40(Object obj, int i4) {
        this.f14761a = i4;
        this.f14762b = obj;
    }

    @Override // com.google.android.gms.internal.ads.v80
    public final /* synthetic */ void c() {
        y7.d dVarL0;
        switch (this.f14761a) {
            case 0:
                ((o80) this.f14762b).l();
                break;
            default:
                u00 u00Var = (u00) this.f14762b;
                if (u00Var != null && (dVarL0 = u00Var.l0()) != null) {
                    dVarL0.c();
                    break;
                }
                break;
        }
    }
}
