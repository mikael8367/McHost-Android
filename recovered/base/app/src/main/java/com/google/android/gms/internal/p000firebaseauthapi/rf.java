package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.internal.n;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rf implements d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ECPrivateKey f16776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i7 f16777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f16779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final sf f16780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s6 f16781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f16782g;

    public rf(ECPrivateKey eCPrivateKey, byte[] bArr, String str, sf sfVar, s6 s6Var, byte[] bArr2) {
        this.f16776a = eCPrivateKey;
        i7 i7Var = new i7(17, false);
        i7Var.f16515b = eCPrivateKey;
        this.f16777b = i7Var;
        this.f16779d = bArr;
        this.f16778c = str;
        this.f16780e = sfVar;
        this.f16781f = s6Var;
        this.f16782g = bArr2;
    }

    public static rf b(d6 d6Var) throws NoSuchAlgorithmException {
        n nVar = qf.f16757a;
        j6 j6Var = d6Var.Y;
        tf tfVar = (tf) nVar.c(j6Var.Y.f16277a);
        byte[] bArrE = g3.E((BigInteger) d6Var.Z.f16515b);
        ECPrivateKey eCPrivateKey = (ECPrivateKey) ((KeyFactory) uf.f16884f.f16885a.a("EC")).generatePrivate(new ECPrivateKeySpec(g3.v(bArrE), b8.B(tfVar)));
        byte[] bArrB = new byte[0];
        c6 c6Var = j6Var.Y;
        d dVar = c6Var.f16282f;
        if (dVar != null) {
            bArrB = dVar.b();
        }
        return new rf(eCPrivateKey, bArrB, qf.b(c6Var.f16278b), (sf) qf.f16758b.c(c6Var.f16279c), g3.r(c6Var), ((r6) d6Var.B0()).B0().b());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    /* JADX WARN: Code duplicated, block: B:17:0x008a  */
    /* JADX WARN: Code duplicated, block: B:19:0x008f  */
    /* JADX WARN: Code duplicated, block: B:20:0x009e  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cb A[LOOP:0: B:22:0x00b8->B:24:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d4 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.d3
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i4;
        int i10;
        s6 s6Var;
        int iZza;
        byte[] bArrJ;
        String str;
        Mac mac;
        byte[] bArr3;
        byte[] bArr4;
        byte[] bArrDoFinal;
        int length;
        byte[] bArr5 = this.f16782g;
        if (!y8.b(bArr5, bArr)) {
            throw new GeneralSecurityException("Invalid ciphertext (output prefix mismatch)");
        }
        int length2 = bArr5.length;
        int iE = b8.e(this.f16776a.getParams().getCurve());
        sf sfVar = this.f16780e;
        int iOrdinal = sfVar.ordinal();
        int i11 = 1;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new GeneralSecurityException("unknown EC point format");
                }
                i4 = iE * 2;
            }
            i10 = i4 + length2;
            if (bArr.length >= i10) {
                throw new GeneralSecurityException("ciphertext too short");
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length2, i10);
            s6Var = this.f16781f;
            iZza = s6Var.zza();
            ECPrivateKey eCPrivateKey = (ECPrivateKey) this.f16777b.f16515b;
            ECParameterSpec params = eCPrivateKey.getParams();
            bArrJ = g3.J(bArrCopyOfRange, b8.P(eCPrivateKey, (ECPublicKey) ((KeyFactory) uf.f16884f.f16885a.a("EC")).generatePublic(new ECPublicKeySpec(b8.C(params.getCurve(), sfVar, bArrCopyOfRange), params))));
            wf wfVar = uf.f16881c.f16885a;
            str = this.f16778c;
            mac = (Mac) wfVar.a(str);
            if (iZza <= mac.getMacLength() * 255) {
                throw new GeneralSecurityException("size too large");
            }
            bArr3 = this.f16779d;
            if (bArr3.length == 0) {
                mac.init(new SecretKeySpec(new byte[mac.getMacLength()], str));
            } else {
                mac.init(new SecretKeySpec(bArr3, str));
            }
            bArr4 = new byte[iZza];
            mac.init(new SecretKeySpec(mac.doFinal(bArrJ), str));
            bArrDoFinal = new byte[0];
            length = 0;
            while (true) {
                mac.update(bArrDoFinal);
                mac.update((byte[]) null);
                mac.update((byte) i11);
                bArrDoFinal = mac.doFinal();
                if (bArrDoFinal.length + length < iZza) {
                    System.arraycopy(bArrDoFinal, 0, bArr4, length, iZza - length);
                    return s6Var.d(i10, bArr4, bArr);
                }
                System.arraycopy(bArrDoFinal, 0, bArr4, length, bArrDoFinal.length);
                length += bArrDoFinal.length;
                i11++;
            }
        } else {
            iE *= 2;
        }
        i4 = iE + 1;
        i10 = i4 + length2;
        if (bArr.length >= i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, length2, i10);
        s6Var = this.f16781f;
        iZza = s6Var.zza();
        ECPrivateKey eCPrivateKey2 = (ECPrivateKey) this.f16777b.f16515b;
        ECParameterSpec params2 = eCPrivateKey2.getParams();
        bArrJ = g3.J(bArrCopyOfRange2, b8.P(eCPrivateKey2, (ECPublicKey) ((KeyFactory) uf.f16884f.f16885a.a("EC")).generatePublic(new ECPublicKeySpec(b8.C(params2.getCurve(), sfVar, bArrCopyOfRange2), params2))));
        wf wfVar2 = uf.f16881c.f16885a;
        str = this.f16778c;
        mac = (Mac) wfVar2.a(str);
        if (iZza <= mac.getMacLength() * 255) {
            throw new GeneralSecurityException("size too large");
        }
        bArr3 = this.f16779d;
        if (bArr3.length == 0) {
            mac.init(new SecretKeySpec(new byte[mac.getMacLength()], str));
        } else {
            mac.init(new SecretKeySpec(bArr3, str));
        }
        bArr4 = new byte[iZza];
        mac.init(new SecretKeySpec(mac.doFinal(bArrJ), str));
        bArrDoFinal = new byte[0];
        length = 0;
        while (true) {
            mac.update(bArrDoFinal);
            mac.update((byte[]) null);
            mac.update((byte) i11);
            bArrDoFinal = mac.doFinal();
            if (bArrDoFinal.length + length < iZza) {
                System.arraycopy(bArrDoFinal, 0, bArr4, length, iZza - length);
                return s6Var.d(i10, bArr4, bArr);
            }
            System.arraycopy(bArrDoFinal, 0, bArr4, length, bArrDoFinal.length);
            length += bArrDoFinal.length;
            i11++;
        }
    }
}
