package yh;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v0 f36749c = new v0(44225);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f36750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f36751b;

    @Override // yh.k0
    public final v0 b() {
        return f36749c;
    }

    @Override // yh.k0
    public final v0 c() {
        byte[] bArr = this.f36750a;
        return new v0(bArr == null ? 0 : bArr.length);
    }

    @Override // yh.k0
    public final void d(byte[] bArr, int i4, int i10) {
        this.f36750a = Arrays.copyOfRange(bArr, i4, i10 + i4);
    }

    @Override // yh.k0
    public final byte[] e() {
        return x0.a(this.f36750a);
    }

    @Override // yh.k0
    public final byte[] f() {
        byte[] bArr = this.f36751b;
        return bArr == null ? x0.a(this.f36750a) : x0.a(bArr);
    }

    @Override // yh.k0
    public final v0 g() {
        byte[] bArr = this.f36751b;
        return bArr == null ? c() : new v0(bArr.length);
    }

    @Override // yh.k0
    public final void h(byte[] bArr, int i4, int i10) {
        this.f36751b = Arrays.copyOfRange(bArr, i4, i4 + i10);
        if (this.f36750a == null) {
            d(bArr, i4, i10);
        }
    }
}
