package com.google.android.gms.internal.p000firebaseauthapi;

import android.crypto.hpke.Hpke;
import android.crypto.hpke.Message;
import com.google.android.gms.internal.ads.hc;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.PublicKey;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l7 implements c3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f16605e = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PublicKey f16606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f16609d;

    public l7(PublicKey publicKey, String str, int i4, byte[] bArr) {
        this.f16606a = publicKey;
        this.f16607b = str;
        this.f16608c = i4;
        this.f16609d = bArr;
    }

    public static l7 a(m6 m6Var) {
        String str;
        if (!b()) {
            throw new GeneralSecurityException("Can't use X-Wing, as we might be in FIPS mode, Conscrypt is not available, or platform does not support X-Wing.");
        }
        Provider providerA = b8.A();
        if (providerA == null) {
            throw new GeneralSecurityException("Can't use X-Wing as Conscrypt is not available");
        }
        i6 i6Var = m6Var.Y;
        h6 h6Var = i6Var.f16507a;
        f6 f6Var = i6Var.f16509c;
        g6 g6Var = i6Var.f16508b;
        if (h6Var != h6.f16477h) {
            throw new GeneralSecurityException("Currently unsupported KEM: ".concat(String.valueOf(h6Var)));
        }
        if (g6Var != g6.f16455d) {
            throw new GeneralSecurityException("Currently unsupported KDF: ".concat(String.valueOf(g6Var)));
        }
        if (f6Var == f6.f16428d) {
            str = "XWING/HKDF_SHA256/AES_128_GCM";
        } else if (f6Var == f6.f16429e) {
            str = "XWING/HKDF_SHA256/AES_256_GCM";
        } else {
            if (f6Var != f6.f16430f) {
                throw new GeneralSecurityException("Unknown AEAD ID: ".concat(String.valueOf(f6Var)));
            }
            str = "XWING/HKDF_SHA256/CHACHA20POLY1305";
        }
        return new l7(KeyFactory.getInstance("XWING", providerA).generatePublic(new m7(m6Var.Z.b(), 1)), str, d7.a(h6Var), m6Var.f16650a0.b());
    }

    public static boolean b() {
        Provider providerA;
        if (!hc.c(1) || y8.c() == null || y8.c().intValue() < 37 || (providerA = b8.A()) == null) {
            return false;
        }
        try {
            KeyFactory.getInstance("XWING", providerA);
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    public final byte[] c(byte[] bArr, byte[] bArr2) {
        Message messageSeal = Hpke.getInstance(this.f16607b).seal(this.f16606a, bArr2, bArr, f16605e);
        byte[] encapsulated = messageSeal.getEncapsulated();
        if (encapsulated.length != this.f16608c) {
            throw new IllegalStateException("Encapsulated key has wrong length");
        }
        return g3.J(this.f16609d, encapsulated, messageSeal.getCiphertext());
    }
}
