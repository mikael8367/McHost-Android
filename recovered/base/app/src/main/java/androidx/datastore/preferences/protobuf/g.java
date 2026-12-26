package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class g implements Iterable, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f1292c = new g(y.f1408b);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f1293d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1294a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f1295b;

    static {
        f1293d = c.a() ? new e(1) : new e(0);
    }

    public g(byte[] bArr) {
        bArr.getClass();
        this.f1295b = bArr;
    }

    public static int b(int i4, int i10, int i11) {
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

    public static g d(byte[] bArr, int i4, int i10) {
        byte[] bArrCopyOfRange;
        b(i4, i4 + i10, bArr.length);
        switch (f1293d.f1280a) {
            case 0:
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i10 + i4);
                break;
            default:
                bArrCopyOfRange = new byte[i10];
                System.arraycopy(bArr, i4, bArrCopyOfRange, 0, i10);
                break;
        }
        return new g(bArrCopyOfRange);
    }

    public byte a(int i4) {
        return this.f1295b[i4];
    }

    public void e(int i4, byte[] bArr) {
        System.arraycopy(this.f1295b, 0, bArr, 0, i4);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g) || size() != ((g) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof g)) {
            return obj.equals(this);
        }
        g gVar = (g) obj;
        int i4 = this.f1294a;
        int i10 = gVar.f1294a;
        if (i4 != 0 && i10 != 0 && i4 != i10) {
            return false;
        }
        int size = size();
        if (size > gVar.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > gVar.size()) {
            StringBuilder sbD = x8.b.d("Ran off end of other: 0, ", size, ", ");
            sbD.append(gVar.size());
            throw new IllegalArgumentException(sbD.toString());
        }
        byte[] bArr = gVar.f1295b;
        int iF = f() + size;
        int iF2 = f();
        int iF3 = gVar.f();
        while (iF2 < iF) {
            if (this.f1295b[iF2] != bArr[iF3]) {
                return false;
            }
            iF2++;
            iF3++;
        }
        return true;
    }

    public int f() {
        return 0;
    }

    public byte g(int i4) {
        return this.f1295b[i4];
    }

    public final int hashCode() {
        int i4 = this.f1294a;
        if (i4 != 0) {
            return i4;
        }
        int size = size();
        int iF = f();
        int i10 = size;
        for (int i11 = iF; i11 < iF + size; i11++) {
            i10 = (i10 * 31) + this.f1295b[i11];
        }
        if (i10 == 0) {
            i10 = 1;
        }
        this.f1294a = i10;
        return i10;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new d(this);
    }

    public int size() {
        return this.f1295b.length;
    }

    public final String toString() {
        String string;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            string = f9.f.g(this);
        } else {
            StringBuilder sb2 = new StringBuilder();
            int iB = b(0, 47, size());
            sb2.append(f9.f.g(iB == 0 ? f1292c : new f(this.f1295b, f(), iB)));
            sb2.append("...");
            string = sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder("<ByteString@");
        sb3.append(hexString);
        sb3.append(" size=");
        sb3.append(size);
        sb3.append(" contents=\"");
        return l.c.n(sb3, string, "\">");
    }
}
