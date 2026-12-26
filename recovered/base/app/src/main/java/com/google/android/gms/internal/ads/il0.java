package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class il0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jl0 f9078b;

    public /* synthetic */ il0(jl0 jl0Var, int i4) {
        this.f9077a = i4;
        this.f9078b = jl0Var;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f9077a) {
            case 0:
                this.f9078b.c();
                break;
            case 1:
                this.f9078b.c();
                break;
            default:
                jl0 jl0Var = this.f9078b;
                jl0Var.getClass();
                jl0Var.f9426f.execute(new il0(jl0Var, 1));
                break;
        }
    }
}
