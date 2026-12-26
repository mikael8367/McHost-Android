package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class su1 implements ve0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ tv1 f12931b;

    public /* synthetic */ su1(tv1 tv1Var, int i4) {
        this.f12930a = 2;
        this.f12931b = tv1Var;
    }

    @Override // com.google.android.gms.internal.ads.ve0
    /* JADX INFO: renamed from: zza */
    public final /* synthetic */ void mo33zza(Object obj) {
        int i4 = this.f12930a;
        tv1 tv1Var = this.f12931b;
        fe feVar = (fe) obj;
        switch (i4) {
            case 0:
                int i10 = wu1.f14302x0;
                boolean z2 = tv1Var.f13345g;
                feVar.zzf();
                break;
            case 1:
                int i11 = wu1.f14302x0;
                int i12 = tv1Var.f13351n;
                feVar.zzk();
                break;
            default:
                int i13 = wu1.f14302x0;
                oh ohVar = tv1Var.f13339a;
                feVar.zzb();
                break;
        }
    }

    public /* synthetic */ su1(tv1 tv1Var, int i4, byte b10) {
        this.f12930a = i4;
        this.f12931b = tv1Var;
    }
}
