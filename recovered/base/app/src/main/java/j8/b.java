package j8;

import p7.f;
import u8.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p7.a f24902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f24903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f24904d;

    public /* synthetic */ b(m mVar) {
        this.f24901a = (String) mVar.f33375c;
        this.f24902b = (p7.a) mVar.f33376d;
        this.f24903c = (f) mVar.f33377e;
        this.f24904d = mVar.f33374b;
    }

    public final p7.a a() {
        p7.a aVar = this.f24902b;
        return aVar == null ? p7.a.INTERSTITIAL : aVar;
    }
}
