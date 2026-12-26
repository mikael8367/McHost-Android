package bh;

import ug.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f2870c;

    static {
        int i4 = k.f2878c;
        int i10 = k.f2879d;
        long j = k.f2880e;
        String str = k.f2876a;
        e eVar = new e();
        eVar.f2872b = new c(i4, i10, j, str);
        f2870c = eVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // ug.y
    public final y o0(int i4) {
        zg.b.a(1);
        return 1 >= k.f2878c ? this : super.o0(1);
    }

    @Override // ug.y
    public final String toString() {
        return "Dispatchers.Default";
    }
}
