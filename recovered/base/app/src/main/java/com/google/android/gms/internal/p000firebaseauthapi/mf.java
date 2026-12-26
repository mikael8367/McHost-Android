package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.internal.f0;
import com.google.android.gms.internal.ads.hc;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mf {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f0 f16655d = new f0(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f16656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16658c;

    public mf(byte[] bArr, int i4) throws GeneralSecurityException {
        if (!hc.b(2)) {
            throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
        }
        b8.E(bArr.length);
        this.f16656a = new SecretKeySpec(bArr, "AES");
        int blockSize = ((Cipher) f16655d.get()).getBlockSize();
        this.f16658c = blockSize;
        if (i4 < 12 || i4 > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f16657b = i4;
    }

    public final void a(byte[] bArr, int i4, int i10, byte[] bArr2, int i11, byte[] bArr3, boolean z2) {
        Cipher cipher = (Cipher) f16655d.get();
        byte[] bArr4 = new byte[this.f16658c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f16657b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        SecretKeySpec secretKeySpec = this.f16656a;
        if (z2) {
            cipher.init(1, secretKeySpec, ivParameterSpec);
        } else {
            cipher.init(2, secretKeySpec, ivParameterSpec);
        }
        if (cipher.doFinal(bArr, i4, i10, bArr2, i11) != i10) {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
    }
}
