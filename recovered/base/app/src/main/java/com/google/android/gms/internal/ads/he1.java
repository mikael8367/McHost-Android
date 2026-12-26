package com.google.android.gms.internal.ads;

import android.os.Build;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class he1 implements ze1, sf1, qf1, bf1, xf1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ he1 f8620b = new he1(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ he1 f8621c = new he1(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ he1 f8622d = new he1(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ he1 f8623e = new he1(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ he1 f8624f = new he1(4);
    public static final /* synthetic */ he1 C = new he1(5);
    public static final /* synthetic */ he1 D = new he1(6);
    public static final /* synthetic */ he1 E = new he1(7);
    public static final /* synthetic */ he1 F = new he1(8);
    public static final /* synthetic */ he1 G = new he1(9);
    public static final /* synthetic */ he1 H = new he1(10);
    public static final /* synthetic */ he1 I = new he1(11);
    public static final /* synthetic */ he1 J = new he1(12);
    public static final /* synthetic */ he1 K = new he1(13);
    public static final /* synthetic */ he1 L = new he1(14);
    public static final /* synthetic */ he1 M = new he1(15);
    public static final /* synthetic */ he1 N = new he1(16);
    public static final /* synthetic */ he1 O = new he1(17);
    public static final /* synthetic */ he1 P = new he1(18);
    public static final /* synthetic */ he1 Q = new he1(19);
    public static final /* synthetic */ he1 R = new he1(20);
    public static final /* synthetic */ he1 S = new he1(21);
    public static final /* synthetic */ he1 T = new he1(23);
    public static final /* synthetic */ he1 U = new he1(24);
    public static final /* synthetic */ he1 V = new he1(25);
    public static final /* synthetic */ he1 W = new he1(26);
    public static final /* synthetic */ he1 X = new he1(27);
    public static final /* synthetic */ he1 Y = new he1(28);
    public static final /* synthetic */ he1 Z = new he1(29);

    public /* synthetic */ he1(int i4) {
        this.f8625a = i4;
    }

    @Override // com.google.android.gms.internal.ads.bf1
    public n8 a(tt ttVar) {
        switch (this.f8625a) {
            case 3:
                od1 od1Var = (od1) ttVar;
                rf1 rf1Var = ke1.f9808a;
                al1 al1VarC = bl1.C();
                byte[] bArrB = ((pn1) od1Var.O.f11737b).b();
                oo1 oo1VarT = qo1.t(bArrB, 0, bArrB.length);
                al1VarC.c();
                ((bl1) al1VarC.f6964b).D(oo1VarT);
                return n8.b("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", ((bl1) al1VarC.e()).a(), vb1.f13846d, ke1.a(od1Var.N.f12030a), od1Var.Q);
            case 7:
                n8 n8Var = ((ff1) ttVar).N;
                Object obj = n8Var.f10803d;
                return n8Var;
            case 15:
                gg1 gg1Var = (gg1) ttVar;
                rf1 rf1Var2 = ug1.f13586a;
                dh1 dh1VarD = eh1.D();
                ig1 ig1Var = gg1Var.N;
                hh1 hh1VarA = ih1.A();
                int i4 = ig1Var.f9057b;
                hh1VarA.c();
                ((ih1) hh1VarA.f6964b).C(i4);
                ih1 ih1Var = (ih1) hh1VarA.e();
                dh1VarD.c();
                ((eh1) dh1VarD.f6964b).F(ih1Var);
                byte[] bArrB2 = ((pn1) gg1Var.O.f11737b).b();
                oo1 oo1VarT2 = qo1.t(bArrB2, 0, bArrB2.length);
                dh1VarD.c();
                ((eh1) dh1VarD.f6964b).E(oo1VarT2);
                return n8.b("type.googleapis.com/google.crypto.tink.AesCmacKey", ((eh1) dh1VarD.e()).a(), vb1.f13846d, ug1.a(gg1Var.N.f9058c), gg1Var.Q);
            default:
                lg1 lg1Var = (lg1) ttVar;
                u50 u50Var = wg1.f14205a;
                yi1 yi1VarD = aj1.D();
                og1 og1Var = lg1Var.N;
                dj1 dj1VarB = ej1.B();
                int i10 = og1Var.f11322b;
                dj1VarB.c();
                ((ej1) dj1VarB.f6964b).E(i10);
                xi1 xi1Var = (xi1) wg1.f14205a.v(og1Var.f11324d);
                dj1VarB.c();
                ((ej1) dj1VarB.f6964b).D(xi1Var);
                ej1 ej1Var = (ej1) dj1VarB.e();
                yi1VarD.c();
                ((aj1) yi1VarD.f6964b).F(ej1Var);
                byte[] bArrB3 = ((pn1) lg1Var.O.f11737b).b();
                oo1 oo1VarT3 = qo1.t(bArrB3, 0, bArrB3.length);
                yi1VarD.c();
                ((aj1) yi1VarD.f6964b).G(oo1VarT3);
                return n8.b("type.googleapis.com/google.crypto.tink.HmacKey", ((aj1) yi1VarD.e()).a(), vb1.f13846d, wg1.a(lg1Var.N.f11323c), lg1Var.Q);
        }
    }

    @Override // com.google.android.gms.internal.ads.ze1
    public tt b(n8 n8Var) throws GeneralSecurityException {
        ob1 ob1Var;
        switch (this.f8625a) {
            case 0:
                rf1 rf1Var = ie1.f9030a;
                if (!((String) n8Var.f10801b).equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
                }
                try {
                    qo1 qo1Var = (qo1) n8Var.f10802c;
                    yo1 yo1Var = yo1.f15347a;
                    int i4 = jo1.f9456a;
                    uk1 uk1VarC = uk1.C(qo1Var, yo1.f15348b);
                    if (uk1VarC.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    if (uk1VarC.B().f() != 32) {
                        throw new GeneralSecurityException("Only 32 byte key size is accepted");
                    }
                    wb1 wb1Var = (wb1) n8Var.f10804e;
                    if (wb1Var == wb1.f14154d) {
                        ob1Var = ob1.f11279l;
                    } else {
                        if (wb1Var != wb1.f14156f) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(wb1Var.f14158b));
                        }
                        ob1Var = ob1.f11280m;
                    }
                    return ld1.I(nd1.b(ob1Var, uk1VarC.A().z()), new ps0(pn1.a(uk1VarC.B().a()), 9), (Integer) n8Var.f10805f);
                } catch (qp1 unused) {
                    throw new GeneralSecurityException("Parsing XAesGcmKey failed");
                }
            case 4:
                rf1 rf1Var2 = ke1.f9808a;
                if (!((String) n8Var.f10801b).equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
                }
                try {
                    qo1 qo1Var2 = (qo1) n8Var.f10802c;
                    yo1 yo1Var2 = yo1.f15347a;
                    int i10 = jo1.f9456a;
                    bl1 bl1VarB = bl1.B(qo1Var2, yo1.f15348b);
                    if (bl1VarB.z() == 0) {
                        return od1.I(ke1.b((wb1) n8Var.f10804e), new ps0(pn1.a(bl1VarB.A().a()), 9), (Integer) n8Var.f10805f);
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (qp1 unused2) {
                    throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
                }
            case 16:
                rf1 rf1Var3 = ug1.f13586a;
                if (!((String) n8Var.f10801b).equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
                }
                try {
                    qo1 qo1Var3 = (qo1) n8Var.f10802c;
                    yo1 yo1Var3 = yo1.f15347a;
                    int i11 = jo1.f9456a;
                    eh1 eh1VarC = eh1.C(qo1Var3, yo1.f15348b);
                    if (eh1VarC.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    ju0 ju0Var = new ju0(10);
                    ju0Var.d(eh1VarC.A().f());
                    ju0Var.g(eh1VarC.B().z());
                    ju0Var.f9496d = ug1.b((wb1) n8Var.f10804e);
                    ig1 ig1VarN = ju0Var.n();
                    ju0 ju0Var2 = new ju0(9, false);
                    ju0Var2.f9494b = ig1VarN;
                    ju0Var2.f9495c = new ps0(pn1.a(eh1VarC.A().a()), 9);
                    ju0Var2.f9496d = (Integer) n8Var.f10805f;
                    return ju0Var2.m();
                } catch (qp1 | IllegalArgumentException unused3) {
                    throw new GeneralSecurityException("Parsing AesCmacKey failed");
                }
            default:
                u50 u50Var = wg1.f14205a;
                if (!((String) n8Var.f10801b).equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
                }
                try {
                    qo1 qo1Var4 = (qo1) n8Var.f10802c;
                    yo1 yo1Var4 = yo1.f15347a;
                    int i12 = jo1.f9456a;
                    aj1 aj1VarC = aj1.C(qo1Var4, yo1.f15348b);
                    if (aj1VarC.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    qc1 qc1Var = new qc1(3);
                    qc1Var.a(aj1VarC.B().f());
                    qc1Var.c(aj1VarC.A().A());
                    qc1Var.f11991d = (ng1) wg1.f14205a.A(aj1VarC.A().z());
                    qc1Var.f11992e = wg1.b((wb1) n8Var.f10804e);
                    og1 og1VarG = qc1Var.g();
                    ju0 ju0Var3 = new ju0(11, false);
                    ju0Var3.f9494b = og1VarG;
                    ju0Var3.f9495c = new ps0(pn1.a(aj1VarC.B().a()), 9);
                    ju0Var3.f9496d = (Integer) n8Var.f10805f;
                    return ju0Var3.o();
                } catch (qp1 | IllegalArgumentException unused4) {
                    throw new GeneralSecurityException("Parsing HmacKey failed");
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.sf1
    public ju0 c(ub1 ub1Var) {
        switch (this.f8625a) {
            case 1:
                nd1 nd1Var = (nd1) ub1Var;
                rf1 rf1Var = ie1.f9030a;
                wb1 wb1VarA = ie1.a(nd1Var.f10868a);
                vk1 vk1VarC = wk1.C();
                xk1 xk1VarA = zk1.A();
                int i4 = nd1Var.f10869b;
                xk1VarA.c();
                ((zk1) xk1VarA.f6964b).C(i4);
                zk1 zk1Var = (zk1) xk1VarA.e();
                vk1VarC.c();
                ((wk1) vk1VarC.f6964b).D(zk1Var);
                return ju0.c(wb1VarA, ((wk1) vk1VarC.e()).a(), "type.googleapis.com/google.crypto.tink.XAesGcmKey");
            case 5:
                rf1 rf1Var2 = ke1.f9808a;
                return ju0.c(ke1.a(((qd1) ub1Var).f12030a), cl1.B().a(), "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
            case 8:
                return ((gf1) ub1Var).f8268a;
            case 17:
                ig1 ig1Var = (ig1) ub1Var;
                rf1 rf1Var3 = ug1.f13586a;
                wb1 wb1VarA2 = ug1.a(ig1Var.f9058c);
                fh1 fh1VarC = gh1.C();
                hh1 hh1VarA = ih1.A();
                int i10 = ig1Var.f9057b;
                hh1VarA.c();
                ((ih1) hh1VarA.f6964b).C(i10);
                ih1 ih1Var = (ih1) hh1VarA.e();
                fh1VarC.c();
                ((gh1) fh1VarC.f6964b).E(ih1Var);
                int i11 = ig1Var.f9056a;
                fh1VarC.c();
                ((gh1) fh1VarC.f6964b).D(i11);
                return ju0.c(wb1VarA2, ((gh1) fh1VarC.e()).a(), "type.googleapis.com/google.crypto.tink.AesCmacKey");
            default:
                og1 og1Var = (og1) ub1Var;
                u50 u50Var = wg1.f14205a;
                wb1 wb1VarA3 = wg1.a(og1Var.f11323c);
                bj1 bj1VarD = cj1.D();
                dj1 dj1VarB = ej1.B();
                int i12 = og1Var.f11322b;
                dj1VarB.c();
                ((ej1) dj1VarB.f6964b).E(i12);
                xi1 xi1Var = (xi1) wg1.f14205a.v(og1Var.f11324d);
                dj1VarB.c();
                ((ej1) dj1VarB.f6964b).D(xi1Var);
                ej1 ej1Var = (ej1) dj1VarB.e();
                bj1VarD.c();
                ((cj1) bj1VarD.f6964b).F(ej1Var);
                int i13 = og1Var.f11321a;
                bj1VarD.c();
                ((cj1) bj1VarD.f6964b).G(i13);
                return ju0.c(wb1VarA3, ((cj1) bj1VarD.e()).a(), "type.googleapis.com/google.crypto.tink.HmacKey");
        }
    }

    @Override // com.google.android.gms.internal.ads.qf1
    public ub1 e(ju0 ju0Var) throws GeneralSecurityException {
        switch (this.f8625a) {
            case 2:
                rf1 rf1Var = ke1.f9808a;
                String str = (String) ju0Var.f9494b;
                if (!str.equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
                }
                try {
                    qo1 qo1Var = (qo1) ju0Var.f9495c;
                    yo1 yo1Var = yo1.f15347a;
                    int i4 = jo1.f9456a;
                    if (cl1.A(qo1Var, yo1.f15348b).z() == 0) {
                        return new qd1(ke1.b((wb1) ju0Var.f9496d));
                    }
                    throw new GeneralSecurityException("Only version 0 parameters are accepted");
                } catch (qp1 e10) {
                    throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e10);
                }
            case 14:
                rf1 rf1Var2 = ug1.f13586a;
                String str2 = (String) ju0Var.f9494b;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: ".concat(String.valueOf(str2)));
                }
                try {
                    qo1 qo1Var2 = (qo1) ju0Var.f9495c;
                    yo1 yo1Var2 = yo1.f15347a;
                    int i10 = jo1.f9456a;
                    gh1 gh1VarB = gh1.B(qo1Var2, yo1.f15348b);
                    ju0 ju0Var2 = new ju0(10);
                    ju0Var2.d(gh1VarB.z());
                    ju0Var2.g(gh1VarB.A().z());
                    ju0Var2.f9496d = ug1.b((wb1) ju0Var.f9496d);
                    return ju0Var2.n();
                } catch (qp1 e11) {
                    throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e11);
                }
            default:
                u50 u50Var = wg1.f14205a;
                String str3 = (String) ju0Var.f9494b;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseParameters: ".concat(String.valueOf(str3)));
                }
                try {
                    qo1 qo1Var3 = (qo1) ju0Var.f9495c;
                    yo1 yo1Var3 = yo1.f15347a;
                    int i11 = jo1.f9456a;
                    cj1 cj1VarC = cj1.C(qo1Var3, yo1.f15348b);
                    if (cj1VarC.B() != 0) {
                        int iB = cj1VarC.B();
                        throw new GeneralSecurityException(s.f0.m(iB, "Parsing HmacParameters failed: unknown Version ", new StringBuilder(String.valueOf(iB).length() + 47)));
                    }
                    qc1 qc1Var = new qc1(3);
                    qc1Var.a(cj1VarC.A());
                    qc1Var.c(cj1VarC.z().A());
                    qc1Var.f11991d = (ng1) wg1.f14205a.A(cj1VarC.z().z());
                    qc1Var.f11992e = wg1.b((wb1) ju0Var.f9496d);
                    return qc1Var.g();
                } catch (qp1 e12) {
                    throw new GeneralSecurityException("Parsing HmacParameters failed: ", e12);
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.xf1, com.google.android.gms.internal.ads.bf1
    public Object a(tt ttVar) throws GeneralSecurityException {
        KeyFactory keyFactory;
        KeyFactory keyFactory2;
        KeyFactory keyFactory3;
        ac1 ac1VarB;
        switch (this.f8625a) {
            case 9:
                gg1 gg1Var = (gg1) ttVar;
                wf1 wf1Var = hg1.f8653a;
                if (gg1Var.N.f9056a == 32) {
                    if (bp1.t(1)) {
                        Provider providerJ = r41.j();
                        if (providerJ != null) {
                            try {
                                return vg1.a(gg1Var, providerJ);
                            } catch (GeneralSecurityException unused) {
                            }
                        }
                        return new vg1();
                    }
                    throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode.");
                }
                throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
            case 10:
                gg1 gg1Var2 = (gg1) ttVar;
                wf1 wf1Var2 = hg1.f8653a;
                if (gg1Var2.N.f9056a == 32) {
                    return new jn1(gg1Var2);
                }
                throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
            case 11:
                vg1 vg1Var = new vg1();
                if (bp1.t(2)) {
                    return vg1Var;
                }
                throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
            case 12:
                return new jn1((lg1) ttVar);
            case 13:
                ff1 ff1Var = (ff1) ttVar;
                n8 n8Var = ff1Var.N;
                if (!((vb1) n8Var.f10803d).equals(vb1.f13846d)) {
                    ((vb1) n8Var.f10803d).getClass();
                }
                wb1 wb1Var = (wb1) n8Var.f10804e;
                r41.I(wb1Var);
                r41.g(wb1Var, (Integer) ff1Var.N.f10805f).b();
                return new xg1();
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            default:
                sl1 sl1Var = (sl1) ttVar;
                int i4 = fg1.f8007a;
                if (Objects.equals(System.getProperty("java.vendor"), "The Android Project")) {
                    (!Objects.equals(System.getProperty("java.vendor"), "The Android Project") ? null : Integer.valueOf(Build.VERSION.SDK_INT)).getClass();
                }
                Provider providerJ2 = r41.j();
                if (providerJ2 != null) {
                    keyFactory3 = KeyFactory.getInstance("RSA", providerJ2);
                } else {
                    keyFactory3 = (KeyFactory) dn1.f7345g.f7346a.zza("RSA");
                }
                tl1 tl1Var = sl1Var.N;
                BigInteger bigInteger = tl1Var.O;
                rl1 rl1Var = tl1Var.N;
                RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyFactory3.generatePrivate(new RSAPrivateCrtKeySpec(bigInteger, rl1Var.f12442b, (BigInteger) sl1Var.O.f13270b, (BigInteger) sl1Var.P.f13270b, (BigInteger) sl1Var.Q.f13270b, (BigInteger) sl1Var.R.f13270b, (BigInteger) sl1Var.S.f13270b, (BigInteger) sl1Var.T.f13270b));
                if (providerJ2 != null) {
                    ac1VarB = pm1.c(tl1Var, providerJ2);
                } else {
                    ac1VarB = kn1.b(tl1Var);
                }
                om1 om1Var = new om1(rSAPrivateCrtKey, rl1Var.f12444d, tl1Var.P.b(), rl1Var.f12443c.equals(ob1.f11286s) ? om1.f11366h : om1.f11365g, ac1VarB, providerJ2);
                String str = om1Var.f11369b;
                Provider provider = om1Var.f11373f;
                Signature signature = provider != null ? Signature.getInstance(str, provider) : (Signature) dn1.f7342d.f7346a.zza(str);
                signature.initSign(om1Var.f11368a);
                byte[] bArr = om1.f11367i;
                signature.update(bArr);
                byte[] bArr2 = om1Var.f11371d;
                if (bArr2.length > 0) {
                    signature.update(bArr2);
                }
                byte[] bArrSign = signature.sign();
                byte[] bArr3 = om1Var.f11370c;
                if (bArr3.length > 0) {
                    bArrSign = xm1.d(bArr3, bArrSign);
                }
                try {
                    om1Var.f11372e.a(bArrSign, bArr);
                    return om1Var;
                } catch (GeneralSecurityException e10) {
                    throw new IllegalStateException("RSA signature computation error", e10);
                }
            case 23:
                fl1 fl1Var = (fl1) ttVar;
                Provider providerJ3 = r41.j();
                gn1 gn1Var = (gn1) im1.f9088i.v(fl1Var.N.N.f7668c);
                u50 u50Var = im1.j;
                gl1 gl1Var = fl1Var.N;
                ECPrivateKeySpec eCPrivateKeySpec = new ECPrivateKeySpec((BigInteger) fl1Var.O.f13270b, an1.d((ym1) im1.f9089k.v(gl1Var.N.f7667b)));
                if (providerJ3 != null) {
                    keyFactory = KeyFactory.getInstance("EC", providerJ3);
                } else {
                    keyFactory = (KeyFactory) dn1.f7345g.f7346a.zza("EC");
                }
                gl1Var.P.b();
                km1 km1Var = new km1();
                if (bp1.t(2)) {
                    on1.c(gn1Var);
                    gn1Var.toString().concat("withECDSA");
                    return km1Var;
                }
                throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
            case 24:
                gl1 gl1Var2 = (gl1) ttVar;
                byte[] bArr4 = im1.f9086g;
                Provider providerJ4 = r41.j();
                u50 u50Var2 = im1.f9089k;
                el1 el1Var = gl1Var2.N;
                ECPublicKeySpec eCPublicKeySpec = new ECPublicKeySpec(gl1Var2.O, an1.d((ym1) u50Var2.v(el1Var.f7667b)));
                if (providerJ4 != null) {
                    keyFactory2 = KeyFactory.getInstance("EC", providerJ4);
                } else {
                    keyFactory2 = (KeyFactory) dn1.f7345g.f7346a.zza("EC");
                }
                return new im1((ECPublicKey) keyFactory2.generatePublic(eCPublicKeySpec), (gn1) im1.f9088i.v(el1Var.f7668c), (zm1) im1.j.v(el1Var.f7666a), gl1Var2.P.b(), el1Var.f7669d.equals(wb1.T) ? im1.f9087h : im1.f9086g, providerJ4);
            case 25:
                jl1 jl1Var = (jl1) ttVar;
                if (bp1.t(1)) {
                    try {
                        return km1.a(jl1Var);
                    } catch (GeneralSecurityException unused2) {
                        ps0 ps0Var = jl1Var.O;
                        ll1 ll1Var = jl1Var.N;
                        byte[] bArrB = ((pn1) ps0Var.f11737b).b();
                        ll1Var.P.b();
                        km1 km1Var2 = new km1();
                        if (bp1.t(1)) {
                            if (bArrB.length == 32) {
                                hf1.l(hf1.q(bArrB));
                                return km1Var2;
                            }
                            throw new IllegalArgumentException("Given private key's length is not 32");
                        }
                        throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
                    }
                }
                throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
            case 26:
                ll1 ll1Var2 = (ll1) ttVar;
                if (bp1.t(1)) {
                    try {
                        return lm1.b(ll1Var2);
                    } catch (GeneralSecurityException unused3) {
                        return new mm1(ll1Var2.O.b(), ll1Var2.P.b(), ll1Var2.N.f9079a.equals(mc1.O) ? new byte[]{0} : new byte[0]);
                    }
                }
                throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
            case 27:
                n8 n8Var2 = ((ff1) ttVar).N;
                Object obj = n8Var2.f10803d;
                r41.g((wb1) n8Var2.f10804e, (Integer) n8Var2.f10805f).b();
                return new km1();
            case 28:
                n8 n8Var3 = ((ff1) ttVar).N;
                Object obj2 = n8Var3.f10803d;
                ac1 ac1Var = (ac1) xe1.f14558d.b(ac1.class, (String) n8Var3.f10801b).a((qo1) n8Var3.f10802c);
                wb1 wb1Var2 = (wb1) n8Var3.f10804e;
                return new mm1(ac1Var, r41.g(wb1Var2, (Integer) n8Var3.f10805f).b(), wb1Var2.equals(wb1.f14155e) ? new byte[]{0} : new byte[0]);
        }
    }
}
