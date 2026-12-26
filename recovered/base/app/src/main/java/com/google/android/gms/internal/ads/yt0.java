package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yt0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15376a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ au0 f15377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ du0 f15379d;

    public /* synthetic */ yt0(au0 au0Var, int i4, du0 du0Var) {
        this.f15377b = au0Var;
        this.f15378c = i4;
        this.f15379d = du0Var;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f15376a) {
            case 0:
                this.f15377b.o(this.f15379d, this.f15378c);
                break;
            default:
                au0 au0Var = this.f15377b;
                int i4 = this.f15378c;
                if (i4 > 0) {
                    au0Var.o(this.f15379d, i4);
                }
                au0Var.l(0L);
                break;
        }
    }

    public /* synthetic */ yt0(au0 au0Var, du0 du0Var, int i4) {
        this.f15377b = au0Var;
        this.f15379d = du0Var;
        this.f15378c = i4;
    }
}
