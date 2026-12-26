package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jx1 extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final jy1 f9538c;

    public jx1(int i4, jy1 jy1Var, boolean z2) {
        super(s.f0.m(i4, "AudioTrack write failed: ", new StringBuilder(String.valueOf(i4).length() + 25)));
        this.f9537b = z2;
        this.f9536a = i4;
        this.f9538c = jy1Var;
    }
}
