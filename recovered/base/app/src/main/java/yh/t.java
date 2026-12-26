package yh;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v0 f36758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f36759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f36760c;

    @Override // yh.k0
    public final v0 b() {
        return this.f36758a;
    }

    @Override // yh.k0
    public final v0 c() {
        byte[] bArr = this.f36759b;
        return new v0(bArr != null ? bArr.length : 0);
    }

    @Override // yh.k0
    public final void d(byte[] bArr, int i4, int i10) {
        this.f36759b = x0.a(Arrays.copyOfRange(bArr, i4, i10 + i4));
    }

    @Override // yh.k0
    public final byte[] e() {
        return x0.a(this.f36759b);
    }

    @Override // yh.k0
    public final byte[] f() {
        byte[] bArr = this.f36760c;
        return bArr != null ? x0.a(bArr) : x0.a(this.f36759b);
    }

    @Override // yh.k0
    public final v0 g() {
        byte[] bArr = this.f36760c;
        return bArr != null ? new v0(bArr.length) : c();
    }

    @Override // yh.k0
    public final void h(byte[] bArr, int i4, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i10 + i4);
        this.f36760c = x0.a(bArrCopyOfRange);
        if (this.f36759b == null) {
            this.f36759b = x0.a(bArrCopyOfRange);
        }
    }
}
