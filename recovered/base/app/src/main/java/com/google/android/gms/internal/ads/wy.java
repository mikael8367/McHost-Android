package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wy implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ yy f14353b;

    public /* synthetic */ wy(yy yyVar, int i4) {
        this.f14352a = i4;
        this.f14353b = yyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14352a) {
            case 0:
                this.f14353b.c("surfaceCreated", new String[0]);
                break;
            case 1:
                this.f14353b.c("surfaceDestroyed", new String[0]);
                break;
            default:
                this.f14353b.c("firstFrameRendered", new String[0]);
                break;
        }
    }
}
