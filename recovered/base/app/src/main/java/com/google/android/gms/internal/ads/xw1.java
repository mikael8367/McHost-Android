package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xw1 extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14656b;

    public xw1(int i4, boolean z2) {
        super(s.f0.m(i4, "AudioOutput write failed: ", new StringBuilder(String.valueOf(i4).length() + 26)));
        this.f14656b = z2;
        this.f14655a = i4;
    }
}
