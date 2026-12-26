package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fa0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final oa0 f7948b;

    public /* synthetic */ fa0(oa0 oa0Var, int i4) {
        this.f7947a = i4;
        this.f7948b = oa0Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f7947a) {
            case 0:
                u00 u00Var = (u00) this.f7948b.f11259c;
                if (u00Var == null) {
                    return null;
                }
                return u00Var.zzD();
            case 1:
                u00 u00Var2 = (u00) this.f7948b.f11259c;
                if (u00Var2 != null) {
                    return u00Var2.zzD();
                }
                return null;
            default:
                return (u00) this.f7948b.f11259c;
        }
    }
}
