package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bm1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final bm1 f6596h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f6600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6603g;

    static {
        int i4 = -1;
        f6596h = new bm1(1, 2, 3, null, i4, i4);
        String str = zr0.f15760a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
    }

    public /* synthetic */ bm1(int i4, int i10, int i11, byte[] bArr, int i12, int i13) {
        this.f6597a = i4;
        this.f6598b = i10;
        this.f6599c = i11;
        this.f6600d = bArr;
        this.f6601e = i12;
        this.f6602f = i13;
    }

    public static boolean a(bm1 bm1Var) {
        if (bm1Var == null) {
            return true;
        }
        int i4 = bm1Var.f6597a;
        if (i4 != -1 && i4 != 1 && i4 != 2) {
            return false;
        }
        int i10 = bm1Var.f6598b;
        if (i10 != -1 && i10 != 2) {
            return false;
        }
        int i11 = bm1Var.f6599c;
        if ((i11 != -1 && i11 != 3) || bm1Var.f6600d != null) {
            return false;
        }
        int i12 = bm1Var.f6602f;
        if (i12 != -1 && i12 != 8) {
            return false;
        }
        int i13 = bm1Var.f6601e;
        return i13 == -1 || i13 == 8;
    }

    public static int b(int i4) {
        if (i4 == 1) {
            return 1;
        }
        if (i4 != 9) {
            return (i4 == 4 || i4 == 5 || i4 == 6 || i4 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int c(int i4) {
        if (i4 == 1) {
            return 3;
        }
        if (i4 == 4) {
            return 10;
        }
        if (i4 == 13) {
            return 2;
        }
        if (i4 == 16) {
            return 6;
        }
        if (i4 != 18) {
            return (i4 == 6 || i4 == 7) ? 3 : -1;
        }
        return 7;
    }

    public static String e(int i4) {
        if (i4 == -1) {
            return "Unset color space";
        }
        if (i4 == 6) {
            return "BT2020";
        }
        if (i4 != 1) {
            return i4 != 2 ? s.f0.m(i4, "Undefined color space ", new StringBuilder(String.valueOf(i4).length() + 22)) : "BT601";
        }
        return "BT709";
    }

    public static String f(int i4) {
        if (i4 == -1) {
            return "Unset color transfer";
        }
        if (i4 == 10) {
            return "Gamma 2.2";
        }
        if (i4 == 1) {
            return "Linear";
        }
        if (i4 == 2) {
            return "sRGB";
        }
        if (i4 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i4 != 6) {
            return i4 != 7 ? s.f0.m(i4, "Undefined color transfer ", new StringBuilder(String.valueOf(i4).length() + 25)) : "HLG";
        }
        return "ST2084 PQ";
    }

    public static String g(int i4) {
        if (i4 == -1) {
            return "Unset color range";
        }
        if (i4 != 1) {
            return i4 != 2 ? s.f0.m(i4, "Undefined color range ", new StringBuilder(String.valueOf(i4).length() + 22)) : "Limited range";
        }
        return "Full range";
    }

    public final boolean d() {
        return (this.f6597a == -1 || this.f6598b == -1 || this.f6599c == -1) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bm1.class == obj.getClass()) {
            bm1 bm1Var = (bm1) obj;
            if (this.f6597a == bm1Var.f6597a && this.f6598b == bm1Var.f6598b && this.f6599c == bm1Var.f6599c && Arrays.equals(this.f6600d, bm1Var.f6600d) && this.f6601e == bm1Var.f6601e && this.f6602f == bm1Var.f6602f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f6603g;
        if (i4 != 0) {
            return i4;
        }
        int iHashCode = ((((Arrays.hashCode(this.f6600d) + ((((((this.f6597a + 527) * 31) + this.f6598b) * 31) + this.f6599c) * 31)) * 31) + this.f6601e) * 31) + this.f6602f;
        this.f6603g = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        String strE = e(this.f6597a);
        String strG = g(this.f6598b);
        String strF = f(this.f6599c);
        int i4 = this.f6601e;
        String strF2 = i4 != -1 ? l.c.f(i4, "bit Luma", new StringBuilder(String.valueOf(i4).length() + 8)) : "NA";
        int i10 = this.f6602f;
        String strF3 = i10 != -1 ? l.c.f(i10, "bit Chroma", new StringBuilder(String.valueOf(i10).length() + 10)) : "NA";
        boolean z2 = this.f6600d != null;
        StringBuilder sb2 = new StringBuilder(a4.a.c(a4.a.c(a4.a.c(a4.a.c(strE.length() + 12, 2, strG) + strF.length() + 2, 2, String.valueOf(z2)), 2, strF2), 1, strF3));
        sb2.append("ColorInfo(");
        sb2.append(strE);
        sb2.append(", ");
        sb2.append(strG);
        sb2.append(", ");
        sb2.append(strF);
        sb2.append(", ");
        sb2.append(z2);
        a4.a.u(sb2, ", ", strF2, ", ", strF3);
        sb2.append(")");
        return sb2.toString();
    }
}
