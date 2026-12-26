package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class qo1 implements Iterable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final oo1 f12119b = new oo1(np1.f10964a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12120a = 0;

    static {
        int i4 = jo1.f9456a;
    }

    public static int b(int i4, int i10, int i11) {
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

    public static /* synthetic */ boolean d(int i4, int i10, int i11, byte[] bArr, byte[] bArr2) {
        int i12 = i4 + i11;
        b(i4, i12, bArr.length);
        b(i10, i11 + i10, bArr2.length);
        while (i4 < i12) {
            if (bArr[i4] != bArr2[i10]) {
                return false;
            }
            i4++;
            i10++;
        }
        return true;
    }

    public static qo1 n(Iterator it, int i4) {
        if (i4 <= 0) {
            Locale locale = Locale.ROOT;
            throw new IllegalArgumentException(s.f0.n("length (", i4, ") must be >= 1"));
        }
        if (i4 == 1) {
            return (qo1) it.next();
        }
        int i10 = i4 >>> 1;
        qo1 qo1VarN = n(it, i10);
        qo1 qo1VarN2 = n(it, i4 - i10);
        if (Integer.MAX_VALUE - qo1VarN.f() < qo1VarN2.f()) {
            int iF = qo1VarN.f();
            int iF2 = qo1VarN2.f();
            throw new IllegalArgumentException(x8.b.b(new StringBuilder(String.valueOf(iF).length() + 31 + String.valueOf(iF2).length()), "ByteString would be too long: ", iF, "+", iF2));
        }
        if (qo1VarN2.f() == 0) {
            return qo1VarN;
        }
        if (qo1VarN.f() == 0) {
            return qo1VarN2;
        }
        int iF3 = qo1VarN2.f() + qo1VarN.f();
        oo1 oo1Var = f12119b;
        if (iF3 < 128) {
            int iF4 = qo1VarN.f();
            int iF5 = qo1VarN2.f();
            int i11 = iF4 + iF5;
            byte[] bArr = new byte[i11];
            b(0, iF4, qo1VarN.f());
            b(0, iF4, i11);
            if (iF4 > 0) {
                qo1VarN.i(bArr, 0, 0, iF4);
            }
            b(0, iF5, qo1VarN2.f());
            b(iF4, i11, i11);
            if (iF5 > 0) {
                qo1VarN2.i(bArr, 0, iF4, iF5);
            }
            if (i11 == 0) {
                return oo1Var;
            }
            try {
                return new oo1(bArr);
            } catch (qp1 e10) {
                throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
            }
        }
        if (qo1VarN instanceof iq1) {
            iq1 iq1Var = (iq1) qo1VarN;
            qo1 qo1Var = iq1Var.f9134d;
            qo1 qo1Var2 = iq1Var.f9135e;
            if (qo1VarN2.f() + qo1Var2.f() < 128) {
                int iF6 = qo1Var2.f();
                int iF7 = qo1VarN2.f();
                int i12 = iF6 + iF7;
                byte[] bArr2 = new byte[i12];
                b(0, iF6, qo1Var2.f());
                b(0, iF6, i12);
                if (iF6 > 0) {
                    qo1Var2.i(bArr2, 0, 0, iF6);
                }
                b(0, iF7, qo1VarN2.f());
                b(iF6, i12, i12);
                if (iF7 > 0) {
                    qo1VarN2.i(bArr2, 0, iF6, iF7);
                }
                if (i12 != 0) {
                    try {
                        oo1Var = new oo1(bArr2);
                    } catch (qp1 e11) {
                        throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e11);
                    }
                }
                return new iq1(qo1Var, oo1Var);
            }
            if (qo1Var.q() > qo1Var2.q() && iq1Var.C > qo1VarN2.q()) {
                return new iq1(qo1Var, new iq1(qo1Var2, qo1VarN2));
            }
        }
        if (iF3 >= iq1.w(Math.max(qo1VarN.q(), qo1VarN2.q()) + 1)) {
            return new iq1(qo1VarN, qo1VarN2);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        on1.d(qo1VarN, arrayDeque);
        on1.d(qo1VarN2, arrayDeque);
        qo1 iq1Var2 = (qo1) arrayDeque.pop();
        while (!arrayDeque.isEmpty()) {
            iq1Var2 = new iq1((qo1) arrayDeque.pop(), iq1Var2);
        }
        return iq1Var2;
    }

    public static oo1 t(byte[] bArr, int i4, int i10) {
        try {
            return u(bArr, i4, i10);
        } catch (qp1 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    public static oo1 u(byte[] bArr, int i4, int i10) {
        if (i10 == 0) {
            return f12119b;
        }
        b(i4, i4 + i10, bArr.length);
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, i4, bArr2, 0, i10);
        return new oo1(bArr2);
    }

    public static qo1 v(ArrayList arrayList) {
        int size;
        if (arrayList == null) {
            int size2 = arrayList.size();
            size = 0;
            int i4 = 0;
            while (i4 < size2) {
                arrayList.get(i4);
                i4++;
                size++;
            }
        } else {
            size = arrayList.size();
        }
        return size == 0 ? f12119b : n(arrayList.iterator(), size);
    }

    public final byte[] a() {
        int iF = f();
        if (iF == 0) {
            return np1.f10964a;
        }
        byte[] bArr = new byte[iF];
        i(bArr, 0, 0, iF);
        return bArr;
    }

    public abstract byte e(int i4);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qo1)) {
            return false;
        }
        qo1 qo1Var = (qo1) obj;
        int iF = f();
        if (iF != qo1Var.f()) {
            return false;
        }
        if (iF == 0) {
            return true;
        }
        int i4 = this.f12120a;
        int i10 = qo1Var.f12120a;
        if (i4 == 0 || i10 == 0 || i4 == i10) {
            return m(qo1Var);
        }
        return false;
    }

    public abstract int f();

    public abstract qo1 g(int i4, int i10);

    public abstract qo1 h(int i4, int i10);

    public final int hashCode() {
        int iO = this.f12120a;
        if (iO == 0) {
            int iF = f();
            iO = o(iF, 0, iF);
            if (iO == 0) {
                iO = 1;
            }
            this.f12120a = iO;
        }
        return iO;
    }

    public abstract void i(byte[] bArr, int i4, int i10, int i11);

    public abstract ByteBuffer j();

    public abstract void k(xo1 xo1Var);

    public abstract String l();

    public abstract boolean m(qo1 qo1Var);

    public abstract int o(int i4, int i10, int i11);

    public abstract uo1 p();

    public abstract int q();

    public abstract boolean r();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public e81 iterator() {
        return new lo1(this);
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iF = f();
        if (f() <= 50) {
            String[] strArr = nq1.f10972a;
            strConcat = nq1.a(a());
        } else {
            qo1 qo1VarH = h(0, 47);
            String[] strArr2 = nq1.f10972a;
            strConcat = nq1.a(qo1VarH.a()).concat("...");
        }
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(iF);
        sb2.append(" contents=\"");
        return l.c.n(sb2, strConcat, "\">");
    }
}
