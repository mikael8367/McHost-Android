package yh;

import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements k0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final v0 f36678f = new v0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h0 f36679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h0 f36680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h0 f36681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t0 f36682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f36683e;

    @Override // yh.k0
    public final v0 b() {
        return f36678f;
    }

    @Override // yh.k0
    public final v0 c() {
        return new v0(this.f36679a != null ? 16 : 0);
    }

    @Override // yh.k0
    public final void d(byte[] bArr, int i4, int i10) throws ZipException {
        if (i10 == 0) {
            return;
        }
        if (i10 < 16) {
            throw new ZipException("Zip64 extended information must contain both size values in the local file header.");
        }
        this.f36679a = new h0(bArr, i4);
        this.f36680b = new h0(bArr, i4 + 8);
        int i11 = i4 + 16;
        int i12 = i10 - 16;
        if (i12 >= 8) {
            this.f36681c = new h0(bArr, i11);
            i11 = i4 + 24;
            i12 = i10 - 24;
        }
        if (i12 >= 4) {
            this.f36682d = new t0(bArr, i11);
        }
    }

    @Override // yh.k0
    public final byte[] e() {
        int i4;
        h0 h0Var = this.f36679a;
        if (h0Var == null && this.f36680b == null) {
            return ci.d.f5512a;
        }
        if (h0Var == null || this.f36680b == null) {
            throw new IllegalArgumentException("Zip64 extended information must contain both size values in the local file header.");
        }
        byte[] bArr = new byte[16];
        if (h0Var != null) {
            System.arraycopy(h0Var.a(), 0, bArr, 0, 8);
            i4 = 8;
        } else {
            i4 = 0;
        }
        h0 h0Var2 = this.f36680b;
        if (h0Var2 != null) {
            System.arraycopy(h0Var2.a(), 0, bArr, i4, 8);
        }
        return bArr;
    }

    @Override // yh.k0
    public final byte[] f() {
        int i4;
        byte[] bArr = new byte[g().f36774a];
        h0 h0Var = this.f36679a;
        if (h0Var != null) {
            System.arraycopy(h0Var.a(), 0, bArr, 0, 8);
            i4 = 8;
        } else {
            i4 = 0;
        }
        h0 h0Var2 = this.f36680b;
        if (h0Var2 != null) {
            System.arraycopy(h0Var2.a(), 0, bArr, i4, 8);
            i4 += 8;
        }
        h0 h0Var3 = this.f36681c;
        if (h0Var3 != null) {
            System.arraycopy(h0Var3.a(), 0, bArr, i4, 8);
            i4 += 8;
        }
        t0 t0Var = this.f36682d;
        if (t0Var != null) {
            System.arraycopy(t0.b(t0Var.f36761a), 0, bArr, i4, 4);
        }
        return bArr;
    }

    @Override // yh.k0
    public final v0 g() {
        return new v0((this.f36679a != null ? 8 : 0) + (this.f36680b != null ? 8 : 0) + (this.f36681c == null ? 0 : 8) + (this.f36682d != null ? 4 : 0));
    }

    @Override // yh.k0
    public final void h(byte[] bArr, int i4, int i10) throws ZipException {
        byte[] bArr2 = new byte[i10];
        this.f36683e = bArr2;
        System.arraycopy(bArr, i4, bArr2, 0, i10);
        if (i10 >= 28) {
            d(bArr, i4, i10);
            return;
        }
        if (i10 == 24) {
            this.f36679a = new h0(bArr, i4);
            this.f36680b = new h0(bArr, i4 + 8);
            this.f36681c = new h0(bArr, i4 + 16);
        } else if (i10 % 8 == 4) {
            this.f36682d = new t0(bArr, (i4 + i10) - 4);
        }
    }
}
