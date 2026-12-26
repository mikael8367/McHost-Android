package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l70 implements f90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v7.z1 f10053b;

    public /* synthetic */ l70(int i4, v7.z1 z1Var) {
        this.f10052a = i4;
        this.f10053b = z1Var;
    }

    @Override // com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public final /* synthetic */ void mo38zza(Object obj) {
        switch (this.f10052a) {
            case 0:
                ((n70) obj).m(this.f10053b);
                break;
            default:
                ((o70) obj).j(this.f10053b);
                break;
        }
    }
}
