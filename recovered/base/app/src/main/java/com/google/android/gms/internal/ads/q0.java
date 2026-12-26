package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ oa0 f11815b;

    public /* synthetic */ q0(oa0 oa0Var, int i4) {
        this.f11814a = i4;
        this.f11815b = oa0Var;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f11814a) {
            case 0:
                ((r0) this.f11815b.f11259c).f12210i.zzb();
                break;
            case 1:
                ((r0) this.f11815b.f11259c).f12210i.zzc();
                break;
            default:
                ((r0) this.f11815b.f11259c).f12210i.getClass();
                break;
        }
    }

    public /* synthetic */ q0(oa0 oa0Var, sr srVar) {
        this.f11814a = 2;
        this.f11815b = oa0Var;
    }
}
