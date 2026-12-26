package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yz1 implements nc0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u50 f15475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ nz1 f15476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sz1 f15477d;

    public /* synthetic */ yz1(u50 u50Var, nz1 nz1Var, sz1 sz1Var, int i4) {
        this.f15474a = i4;
        this.f15475b = u50Var;
        this.f15476c = nz1Var;
        this.f15477d = sz1Var;
    }

    @Override // com.google.android.gms.internal.ads.nc0, com.google.android.gms.internal.ads.ve0
    /* JADX INFO: renamed from: zza */
    public final /* synthetic */ void mo33zza(Object obj) {
        switch (this.f15474a) {
            case 0:
                ((zz1) obj).c(0, (vz1) this.f15475b.f13491b, this.f15476c, this.f15477d);
                break;
            default:
                ((zz1) obj).e(0, (vz1) this.f15475b.f13491b, this.f15476c, this.f15477d);
                break;
        }
    }
}
