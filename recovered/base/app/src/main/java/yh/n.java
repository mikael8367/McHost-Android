package yh;

import java.util.Arrays;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v0 f36728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f36729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f36730c;

    public n(v0 v0Var) {
        this.f36728a = v0Var;
    }

    public final void a(int i4, int i10) throws ZipException {
        if (i10 >= i4) {
            return;
        }
        throw new ZipException(getClass().getName() + " is too short, only " + i10 + " bytes, expected at least " + i4);
    }

    @Override // yh.k0
    public final v0 b() {
        return this.f36728a;
    }

    @Override // yh.k0
    public final v0 c() {
        byte[] bArr = this.f36729b;
        return new v0(bArr != null ? bArr.length : 0);
    }

    @Override // yh.k0
    public void d(byte[] bArr, int i4, int i10) {
        this.f36729b = x0.a(Arrays.copyOfRange(bArr, i4, i10 + i4));
    }

    @Override // yh.k0
    public final byte[] e() {
        return x0.a(this.f36729b);
    }

    @Override // yh.k0
    public final byte[] f() {
        byte[] bArr = this.f36730c;
        return bArr != null ? x0.a(bArr) : x0.a(this.f36729b);
    }

    @Override // yh.k0
    public final v0 g() {
        byte[] bArr = this.f36730c;
        return bArr != null ? new v0(bArr.length) : c();
    }

    @Override // yh.k0
    public void h(byte[] bArr, int i4, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i10 + i4);
        this.f36730c = x0.a(bArrCopyOfRange);
        if (this.f36729b == null) {
            this.f36729b = x0.a(bArrCopyOfRange);
        }
    }
}
