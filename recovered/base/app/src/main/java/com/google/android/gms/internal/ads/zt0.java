package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zt0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ au0 f15775b;

    public /* synthetic */ zt0(au0 au0Var, int i4) {
        this.f15774a = i4;
        this.f15775b = au0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15774a) {
            case 0:
                this.f15775b.m();
                break;
            case 1:
                this.f15775b.m();
                break;
            case 2:
                this.f15775b.m();
                break;
            case 3:
                this.f15775b.m();
                break;
            default:
                au0 au0Var = this.f15775b;
                au0Var.f6327b.set(false);
                au0Var.m();
                break;
        }
    }
}
