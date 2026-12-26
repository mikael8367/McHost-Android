package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.util.Arrays;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class go1 implements Closeable, Flushable {
    public static final Pattern F = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    public static final String[] G = new String[128];
    public final boolean C;
    public int D;
    public String E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final eo1 f8330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f8331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rn1 f8333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f8335f;

    static {
        for (int i4 = 0; i4 <= 31; i4++) {
            G[i4] = String.format("\\u%04x", Integer.valueOf(i4));
        }
        String[] strArr = G;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public go1(eo1 eo1Var) {
        int[] iArr = new int[32];
        this.f8331b = iArr;
        boolean z2 = false;
        this.f8332c = 0;
        if (iArr.length == 0) {
            this.f8331b = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.f8331b;
        int i4 = this.f8332c;
        this.f8332c = i4 + 1;
        iArr2[i4] = 6;
        this.D = 2;
        this.f8330a = eo1Var;
        rn1 rn1Var = rn1.f12467d;
        Objects.requireNonNull(rn1Var);
        String str = rn1Var.f12468a;
        this.f8333d = rn1Var;
        this.f8335f = ",";
        if (rn1Var.f12470c) {
            this.f8334e = ": ";
            if (str.isEmpty()) {
                this.f8335f = ", ";
            }
        } else {
            this.f8334e = ":";
        }
        if (str.isEmpty() && rn1Var.f12469b.isEmpty()) {
            z2 = true;
        }
        this.C = z2;
    }

    public final int I() {
        int i4 = this.f8332c;
        if (i4 != 0) {
            return this.f8331b[i4 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void Q() throws IOException {
        if (this.E != null) {
            int I = I();
            if (I == 5) {
                this.f8330a.write(this.f8335f);
            } else if (I != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            l0();
            this.f8331b[this.f8332c - 1] = 4;
            X(this.E);
            this.E = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    public final void X(String str) throws IOException {
        String str2;
        eo1 eo1Var = this.f8330a;
        eo1Var.write(34);
        int length = str.length();
        int i4 = 0;
        int i10 = 0;
        while (i4 < length) {
            int i11 = i4 + 1;
            char cCharAt = str.charAt(i4);
            if (cCharAt < 128) {
                str2 = G[cCharAt];
                if (str2 != null) {
                    if (i10 < i4) {
                        eo1Var.write(str, i10, i4 - i10);
                    }
                    eo1Var.write(str2);
                    i10 = i11;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i4) {
                    eo1Var.write(str, i10, i4 - i10);
                }
                eo1Var.write(str2);
                i10 = i11;
            }
            i4 = i11;
        }
        if (i10 < length) {
            eo1Var.write(str, i10, length - i10);
        }
        eo1Var.write(34);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f8330a.getClass();
        int i4 = this.f8332c;
        if (i4 > 1 || (i4 == 1 && this.f8331b[0] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f8332c = 0;
    }

    @Override // java.io.Flushable
    public final void flush() {
        if (this.f8332c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f8330a.getClass();
    }

    public final void k(int i4, int i10, char c10) throws IOException {
        int I = I();
        if (I != i10 && I != i4) {
            throw new IllegalStateException("Nesting problem.");
        }
        String str = this.E;
        if (str != null) {
            throw new IllegalStateException("Dangling name: ".concat(str));
        }
        this.f8332c--;
        if (I == i10) {
            l0();
        }
        this.f8330a.write(c10);
    }

    public final void l0() throws IOException {
        if (this.C) {
            return;
        }
        rn1 rn1Var = this.f8333d;
        String str = rn1Var.f12468a;
        eo1 eo1Var = this.f8330a;
        eo1Var.write(str);
        int i4 = this.f8332c;
        for (int i10 = 1; i10 < i4; i10++) {
            eo1Var.write(rn1Var.f12469b);
        }
    }

    public final void m0() throws IOException {
        int I = I();
        if (I == 1) {
            this.f8331b[this.f8332c - 1] = 2;
            l0();
            return;
        }
        eo1 eo1Var = this.f8330a;
        if (I == 2) {
            eo1Var.append((CharSequence) this.f8335f);
            l0();
        } else {
            if (I == 4) {
                eo1Var.append((CharSequence) this.f8334e);
                this.f8331b[this.f8332c - 1] = 5;
                return;
            }
            if (I != 6) {
                if (I != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (this.D != 1) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            this.f8331b[this.f8332c - 1] = 7;
        }
    }
}
