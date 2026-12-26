package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends ea.z {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Logger f1341k = Logger.getLogger(m.class.getName());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final boolean f1342l = k1.f1331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g0 f1343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f1344g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1345h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1346i;
    public final w3.a1 j;

    public m(w3.a1 a1Var, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int iMax = Math.max(i4, 20);
        this.f1344g = new byte[iMax];
        this.f1345h = iMax;
        this.j = a1Var;
    }

    public static int A(int i4) {
        return B(i4 << 3);
    }

    public static int B(int i4) {
        return a4.a.a(i4, 9, 352) >>> 6;
    }

    public static int C(long j) {
        return a4.a.d(9, j, 640) >>> 6;
    }

    public static int y(int i4, g gVar) {
        int iA = A(i4);
        int size = gVar.size();
        return B(size) + size + iA;
    }

    public static int z(String str) {
        int length;
        try {
            length = n1.a(str);
        } catch (m1 unused) {
            length = str.getBytes(y.f1407a).length;
        }
        return B(length) + length;
    }

    public final void D() throws IOException {
        this.j.write(this.f1344g, 0, this.f1346i);
        this.f1346i = 0;
    }

    public final void E(int i4) throws IOException {
        if (this.f1345h - this.f1346i < i4) {
            D();
        }
    }

    public final void F(byte b10) throws IOException {
        if (this.f1346i == this.f1345h) {
            D();
        }
        int i4 = this.f1346i;
        this.f1346i = i4 + 1;
        this.f1344g[i4] = b10;
    }

    public final void G(byte[] bArr, int i4, int i10) throws IOException {
        int i11 = this.f1346i;
        int i12 = this.f1345h;
        int i13 = i12 - i11;
        byte[] bArr2 = this.f1344g;
        if (i13 >= i10) {
            System.arraycopy(bArr, i4, bArr2, i11, i10);
            this.f1346i += i10;
            return;
        }
        System.arraycopy(bArr, i4, bArr2, i11, i13);
        int i14 = i4 + i13;
        int i15 = i10 - i13;
        this.f1346i = i12;
        D();
        if (i15 > i12) {
            this.j.write(bArr, i14, i15);
        } else {
            System.arraycopy(bArr, i14, bArr2, 0, i15);
            this.f1346i = i15;
        }
    }

    public final void H(int i4, boolean z2) throws IOException {
        E(11);
        v(i4, 0);
        byte b10 = z2 ? (byte) 1 : (byte) 0;
        int i10 = this.f1346i;
        this.f1346i = i10 + 1;
        this.f1344g[i10] = b10;
    }

    public final void I(int i4, g gVar) {
        T(i4, 2);
        J(gVar);
    }

    public final void J(g gVar) throws IOException {
        V(gVar.size());
        q(gVar.f1295b, gVar.f(), gVar.size());
    }

    public final void K(int i4, int i10) {
        E(14);
        v(i4, 5);
        t(i10);
    }

    public final void L(int i4) throws IOException {
        E(4);
        t(i4);
    }

    public final void M(int i4, long j) {
        E(18);
        v(i4, 1);
        u(j);
    }

    public final void N(long j) throws IOException {
        E(8);
        u(j);
    }

    public final void O(int i4, int i10) throws IOException {
        E(20);
        v(i4, 0);
        if (i10 >= 0) {
            w(i10);
        } else {
            x(i10);
        }
    }

    public final void P(int i4) throws IOException {
        if (i4 >= 0) {
            V(i4);
        } else {
            X(i4);
        }
    }

    public final void Q(int i4, a aVar, x0 x0Var) throws IOException {
        T(i4, 2);
        V(aVar.a(x0Var));
        x0Var.e(aVar, this.f1343f);
    }

    public final void R(int i4, String str) throws IOException {
        T(i4, 2);
        S(str);
    }

    public final void S(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iB = B(length);
            int i4 = iB + length;
            int i10 = this.f1345h;
            if (i4 > i10) {
                byte[] bArr = new byte[length];
                int iD = n1.f1349a.d(str, bArr, 0, length);
                V(iD);
                G(bArr, 0, iD);
                return;
            }
            if (i4 > i10 - this.f1346i) {
                D();
            }
            int iB2 = B(str.length());
            int i11 = this.f1346i;
            byte[] bArr2 = this.f1344g;
            try {
                try {
                    if (iB2 == iB) {
                        int i12 = i11 + iB2;
                        this.f1346i = i12;
                        int iD2 = n1.f1349a.d(str, bArr2, i12, i10 - i12);
                        this.f1346i = i11;
                        w((iD2 - i11) - iB2);
                        this.f1346i = iD2;
                    } else {
                        int iA = n1.a(str);
                        w(iA);
                        this.f1346i = n1.f1349a.d(str, bArr2, this.f1346i, iA);
                    }
                } catch (ArrayIndexOutOfBoundsException e10) {
                    throw new l(e10);
                }
            } catch (m1 e11) {
                this.f1346i = i11;
                throw e11;
            }
        } catch (m1 e12) {
            f1341k.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e12);
            byte[] bytes = str.getBytes(y.f1407a);
            try {
                V(bytes.length);
                q(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e13) {
                throw new l(e13);
            }
        }
    }

    public final void T(int i4, int i10) {
        V((i4 << 3) | i10);
    }

    public final void U(int i4, int i10) throws IOException {
        E(20);
        v(i4, 0);
        w(i10);
    }

    public final void V(int i4) throws IOException {
        E(5);
        w(i4);
    }

    public final void W(int i4, long j) {
        E(20);
        v(i4, 0);
        x(j);
    }

    public final void X(long j) throws IOException {
        E(10);
        x(j);
    }

    @Override // ea.z
    public final void q(byte[] bArr, int i4, int i10) throws IOException {
        G(bArr, i4, i10);
    }

    public final void t(int i4) {
        int i10 = this.f1346i;
        int i11 = i10 + 1;
        this.f1346i = i11;
        byte[] bArr = this.f1344g;
        bArr[i10] = (byte) (i4 & 255);
        int i12 = i10 + 2;
        this.f1346i = i12;
        bArr[i11] = (byte) ((i4 >> 8) & 255);
        int i13 = i10 + 3;
        this.f1346i = i13;
        bArr[i12] = (byte) ((i4 >> 16) & 255);
        this.f1346i = i10 + 4;
        bArr[i13] = (byte) ((i4 >> 24) & 255);
    }

    public final void u(long j) {
        int i4 = this.f1346i;
        int i10 = i4 + 1;
        this.f1346i = i10;
        byte[] bArr = this.f1344g;
        bArr[i4] = (byte) (j & 255);
        int i11 = i4 + 2;
        this.f1346i = i11;
        bArr[i10] = (byte) ((j >> 8) & 255);
        int i12 = i4 + 3;
        this.f1346i = i12;
        bArr[i11] = (byte) ((j >> 16) & 255);
        int i13 = i4 + 4;
        this.f1346i = i13;
        bArr[i12] = (byte) (255 & (j >> 24));
        int i14 = i4 + 5;
        this.f1346i = i14;
        bArr[i13] = (byte) (((int) (j >> 32)) & 255);
        int i15 = i4 + 6;
        this.f1346i = i15;
        bArr[i14] = (byte) (((int) (j >> 40)) & 255);
        int i16 = i4 + 7;
        this.f1346i = i16;
        bArr[i15] = (byte) (((int) (j >> 48)) & 255);
        this.f1346i = i4 + 8;
        bArr[i16] = (byte) (((int) (j >> 56)) & 255);
    }

    public final void v(int i4, int i10) {
        w((i4 << 3) | i10);
    }

    public final void w(int i4) {
        boolean z2 = f1342l;
        byte[] bArr = this.f1344g;
        if (z2) {
            while ((i4 & (-128)) != 0) {
                int i10 = this.f1346i;
                this.f1346i = i10 + 1;
                k1.j(bArr, i10, (byte) ((i4 | 128) & 255));
                i4 >>>= 7;
            }
            int i11 = this.f1346i;
            this.f1346i = i11 + 1;
            k1.j(bArr, i11, (byte) i4);
            return;
        }
        while ((i4 & (-128)) != 0) {
            int i12 = this.f1346i;
            this.f1346i = i12 + 1;
            bArr[i12] = (byte) ((i4 | 128) & 255);
            i4 >>>= 7;
        }
        int i13 = this.f1346i;
        this.f1346i = i13 + 1;
        bArr[i13] = (byte) i4;
    }

    public final void x(long j) {
        boolean z2 = f1342l;
        byte[] bArr = this.f1344g;
        if (z2) {
            while ((j & (-128)) != 0) {
                int i4 = this.f1346i;
                this.f1346i = i4 + 1;
                k1.j(bArr, i4, (byte) ((((int) j) | 128) & 255));
                j >>>= 7;
            }
            int i10 = this.f1346i;
            this.f1346i = i10 + 1;
            k1.j(bArr, i10, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            int i11 = this.f1346i;
            this.f1346i = i11 + 1;
            bArr[i11] = (byte) ((((int) j) | 128) & 255);
            j >>>= 7;
        }
        int i12 = this.f1346i;
        this.f1346i = i12 + 1;
        bArr[i12] = (byte) j;
    }
}
