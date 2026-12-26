package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import com.unity3d.services.UnityAdsConstants;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f50 {
    public static final String A;
    public static final String B;
    public static final String C;
    public static final String D;
    public static final String E;
    public static final String F;
    public static final String G;
    public static final String H;
    public static final String I;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f7874q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f7875r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f7876s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f7877t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f7878u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f7879v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f7880w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f7881x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f7882y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f7883z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f7884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f7885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f7886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f7887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7890g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f7891h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f7892i;
    public final float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f7893k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f7894l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f7895m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f7896n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f7897o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f7898p;

    static {
        Layout.Alignment alignment = null;
        float f10 = -3.4028235E38f;
        int i4 = Integer.MIN_VALUE;
        new f50("", alignment, alignment, null, f10, i4, i4, f10, i4, i4, f10, f10, f10, i4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
        String str = zr0.f15760a;
        f7874q = Integer.toString(0, 36);
        f7875r = Integer.toString(17, 36);
        f7876s = Integer.toString(1, 36);
        f7877t = Integer.toString(2, 36);
        Integer.toString(3, 36);
        f7878u = Integer.toString(18, 36);
        f7879v = Integer.toString(4, 36);
        f7880w = Integer.toString(5, 36);
        f7881x = Integer.toString(6, 36);
        f7882y = Integer.toString(7, 36);
        f7883z = Integer.toString(8, 36);
        A = Integer.toString(9, 36);
        B = Integer.toString(10, 36);
        C = Integer.toString(11, 36);
        D = Integer.toString(12, 36);
        E = Integer.toString(13, 36);
        F = Integer.toString(14, 36);
        G = Integer.toString(15, 36);
        H = Integer.toString(16, 36);
        I = Integer.toString(19, 36);
    }

    public /* synthetic */ f50(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f10, int i4, int i10, float f11, int i11, int i12, float f12, float f13, float f14, int i13, float f15, int i14) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            iz.l(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f7884a = SpannedString.valueOf(charSequence);
        } else {
            this.f7884a = charSequence != null ? charSequence.toString() : null;
        }
        this.f7885b = alignment;
        this.f7886c = alignment2;
        this.f7887d = bitmap;
        this.f7888e = f10;
        this.f7889f = i4;
        this.f7890g = i10;
        this.f7891h = f11;
        this.f7892i = i11;
        this.j = f13;
        this.f7893k = f14;
        this.f7894l = i12;
        this.f7895m = f12;
        this.f7896n = i13;
        this.f7897o = f15;
        this.f7898p = i14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f50.class != obj.getClass()) {
            return false;
        }
        f50 f50Var = (f50) obj;
        Bitmap bitmap = f50Var.f7887d;
        if (!TextUtils.equals(this.f7884a, f50Var.f7884a) || this.f7885b != f50Var.f7885b || this.f7886c != f50Var.f7886c) {
            return false;
        }
        Bitmap bitmap2 = this.f7887d;
        if (bitmap2 == null) {
            if (bitmap != null) {
                return false;
            }
        } else if (bitmap == null || !bitmap2.sameAs(bitmap)) {
            return false;
        }
        return this.f7888e == f50Var.f7888e && this.f7889f == f50Var.f7889f && this.f7890g == f50Var.f7890g && this.f7891h == f50Var.f7891h && this.f7892i == f50Var.f7892i && this.j == f50Var.j && this.f7893k == f50Var.f7893k && this.f7894l == f50Var.f7894l && this.f7895m == f50Var.f7895m && this.f7896n == f50Var.f7896n && this.f7897o == f50Var.f7897o && this.f7898p == f50Var.f7898p;
    }

    public final int hashCode() {
        return Objects.hash(this.f7884a, this.f7885b, this.f7886c, this.f7887d, Float.valueOf(this.f7888e), Integer.valueOf(this.f7889f), Integer.valueOf(this.f7890g), Float.valueOf(this.f7891h), Integer.valueOf(this.f7892i), Float.valueOf(this.j), Float.valueOf(this.f7893k), Boolean.FALSE, -16777216, Integer.valueOf(this.f7894l), Float.valueOf(this.f7895m), Integer.valueOf(this.f7896n), Float.valueOf(this.f7897o), Integer.valueOf(this.f7898p));
    }
}
