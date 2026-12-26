package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ep0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fp0 f7691b;

    public /* synthetic */ ep0(fp0 fp0Var, int i4) {
        this.f7690a = i4;
        this.f7691b = fp0Var;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f7690a) {
            case 0:
                fp0 fp0Var = this.f7691b;
                fp0Var.f8061a.b().execute(new ep0(fp0Var, 1));
                break;
            default:
                this.f7691b.i4(5);
                break;
        }
    }
}
