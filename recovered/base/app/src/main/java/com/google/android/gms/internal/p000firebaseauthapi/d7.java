package com.google.android.gms.internal.p000firebaseauthapi;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class d7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f16311a = b(1, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f16312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f16313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f16314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f16315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f16316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f16317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f16318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f16319i;
    public static final byte[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final byte[] f16320k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final byte[] f16321l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final byte[] f16322m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final byte[] f16323n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final byte[] f16324o;

    static {
        b(1, 2);
        f16312b = b(2, 32);
        f16313c = b(2, 16);
        f16314d = b(2, 17);
        f16315e = b(2, 18);
        b(2, 25722);
        f16316f = b(2, 1);
        f16317g = b(2, 2);
        f16318h = b(2, 3);
        f16319i = b(2, 1);
        j = b(2, 2);
        f16320k = b(2, 3);
        f16321l = new byte[0];
        Charset charset = y8.f16988a;
        f16322m = "KEM".getBytes(charset);
        f16323n = "HPKE".getBytes(charset);
        f16324o = "HPKE-v1".getBytes(charset);
    }

    public static int a(h6 h6Var) {
        if (h6Var == h6.f16476g) {
            return 32;
        }
        if (h6Var == h6.f16473d) {
            return 65;
        }
        if (h6Var == h6.f16474e) {
            return 97;
        }
        if (h6Var == h6.f16475f) {
            return 133;
        }
        if (h6Var == h6.f16477h) {
            return 1120;
        }
        throw new IllegalArgumentException("Unable to determine KEM-encoding length for ".concat(String.valueOf(h6Var)));
    }

    public static byte[] b(int i4, int i10) {
        if (i4 > 4 || i4 < 0) {
            throw new IllegalArgumentException("capacity must be between 0 and 4");
        }
        if (i10 < 0 || (i4 < 4 && i10 >= (1 << (i4 << 3)))) {
            throw new IllegalArgumentException("value too large");
        }
        byte[] bArr = new byte[i4];
        for (int i11 = 0; i11 < i4; i11++) {
            bArr[i11] = (byte) (i10 >> (((i4 - i11) - 1) * 8));
        }
        return bArr;
    }

    public static int c(h6 h6Var) throws GeneralSecurityException {
        if (h6Var == h6.f16476g || h6Var == h6.f16473d) {
            return 32;
        }
        if (h6Var == h6.f16474e) {
            return 48;
        }
        if (h6Var == h6.f16475f) {
            return 66;
        }
        if (h6Var == h6.f16477h) {
            return 32;
        }
        throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
    }
}
