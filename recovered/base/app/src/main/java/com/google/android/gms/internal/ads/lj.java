package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lj extends my {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10237b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10238c;

    public lj(b1.p pVar) {
        this.f10238c = pVar;
    }

    @Override // com.google.android.gms.internal.ads.my, java.util.concurrent.Future
    public boolean cancel(boolean z2) {
        switch (this.f10237b) {
            case 0:
                ((b1.p) this.f10238c).f();
                return this.f10714a.cancel(z2);
            default:
                return super.cancel(z2);
        }
    }

    public void d() {
        b(this.f10238c);
    }

    public lj(Object obj) {
        this.f10238c = obj;
    }
}
