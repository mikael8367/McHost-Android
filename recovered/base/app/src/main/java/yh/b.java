package yh;

import java.nio.charset.Charset;
import java.util.zip.CRC32;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements k0, Cloneable {
    public static final v0 C = new v0(30062);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f36668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CRC32 f36670f;

    @Override // yh.k0
    public final v0 b() {
        return C;
    }

    @Override // yh.k0
    public final v0 c() {
        return new v0(this.f36668d.getBytes(Charset.defaultCharset()).length + 14);
    }

    public final Object clone() {
        try {
            b bVar = (b) super.clone();
            bVar.f36670f = new CRC32();
            return bVar;
        } catch (CloneNotSupportedException e10) {
            throw new UnsupportedOperationException(e10);
        }
    }

    @Override // yh.k0
    public final void d(byte[] bArr, int i4, int i10) throws ZipException {
        if (i10 < 14) {
            throw new ZipException(s.f0.n("The length is too short, only ", i10, " bytes, expected at least 14"));
        }
        long jB = ci.d.b(bArr, i4, 4);
        int i11 = i10 - 4;
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i4 + 4, bArr2, 0, i11);
        this.f36670f.reset();
        this.f36670f.update(bArr2);
        long value = this.f36670f.getValue();
        if (jB != value) {
            throw new ZipException("Bad CRC checksum, expected " + Long.toHexString(jB) + " instead of " + Long.toHexString(value));
        }
        int iB = (int) ci.d.b(bArr2, 0, 2);
        int iB2 = (int) ci.d.b(bArr2, 2, 4);
        if (iB2 < 0 || iB2 > i10 - 14) {
            throw new ZipException(s.f0.n("Bad symbolic link name length ", iB2, " in ASI extra field"));
        }
        this.f36666b = (int) ci.d.b(bArr2, 6, 2);
        this.f36667c = (int) ci.d.b(bArr2, 8, 2);
        if (iB2 == 0) {
            this.f36668d = "";
        } else {
            byte[] bArr3 = new byte[iB2];
            System.arraycopy(bArr2, 10, bArr3, 0, iB2);
            this.f36668d = new String(bArr3, Charset.defaultCharset());
        }
        this.f36669e = (iB & 16384) != 0;
        this.f36665a = i(this.f36665a);
        this.f36665a = i(iB);
    }

    @Override // yh.k0
    public final byte[] e() {
        int i4 = c().f36774a;
        int i10 = i4 - 4;
        byte[] bArr = new byte[i10];
        byte[] bArr2 = new byte[2];
        ci.d.i(bArr2, this.f36665a, 2);
        System.arraycopy(bArr2, 0, bArr, 0, 2);
        byte[] bytes = this.f36668d.getBytes(Charset.defaultCharset());
        System.arraycopy(t0.b(bytes.length), 0, bArr, 2, 4);
        byte[] bArr3 = new byte[2];
        ci.d.i(bArr3, this.f36666b, 2);
        System.arraycopy(bArr3, 0, bArr, 6, 2);
        byte[] bArr4 = new byte[2];
        ci.d.i(bArr4, this.f36667c, 2);
        System.arraycopy(bArr4, 0, bArr, 8, 2);
        System.arraycopy(bytes, 0, bArr, 10, bytes.length);
        this.f36670f.reset();
        this.f36670f.update(bArr);
        byte[] bArr5 = new byte[i4];
        System.arraycopy(t0.b(this.f36670f.getValue()), 0, bArr5, 0, 4);
        System.arraycopy(bArr, 0, bArr5, 4, i10);
        return bArr5;
    }

    @Override // yh.k0
    public final byte[] f() {
        return e();
    }

    @Override // yh.k0
    public final v0 g() {
        return c();
    }

    @Override // yh.k0
    public final void h(byte[] bArr, int i4, int i10) throws ZipException {
        d(bArr, i4, i10);
    }

    public final int i(int i4) {
        int i10;
        if (this.f36668d.isEmpty()) {
            i10 = (this.f36669e && this.f36668d.isEmpty()) ? 16384 : 32768;
        } else {
            i10 = 40960;
        }
        return (i4 & 4095) | i10;
    }
}
