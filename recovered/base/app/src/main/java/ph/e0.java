package ph;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 extends k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient byte[][] f29993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int[] f29994f;

    public e0(byte[][] bArr, int[] iArr) {
        super(k.f30008d.f30009a);
        this.f29993e = bArr;
        this.f29994f = iArr;
    }

    @Override // ph.k
    public final String a() {
        throw null;
    }

    @Override // ph.k
    public final k c(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.f29993e;
        int length = bArr.length;
        int i4 = 0;
        int i10 = 0;
        while (i4 < length) {
            int[] iArr = this.f29994f;
            int i11 = iArr[length + i4];
            int i12 = iArr[i4];
            messageDigest.update(bArr[i4], i11, i12 - i10);
            i4++;
            i10 = i12;
        }
        byte[] bArrDigest = messageDigest.digest();
        kotlin.jvm.internal.m.c(bArrDigest);
        return new k(bArrDigest);
    }

    @Override // ph.k
    public final int d() {
        return this.f29994f[this.f29993e.length - 1];
    }

    @Override // ph.k
    public final String e() {
        return t().e();
    }

    @Override // ph.k
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (kVar.d() == d() && l(0, kVar, d())) {
                return true;
            }
        }
        return false;
    }

    @Override // ph.k
    public final int f(int i4, byte[] other) {
        kotlin.jvm.internal.m.f(other, "other");
        return t().f(i4, other);
    }

    @Override // ph.k
    public final byte[] h() {
        return s();
    }

    @Override // ph.k
    public final int hashCode() {
        int i4 = this.f30010b;
        if (i4 != 0) {
            return i4;
        }
        byte[][] bArr = this.f29993e;
        int length = bArr.length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int[] iArr = this.f29994f;
            int i13 = iArr[length + i10];
            int i14 = iArr[i10];
            byte[] bArr2 = bArr[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr2[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        this.f30010b = i11;
        return i11;
    }

    @Override // ph.k
    public final byte i(int i4) {
        byte[][] bArr = this.f29993e;
        int length = bArr.length - 1;
        int[] iArr = this.f29994f;
        b.e(iArr[length], i4, 1L);
        int iG = qh.b.g(this, i4);
        return bArr[iG][(i4 - (iG == 0 ? 0 : iArr[iG - 1])) + iArr[bArr.length + iG]];
    }

    @Override // ph.k
    public final int j(byte[] other) {
        kotlin.jvm.internal.m.f(other, "other");
        return t().j(other);
    }

    @Override // ph.k
    public final boolean l(int i4, k other, int i10) {
        kotlin.jvm.internal.m.f(other, "other");
        if (i4 >= 0 && i4 <= d() - i10) {
            int i11 = i10 + i4;
            int iG = qh.b.g(this, i4);
            int i12 = 0;
            while (i4 < i11) {
                int[] iArr = this.f29994f;
                int i13 = iG == 0 ? 0 : iArr[iG - 1];
                int i14 = iArr[iG] - i13;
                byte[][] bArr = this.f29993e;
                int i15 = iArr[bArr.length + iG];
                int iMin = Math.min(i11, i14 + i13) - i4;
                if (other.m(i12, bArr[iG], (i4 - i13) + i15, iMin)) {
                    i12 += iMin;
                    i4 += iMin;
                    iG++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // ph.k
    public final boolean m(int i4, byte[] other, int i10, int i11) {
        kotlin.jvm.internal.m.f(other, "other");
        if (i4 < 0 || i4 > d() - i11 || i10 < 0 || i10 > other.length - i11) {
            return false;
        }
        int i12 = i11 + i4;
        int iG = qh.b.g(this, i4);
        while (i4 < i12) {
            int[] iArr = this.f29994f;
            int i13 = iG == 0 ? 0 : iArr[iG - 1];
            int i14 = iArr[iG] - i13;
            byte[][] bArr = this.f29993e;
            int i15 = iArr[bArr.length + iG];
            int iMin = Math.min(i12, i14 + i13) - i4;
            if (!b.a((i4 - i13) + i15, i10, iMin, bArr[iG], other)) {
                return false;
            }
            i10 += iMin;
            i4 += iMin;
            iG++;
        }
        return true;
    }

    @Override // ph.k
    public final k n(int i4, int i10) {
        if (i10 == -1234567890) {
            i10 = d();
        }
        if (i4 < 0) {
            throw new IllegalArgumentException(s.f0.n("beginIndex=", i4, " < 0").toString());
        }
        if (i10 > d()) {
            StringBuilder sbD = x8.b.d("endIndex=", i10, " > length(");
            sbD.append(d());
            sbD.append(')');
            throw new IllegalArgumentException(sbD.toString().toString());
        }
        int i11 = i10 - i4;
        if (i11 < 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("endIndex=", i10, i4, " < beginIndex=").toString());
        }
        if (i4 == 0 && i10 == d()) {
            return this;
        }
        if (i4 == i10) {
            return k.f30008d;
        }
        int iG = qh.b.g(this, i4);
        int iG2 = qh.b.g(this, i10 - 1);
        byte[][] bArr = this.f29993e;
        byte[][] bArr2 = (byte[][]) wf.l.D(bArr, iG, iG2 + 1);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.f29994f;
        if (iG <= iG2) {
            int i12 = iG;
            int i13 = 0;
            while (true) {
                iArr[i13] = Math.min(iArr2[i12] - i4, i11);
                int i14 = i13 + 1;
                iArr[i13 + bArr2.length] = iArr2[bArr.length + i12];
                if (i12 == iG2) {
                    break;
                }
                i12++;
                i13 = i14;
            }
        }
        int i15 = iG != 0 ? iArr2[iG - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i4 - i15) + iArr[length];
        return new e0(bArr2, iArr);
    }

    @Override // ph.k
    public final k p() {
        return t().p();
    }

    @Override // ph.k
    public final void r(h hVar, int i4) {
        int iG = qh.b.g(this, 0);
        int i10 = 0;
        while (i10 < i4) {
            int[] iArr = this.f29994f;
            int i11 = iG == 0 ? 0 : iArr[iG - 1];
            int i12 = iArr[iG] - i11;
            byte[][] bArr = this.f29993e;
            int i13 = iArr[bArr.length + iG];
            int iMin = Math.min(i4, i12 + i11) - i10;
            int i14 = (i10 - i11) + i13;
            c0 c0Var = new c0(bArr[iG], i14, i14 + iMin, true, false);
            c0 c0Var2 = hVar.f30002a;
            if (c0Var2 == null) {
                c0Var.f29979g = c0Var;
                c0Var.f29978f = c0Var;
                hVar.f30002a = c0Var;
            } else {
                c0 c0Var3 = c0Var2.f29979g;
                kotlin.jvm.internal.m.c(c0Var3);
                c0Var3.b(c0Var);
            }
            i10 += iMin;
            iG++;
        }
        hVar.f30003b += (long) i4;
    }

    public final byte[] s() {
        byte[] bArr = new byte[d()];
        byte[][] bArr2 = this.f29993e;
        int length = bArr2.length;
        int i4 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i4 < length) {
            int[] iArr = this.f29994f;
            int i12 = iArr[length + i4];
            int i13 = iArr[i4];
            int i14 = i13 - i10;
            wf.l.w(i11, i12, i12 + i14, bArr2[i4], bArr);
            i11 += i14;
            i4++;
            i10 = i13;
        }
        return bArr;
    }

    public final k t() {
        return new k(s());
    }

    @Override // ph.k
    public final String toString() {
        return t().toString();
    }
}
