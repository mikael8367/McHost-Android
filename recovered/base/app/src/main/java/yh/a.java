package yh;

import java.util.Arrays;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f36656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f36657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f36658c;

    public final void a() {
        byte[] bArr = this.f36657b;
        if (bArr == null) {
            return;
        }
        byte[] bArr2 = new byte[bArr.length + 5];
        this.f36658c = bArr2;
        bArr2[0] = 1;
        System.arraycopy(t0.b(this.f36656a), 0, this.f36658c, 1, 4);
        byte[] bArr3 = this.f36657b;
        System.arraycopy(bArr3, 0, this.f36658c, 5, bArr3.length);
    }

    @Override // yh.k0
    public final v0 c() {
        return g();
    }

    @Override // yh.k0
    public final void d(byte[] bArr, int i4, int i10) throws ZipException {
        if (i10 < 5) {
            throw new ZipException("UniCode path extra data must have at least 5 bytes.");
        }
        byte b10 = bArr[i4];
        if (b10 != 1) {
            throw new ZipException(s.f0.n("Unsupported version [", b10, "] for UniCode path extra data."));
        }
        this.f36656a = ci.d.b(bArr, i4 + 1, 4);
        int i11 = i10 - 5;
        byte[] bArr2 = new byte[i11];
        this.f36657b = bArr2;
        System.arraycopy(bArr, i4 + 5, bArr2, 0, i11);
        this.f36658c = null;
    }

    @Override // yh.k0
    public final byte[] e() {
        return f();
    }

    @Override // yh.k0
    public final byte[] f() {
        if (this.f36658c == null) {
            a();
        }
        byte[] bArr = this.f36658c;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    @Override // yh.k0
    public final v0 g() {
        if (this.f36658c == null) {
            a();
        }
        byte[] bArr = this.f36658c;
        return new v0(bArr != null ? bArr.length : 0);
    }

    @Override // yh.k0
    public final void h(byte[] bArr, int i4, int i10) throws ZipException {
        d(bArr, i4, i10);
    }
}
