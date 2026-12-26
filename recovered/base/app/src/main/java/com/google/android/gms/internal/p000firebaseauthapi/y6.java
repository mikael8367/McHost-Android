package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.bc0;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y6 implements d3 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f16979g = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bc0 f16980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z6 f16981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e3 f16982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w6 f16983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f16985f;

    public y6(bc0 bc0Var, z6 z6Var, e3 e3Var, w6 w6Var, int i4, d dVar) {
        this.f16980a = bc0Var;
        this.f16981b = z6Var;
        this.f16982c = e3Var;
        this.f16983d = w6Var;
        this.f16984e = i4;
        this.f16985f = dVar.b();
    }

    public static d3 b(k6 k6Var) throws GeneralSecurityException {
        int i4;
        String str;
        m6 m6Var = k6Var.Y;
        d dVar = (d) k6Var.Z.f16515b;
        i6 i6Var = m6Var.Y;
        i6 i6Var2 = m6Var.Y;
        h6 h6Var = i6Var2.f16507a;
        h6 h6Var2 = h6.f16477h;
        if (h6Var != h6Var2) {
            z6 z6VarS = b8.s(h6Var);
            e3 e3VarM = b8.m(i6Var2.f16508b);
            w6 w6VarQ = b8.q(i6Var2.f16509c);
            h6 h6Var3 = h6.f16476g;
            boolean zEquals = h6Var.equals(h6Var3);
            h6 h6Var4 = h6.f16475f;
            h6 h6Var5 = h6.f16474e;
            h6 h6Var6 = h6.f16473d;
            if (zEquals) {
                i4 = 32;
            } else if (h6Var.equals(h6Var6)) {
                i4 = 65;
            } else if (h6Var.equals(h6Var5)) {
                i4 = 97;
            } else {
                if (!h6Var.equals(h6Var4)) {
                    throw new GeneralSecurityException("Unrecognized or not NIST HPKE KEM identifier");
                }
                i4 = 133;
            }
            h6 h6Var7 = i6Var.f16507a;
            if (!h6Var7.equals(h6Var3) && !h6Var7.equals(h6Var6) && !h6Var7.equals(h6Var5) && !h6Var7.equals(h6Var4)) {
                throw new GeneralSecurityException("Unrecognized or not NIST HPKE KEM identifier");
            }
            return new y6(new bc0(29, d.a(dVar.b()), m6Var.Z), z6VarS, e3VarM, w6VarQ, i4, ((r6) k6Var.B0()).B0());
        }
        byte[] bArr = k7.f16575e;
        if (!l7.b()) {
            throw new GeneralSecurityException("Can't use X-Wing, as we might be in FIPS mode, Conscrypt is not available, or platform does not support X-Wing.");
        }
        Provider providerA = b8.A();
        if (providerA == null) {
            throw new GeneralSecurityException("Can't use X-Wing as Conscrypt is not available");
        }
        h6 h6Var8 = i6Var.f16507a;
        f6 f6Var = i6Var.f16509c;
        g6 g6Var = i6Var.f16508b;
        if (h6Var8 != h6Var2) {
            throw new GeneralSecurityException("Currently unsupported KEM: ".concat(String.valueOf(h6Var8)));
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
        k7 k7Var = new k7(KeyFactory.getInstance("XWING", providerA).generatePrivate(new m7(dVar.b(), 0)), str, d7.a(h6Var8), ((r6) k6Var.B0()).B0().b());
        l7 l7VarA = l7.a(m6Var);
        byte[] bArr2 = k7.f16576f;
        byte[] bArr3 = k7.f16577g;
        if (Arrays.equals(k7Var.a(l7VarA.c(bArr2, bArr3), bArr3), bArr2)) {
            return k7Var;
        }
        throw new GeneralSecurityException("Public key and private key do not match, cannot create HybridDecrypt instance");
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d3
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3;
        byte[] bArrM;
        byte[] bArr4 = this.f16985f;
        int length = bArr4.length + this.f16984e;
        if (bArr.length < length) {
            throw new GeneralSecurityException("Ciphertext is too short.");
        }
        if (!y8.b(bArr4, bArr)) {
            throw new GeneralSecurityException("Invalid ciphertext (output prefix mismatch)");
        }
        byte b10 = 0;
        byte[] bArr5 = new byte[0];
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, bArr4.length, length);
        bc0 bc0Var = this.f16980a;
        z6 z6Var = this.f16981b;
        e3 e3Var = this.f16982c;
        w6 w6Var = this.f16983d;
        byte[] bArrC = z6Var.c(bArrCopyOfRange, bc0Var);
        byte[] bArr6 = d7.f16311a;
        byte[] bArrZza = z6Var.zza();
        String str = e3Var.f16381b;
        switch (str.hashCode()) {
            case 984523022:
                if (!str.equals("HmacSha256")) {
                    b10 = -1;
                }
                break;
            case 984524074:
                b10 = !str.equals("HmacSha384") ? (byte) -1 : (byte) 1;
                break;
            case 984525777:
                b10 = !str.equals("HmacSha512") ? (byte) -1 : (byte) 2;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                bArr3 = d7.f16316f;
                break;
            case 1:
                bArr3 = d7.f16317g;
                break;
            case 2:
                bArr3 = d7.f16318h;
                break;
            default:
                throw new GeneralSecurityException("Could not determine HPKE KDF ID");
        }
        byte[] bArrJ = g3.J(d7.f16323n, bArrZza, bArr3, w6Var.zzc());
        byte[] bArr7 = d7.f16321l;
        byte[] bArr8 = v6.f16901e;
        byte[] bArr9 = d7.f16324o;
        Charset charset = y8.f16988a;
        byte[] bArrJ2 = g3.J(bArr6, e3Var.b(g3.J(bArr9, bArrJ, "psk_id_hash".getBytes(charset), bArr8), bArr7), e3Var.b(g3.J(bArr9, bArrJ, "info_hash".getBytes(charset), bArr5), bArr7));
        byte[] bArrB = e3Var.b(g3.J(bArr9, bArrJ, "secret".getBytes(charset), bArr8), bArrC);
        int iZza = w6Var.zza();
        byte[] bArrA = e3Var.a(iZza, bArrB, g3.J(d7.b(2, iZza), bArr9, bArrJ, "key".getBytes(charset), bArrJ2));
        byte[] bArrA2 = e3Var.a(12, bArrB, g3.J(d7.b(2, 12), bArr9, bArrJ, "base_nonce".getBytes(charset), bArrJ2));
        BigInteger bigInteger = BigInteger.ONE;
        v6 v6Var = new v6(bArrCopyOfRange, bArrA, bArrA2, bigInteger.shiftLeft(96).subtract(bigInteger), w6Var);
        byte[] bArr10 = f16979g;
        synchronized (v6Var) {
            BigInteger bigInteger2 = (BigInteger) v6Var.f16905d;
            ((w6) v6Var.f16903b).getClass();
            bArrM = g3.M(bArrA2, g3.F(bigInteger2, 12));
            if (((BigInteger) v6Var.f16905d).compareTo((BigInteger) v6Var.f16904c) >= 0) {
                throw new GeneralSecurityException("message limit reached");
            }
            v6Var.f16905d = ((BigInteger) v6Var.f16905d).add(bigInteger);
        }
        return ((w6) v6Var.f16903b).i(bArrA, bArrM, bArr, length, bArr10);
    }
}
