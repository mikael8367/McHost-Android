package com.google.android.gms.internal.play_billing;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class s1 implements Iterable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t1 f18090b = new t1(j2.f18015b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18091a = 0;

    static {
        int i4 = q1.f18081a;
    }

    public static int i(int i4, int i10, int i11) {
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

    public static t1 j(byte[] bArr, int i4, int i10) {
        try {
            i(i4, i4 + i10, bArr.length);
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, i4, bArr2, 0, i10);
            return new t1(bArr2);
        } catch (l2 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    public static /* bridge */ /* synthetic */ boolean k(int i4, int i10, int i11, byte[] bArr, byte[] bArr2) {
        int i12 = i4 + i11;
        i(i4, i12, bArr.length);
        i(i10, i11 + i10, bArr2.length);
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

    public abstract byte b(int i4);

    public abstract int d(int i4, int i10);

    public abstract int e();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        int iE = e();
        if (iE != s1Var.e()) {
            return false;
        }
        if (iE == 0) {
            return true;
        }
        int i4 = this.f18091a;
        int i10 = s1Var.f18091a;
        if (i4 == 0 || i10 == 0 || i4 == i10) {
            return h(s1Var);
        }
        return false;
    }

    public abstract s1 f(int i4, int i10);

    public abstract void g(u1 u1Var);

    public abstract boolean h(s1 s1Var);

    public final int hashCode() {
        int iD = this.f18091a;
        if (iD == 0) {
            int iE = e();
            iD = d(iE, iE);
            if (iD == 0) {
                iD = 1;
            }
            this.f18091a = iD;
        }
        return iD;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new androidx.datastore.preferences.protobuf.d(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iE = e();
        String strS = e() <= 50 ? f9.f.s(this) : f9.f.s(f(0, 47)).concat("...");
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(iE);
        sb2.append(" contents=\"");
        return l.c.n(sb2, strS, "\">");
    }
}
