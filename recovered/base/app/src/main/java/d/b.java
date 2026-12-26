package d;

import android.window.BackEvent;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f18910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18911d;

    public b(BackEvent backEvent) {
        a aVar = a.f18900a;
        float fD = aVar.d(backEvent);
        float fE = aVar.e(backEvent);
        float fB = aVar.b(backEvent);
        int iC = aVar.c(backEvent);
        this.f18908a = fD;
        this.f18909b = fE;
        this.f18910c = fB;
        this.f18911d = iC;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BackEventCompat{touchX=");
        sb2.append(this.f18908a);
        sb2.append(", touchY=");
        sb2.append(this.f18909b);
        sb2.append(", progress=");
        sb2.append(this.f18910c);
        sb2.append(", swipeEdge=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f18911d, '}');
    }
}
