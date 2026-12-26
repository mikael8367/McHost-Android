package yh;

import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements k0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v0 f36733d = new v0(41246);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short f36734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f36735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36736c;

    @Override // yh.k0
    public final v0 b() {
        return f36733d;
    }

    @Override // yh.k0
    public final v0 c() {
        return new v0(this.f36736c + 2);
    }

    @Override // yh.k0
    public final void d(byte[] bArr, int i4, int i10) throws ZipException {
        h(bArr, i4, i10);
        this.f36736c = i10 - 2;
    }

    @Override // yh.k0
    public final byte[] e() {
        byte[] bArr = new byte[this.f36736c + 2];
        ci.d.i(bArr, this.f36734a | (this.f36735b ? Short.MIN_VALUE : (short) 0), 2);
        return bArr;
    }

    @Override // yh.k0
    public final byte[] f() {
        byte[] bArr = new byte[2];
        ci.d.i(bArr, this.f36734a | (this.f36735b ? Short.MIN_VALUE : (short) 0), 2);
        return bArr;
    }

    @Override // yh.k0
    public final v0 g() {
        return new v0(2);
    }

    @Override // yh.k0
    public final void h(byte[] bArr, int i4, int i10) throws ZipException {
        if (i10 < 2) {
            throw new ZipException(l.c.e(i10, "Too short content for ResourceAlignmentExtraField (0xa11e): "));
        }
        int iB = (int) ci.d.b(bArr, i4, 2);
        this.f36734a = (short) (iB & 32767);
        this.f36735b = (iB & 32768) != 0;
    }
}
