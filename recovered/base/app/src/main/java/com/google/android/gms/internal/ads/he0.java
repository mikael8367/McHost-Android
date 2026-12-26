package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class he0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ie0 f8619b;

    public /* synthetic */ he0(ie0 ie0Var, int i4) {
        this.f8618a = i4;
        this.f8619b = ie0Var;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f8618a) {
            case 0:
                ie0 ie0Var = this.f8619b;
                ie0Var.f9026c.execute(new he0(ie0Var, 1));
                break;
            case 1:
                this.f8619b.a();
                break;
            default:
                this.f8619b.a();
                break;
        }
    }
}
