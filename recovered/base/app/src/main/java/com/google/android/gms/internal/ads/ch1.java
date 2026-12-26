package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ch1 implements ah1, com.google.android.gms.internal.p000firebaseauthapi.n9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SecretKeySpec f6887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Provider f6888c;

    public ch1(byte[] bArr, Provider provider, int i4) throws GeneralSecurityException {
        this.f6886a = i4;
        switch (i4) {
            case 1:
                if (!hc.c(1)) {
                    throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode, as BoringCrypto module is not available");
                }
                this.f6887b = new SecretKeySpec(bArr, "AES");
                this.f6888c = provider;
                return;
            default:
                if (!bp1.t(1)) {
                    throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode, as BoringCrypto module is not available");
                }
                this.f6887b = new SecretKeySpec(bArr, "AES");
                this.f6888c = provider;
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.ah1, com.google.android.gms.internal.p000firebaseauthapi.n9
    public final byte[] a(int i4, byte[] bArr) throws NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        switch (this.f6886a) {
            case 0:
                if (i4 > 16) {
                    throw new InvalidAlgorithmParameterException("outputLength must not be larger than 16");
                }
                Mac mac = Mac.getInstance("AESCMAC", this.f6888c);
                mac.init(this.f6887b);
                byte[] bArrDoFinal = mac.doFinal(bArr);
                return i4 == bArrDoFinal.length ? bArrDoFinal : Arrays.copyOf(bArrDoFinal, i4);
            default:
                if (i4 > 16) {
                    throw new InvalidAlgorithmParameterException("outputLength must not be larger than 16");
                }
                Mac mac2 = Mac.getInstance("AESCMAC", this.f6888c);
                mac2.init(this.f6887b);
                byte[] bArrDoFinal2 = mac2.doFinal(bArr);
                return i4 == bArrDoFinal2.length ? bArrDoFinal2 : Arrays.copyOf(bArrDoFinal2, i4);
        }
    }
}
