package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w50 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n8 f14099b;

    public /* synthetic */ w50(n8 n8Var, int i4) {
        this.f14098a = i4;
        this.f14099b = n8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14098a) {
            case 0:
                this.f14099b.g(new ug0(3));
                break;
            default:
                ((rl0) ((zq0) ((fj) this.f14099b.f10805f).f8023c).f15753c).zzg();
                break;
        }
    }
}
