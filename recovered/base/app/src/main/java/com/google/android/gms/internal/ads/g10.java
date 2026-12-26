package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g10 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k10 f8151b;

    public /* synthetic */ g10(k10 k10Var, int i4) {
        this.f8150a = i4;
        this.f8151b = k10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8150a) {
            case 0:
                super/*android.webkit.WebView*/.destroy();
                break;
            default:
                this.f8151b.x();
                break;
        }
    }
}
