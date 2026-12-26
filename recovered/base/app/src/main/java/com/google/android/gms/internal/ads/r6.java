package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x6 f12325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a7 f12326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l3 f12327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m3 f12328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public jy1 f12332h;

    public r6(x6 x6Var, a7 a7Var, l3 l3Var) {
        this.f12325a = x6Var;
        this.f12326b = a7Var;
        this.f12327c = l3Var;
        int i4 = x6Var.f14449b;
        jy1 jy1Var = x6Var.f14454g;
        this.f12329e = i4 == 2;
        this.f12330f = Objects.equals(jy1Var.f9560o, "application/x-itut-t35");
        this.f12328d = "audio/true-hd".equals(jy1Var.f9560o) ? new m3() : null;
    }
}
