package j5;

import cf.sj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f implements g5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h5.a f24835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24837c;

    public f(h5.a aVar, String str) {
        this.f24835a = aVar;
        this.f24836b = str;
    }

    @Override // g5.c
    public void h() {
        k();
    }

    public final void k() {
        if (this.f24837c) {
            sj.u(21, "statement is closed");
            throw null;
        }
    }

    @Override // g5.c
    public void reset() {
        k();
    }
}
