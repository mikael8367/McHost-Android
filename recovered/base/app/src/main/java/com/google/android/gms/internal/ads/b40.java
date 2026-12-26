package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b40 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e40 f6461b;

    public /* synthetic */ b40(e40 e40Var, int i4) {
        this.f6460a = i4;
        this.f6461b = e40Var;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f6460a) {
            case 0:
                e40 e40Var = this.f6461b;
                e40Var.f7552b.execute(new b40(e40Var, 1));
                break;
            default:
                this.f6461b.f();
                break;
        }
    }
}
