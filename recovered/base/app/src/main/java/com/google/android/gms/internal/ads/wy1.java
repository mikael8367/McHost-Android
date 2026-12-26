package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wy1 extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uy1 f14358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14359c;

    public wy1(jy1 jy1Var, az1 az1Var, int i4) {
        String string = jy1Var.toString();
        StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 25 + string.length());
        sb2.append("Decoder init failed: [");
        sb2.append(i4);
        sb2.append("], ");
        sb2.append(string);
        String string2 = sb2.toString();
        String str = jy1Var.f9560o;
        int iAbs = Math.abs(i4);
        this(string2, az1Var, str, null, s.f0.m(iAbs, "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_neg_", new StringBuilder(String.valueOf(iAbs).length() + 60)));
    }

    public wy1(String str, Throwable th2, String str2, uy1 uy1Var, String str3) {
        super(str, th2);
        this.f14357a = str2;
        this.f14358b = uy1Var;
        this.f14359c = str3;
    }
}
