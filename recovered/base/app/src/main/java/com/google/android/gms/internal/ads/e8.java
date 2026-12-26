package com.google.android.gms.internal.ads;

import android.graphics.Color;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f7583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f7584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f7586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f7587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7589i;
    public final int j;

    public e8(String str, int i4, Integer num, Integer num2, float f10, boolean z2, boolean z8, boolean z10, boolean z11, int i10) {
        this.f7581a = str;
        this.f7582b = i4;
        this.f7583c = num;
        this.f7584d = num2;
        this.f7585e = f10;
        this.f7586f = z2;
        this.f7587g = z8;
        this.f7588h = z10;
        this.f7589i = z11;
        this.j = i10;
    }

    public static Integer a(String str) {
        try {
            long j = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            iz.l(j <= 4294967295L);
            return Integer.valueOf(Color.argb(bp1.g(((j >> 24) & 255) ^ 255), bp1.g(j & 255), bp1.g((j >> 8) & 255), bp1.g((j >> 16) & 255)));
        } catch (IllegalArgumentException e10) {
            yv0.E("SsaStyle", a4.a.j(new StringBuilder(String.valueOf(str).length() + 36), "Failed to parse color expression: '", str, "'"), e10);
            return null;
        }
    }

    public static boolean b(String str) {
        try {
            int i4 = Integer.parseInt(str);
            return i4 == 1 || i4 == -1;
        } catch (NumberFormatException e10) {
            yv0.E("SsaStyle", a4.a.j(new StringBuilder(String.valueOf(str).length() + 33), "Failed to parse boolean value: '", str, "'"), e10);
            return false;
        }
    }
}
