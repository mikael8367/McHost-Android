package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t6 {
    public static final t6 C;
    public final Integer A;
    public final v61 B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f13118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f13119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f13120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence f13121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f13122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f13123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f13124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f13125h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f13126i;
    public final Integer j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f13127k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f13128l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f13129m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Integer f13130n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Integer f13131o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Integer f13132p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Integer f13133q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Integer f13134r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final CharSequence f13135s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final CharSequence f13136t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CharSequence f13137u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final CharSequence f13138v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Integer f13139w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Integer f13140x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final CharSequence f13141y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final CharSequence f13142z;

    static {
        h6 h6Var = new h6();
        s61 s61Var = v61.f13811b;
        h6Var.A = r71.f12346e;
        C = new t6(h6Var);
        String str = zr0.f15760a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
        Integer.toString(14, 36);
        Integer.toString(15, 36);
        Integer.toString(16, 36);
        Integer.toString(17, 36);
        Integer.toString(18, 36);
        Integer.toString(19, 36);
        Integer.toString(20, 36);
        Integer.toString(21, 36);
        Integer.toString(22, 36);
        Integer.toString(23, 36);
        Integer.toString(24, 36);
        Integer.toString(25, 36);
        Integer.toString(26, 36);
        Integer.toString(27, 36);
        Integer.toString(28, 36);
        Integer.toString(29, 36);
        Integer.toString(30, 36);
        Integer.toString(31, 36);
        Integer.toString(32, 36);
        Integer.toString(33, 36);
        Integer.toString(34, 36);
        Integer.toString(35, 36);
        Integer.toString(1000, 36);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    public t6(h6 h6Var) {
        Boolean boolValueOf = h6Var.f8558k;
        Integer numValueOf = h6Var.f8573z;
        Integer numValueOf2 = h6Var.j;
        int i4 = 1;
        int i10 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf2 = -1;
            } else if (numValueOf2 == null || numValueOf2.intValue() == -1) {
                if (numValueOf != null) {
                    switch (numValueOf.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                            break;
                        case 20:
                        default:
                            i4 = 0;
                            break;
                        case 21:
                            i4 = 2;
                            break;
                        case 22:
                            i4 = 3;
                            break;
                        case 23:
                            i4 = 4;
                            break;
                        case 24:
                            i4 = 5;
                            break;
                        case 25:
                            i4 = 6;
                            break;
                    }
                } else {
                    i4 = 0;
                }
                numValueOf2 = Integer.valueOf(i4);
            }
        } else if (numValueOf2 != null) {
            boolean z2 = numValueOf2.intValue() != -1;
            boolValueOf = Boolean.valueOf(z2);
            if (z2 && numValueOf == null) {
                switch (numValueOf2.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i10 = 21;
                        break;
                    case 3:
                        i10 = 22;
                        break;
                    case 4:
                        i10 = 23;
                        break;
                    case 5:
                        i10 = 24;
                        break;
                    case 6:
                        i10 = 25;
                        break;
                    default:
                        i10 = 20;
                        break;
                }
                numValueOf = Integer.valueOf(i10);
            }
        } else {
            numValueOf2 = null;
        }
        this.f13118a = h6Var.f8549a;
        this.f13119b = h6Var.f8550b;
        this.f13120c = h6Var.f8551c;
        this.f13121d = h6Var.f8552d;
        this.f13122e = h6Var.f8553e;
        this.f13123f = h6Var.f8554f;
        this.f13124g = h6Var.f8555g;
        this.f13125h = h6Var.f8556h;
        this.f13126i = h6Var.f8557i;
        this.j = numValueOf2;
        this.f13127k = boolValueOf;
        Integer num = h6Var.f8559l;
        this.f13128l = num;
        this.f13129m = num;
        this.f13130n = h6Var.f8560m;
        this.f13131o = h6Var.f8561n;
        this.f13132p = h6Var.f8562o;
        this.f13133q = h6Var.f8563p;
        this.f13134r = h6Var.f8564q;
        this.f13135s = h6Var.f8565r;
        this.f13136t = h6Var.f8566s;
        this.f13137u = h6Var.f8567t;
        this.f13138v = h6Var.f8568u;
        this.f13139w = h6Var.f8569v;
        this.f13140x = h6Var.f8570w;
        this.f13141y = h6Var.f8571x;
        this.f13142z = h6Var.f8572y;
        this.A = numValueOf;
        this.B = h6Var.A;
    }

    public final h6 a() {
        h6 h6Var = new h6();
        h6Var.f8549a = this.f13118a;
        h6Var.f8550b = this.f13119b;
        h6Var.f8551c = this.f13120c;
        h6Var.f8552d = this.f13121d;
        h6Var.f8553e = this.f13122e;
        h6Var.f8554f = this.f13123f;
        h6Var.f8555g = this.f13124g;
        h6Var.f8556h = this.f13125h;
        h6Var.f8557i = this.f13126i;
        h6Var.j = this.j;
        h6Var.f8558k = this.f13127k;
        h6Var.f8559l = this.f13129m;
        h6Var.f8560m = this.f13130n;
        h6Var.f8561n = this.f13131o;
        h6Var.f8562o = this.f13132p;
        h6Var.f8563p = this.f13133q;
        h6Var.f8564q = this.f13134r;
        h6Var.f8565r = this.f13135s;
        h6Var.f8566s = this.f13136t;
        h6Var.f8567t = this.f13137u;
        h6Var.f8569v = this.f13139w;
        h6Var.f8568u = this.f13138v;
        h6Var.f8570w = this.f13140x;
        h6Var.f8571x = this.f13141y;
        h6Var.f8572y = this.f13142z;
        h6Var.f8573z = this.A;
        h6Var.A = this.B;
        return h6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t6.class == obj.getClass()) {
            t6 t6Var = (t6) obj;
            if (TextUtils.equals(this.f13118a, t6Var.f13118a) && TextUtils.equals(this.f13119b, t6Var.f13119b) && TextUtils.equals(this.f13120c, t6Var.f13120c) && TextUtils.equals(this.f13121d, t6Var.f13121d) && TextUtils.equals(null, null) && TextUtils.equals(null, null) && TextUtils.equals(this.f13122e, t6Var.f13122e) && Arrays.equals(this.f13123f, t6Var.f13123f) && Objects.equals(this.f13124g, t6Var.f13124g) && Objects.equals(this.f13125h, t6Var.f13125h) && Objects.equals(this.f13126i, t6Var.f13126i) && Objects.equals(this.j, t6Var.j) && Objects.equals(this.f13127k, t6Var.f13127k) && Objects.equals(this.f13129m, t6Var.f13129m) && Objects.equals(this.f13130n, t6Var.f13130n) && Objects.equals(this.f13131o, t6Var.f13131o) && Objects.equals(this.f13132p, t6Var.f13132p) && Objects.equals(this.f13133q, t6Var.f13133q) && Objects.equals(this.f13134r, t6Var.f13134r) && TextUtils.equals(this.f13135s, t6Var.f13135s) && TextUtils.equals(this.f13136t, t6Var.f13136t) && TextUtils.equals(this.f13137u, t6Var.f13137u) && TextUtils.equals(this.f13138v, t6Var.f13138v) && Objects.equals(this.f13139w, t6Var.f13139w) && Objects.equals(this.f13140x, t6Var.f13140x) && TextUtils.equals(this.f13141y, t6Var.f13141y) && TextUtils.equals(null, null) && TextUtils.equals(this.f13142z, t6Var.f13142z) && Objects.equals(this.A, t6Var.A) && Objects.equals(this.B, t6Var.B)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f13118a, this.f13119b, this.f13120c, this.f13121d, null, null, this.f13122e, null, null, null, Integer.valueOf(Arrays.hashCode(this.f13123f)), this.f13124g, null, this.f13125h, this.f13126i, this.j, this.f13127k, null, this.f13129m, this.f13130n, this.f13131o, this.f13132p, this.f13133q, this.f13134r, this.f13135s, this.f13136t, this.f13137u, this.f13138v, this.f13139w, this.f13140x, this.f13141y, null, this.f13142z, this.A, Boolean.TRUE, this.B);
    }
}
