package com.google.android.gms.internal.ads;

import android.text.Layout;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x8 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f14483c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f14481a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f14482b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14484d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f14485e = -3.4028235E38f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14486f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14487g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f14488h = -3.4028235E38f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14489i = Integer.MIN_VALUE;
    public float j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14490k = Integer.MIN_VALUE;

    /* JADX WARN: Code duplicated, block: B:20:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    public final b50 a() {
        Layout.Alignment alignment;
        float f10 = this.f14488h;
        float f11 = -3.4028235E38f;
        if (f10 == -3.4028235E38f) {
            int i4 = this.f14484d;
            if (i4 != 4) {
                f10 = i4 != 5 ? 0.5f : 1.0f;
            } else {
                f10 = 0.0f;
            }
        }
        int i10 = this.f14489i;
        if (i10 == Integer.MIN_VALUE) {
            int i11 = this.f14484d;
            if (i11 == 1) {
                i10 = 0;
            } else if (i11 == 3) {
                i10 = 2;
            } else if (i11 == 4) {
                i10 = 0;
            } else if (i11 != 5) {
                i10 = 1;
            } else {
                i10 = 2;
            }
        }
        b50 b50Var = new b50();
        int i12 = this.f14484d;
        if (i12 == 1) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i12 == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (i12 == 3) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (i12 == 4) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i12 != 5) {
            a4.a.s(new StringBuilder(String.valueOf(i12).length() + 23), "Unknown textAlignment: ", i12, "WebvttCueParser");
            alignment = null;
        } else {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        b50Var.f6466c = alignment;
        float f12 = this.f14485e;
        int i13 = this.f14486f;
        if (f12 != -3.4028235E38f && i13 == 0 && (f12 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f12 > 1.0f)) {
            f11 = 1.0f;
        } else if (f12 != -3.4028235E38f) {
            f11 = f12;
        } else if (i13 == 0) {
            f11 = 1.0f;
        }
        b50Var.f6468e = f11;
        b50Var.f6469f = i13;
        b50Var.f6470g = this.f14487g;
        b50Var.f6471h = f10;
        b50Var.f6472i = i10;
        float f13 = this.j;
        if (i10 == 0) {
            f10 = 1.0f - f10;
        } else if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException(String.valueOf(i10));
            }
        } else if (f10 <= 0.5f) {
            f10 += f10;
        } else {
            float f14 = 1.0f - f10;
            f10 = f14 + f14;
        }
        b50Var.f6474l = Math.min(f13, f10);
        b50Var.f6476n = this.f14490k;
        CharSequence charSequence = this.f14483c;
        if (charSequence != null) {
            b50Var.f6464a = charSequence;
            b50Var.f6465b = null;
        }
        return b50Var;
    }
}
