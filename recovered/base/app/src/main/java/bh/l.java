package bh;

import ug.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l extends y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f2882b = new l();

    @Override // ug.y
    public final void l0(ag.h hVar, Runnable runnable) {
        e.f2870c.f2872b.I(runnable, true, false);
    }

    @Override // ug.y
    public final void m0(ag.h hVar, Runnable runnable) {
        e.f2870c.f2872b.I(runnable, true, true);
    }

    @Override // ug.y
    public final y o0(int i4) {
        zg.b.a(i4);
        return i4 >= k.f2879d ? this : super.o0(i4);
    }

    @Override // ug.y
    public final String toString() {
        return "Dispatchers.IO";
    }
}
