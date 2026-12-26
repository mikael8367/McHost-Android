package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.ECPoint;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPublicKeySpec;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ul1 implements xf1, qf1, bf1, ze1, sf1, fn1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ ul1 f13619b = new ul1(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ ul1 f13620c = new ul1(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ ul1 f13621d = new ul1(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ ul1 f13622e = new ul1(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ ul1 f13623f = new ul1(4);
    public static final /* synthetic */ ul1 C = new ul1(5);
    public static final /* synthetic */ ul1 D = new ul1(6);
    public static final /* synthetic */ ul1 E = new ul1(7);
    public static final /* synthetic */ ul1 F = new ul1(8);
    public static final /* synthetic */ ul1 G = new ul1(9);
    public static final /* synthetic */ ul1 H = new ul1(10);
    public static final /* synthetic */ ul1 I = new ul1(11);
    public static final /* synthetic */ ul1 J = new ul1(12);
    public static final /* synthetic */ ul1 K = new ul1(13);
    public static final /* synthetic */ ul1 L = new ul1(14);
    public static final /* synthetic */ ul1 M = new ul1(15);
    public static final /* synthetic */ ul1 N = new ul1(16);
    public static final /* synthetic */ ul1 O = new ul1(17);
    public static final /* synthetic */ ul1 P = new ul1(18);
    public static final /* synthetic */ ul1 Q = new ul1(19);
    public static final /* synthetic */ ul1 R = new ul1(20);
    public static final /* synthetic */ ul1 S = new ul1(21);
    public static final /* synthetic */ ul1 T = new ul1(22);
    public static final /* synthetic */ ul1 U = new ul1(23);
    public static final /* synthetic */ ul1 V = new ul1(24);
    public static final /* synthetic */ ul1 W = new ul1(25);
    public static final /* synthetic */ ul1 X = new ul1(26);

    public /* synthetic */ ul1(int i4) {
        this.f13624a = i4;
    }

    @Override // com.google.android.gms.internal.ads.xf1, com.google.android.gms.internal.ads.bf1
    public n8 a(tt ttVar) throws GeneralSecurityException {
        switch (this.f13624a) {
            case 4:
                gl1 gl1Var = (gl1) ttVar;
                return n8.b("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", hm1.f(gl1Var).a(), vb1.f13848f, hm1.a(gl1Var.N.f7669d), gl1Var.Q);
            case 6:
                fl1 fl1Var = (fl1) ttVar;
                rf1 rf1Var = hm1.f8693a;
                int iD = hm1.d(fl1Var.N.N.f7667b);
                oi1 oi1VarD = pi1.D();
                gl1 gl1Var2 = fl1Var.N;
                ri1 ri1VarF = hm1.f(gl1Var2);
                oi1VarD.c();
                ((pi1) oi1VarD.f6964b).E(ri1VarF);
                byte[] bArrV = iz.v((BigInteger) fl1Var.O.f13270b, iD);
                oo1 oo1Var = qo1.f12119b;
                oo1 oo1VarT = qo1.t(bArrV, 0, bArrV.length);
                oi1VarD.c();
                ((pi1) oi1VarD.f6964b).F(oo1VarT);
                return n8.b("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", ((pi1) oi1VarD.e()).a(), vb1.f13847e, hm1.a(gl1Var2.N.f7669d), gl1Var2.Q);
            case 10:
                ll1 ll1Var = (ll1) ttVar;
                return n8.b("type.googleapis.com/google.crypto.tink.Ed25519PublicKey", jm1.c(ll1Var).a(), vb1.f13848f, jm1.a(ll1Var.N.f9079a), ll1Var.Q);
            case 12:
                jl1 jl1Var = (jl1) ttVar;
                rf1 rf1Var2 = jm1.f9437a;
                ti1 ti1VarD = ui1.D();
                wi1 wi1VarC = jm1.c(jl1Var.N);
                ti1VarD.c();
                ((ui1) ti1VarD.f6964b).F(wi1VarC);
                byte[] bArrB = ((pn1) jl1Var.O.f11737b).b();
                oo1 oo1VarT2 = qo1.t(bArrB, 0, bArrB.length);
                ti1VarD.c();
                ((ui1) ti1VarD.f6964b).E(oo1VarT2);
                oo1 oo1VarA = ((ui1) ti1VarD.e()).a();
                vb1 vb1Var = vb1.f13847e;
                ll1 ll1Var2 = jl1Var.N;
                return n8.b("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", oo1VarA, vb1Var, jm1.a(ll1Var2.N.f9079a), ll1Var2.Q);
            case 16:
                tl1 tl1Var = (tl1) ttVar;
                return n8.b("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey", nm1.c(tl1Var).a(), vb1.f13848f, nm1.a(tl1Var.N.f12443c), tl1Var.Q);
            case 18:
                sl1 sl1Var = (sl1) ttVar;
                rf1 rf1Var3 = nm1.f10940a;
                hk1 hk1VarI = ik1.I();
                hk1VarI.c();
                ((ik1) hk1VarI.f6964b).J(0);
                kk1 kk1VarC = nm1.c(sl1Var.N);
                hk1VarI.c();
                ((ik1) hk1VarI.f6964b).K(kk1VarC);
                byte[] bArrO = iz.o((BigInteger) sl1Var.O.f13270b);
                oo1 oo1Var2 = qo1.f12119b;
                oo1 oo1VarT3 = qo1.t(bArrO, 0, bArrO.length);
                hk1VarI.c();
                ((ik1) hk1VarI.f6964b).L(oo1VarT3);
                byte[] bArrO2 = iz.o((BigInteger) sl1Var.P.f13270b);
                oo1 oo1VarT4 = qo1.t(bArrO2, 0, bArrO2.length);
                hk1VarI.c();
                ((ik1) hk1VarI.f6964b).M(oo1VarT4);
                byte[] bArrO3 = iz.o((BigInteger) sl1Var.Q.f13270b);
                oo1 oo1VarT5 = qo1.t(bArrO3, 0, bArrO3.length);
                hk1VarI.c();
                ((ik1) hk1VarI.f6964b).N(oo1VarT5);
                byte[] bArrO4 = iz.o((BigInteger) sl1Var.R.f13270b);
                oo1 oo1VarT6 = qo1.t(bArrO4, 0, bArrO4.length);
                hk1VarI.c();
                ((ik1) hk1VarI.f6964b).O(oo1VarT6);
                byte[] bArrO5 = iz.o((BigInteger) sl1Var.S.f13270b);
                oo1 oo1VarT7 = qo1.t(bArrO5, 0, bArrO5.length);
                hk1VarI.c();
                ((ik1) hk1VarI.f6964b).P(oo1VarT7);
                byte[] bArrO6 = iz.o((BigInteger) sl1Var.T.f13270b);
                oo1 oo1VarT8 = qo1.t(bArrO6, 0, bArrO6.length);
                hk1VarI.c();
                ((ik1) hk1VarI.f6964b).Q(oo1VarT8);
                oo1 oo1VarA2 = ((ik1) hk1VarI.e()).a();
                vb1 vb1Var2 = vb1.f13847e;
                tl1 tl1Var2 = sl1Var.N;
                return n8.b("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", oo1VarA2, vb1Var2, nm1.a(tl1Var2.N.f12443c), tl1Var2.Q);
            case 22:
                am1 am1Var = (am1) ttVar;
                return n8.b("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey", qm1.d(am1Var).a(), vb1.f13848f, qm1.a(am1Var.N.f15325c), am1Var.Q);
            default:
                zl1 zl1Var = (zl1) ttVar;
                rf1 rf1Var4 = qm1.f12101a;
                pk1 pk1VarI = qk1.I();
                pk1VarI.c();
                ((qk1) pk1VarI.f6964b).J(0);
                sk1 sk1VarD = qm1.d(zl1Var.N);
                pk1VarI.c();
                ((qk1) pk1VarI.f6964b).K(sk1VarD);
                byte[] bArrO7 = iz.o((BigInteger) zl1Var.O.f13270b);
                oo1 oo1Var3 = qo1.f12119b;
                oo1 oo1VarT9 = qo1.t(bArrO7, 0, bArrO7.length);
                pk1VarI.c();
                ((qk1) pk1VarI.f6964b).L(oo1VarT9);
                byte[] bArrO8 = iz.o((BigInteger) zl1Var.P.f13270b);
                oo1 oo1VarT10 = qo1.t(bArrO8, 0, bArrO8.length);
                pk1VarI.c();
                ((qk1) pk1VarI.f6964b).M(oo1VarT10);
                byte[] bArrO9 = iz.o((BigInteger) zl1Var.Q.f13270b);
                oo1 oo1VarT11 = qo1.t(bArrO9, 0, bArrO9.length);
                pk1VarI.c();
                ((qk1) pk1VarI.f6964b).N(oo1VarT11);
                byte[] bArrO10 = iz.o((BigInteger) zl1Var.R.f13270b);
                oo1 oo1VarT12 = qo1.t(bArrO10, 0, bArrO10.length);
                pk1VarI.c();
                ((qk1) pk1VarI.f6964b).O(oo1VarT12);
                byte[] bArrO11 = iz.o((BigInteger) zl1Var.S.f13270b);
                oo1 oo1VarT13 = qo1.t(bArrO11, 0, bArrO11.length);
                pk1VarI.c();
                ((qk1) pk1VarI.f6964b).P(oo1VarT13);
                byte[] bArrO12 = iz.o((BigInteger) zl1Var.T.f13270b);
                oo1 oo1VarT14 = qo1.t(bArrO12, 0, bArrO12.length);
                pk1VarI.c();
                ((qk1) pk1VarI.f6964b).Q(oo1VarT14);
                oo1 oo1VarA3 = ((qk1) pk1VarI.e()).a();
                vb1 vb1Var3 = vb1.f13847e;
                am1 am1Var2 = zl1Var.N;
                return n8.b("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", oo1VarA3, vb1Var3, qm1.a(am1Var2.N.f15325c), am1Var2.Q);
        }
    }

    @Override // com.google.android.gms.internal.ads.ze1
    public tt b(n8 n8Var) throws GeneralSecurityException {
        switch (this.f13624a) {
            case 5:
                rf1 rf1Var = hm1.f8693a;
                String str = (String) n8Var.f10801b;
                if (!str.equals("type.googleapis.com/google.crypto.tink.EcdsaPublicKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to EcdsaProtoSerialization.parsePublicKey: ".concat(String.valueOf(str)));
                }
                try {
                    qo1 qo1Var = (qo1) n8Var.f10802c;
                    yo1 yo1Var = yo1.f15347a;
                    int i4 = jo1.f9456a;
                    ri1 ri1VarD = ri1.D(qo1Var, yo1.f15348b);
                    if (ri1VarD.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    qc1 qc1Var = new qc1(4);
                    qc1Var.f11991d = hm1.b(ri1VarD.A().z());
                    qc1Var.f11989b = hm1.h(ri1VarD.A().E());
                    qc1Var.f11990c = hm1.g(ri1VarD.A().D());
                    qc1Var.f11992e = hm1.c((wb1) n8Var.f10804e);
                    el1 el1VarH = qc1Var.h();
                    ju0 ju0Var = new ju0(12, false);
                    ju0Var.f9494b = el1VarH;
                    ju0Var.f9495c = new ECPoint(new BigInteger(1, ri1VarD.B().a()), new BigInteger(1, ri1VarD.C().a()));
                    ju0Var.f9496d = (Integer) n8Var.f10805f;
                    return ju0Var.p();
                } catch (qp1 | IllegalArgumentException unused) {
                    throw new GeneralSecurityException("Parsing EcdsaPublicKey failed");
                }
            case 7:
                rf1 rf1Var2 = hm1.f8693a;
                String str2 = (String) n8Var.f10801b;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to EcdsaProtoSerialization.parsePrivateKey: ".concat(String.valueOf(str2)));
                }
                try {
                    qo1 qo1Var2 = (qo1) n8Var.f10802c;
                    yo1 yo1Var2 = yo1.f15347a;
                    int i10 = jo1.f9456a;
                    pi1 pi1VarC = pi1.C(qo1Var2, yo1.f15348b);
                    if (pi1VarC.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    ri1 ri1VarA = pi1VarC.A();
                    if (ri1VarA.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    qc1 qc1Var2 = new qc1(4);
                    qc1Var2.f11991d = hm1.b(ri1VarA.A().z());
                    qc1Var2.f11989b = hm1.h(ri1VarA.A().E());
                    qc1Var2.f11990c = hm1.g(ri1VarA.A().D());
                    qc1Var2.f11992e = hm1.c((wb1) n8Var.f10804e);
                    el1 el1VarH2 = qc1Var2.h();
                    ju0 ju0Var2 = new ju0(12, false);
                    ju0Var2.f9494b = el1VarH2;
                    ju0Var2.f9495c = new ECPoint(new BigInteger(1, ri1VarA.B().a()), new BigInteger(1, ri1VarA.C().a()));
                    ju0Var2.f9496d = (Integer) n8Var.f10805f;
                    gl1 gl1VarP = ju0Var2.p();
                    u50 u50Var = new u50(20);
                    u50Var.f13491b = gl1VarP;
                    u50Var.f13492c = new tk0(new BigInteger(1, pi1VarC.B().a()), 12);
                    return u50Var.z();
                } catch (qp1 | IllegalArgumentException unused2) {
                    throw new GeneralSecurityException("Parsing EcdsaPrivateKey failed");
                }
            case 11:
                rf1 rf1Var3 = jm1.f9437a;
                String str3 = (String) n8Var.f10801b;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.Ed25519PublicKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to Ed25519ProtoSerialization.parsePublicKey: ".concat(String.valueOf(str3)));
                }
                try {
                    qo1 qo1Var3 = (qo1) n8Var.f10802c;
                    yo1 yo1Var3 = yo1.f15347a;
                    int i11 = jo1.f9456a;
                    wi1 wi1VarB = wi1.B(qo1Var3, yo1.f15348b);
                    if (wi1VarB.z() == 0) {
                        return ll1.I(jm1.b((wb1) n8Var.f10804e), pn1.a(wi1VarB.A().a()), (Integer) n8Var.f10805f);
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (qp1 unused3) {
                    throw new GeneralSecurityException("Parsing Ed25519PublicKey failed");
                }
            case 13:
                rf1 rf1Var4 = jm1.f9437a;
                String str4 = (String) n8Var.f10801b;
                if (!str4.equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to Ed25519ProtoSerialization.parsePrivateKey: ".concat(String.valueOf(str4)));
                }
                try {
                    qo1 qo1Var4 = (qo1) n8Var.f10802c;
                    yo1 yo1Var4 = yo1.f15347a;
                    int i12 = jo1.f9456a;
                    ui1 ui1VarC = ui1.C(qo1Var4, yo1.f15348b);
                    if (ui1VarC.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    wi1 wi1VarB2 = ui1VarC.B();
                    if (wi1VarB2.z() == 0) {
                        return jl1.I(ll1.I(jm1.b((wb1) n8Var.f10804e), pn1.a(wi1VarB2.A().a()), (Integer) n8Var.f10805f), new ps0(pn1.a(ui1VarC.A().a()), 9));
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (qp1 unused4) {
                    throw new GeneralSecurityException("Parsing Ed25519PrivateKey failed");
                }
            case 17:
                rf1 rf1Var5 = nm1.f10940a;
                String str5 = (String) n8Var.f10801b;
                if (!str5.equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePublicKey: ".concat(String.valueOf(str5)));
                }
                try {
                    qo1 qo1Var5 = (qo1) n8Var.f10802c;
                    yo1 yo1Var5 = yo1.f15347a;
                    int i13 = jo1.f9456a;
                    kk1 kk1VarD = kk1.D(qo1Var5, yo1.f15348b);
                    if (kk1VarD.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    BigInteger bigInteger = new BigInteger(1, kk1VarD.B().a());
                    int iBitLength = bigInteger.bitLength();
                    BigInteger bigInteger2 = rl1.f12440e;
                    pl1 pl1Var = new pl1();
                    pl1Var.f11680c = (ql1) nm1.f10946g.A(kk1VarD.A().z());
                    pl1Var.f11679b = new BigInteger(1, kk1VarD.C().a());
                    pl1Var.a(iBitLength);
                    pl1Var.f11681d = nm1.b((wb1) n8Var.f10804e);
                    rl1 rl1VarB = pl1Var.b();
                    ju0 ju0Var3 = new ju0(13, false);
                    ju0Var3.f9494b = rl1VarB;
                    ju0Var3.f9495c = bigInteger;
                    ju0Var3.f9496d = (Integer) n8Var.f10805f;
                    return ju0Var3.q();
                } catch (qp1 | IllegalArgumentException unused5) {
                    throw new GeneralSecurityException("Parsing RsaSsaPkcs1PublicKey failed");
                }
            case 19:
                rf1 rf1Var6 = nm1.f10940a;
                String str6 = (String) n8Var.f10801b;
                if (!str6.equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePrivateKey: ".concat(String.valueOf(str6)));
                }
                try {
                    qo1 qo1Var6 = (qo1) n8Var.f10802c;
                    yo1 yo1Var6 = yo1.f15347a;
                    int i14 = jo1.f9456a;
                    ik1 ik1VarH = ik1.H(qo1Var6, yo1.f15348b);
                    if (ik1VarH.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    kk1 kk1VarA = ik1VarH.A();
                    if (kk1VarA.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    BigInteger bigInteger3 = new BigInteger(1, kk1VarA.B().a());
                    int iBitLength2 = bigInteger3.bitLength();
                    BigInteger bigInteger4 = new BigInteger(1, kk1VarA.C().a());
                    BigInteger bigInteger5 = rl1.f12440e;
                    pl1 pl1Var2 = new pl1();
                    pl1Var2.f11680c = (ql1) nm1.f10946g.A(kk1VarA.A().z());
                    pl1Var2.f11679b = bigInteger4;
                    pl1Var2.a(iBitLength2);
                    pl1Var2.f11681d = nm1.b((wb1) n8Var.f10804e);
                    rl1 rl1VarB2 = pl1Var2.b();
                    ju0 ju0Var4 = new ju0(13, false);
                    ju0Var4.f9494b = rl1VarB2;
                    ju0Var4.f9495c = bigInteger3;
                    ju0Var4.f9496d = (Integer) n8Var.f10805f;
                    tl1 tl1VarQ = ju0Var4.q();
                    y7 y7Var = new y7(false);
                    y7Var.f14784a = tl1VarQ;
                    tk0 tk0VarD = nm1.d(ik1VarH.C());
                    tk0 tk0VarD2 = nm1.d(ik1VarH.D());
                    y7Var.f14786c = tk0VarD;
                    y7Var.f14787d = tk0VarD2;
                    y7Var.f14785b = nm1.d(ik1VarH.B());
                    tk0 tk0VarD3 = nm1.d(ik1VarH.E());
                    tk0 tk0VarD4 = nm1.d(ik1VarH.F());
                    y7Var.f14788e = tk0VarD3;
                    y7Var.f14789f = tk0VarD4;
                    y7Var.C = nm1.d(ik1VarH.G());
                    return y7Var.h();
                } catch (qp1 | IllegalArgumentException unused6) {
                    throw new GeneralSecurityException("Parsing RsaSsaPkcs1PrivateKey failed");
                }
            case 23:
                rf1 rf1Var7 = qm1.f12101a;
                String str7 = (String) n8Var.f10801b;
                if (!str7.equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePublicKey: ".concat(String.valueOf(str7)));
                }
                try {
                    qo1 qo1Var7 = (qo1) n8Var.f10802c;
                    yo1 yo1Var7 = yo1.f15347a;
                    int i15 = jo1.f9456a;
                    sk1 sk1VarD = sk1.D(qo1Var7, yo1.f15348b);
                    if (sk1VarD.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    BigInteger bigInteger6 = new BigInteger(1, sk1VarD.B().a());
                    int iBitLength3 = bigInteger6.bitLength();
                    BigInteger bigInteger7 = yl1.f15322g;
                    wl1 wl1Var = new wl1();
                    u50 u50Var2 = qm1.f12107g;
                    wl1Var.f14241c = (xl1) u50Var2.A(sk1VarD.A().z());
                    wl1Var.f14242d = (xl1) u50Var2.A(sk1VarD.A().A());
                    wl1Var.f14240b = new BigInteger(1, sk1VarD.C().a());
                    wl1Var.a(iBitLength3);
                    wl1Var.b(sk1VarD.A().B());
                    wl1Var.f14244f = qm1.b((wb1) n8Var.f10804e);
                    yl1 yl1VarC = wl1Var.c();
                    ju0 ju0Var5 = new ju0(14, false);
                    ju0Var5.f9494b = yl1VarC;
                    ju0Var5.f9495c = bigInteger6;
                    ju0Var5.f9496d = (Integer) n8Var.f10805f;
                    return ju0Var5.r();
                } catch (qp1 | IllegalArgumentException unused7) {
                    throw new GeneralSecurityException("Parsing RsaSsaPssPublicKey failed");
                }
            default:
                rf1 rf1Var8 = qm1.f12101a;
                String str8 = (String) n8Var.f10801b;
                if (!str8.equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePrivateKey: ".concat(String.valueOf(str8)));
                }
                try {
                    qo1 qo1Var8 = (qo1) n8Var.f10802c;
                    yo1 yo1Var8 = yo1.f15347a;
                    int i16 = jo1.f9456a;
                    qk1 qk1VarH = qk1.H(qo1Var8, yo1.f15348b);
                    if (qk1VarH.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    sk1 sk1VarA = qk1VarH.A();
                    if (sk1VarA.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    BigInteger bigInteger8 = new BigInteger(1, sk1VarA.B().a());
                    int iBitLength4 = bigInteger8.bitLength();
                    BigInteger bigInteger9 = new BigInteger(1, sk1VarA.C().a());
                    BigInteger bigInteger10 = yl1.f15322g;
                    wl1 wl1Var2 = new wl1();
                    u50 u50Var3 = qm1.f12107g;
                    wl1Var2.f14241c = (xl1) u50Var3.A(sk1VarA.A().z());
                    wl1Var2.f14242d = (xl1) u50Var3.A(sk1VarA.A().A());
                    wl1Var2.f14240b = bigInteger9;
                    wl1Var2.a(iBitLength4);
                    wl1Var2.b(sk1VarA.A().B());
                    wl1Var2.f14244f = qm1.b((wb1) n8Var.f10804e);
                    yl1 yl1VarC2 = wl1Var2.c();
                    ju0 ju0Var6 = new ju0(14, false);
                    ju0Var6.f9494b = yl1VarC2;
                    ju0Var6.f9495c = bigInteger8;
                    ju0Var6.f9496d = (Integer) n8Var.f10805f;
                    am1 am1VarR = ju0Var6.r();
                    y7 y7Var2 = new y7(false);
                    y7Var2.f14784a = am1VarR;
                    tk0 tk0VarE = qm1.e(qk1VarH.C());
                    tk0 tk0VarE2 = qm1.e(qk1VarH.D());
                    y7Var2.f14786c = tk0VarE;
                    y7Var2.f14787d = tk0VarE2;
                    y7Var2.f14785b = qm1.e(qk1VarH.B());
                    tk0 tk0VarE3 = qm1.e(qk1VarH.E());
                    tk0 tk0VarE4 = qm1.e(qk1VarH.F());
                    y7Var2.f14788e = tk0VarE3;
                    y7Var2.f14789f = tk0VarE4;
                    y7Var2.C = qm1.e(qk1VarH.G());
                    return y7Var2.i();
                } catch (qp1 | IllegalArgumentException unused8) {
                    throw new GeneralSecurityException("Parsing RsaSsaPssPrivateKey failed");
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.sf1
    public ju0 c(ub1 ub1Var) {
        switch (this.f13624a) {
            case 8:
                el1 el1Var = (el1) ub1Var;
                rf1 rf1Var = hm1.f8693a;
                wb1 wb1VarA = hm1.a(el1Var.f7669d);
                ki1 ki1VarB = li1.B();
                ni1 ni1VarE = hm1.e(el1Var);
                ki1VarB.c();
                ((li1) ki1VarB.f6964b).C(ni1VarE);
                return ju0.c(wb1VarA, ((li1) ki1VarB.e()).a(), "type.googleapis.com/google.crypto.tink.EcdsaPrivateKey");
            case 14:
                rf1 rf1Var2 = jm1.f9437a;
                return ju0.c(jm1.a(((il1) ub1Var).f9079a), si1.B().a(), "type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");
            case 20:
                rl1 rl1Var = (rl1) ub1Var;
                rf1 rf1Var3 = nm1.f10940a;
                wb1 wb1VarA2 = nm1.a(rl1Var.f12443c);
                dk1 dk1VarD = ek1.D();
                fk1 fk1VarA = gk1.A();
                xi1 xi1Var = (xi1) nm1.f10946g.v(rl1Var.f12444d);
                fk1VarA.c();
                ((gk1) fk1VarA.f6964b).C(xi1Var);
                gk1 gk1Var = (gk1) fk1VarA.e();
                dk1VarD.c();
                ((ek1) dk1VarD.f6964b).E(gk1Var);
                int i4 = rl1Var.f12441a;
                dk1VarD.c();
                ((ek1) dk1VarD.f6964b).F(i4);
                byte[] bArrO = iz.o(rl1Var.f12442b);
                oo1 oo1Var = qo1.f12119b;
                oo1 oo1VarT = qo1.t(bArrO, 0, bArrO.length);
                dk1VarD.c();
                ((ek1) dk1VarD.f6964b).G(oo1VarT);
                return ju0.c(wb1VarA2, ((ek1) dk1VarD.e()).a(), "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey");
            default:
                yl1 yl1Var = (yl1) ub1Var;
                rf1 rf1Var4 = qm1.f12101a;
                wb1 wb1VarA3 = qm1.a(yl1Var.f15325c);
                lk1 lk1VarD = mk1.D();
                ok1 ok1VarC = qm1.c(yl1Var);
                lk1VarD.c();
                ((mk1) lk1VarD.f6964b).E(ok1VarC);
                int i10 = yl1Var.f15323a;
                lk1VarD.c();
                ((mk1) lk1VarD.f6964b).F(i10);
                byte[] bArrO2 = iz.o(yl1Var.f15324b);
                oo1 oo1Var2 = qo1.f12119b;
                oo1 oo1VarT2 = qo1.t(bArrO2, 0, bArrO2.length);
                lk1VarD.c();
                ((mk1) lk1VarD.f6964b).G(oo1VarT2);
                return ju0.c(wb1VarA3, ((mk1) lk1VarD.e()).a(), "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey");
        }
    }

    @Override // com.google.android.gms.internal.ads.fn1
    public /* bridge */ /* synthetic */ Object d(String str, Provider provider) {
        switch (this.f13624a) {
            case 27:
                return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
            case 28:
                return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
            default:
                return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
        }
    }

    @Override // com.google.android.gms.internal.ads.qf1
    public ub1 e(ju0 ju0Var) throws GeneralSecurityException {
        switch (this.f13624a) {
            case 3:
                rf1 rf1Var = hm1.f8693a;
                String str = (String) ju0Var.f9494b;
                if (!str.equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to EcdsaProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
                }
                try {
                    qo1 qo1Var = (qo1) ju0Var.f9495c;
                    yo1 yo1Var = yo1.f15347a;
                    int i4 = jo1.f9456a;
                    li1 li1VarA = li1.A(qo1Var, yo1.f15348b);
                    qc1 qc1Var = new qc1(4);
                    qc1Var.f11991d = hm1.b(li1VarA.z().z());
                    qc1Var.f11989b = hm1.h(li1VarA.z().E());
                    qc1Var.f11990c = hm1.g(li1VarA.z().D());
                    qc1Var.f11992e = hm1.c((wb1) ju0Var.f9496d);
                    return qc1Var.h();
                } catch (qp1 e10) {
                    throw new GeneralSecurityException("Parsing EcdsaParameters failed: ", e10);
                }
            case 9:
                rf1 rf1Var2 = jm1.f9437a;
                String str2 = (String) ju0Var.f9494b;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to Ed25519ProtoSerialization.parseParameters: ".concat(String.valueOf(str2)));
                }
                try {
                    qo1 qo1Var2 = (qo1) ju0Var.f9495c;
                    yo1 yo1Var2 = yo1.f15347a;
                    int i10 = jo1.f9456a;
                    if (si1.A(qo1Var2, yo1.f15348b).z() == 0) {
                        return new il1(jm1.b((wb1) ju0Var.f9496d));
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (qp1 e11) {
                    throw new GeneralSecurityException("Parsing Ed25519Parameters failed: ", e11);
                }
            case 15:
                rf1 rf1Var3 = nm1.f10940a;
                String str3 = (String) ju0Var.f9494b;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parseParameters: ".concat(String.valueOf(str3)));
                }
                try {
                    qo1 qo1Var3 = (qo1) ju0Var.f9495c;
                    yo1 yo1Var3 = yo1.f15347a;
                    int i11 = jo1.f9456a;
                    ek1 ek1VarC = ek1.C(qo1Var3, yo1.f15348b);
                    BigInteger bigInteger = rl1.f12440e;
                    pl1 pl1Var = new pl1();
                    pl1Var.f11680c = (ql1) nm1.f10946g.A(ek1VarC.z().z());
                    pl1Var.f11679b = new BigInteger(1, ek1VarC.B().a());
                    pl1Var.a(ek1VarC.A());
                    pl1Var.f11681d = nm1.b((wb1) ju0Var.f9496d);
                    return pl1Var.b();
                } catch (qp1 e12) {
                    throw new GeneralSecurityException("Parsing RsaSsaPkcs1Parameters failed: ", e12);
                }
            default:
                rf1 rf1Var4 = qm1.f12101a;
                String str4 = (String) ju0Var.f9494b;
                if (!str4.equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPssProtoSerialization.parseParameters: ".concat(String.valueOf(str4)));
                }
                try {
                    qo1 qo1Var4 = (qo1) ju0Var.f9495c;
                    yo1 yo1Var4 = yo1.f15347a;
                    int i12 = jo1.f9456a;
                    mk1 mk1VarC = mk1.C(qo1Var4, yo1.f15348b);
                    BigInteger bigInteger2 = yl1.f15322g;
                    wl1 wl1Var = new wl1();
                    u50 u50Var = qm1.f12107g;
                    wl1Var.f14241c = (xl1) u50Var.A(mk1VarC.z().z());
                    wl1Var.f14242d = (xl1) u50Var.A(mk1VarC.z().A());
                    wl1Var.f14240b = new BigInteger(1, mk1VarC.B().a());
                    wl1Var.a(mk1VarC.A());
                    wl1Var.b(mk1VarC.z().B());
                    wl1Var.f14244f = qm1.b((wb1) ju0Var.f9496d);
                    return wl1Var.c();
                } catch (qp1 e13) {
                    throw new GeneralSecurityException("Parsing RsaSsaPssParameters failed: ", e13);
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.xf1, com.google.android.gms.internal.ads.bf1
    public Object a(tt ttVar) throws GeneralSecurityException {
        switch (this.f13624a) {
            case 0:
                return kn1.b((tl1) ttVar);
            case 1:
                zl1 zl1Var = (zl1) ttVar;
                try {
                    return km1.b(zl1Var);
                } catch (NoSuchProviderException unused) {
                    KeyFactory keyFactory = (KeyFactory) dn1.f7345g.f7346a.zza("RSA");
                    am1 am1Var = zl1Var.N;
                    am1 am1Var2 = zl1Var.N;
                    BigInteger bigInteger = am1Var.O;
                    yl1 yl1Var = am1Var2.N;
                    yl1 yl1Var2 = am1Var2.N;
                    RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyFactory.generatePrivate(new RSAPrivateCrtKeySpec(bigInteger, yl1Var.f15324b, (BigInteger) zl1Var.O.f13270b, (BigInteger) zl1Var.P.f13270b, (BigInteger) zl1Var.Q.f13270b, (BigInteger) zl1Var.R.f13270b, (BigInteger) zl1Var.S.f13270b, (BigInteger) zl1Var.T.f13270b));
                    u50 u50Var = mn1.f10658a;
                    gn1 gn1Var = (gn1) u50Var.v(yl1Var2.f15326d);
                    gn1 gn1Var2 = (gn1) u50Var.v(yl1Var2.f15327e);
                    am1Var2.P.b();
                    km1 km1Var = new km1();
                    if (!ne1.a()) {
                        on1.c(gn1Var);
                        if (gn1Var.equals(gn1Var2)) {
                            on1.e(rSAPrivateCrtKey.getModulus().bitLength());
                            on1.f(rSAPrivateCrtKey.getPublicExponent());
                            return km1Var;
                        }
                        throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
                    }
                    throw new GeneralSecurityException("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
                }
            default:
                am1 am1Var3 = (am1) ttVar;
                u50 u50Var2 = mn1.f10658a;
                try {
                    return rm1.d(am1Var3);
                } catch (NoSuchProviderException unused2) {
                    KeyFactory keyFactory2 = (KeyFactory) dn1.f7345g.f7346a.zza("RSA");
                    BigInteger bigInteger2 = am1Var3.O;
                    yl1 yl1Var3 = am1Var3.N;
                    RSAPublicKey rSAPublicKey = (RSAPublicKey) keyFactory2.generatePublic(new RSAPublicKeySpec(bigInteger2, yl1Var3.f15324b));
                    u50 u50Var3 = mn1.f10658a;
                    return new ln1(rSAPublicKey, (gn1) u50Var3.v(yl1Var3.f15326d), (gn1) u50Var3.v(yl1Var3.f15327e), yl1Var3.f15328f, am1Var3.P.b(), yl1Var3.f15325c.equals(vb1.f13861t) ? mn1.f10660c : mn1.f10659b);
                }
        }
    }
}
