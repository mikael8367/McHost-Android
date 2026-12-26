package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j02 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m02 f9239b;

    public /* synthetic */ j02(m02 m02Var, int i4) {
        this.f9238a = i4;
        this.f9239b = m02Var;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.tz1, java.lang.Object] */
    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f9238a) {
            case 0:
                m02 m02Var = this.f9239b;
                if (!m02Var.f10422d0) {
                    ?? r7 = m02Var.N;
                    r7.getClass();
                    r7.f(m02Var);
                }
                break;
            case 1:
                this.f9239b.f10420c0 = true;
                break;
            default:
                this.f9239b.n();
                break;
        }
    }
}
