package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class en0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fn0 f7679b;

    public /* synthetic */ en0(fn0 fn0Var, int i4) {
        this.f7678a = i4;
        this.f7679b = fn0Var;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f7678a) {
            case 0:
                fn0 fn0Var = this.f7679b;
                fn0Var.f8046a.set(new dn0(fn0Var.f8050e.zza(), fn0Var.f8051f, fn0Var.f8048c));
                break;
            default:
                fn0 fn0Var2 = this.f7679b;
                fn0Var2.f8049d.execute(new en0(fn0Var2, 0));
                break;
        }
    }
}
