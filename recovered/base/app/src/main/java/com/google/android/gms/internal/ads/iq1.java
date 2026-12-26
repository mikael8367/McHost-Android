package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class iq1 extends qo1 {
    public static final int[] D = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    public final int C;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final qo1 f9134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final qo1 f9135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9136f;

    public iq1(qo1 qo1Var, qo1 qo1Var2) {
        this.f9134d = qo1Var;
        this.f9135e = qo1Var2;
        int iF = qo1Var.f();
        this.f9136f = iF;
        this.f9133c = qo1Var2.f() + iF;
        this.C = Math.max(qo1Var.q(), qo1Var2.q()) + 1;
    }

    public static int w(int i4) {
        if (i4 >= 47) {
            return Integer.MAX_VALUE;
        }
        return D[i4];
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final byte e(int i4) {
        int i10 = this.f9136f;
        return i4 < i10 ? this.f9134d.e(i4) : this.f9135e.e(i4 - i10);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final int f() {
        return this.f9133c;
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final qo1 g(int i4, int i10) {
        return h(i4, i10);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final qo1 h(int i4, int i10) {
        int i11 = this.f9133c;
        int iB = qo1.b(i4, i10, i11);
        if (iB == 0) {
            return qo1.f12119b;
        }
        if (iB == i11) {
            return this;
        }
        qo1 qo1Var = this.f9134d;
        int i12 = this.f9136f;
        if (i10 <= i12) {
            return qo1Var.g(i4, i10);
        }
        int i13 = i10 - i12;
        qo1 qo1Var2 = this.f9135e;
        return i4 >= i12 ? qo1Var2.g(i4 - i12, i13) : new iq1(qo1Var.g(i4, qo1Var.f()), qo1Var2.g(0, i13));
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final void i(byte[] bArr, int i4, int i10, int i11) {
        int i12 = i4 + i11;
        qo1 qo1Var = this.f9134d;
        int i13 = this.f9136f;
        if (i12 <= i13) {
            qo1Var.i(bArr, i4, i10, i11);
            return;
        }
        qo1 qo1Var2 = this.f9135e;
        if (i4 >= i13) {
            qo1Var2.i(bArr, i4 - i13, i10, i11);
            return;
        }
        int i14 = i13 - i4;
        qo1Var.i(bArr, i4, i10, i14);
        qo1Var2.i(bArr, 0, i10 + i14, i11 - i14);
    }

    @Override // com.google.android.gms.internal.ads.qo1, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new gq1(this);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final void k(xo1 xo1Var) {
        this.f9134d.k(xo1Var);
        this.f9135e.k(xo1Var);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final String l() {
        return new String(a(), StandardCharsets.ISO_8859_1);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final boolean m(qo1 qo1Var) {
        hq1 hq1Var = new hq1(this);
        no1 no1VarB = hq1Var.b();
        hq1 hq1Var2 = new hq1(qo1Var);
        no1 no1VarB2 = hq1Var2.b();
        int i4 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int iF = no1VarB.f() - i4;
            int iF2 = no1VarB2.f() - i10;
            int iMin = Math.min(iF, iF2);
            if (!(i4 == 0 ? no1VarB.w(no1VarB2, i10, iMin) : no1VarB2.w(no1VarB, i4, iMin))) {
                return false;
            }
            i11 += iMin;
            int i12 = this.f9133c;
            if (i11 >= i12) {
                if (i11 == i12) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == iF) {
                i4 = 0;
                no1VarB = hq1Var.b();
            } else {
                i4 += iMin;
                no1VarB = no1VarB;
            }
            if (iMin == iF2) {
                no1VarB2 = hq1Var2.b();
                i10 = 0;
            } else {
                i10 += iMin;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final int o(int i4, int i10, int i11) {
        int i12 = i10 + i11;
        qo1 qo1Var = this.f9134d;
        int i13 = this.f9136f;
        if (i12 <= i13) {
            return qo1Var.o(i4, i10, i11);
        }
        qo1 qo1Var2 = this.f9135e;
        if (i10 >= i13) {
            return qo1Var2.o(i4, i10 - i13, i11);
        }
        int i14 = i13 - i10;
        return qo1Var2.o(qo1Var.o(i4, i10, i14), 0, i11 - i14);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final uo1 p() {
        no1 no1Var;
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque(this.C);
        arrayDeque.push(this);
        qo1 qo1Var = this.f9134d;
        while (qo1Var instanceof iq1) {
            iq1 iq1Var = (iq1) qo1Var;
            arrayDeque.push(iq1Var);
            qo1Var = iq1Var.f9134d;
        }
        no1 no1Var2 = (no1) qo1Var;
        while (true) {
            if (!(no1Var2 != null)) {
                rp1 rp1Var = new rp1();
                rp1Var.f12481a = arrayList.iterator();
                rp1Var.f12483c = 0;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    rp1Var.f12483c++;
                }
                rp1Var.f12484d = -1;
                if (!rp1Var.k()) {
                    rp1Var.f12482b = np1.f10965b;
                    rp1Var.f12485e = 0;
                }
                return new to1(rp1Var);
            }
            if (no1Var2 == null) {
                throw new NoSuchElementException();
            }
            do {
                if (arrayDeque.isEmpty()) {
                    no1Var = null;
                    break;
                }
                qo1 qo1Var2 = ((iq1) arrayDeque.pop()).f9135e;
                while (qo1Var2 instanceof iq1) {
                    iq1 iq1Var2 = (iq1) qo1Var2;
                    arrayDeque.push(iq1Var2);
                    qo1Var2 = iq1Var2.f9134d;
                }
                no1Var = (no1) qo1Var2;
            } while (no1Var.f() == 0);
            arrayList.add(no1Var2.j());
            no1Var2 = no1Var;
        }
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final int q() {
        return this.C;
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final boolean r() {
        return this.f9133c >= w(this.C);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    /* JADX INFO: renamed from: s */
    public final e81 iterator() {
        return new gq1(this);
    }
}
