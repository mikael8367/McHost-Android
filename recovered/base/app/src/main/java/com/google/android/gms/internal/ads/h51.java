package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class h51 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8543a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f8545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t41 f8546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8547e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8544b = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8548f = 0;
    public int C = Integer.MAX_VALUE;

    public h51(b1.p pVar, CharSequence charSequence) {
        this.f8546d = (t41) pVar.f1847b;
        this.f8547e = pVar.f1846a;
        this.f8545c = charSequence;
    }

    public abstract int a(int i4);

    public abstract int b(int i4);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int iB;
        t41 t41Var;
        iz.N(this.f8544b != 4);
        int i4 = this.f8544b;
        int i10 = i4 - 1;
        String string = null;
        if (i4 == 0) {
            throw null;
        }
        if (i10 == 0) {
            return true;
        }
        if (i10 != 2) {
            this.f8544b = 4;
            int i11 = this.f8548f;
            while (true) {
                int i12 = this.f8548f;
                if (i12 == -1) {
                    this.f8544b = 3;
                    break;
                }
                int iA = a(i12);
                CharSequence charSequence = this.f8545c;
                if (iA == -1) {
                    iA = charSequence.length();
                    this.f8548f = -1;
                    iB = -1;
                } else {
                    iB = b(iA);
                    this.f8548f = iB;
                }
                if (iB == i11) {
                    int i13 = iB + 1;
                    this.f8548f = i13;
                    if (i13 > charSequence.length()) {
                        this.f8548f = -1;
                    }
                } else {
                    while (true) {
                        t41Var = this.f8546d;
                        if (i11 >= iA || !t41Var.a(charSequence.charAt(i11))) {
                            break;
                        }
                        i11++;
                    }
                    while (iA > i11) {
                        int i14 = iA - 1;
                        if (!t41Var.a(charSequence.charAt(i14))) {
                            break;
                        }
                        iA = i14;
                    }
                    if (!this.f8547e || i11 != iA) {
                        int i15 = this.C;
                        if (i15 == 1) {
                            iA = charSequence.length();
                            this.f8548f = -1;
                            while (iA > i11) {
                                int i16 = iA - 1;
                                if (!t41Var.a(charSequence.charAt(i16))) {
                                    break;
                                }
                                iA = i16;
                            }
                        } else {
                            this.C = i15 - 1;
                        }
                        string = charSequence.subSequence(i11, iA).toString();
                        break;
                    }
                    i11 = this.f8548f;
                }
            }
            this.f8543a = string;
            if (this.f8544b != 3) {
                this.f8544b = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f8544b = 2;
        String str = this.f8543a;
        this.f8543a = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
