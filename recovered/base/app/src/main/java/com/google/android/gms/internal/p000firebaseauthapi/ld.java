package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.internal.j0;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ld implements Iterator {
    public final /* synthetic */ int C;
    public final /* synthetic */ Object D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f16616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g3 f16617d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16619f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16614a = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16618e = 0;

    public ld(j0 j0Var, CharSequence charSequence, Object obj, int i4) {
        this.C = i4;
        this.D = obj;
        this.f16617d = (g3) j0Var.f6014c;
        this.f16619f = j0Var.f6013b;
        this.f16616c = charSequence;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0010 A[SYNTHETIC] */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        CharSequence charSequence;
        int iEnd;
        int i4;
        g3 g3Var;
        int i10;
        int i11;
        int i12 = this.f16614a;
        if (i12 == 4) {
            throw new IllegalStateException();
        }
        int i13 = i12 - 1;
        if (i13 == 0) {
            return true;
        }
        if (i13 == 2) {
            return false;
        }
        this.f16614a = 4;
        int i14 = this.f16618e;
        while (true) {
            int iStart = this.f16618e;
            if (iStart != -1) {
                switch (this.C) {
                    case 0:
                        i7 i7Var = (i7) this.D;
                        iStart = ((Matcher) i7Var.f16515b).find(iStart) ? ((Matcher) i7Var.f16515b).start() : -1;
                        charSequence = this.f16616c;
                        if (iStart == -1) {
                            iStart = charSequence.length();
                            this.f16618e = -1;
                        } else {
                            switch (this.C) {
                                case 0:
                                    iEnd = ((Matcher) ((i7) this.D).f16515b).end();
                                    break;
                                default:
                                    iEnd = iStart + 1;
                                    break;
                            }
                            this.f16618e = iEnd;
                        }
                        i4 = this.f16618e;
                        if (i4 != i14) {
                            while (true) {
                                g3Var = this.f16617d;
                                if (i14 >= iStart && g3Var.B(charSequence.charAt(i14))) {
                                    i14++;
                                }
                            }
                            while (iStart > i14 && g3Var.B(charSequence.charAt(iStart - 1))) {
                                iStart--;
                            }
                            i10 = this.f16619f;
                            if (i10 == 1) {
                                iStart = charSequence.length();
                                this.f16618e = -1;
                                while (iStart > i14 && g3Var.B(charSequence.charAt(iStart - 1))) {
                                    iStart--;
                                }
                            } else {
                                this.f16619f = i10 - 1;
                            }
                            string = charSequence.subSequence(i14, iStart).toString();
                        } else {
                            i11 = i4 + 1;
                            this.f16618e = i11;
                            if (i11 > charSequence.length()) {
                                this.f16618e = -1;
                            }
                        }
                        break;
                    default:
                        c5 c5Var = (c5) this.D;
                        CharSequence charSequence2 = this.f16616c;
                        int length = charSequence2.length();
                        if (iStart < 0 || iStart > length) {
                            throw new IndexOutOfBoundsException(b8.a0(iStart, length, "index"));
                        }
                        while (true) {
                            if (iStart < length) {
                                if (!c5Var.B(charSequence2.charAt(iStart))) {
                                    iStart++;
                                }
                            }
                        }
                        charSequence = this.f16616c;
                        if (iStart == -1) {
                            iStart = charSequence.length();
                            this.f16618e = -1;
                        } else {
                            switch (this.C) {
                                case 0:
                                    iEnd = ((Matcher) ((i7) this.D).f16515b).end();
                                    break;
                                default:
                                    iEnd = iStart + 1;
                                    break;
                            }
                            this.f16618e = iEnd;
                        }
                        i4 = this.f16618e;
                        if (i4 != i14) {
                            i11 = i4 + 1;
                            this.f16618e = i11;
                            if (i11 > charSequence.length()) {
                                this.f16618e = -1;
                            }
                        } else {
                            while (true) {
                                g3Var = this.f16617d;
                                if (i14 >= iStart) {
                                }
                                while (iStart > i14) {
                                    iStart--;
                                }
                                i10 = this.f16619f;
                                if (i10 == 1) {
                                    iStart = charSequence.length();
                                    this.f16618e = -1;
                                    while (iStart > i14) {
                                        iStart--;
                                    }
                                } else {
                                    this.f16619f = i10 - 1;
                                }
                                string = charSequence.subSequence(i14, iStart).toString();
                                i14++;
                            }
                        }
                        break;
                        break;
                }
            } else {
                this.f16614a = 3;
                string = null;
            }
        }
        this.f16615b = string;
        if (this.f16614a == 3) {
            return false;
        }
        this.f16614a = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f16614a = 2;
        String str = this.f16615b;
        this.f16615b = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
