package com.google.android.gms.internal.p000firebaseauthapi;

import androidx.datastore.preferences.protobuf.d;
import com.google.android.recaptcha.internal.a;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
import l.c;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f1 implements Serializable, Iterable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i1 f16410b = new i1(w1.f16916a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p3 f16411c = new p3(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16412a;

    public static int d(int i4, int i10, int i11) {
        int i12 = i10 - i4;
        if ((i4 | i10 | i12 | (i11 - i10)) >= 0) {
            return i12;
        }
        if (i4 < 0) {
            throw new IndexOutOfBoundsException(f0.n("Beginning index: ", i4, " < 0"));
        }
        if (i10 < i4) {
            throw new IndexOutOfBoundsException(a.k("Beginning index larger than ending index: ", i4, i10, ", "));
        }
        throw new IndexOutOfBoundsException(a.k("End index: ", i10, i11, " >= "));
    }

    public static i1 f(byte[] bArr, int i4, int i10) {
        try {
            return j(bArr, i4, i10);
        } catch (z1 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    public static /* synthetic */ boolean h(int i4, int i10, int i11, byte[] bArr, byte[] bArr2) {
        int i12 = i4 + i11;
        d(i4, i12, bArr.length);
        d(i10, i11 + i10, bArr2.length);
        while (i4 < i12) {
            if (bArr[i4] != bArr2[i10]) {
                return false;
            }
            i4++;
            i10++;
        }
        return true;
    }

    public static i1 j(byte[] bArr, int i4, int i10) {
        if (i10 == 0) {
            return f16410b;
        }
        d(i4, i4 + i10, bArr.length);
        f16411c.getClass();
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, i4, bArr2, 0, i10);
        return new i1(bArr2);
    }

    public abstract byte a(int i4);

    public abstract int b();

    public abstract h1 e(int i4, int i10);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        int iB = b();
        if (iB != f1Var.b()) {
            return false;
        }
        if (iB == 0) {
            return true;
        }
        int i4 = this.f16412a;
        int i10 = f1Var.f16412a;
        if (i4 == 0 || i10 == 0 || i4 == i10) {
            return i(f1Var);
        }
        return false;
    }

    public abstract void g(int i4, byte[] bArr);

    public final int hashCode() {
        int iL = this.f16412a;
        if (iL == 0) {
            int iB = b();
            iL = l(iB, iB);
            if (iL == 0) {
                iL = 1;
            }
            this.f16412a = iL;
        }
        return iL;
    }

    public abstract boolean i(f1 f1Var);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new d(this);
    }

    public abstract void k(m1 m1Var);

    public abstract int l(int i4, int i10);

    public abstract j1 m();

    public final byte[] n() {
        int iB = b();
        if (iB == 0) {
            return w1.f16916a;
        }
        byte[] bArr = new byte[iB];
        g(iB, bArr);
        return bArr;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iB = b();
        String strV = b() <= 50 ? b8.V(n()) : c.y(b8.V(e(0, 47).n()), "...");
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(iB);
        sb2.append(" contents=\"");
        return c.n(sb2, strV, "\">");
    }
}
