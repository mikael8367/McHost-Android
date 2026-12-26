package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.Arrays;
import we.d;
import we.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16971a;

    public /* synthetic */ y3(int i4) {
        this.f16971a = i4;
    }

    public final g3 a(l3 l3Var, Integer num) throws GeneralSecurityException {
        ECParameterSpec eCParameterSpec;
        tf tfVar;
        byte[] bArr;
        d dVarA;
        i7 i7Var;
        switch (this.f16971a) {
            case 0:
                a4 a4Var = (a4) l3Var;
                int i4 = a4Var.f16194a;
                if (i4 != 16 && i4 != 32) {
                    throw new GeneralSecurityException("AES key size must be 16 or 32 bytes");
                }
                m mVar = new m();
                mVar.f35032b = null;
                mVar.f35033c = null;
                mVar.f35031a = a4Var;
                mVar.f35034d = num;
                mVar.f35032b = i7.m(i4);
                mVar.f35033c = i7.m(a4Var.f16195b);
                return mVar.u();
            case 1:
                d4 d4Var = (d4) l3Var;
                int i10 = d4Var.f16305a;
                if (i10 == 24) {
                    throw new GeneralSecurityException("192 bit AES EAX Parameters are not valid");
                }
                v6 v6Var = new v6(8);
                v6Var.f16904c = null;
                v6Var.f16903b = d4Var;
                v6Var.f16905d = num;
                v6Var.f16904c = i7.m(i10);
                return v6Var.a();
            case 2:
                g4 g4Var = (g4) l3Var;
                int i11 = g4Var.f16450a;
                if (i11 == 24) {
                    throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
                }
                v6 v6Var2 = new v6(9);
                v6Var2.f16904c = null;
                v6Var2.f16903b = g4Var;
                v6Var2.f16905d = num;
                v6Var2.f16904c = i7.m(i11);
                return v6Var2.b();
            case 3:
                j4 j4Var = (j4) l3Var;
                v6 v6Var3 = new v6(10);
                v6Var3.f16904c = null;
                v6Var3.f16903b = j4Var;
                v6Var3.f16905d = num;
                v6Var3.f16904c = i7.m(j4Var.f16535a);
                return v6Var3.c();
            case 4:
                return k4.C0(((m4) l3Var).f16648a, i7.m(32), num);
            case 5:
                return r4.C0((q4) l3Var, num);
            case 6:
                return t4.C0((s4) l3Var, num);
            case 7:
                return w4.C0((x4) l3Var, i7.m(32), num);
            case 8:
                return y4.C0(((a5) l3Var).f16200a, i7.m(32), num);
            case 9:
                t5 t5Var = (t5) l3Var;
                s5.a(t5Var);
                v6 v6Var4 = new v6(11);
                v6Var4.f16904c = null;
                v6Var4.f16903b = t5Var;
                v6Var4.f16905d = num;
                v6Var4.f16904c = i7.m(t5Var.f16829a);
                return v6Var4.d();
            case 10:
                c6 c6Var = (c6) l3Var;
                a6 a6Var = c6Var.f16277a;
                if (a6Var == a6.f16201b) {
                    eCParameterSpec = p7.f16720a;
                } else if (a6Var == a6.f16202c) {
                    eCParameterSpec = p7.f16721b;
                } else {
                    if (a6Var != a6.f16203d) {
                        throw new GeneralSecurityException("Unsupported curve type: ".concat(String.valueOf(a6Var)));
                    }
                    eCParameterSpec = p7.f16722c;
                }
                KeyPair keyPairZ = b8.z(eCParameterSpec);
                return d6.E0(j6.E0(c6Var, ((ECPublicKey) keyPairZ.getPublic()).getW(), num), new i7(((ECPrivateKey) keyPairZ.getPrivate()).getS(), 2));
            case 11:
                i6 i6Var = (i6) l3Var;
                h6 h6Var = i6Var.f16507a;
                if (h6Var.equals(h6.f16476g)) {
                    byte[] bArrD = g3.D();
                    i7Var = new i7(d.a(bArrD), 3);
                    dVarA = d.a(g3.G(bArrD));
                } else {
                    h6 h6Var2 = h6.f16473d;
                    boolean zEquals = h6Var.equals(h6Var2);
                    h6 h6Var3 = h6.f16475f;
                    h6 h6Var4 = h6.f16474e;
                    if (!zEquals && !h6Var.equals(h6Var4) && !h6Var.equals(h6Var3)) {
                        if (!h6Var.equals(h6.f16477h)) {
                            throw new GeneralSecurityException("Unknown KEM ID");
                        }
                        Provider providerA = b8.A();
                        if (providerA == null) {
                            throw new GeneralSecurityException("Can't generate X-Wing key as Conscrypt is not available");
                        }
                        try {
                            if (KeyFactory.getInstance("XWING", providerA).getKeySpec(KeyPairGenerator.getInstance("XWING", providerA).generateKeyPair().getPublic(), a7.class) == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        } catch (Exception e10) {
                            throw new GeneralSecurityException("Can't generate X-Wing key", e10);
                        }
                    }
                    byte[] bArr2 = d7.f16311a;
                    if (h6Var == h6Var2) {
                        tfVar = tf.f16847a;
                    } else if (h6Var == h6Var4) {
                        tfVar = tf.f16848b;
                    } else {
                        if (h6Var != h6Var3) {
                            throw new GeneralSecurityException("Unrecognized NIST HPKE KEM identifier");
                        }
                        tfVar = tf.f16849c;
                    }
                    KeyPair keyPairZ2 = b8.z(b8.B(tfVar));
                    ECPoint w9 = ((ECPublicKey) keyPairZ2.getPublic()).getW();
                    EllipticCurve curve = b8.B(tfVar).getCurve();
                    p7.g(w9, curve);
                    int iE = b8.e(curve);
                    sf sfVar = sf.f16817a;
                    int iOrdinal = sfVar.ordinal();
                    if (iOrdinal == 0) {
                        int i12 = (iE * 2) + 1;
                        bArr = new byte[i12];
                        byte[] bArrE = g3.E(w9.getAffineX());
                        byte[] bArrE2 = g3.E(w9.getAffineY());
                        System.arraycopy(bArrE2, 0, bArr, i12 - bArrE2.length, bArrE2.length);
                        System.arraycopy(bArrE, 0, bArr, (iE + 1) - bArrE.length, bArrE.length);
                        bArr[0] = 4;
                    } else if (iOrdinal == 1) {
                        int i13 = iE + 1;
                        bArr = new byte[i13];
                        byte[] bArrE3 = g3.E(w9.getAffineX());
                        System.arraycopy(bArrE3, 0, bArr, i13 - bArrE3.length, bArrE3.length);
                        bArr[0] = (byte) (w9.getAffineY().testBit(0) ? 3 : 2);
                    } else {
                        if (iOrdinal != 2) {
                            throw new GeneralSecurityException("invalid format:".concat(String.valueOf(sfVar)));
                        }
                        int i14 = iE * 2;
                        bArr = new byte[i14];
                        byte[] bArrE4 = g3.E(w9.getAffineX());
                        if (bArrE4.length > iE) {
                            bArrE4 = Arrays.copyOfRange(bArrE4, bArrE4.length - iE, bArrE4.length);
                        }
                        byte[] bArrE5 = g3.E(w9.getAffineY());
                        if (bArrE5.length > iE) {
                            bArrE5 = Arrays.copyOfRange(bArrE5, bArrE5.length - iE, bArrE5.length);
                        }
                        System.arraycopy(bArrE5, 0, bArr, i14 - bArrE5.length, bArrE5.length);
                        System.arraycopy(bArrE4, 0, bArr, iE - bArrE4.length, bArrE4.length);
                    }
                    dVarA = d.a(bArr);
                    i7Var = new i7(d.a(g3.F(((ECPrivateKey) keyPairZ2.getPrivate()).getS(), d7.c(h6Var))), 3);
                }
                return k6.C0(m6.C0(i6Var, dVarA, num), i7Var);
            case 12:
                v6 v6Var5 = ((c8) l3Var).f16285a;
                s7 s7Var = s7.f16812d;
                String str = (String) v6Var5.f16904c;
                x7 x7VarE = s7Var.e(str);
                if (!((Boolean) s7Var.f16814b.get(str)).booleanValue()) {
                    throw new GeneralSecurityException("Creating new keys is not allowed.");
                }
                v6 v6VarE = v6.e((f1) v6Var5.f16903b, m3.f16644e, x7VarE.f16951a);
                g8 g8Var = g8.f16459b;
                g3 g3VarA = d8.f16325b.a(g8Var.a(v6VarE), null);
                p3 p3Var = p3.f16713d;
                d dVarB = ((w8) g8Var.f16460a.get()).b(g3VarA);
                sd sdVarS = td.s();
                String str2 = (String) dVarB.f34990b;
                sdVarS.f();
                td.v((td) sdVarS.f16798b, str2);
                f1 f1Var = (f1) dVarB.f34991c;
                sdVarS.f();
                td.u((td) sdVarS.f16798b, f1Var);
                int iA = b8.a((e3) dVarB.f34992d);
                sdVarS.f();
                td.t((td) sdVarS.f16798b, iA);
                td tdVar = (td) sdVarS.d();
                return new z7(d.t(tdVar.z(), tdVar.y(), b8.k(tdVar.w()), (m3) v6Var5.f16905d, num), p3Var);
            case 13:
                a9 a9Var = (a9) l3Var;
                int i15 = a9Var.f16206a;
                if (i15 != 32) {
                    throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
                }
                v6 v6Var6 = new v6(12);
                v6Var6.f16904c = null;
                v6Var6.f16905d = null;
                v6Var6.f16903b = a9Var;
                v6Var6.f16904c = i7.m(i15);
                v6Var6.f16905d = num;
                return v6Var6.g();
            default:
                e9 e9Var = (e9) l3Var;
                v6 v6Var7 = new v6(14);
                v6Var7.f16904c = null;
                v6Var7.f16905d = null;
                v6Var7.f16903b = e9Var;
                v6Var7.f16904c = i7.m(e9Var.f16398a);
                v6Var7.f16905d = num;
                return v6Var7.i();
        }
    }
}
