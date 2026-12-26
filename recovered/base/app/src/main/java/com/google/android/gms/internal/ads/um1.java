package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class um1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.common.api.internal.f0 f13636d = new com.google.android.gms.common.api.internal.f0(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f13637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13639c;

    public um1(byte[] bArr, int i4) throws GeneralSecurityException {
        if (!bp1.t(2)) {
            throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
        }
        on1.b(bArr.length);
        this.f13637a = new SecretKeySpec(bArr, "AES");
        int blockSize = ((Cipher) f13636d.get()).getBlockSize();
        this.f13639c = blockSize;
        if (i4 > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f13638b = i4;
    }
}
