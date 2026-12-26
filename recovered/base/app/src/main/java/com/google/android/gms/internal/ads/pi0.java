package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pi0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ uu0 f11662b;

    public /* synthetic */ pi0(uu0 uu0Var, int i4) {
        this.f11661a = i4;
        this.f11662b = uu0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11661a) {
            case 0:
                this.f11662b.a();
                break;
            default:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.x6)).booleanValue() && bp1.F.f11534b) {
                    this.f11662b.c();
                    break;
                }
                break;
        }
    }
}
