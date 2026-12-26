package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.hc;
import com.google.android.gms.internal.ads.in1;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements n9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in1 f16176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SecretKeySpec f16178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16179d;

    public a(String str, SecretKeySpec secretKeySpec) throws GeneralSecurityException {
        byte b10 = 1;
        in1 in1Var = new in1(this, 1);
        this.f16176a = in1Var;
        if (!hc.b(2)) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f16177b = str;
        this.f16178c = secretKeySpec;
        if (secretKeySpec.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        str.getClass();
        switch (str.hashCode()) {
            case -1823053428:
                b10 = !str.equals("HMACSHA1") ? (byte) -1 : (byte) 0;
                break;
            case 392315023:
                if (!str.equals("HMACSHA224")) {
                    b10 = -1;
                }
                break;
            case 392315118:
                b10 = !str.equals("HMACSHA256") ? (byte) -1 : (byte) 2;
                break;
            case 392316170:
                b10 = !str.equals("HMACSHA384") ? (byte) -1 : (byte) 3;
                break;
            case 392317873:
                b10 = !str.equals("HMACSHA512") ? (byte) -1 : (byte) 4;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                this.f16179d = 20;
                break;
            case 1:
                this.f16179d = 28;
                break;
            case 2:
                this.f16179d = 32;
                break;
            case 3:
                this.f16179d = 48;
                break;
            case 4:
                this.f16179d = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
        }
        in1Var.get();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.n9
    public final byte[] a(int i4, byte[] bArr) throws InvalidAlgorithmParameterException {
        if (i4 > this.f16179d) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        in1 in1Var = this.f16176a;
        ((Mac) in1Var.get()).update(bArr);
        return Arrays.copyOf(((Mac) in1Var.get()).doFinal(), i4);
    }
}
