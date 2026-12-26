package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e10 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u00 f7502b;

    public /* synthetic */ e10(u00 u00Var, int i4) {
        this.f7501a = i4;
        this.f7502b = u00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7501a) {
            case 0:
                this.f7502b.destroy();
                break;
            case 1:
                this.f7502b.destroy();
                break;
            case 2:
                this.f7502b.onPause();
                break;
            case 3:
                this.f7502b.onResume();
                break;
            case 4:
                this.f7502b.destroy();
                break;
            case 5:
                this.f7502b.c("onSdkImpression", new q.e(0));
                break;
            case 6:
                this.f7502b.destroy();
                break;
            default:
                this.f7502b.o0();
                break;
        }
    }
}
