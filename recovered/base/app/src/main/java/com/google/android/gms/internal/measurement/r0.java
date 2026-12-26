package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class r0 implements Iterable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q0 f17593b = new q0(n1.f17471a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17594a;

    static {
        int i4 = n0.f17470a;
    }

    public static q0 i(byte[] bArr, int i4, int i10) {
        try {
            return j(bArr, i4, i10);
        } catch (r1 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    public static q0 j(byte[] bArr, int i4, int i10) {
        if (i10 == 0) {
            return f17593b;
        }
        l(i4, i4 + i10, bArr.length);
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, i4, bArr2, 0, i10);
        return new q0(bArr2);
    }

    public static int l(int i4, int i10, int i11) {
        int i12 = i10 - i4;
        if ((i4 | i10 | i12 | (i11 - i10)) >= 0) {
            return i12;
        }
        if (i4 < 0) {
            throw new IndexOutOfBoundsException(x8.b.a(new StringBuilder(String.valueOf(i4).length() + 21), "Beginning index: ", i4, " < 0"));
        }
        if (i10 < i4) {
            throw new IndexOutOfBoundsException(x8.b.b(new StringBuilder(String.valueOf(i4).length() + 44 + String.valueOf(i10).length()), "Beginning index larger than ending index: ", i4, ", ", i10));
        }
        throw new IndexOutOfBoundsException(x8.b.b(new StringBuilder(String.valueOf(i10).length() + 15 + String.valueOf(i11).length()), "End index: ", i10, " >= ", i11));
    }

    public static /* synthetic */ boolean m(int i4, int i10, int i11, byte[] bArr, byte[] bArr2) {
        int i12 = i4 + i11;
        l(i4, i12, bArr.length);
        l(i10, i11 + i10, bArr2.length);
        while (i4 < i12) {
            if (bArr[i4] != bArr2[i10]) {
                return false;
            }
            i4++;
            i10++;
        }
        return true;
    }

    public abstract byte a(int i4);

    public abstract int b();

    public abstract p0 d(int i4, int i10);

    public abstract void e(int i4, byte[] bArr);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        int iB = b();
        if (iB != r0Var.b()) {
            return false;
        }
        if (iB == 0) {
            return true;
        }
        int i4 = this.f17594a;
        int i10 = r0Var.f17594a;
        if (i4 == 0 || i10 == 0 || i4 == i10) {
            return g(r0Var);
        }
        return false;
    }

    public abstract void f(w0 w0Var);

    public abstract boolean g(r0 r0Var);

    public abstract int h(int i4, int i10);

    public final int hashCode() {
        int iH = this.f17594a;
        if (iH == 0) {
            int iB = b();
            iH = h(iB, iB);
            if (iH == 0) {
                iH = 1;
            }
            this.f17594a = iH;
        }
        return iH;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new androidx.datastore.preferences.protobuf.d(this);
    }

    public final byte[] k() {
        int iB = b();
        if (iB == 0) {
            return n1.f17471a;
        }
        byte[] bArr = new byte[iB];
        e(iB, bArr);
        return bArr;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iB = b();
        String strD = b() <= 50 ? h.d(k()) : h.d(d(0, 47).k()).concat("...");
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(iB);
        sb2.append(" contents=\"");
        return l.c.n(sb2, strD, "\">");
    }
}
