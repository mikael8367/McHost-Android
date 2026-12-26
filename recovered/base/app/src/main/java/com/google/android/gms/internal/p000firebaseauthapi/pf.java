package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.internal.f0;
import com.google.android.gms.internal.ads.hc;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pf implements a3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f16732d = new byte[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f16733e = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f0 f16734f = new f0(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n9 f16735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f16736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f16737c;

    public pf(byte[] bArr, d dVar) throws GeneralSecurityException {
        if (!hc.c(1)) {
            throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        if (bArr.length != 32 && bArr.length != 64) {
            throw new InvalidKeyException(s.f0.n("invalid key size: ", bArr.length, " bytes; key must have 32 or 64 bytes"));
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
        this.f16736b = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
        this.f16735a = g3.t(m9.B0(l9.b(bArrCopyOfRange.length), new i7(d.a(bArrCopyOfRange), 3)));
        this.f16737c = dVar.b();
    }
}
