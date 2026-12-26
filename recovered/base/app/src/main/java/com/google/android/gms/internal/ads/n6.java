package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l3 f10781a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a7 f10784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j6 f10785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10789i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public jy1 f10791l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public jy1 f10792m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10793n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z6 f10782b = new z6();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bn0 f10783c = new bn0();
    public final bn0 j = new bn0(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final bn0 f10790k = new bn0();

    public n6(l3 l3Var, a7 a7Var, j6 j6Var, jy1 jy1Var) {
        this.f10781a = l3Var;
        this.f10784d = a7Var;
        this.f10785e = j6Var;
        this.f10792m = jy1Var;
        if (yv0.k(jy1Var.f9560o)) {
            this.f10791l = jy1Var;
        }
        this.f10784d = a7Var;
        this.f10785e = j6Var;
        if (this.f10791l == null) {
            l3Var.b(this.f10792m);
        }
        a();
    }

    public final void a() {
        z6 z6Var = this.f10782b;
        z6Var.f15560d = 0;
        z6Var.f15571p = 0L;
        z6Var.f15572q = false;
        z6Var.f15566k = false;
        z6Var.f15570o = false;
        z6Var.f15568m = null;
        this.f10786f = 0;
        this.f10788h = 0;
        this.f10787g = 0;
        this.f10789i = 0;
        this.f10793n = false;
    }

    public final int b() {
        int i4;
        if (this.f10793n) {
            i4 = this.f10782b.j[this.f10786f] ? 1 : 0;
        } else {
            i4 = this.f10784d.f6157g[this.f10786f];
        }
        return e() != null ? i4 | 1073741824 : i4;
    }

    public final boolean c() {
        this.f10786f++;
        if (!this.f10793n) {
            return false;
        }
        int i4 = this.f10787g + 1;
        this.f10787g = i4;
        int[] iArr = this.f10782b.f15563g;
        int i10 = this.f10788h;
        if (i4 != iArr[i10]) {
            return true;
        }
        this.f10788h = i10 + 1;
        this.f10787g = 0;
        return false;
    }

    public final int d(int i4, int i10) {
        bn0 bn0Var;
        y6 y6VarE = e();
        if (y6VarE == null) {
            return 0;
        }
        int length = y6VarE.f14772d;
        z6 z6Var = this.f10782b;
        if (length != 0) {
            bn0Var = z6Var.f15569n;
        } else {
            byte[] bArr = y6VarE.f14773e;
            String str = zr0.f15760a;
            length = bArr.length;
            bn0 bn0Var2 = this.f10790k;
            bn0Var2.z(length, bArr);
            bn0Var = bn0Var2;
        }
        boolean z2 = z6Var.f15566k && z6Var.f15567l[this.f10786f];
        boolean z8 = z2 || i10 != 0;
        int i11 = true != z8 ? 0 : 128;
        bn0 bn0Var3 = this.j;
        bn0Var3.f6617a[0] = (byte) (i11 | length);
        bn0Var3.E(0);
        l3 l3Var = this.f10781a;
        l3Var.f(bn0Var3, 1, 1);
        l3Var.f(bn0Var, length, 1);
        if (!z8) {
            return length + 1;
        }
        bn0 bn0Var4 = this.f10783c;
        if (!z2) {
            bn0Var4.y(8);
            byte[] bArr2 = bn0Var4.f6617a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) i10;
            bArr2[4] = (byte) ((i4 >> 24) & 255);
            bArr2[5] = (byte) ((i4 >> 16) & 255);
            bArr2[6] = (byte) ((i4 >> 8) & 255);
            bArr2[7] = (byte) (i4 & 255);
            l3Var.f(bn0Var4, 8, 1);
            return length + 9;
        }
        int i12 = length + 1;
        bn0 bn0Var5 = z6Var.f15569n;
        int iL = bn0Var5.L();
        bn0Var5.G(-2);
        int i13 = (iL * 6) + 2;
        if (i10 != 0) {
            bn0Var4.y(i13);
            byte[] bArr3 = bn0Var4.f6617a;
            bn0Var5.H(bArr3, 0, i13);
            int i14 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i10;
            bArr3[2] = (byte) ((i14 >> 8) & 255);
            bArr3[3] = (byte) (i14 & 255);
        } else {
            bn0Var4 = bn0Var5;
        }
        l3Var.f(bn0Var4, i13, 1);
        return i12 + i13;
    }

    public final y6 e() {
        if (this.f10793n) {
            z6 z6Var = this.f10782b;
            j6 j6Var = z6Var.f15557a;
            String str = zr0.f15760a;
            int i4 = j6Var.f9284a;
            y6 y6Var = z6Var.f15568m;
            if (y6Var == null) {
                y6[] y6VarArr = this.f10784d.f6151a.f14460n;
                y6Var = y6VarArr == null ? null : y6VarArr[i4];
            }
            if (y6Var != null && y6Var.f14769a) {
                return y6Var;
            }
        }
        return null;
    }
}
