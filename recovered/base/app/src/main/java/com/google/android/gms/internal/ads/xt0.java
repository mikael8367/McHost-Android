package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xt0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ au0 f14640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ du0 f14641c;

    public /* synthetic */ xt0(au0 au0Var, du0 du0Var, int i4) {
        this.f14639a = i4;
        this.f14640b = au0Var;
        this.f14641c = du0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14639a) {
            case 0:
                this.f14640b.o(this.f14641c, 1);
                break;
            default:
                au0 au0Var = this.f14640b;
                if (!au0Var.f6327b.get()) {
                    du0 du0Var = this.f14641c;
                    if (du0Var.t() == 0 && du0Var.u()) {
                        du0Var.k();
                    }
                }
                au0Var.l(((Long) v7.r.f34166e.f34169c.a(yl.f14961e0)).longValue());
                break;
        }
    }
}
