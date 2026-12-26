package q9;

import java.io.ByteArrayInputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class j0 implements Iterable, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j0 f30412c = new j0(k0.f30417a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30413a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f30414b;

    static {
        int i4 = h0.f30406a;
    }

    public j0(byte[] bArr) {
        bArr.getClass();
        this.f30414b = bArr;
    }

    public static int h(int i4, int i10, int i11) {
        int i12 = i10 - i4;
        if ((i4 | i10 | i12 | (i11 - i10)) >= 0) {
            return i12;
        }
        if (i4 < 0) {
            throw new IndexOutOfBoundsException(s.f0.n("Beginning index: ", i4, " < 0"));
        }
        if (i10 < i4) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("Beginning index larger than ending index: ", i4, i10, ", "));
        }
        throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("End index: ", i10, i11, " >= "));
    }

    public static j0 i(int i4, byte[] bArr) {
        h(0, i4, bArr.length);
        byte[] bArr2 = new byte[i4];
        System.arraycopy(bArr, 0, bArr2, 0, i4);
        return new j0(bArr2);
    }

    public byte a(int i4) {
        return this.f30414b[i4];
    }

    public byte b(int i4) {
        return this.f30414b[i4];
    }

    public int d() {
        return 0;
    }

    public int e() {
        return this.f30414b.length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j0) || e() != ((j0) obj).e()) {
            return false;
        }
        if (e() == 0) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return obj.equals(this);
        }
        j0 j0Var = (j0) obj;
        int i4 = this.f30413a;
        int i10 = j0Var.f30413a;
        if (i4 != 0 && i10 != 0 && i4 != i10) {
            return false;
        }
        int iE = e();
        if (iE > j0Var.e()) {
            throw new IllegalArgumentException("Length too large: " + iE + e());
        }
        if (iE > j0Var.e()) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("Ran off end of other: 0, ", iE, j0Var.e(), ", "));
        }
        byte[] bArr = j0Var.f30414b;
        int iD = d() + iE;
        int iD2 = d();
        int iD3 = j0Var.d();
        while (iD2 < iD) {
            if (this.f30414b[iD2] != bArr[iD3]) {
                return false;
            }
            iD2++;
            iD3++;
        }
        return true;
    }

    public void f(int i4, byte[] bArr) {
        System.arraycopy(this.f30414b, 0, bArr, 0, i4);
    }

    public final ByteArrayInputStream g() {
        return new ByteArrayInputStream(this.f30414b, d(), e());
    }

    public final int hashCode() {
        int i4 = this.f30413a;
        if (i4 != 0) {
            return i4;
        }
        int iE = e();
        int iD = d();
        byte[] bArr = k0.f30417a;
        int i10 = iE;
        for (int i11 = iD; i11 < iD + iE; i11++) {
            i10 = (i10 * 31) + this.f30414b[i11];
        }
        if (i10 == 0) {
            i10 = 1;
        }
        this.f30413a = i10;
        return i10;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new androidx.datastore.preferences.protobuf.d(this);
    }

    public final byte[] j() {
        int iE = e();
        if (iE == 0) {
            return k0.f30417a;
        }
        byte[] bArr = new byte[iE];
        f(iE, bArr);
        return bArr;
    }

    public final String toString() {
        j0 i0Var;
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iE = e();
        if (e() <= 50) {
            strConcat = a.d(this);
        } else {
            int iH = h(0, 47, e());
            if (iH == 0) {
                i0Var = f30412c;
            } else {
                i0Var = new i0(this.f30414b, d(), iH);
            }
            strConcat = a.d(i0Var).concat("...");
        }
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(iE);
        sb2.append(" contents=\"");
        return l.c.n(sb2, strConcat, "\">");
    }
}
