package yh;

import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v0 f36712a = new v0(51966);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v0 f36713b = new v0(0);

    @Override // yh.k0
    public final v0 b() {
        return f36712a;
    }

    @Override // yh.k0
    public final v0 c() {
        return f36713b;
    }

    @Override // yh.k0
    public final void d(byte[] bArr, int i4, int i10) throws ZipException {
        if (i10 != 0) {
            throw new ZipException("JarMarker doesn't expect any data");
        }
    }

    @Override // yh.k0
    public final byte[] e() {
        return ci.d.f5512a;
    }

    @Override // yh.k0
    public final byte[] f() {
        return ci.d.f5512a;
    }

    @Override // yh.k0
    public final v0 g() {
        return f36713b;
    }

    @Override // yh.k0
    public final void h(byte[] bArr, int i4, int i10) throws ZipException {
        d(bArr, i4, i10);
    }
}
