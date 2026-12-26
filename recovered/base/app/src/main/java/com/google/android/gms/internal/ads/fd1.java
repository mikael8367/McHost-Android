package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fd1 implements ze1, sf1, qf1, bf1, xf1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ fd1 f7989b = new fd1(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ fd1 f7990c = new fd1(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ fd1 f7991d = new fd1(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ fd1 f7992e = new fd1(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ fd1 f7993f = new fd1(4);
    public static final /* synthetic */ fd1 C = new fd1(5);
    public static final /* synthetic */ fd1 D = new fd1(6);
    public static final /* synthetic */ fd1 E = new fd1(7);
    public static final /* synthetic */ fd1 F = new fd1(8);
    public static final /* synthetic */ fd1 G = new fd1(9);
    public static final /* synthetic */ fd1 H = new fd1(10);
    public static final /* synthetic */ fd1 I = new fd1(11);
    public static final /* synthetic */ fd1 J = new fd1(12);
    public static final /* synthetic */ fd1 K = new fd1(13);
    public static final /* synthetic */ fd1 L = new fd1(14);
    public static final /* synthetic */ fd1 M = new fd1(15);
    public static final /* synthetic */ fd1 N = new fd1(16);
    public static final /* synthetic */ fd1 O = new fd1(17);
    public static final /* synthetic */ fd1 P = new fd1(18);
    public static final /* synthetic */ fd1 Q = new fd1(19);
    public static final /* synthetic */ fd1 R = new fd1(20);
    public static final /* synthetic */ fd1 S = new fd1(21);
    public static final /* synthetic */ fd1 T = new fd1(22);
    public static final /* synthetic */ fd1 U = new fd1(23);
    public static final /* synthetic */ fd1 V = new fd1(24);
    public static final /* synthetic */ fd1 W = new fd1(25);
    public static final /* synthetic */ fd1 X = new fd1(26);
    public static final /* synthetic */ fd1 Y = new fd1(27);
    public static final /* synthetic */ fd1 Z = new fd1(28);

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ fd1 f7988a0 = new fd1(29);

    public /* synthetic */ fd1(int i4) {
        this.f7994a = i4;
    }

    @Override // com.google.android.gms.internal.ads.bf1
    public n8 a(tt ttVar) throws GeneralSecurityException {
        switch (this.f7994a) {
            case 3:
                hd1 hd1Var = (hd1) ttVar;
                rf1 rf1Var = jd1.f9380a;
                wj1 wj1VarC = xj1.C();
                ak1 ak1VarB = jd1.b(hd1Var.N);
                wj1VarC.c();
                ((xj1) wj1VarC.f6964b).D(ak1VarB);
                return n8.b("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", ((xj1) wj1VarC.e()).a(), vb1.f13849g, jd1.a(hd1Var.N.f9020a), hd1Var.P);
            case 9:
                ic1 ic1Var = (ic1) ttVar;
                rf1 rf1Var2 = rd1.f12398a;
                jh1 jh1VarD = kh1.D();
                nh1 nh1VarC = oh1.C();
                rh1 rh1VarA = sh1.A();
                int i4 = ic1Var.N.f10863c;
                rh1VarA.c();
                ((sh1) rh1VarA.f6964b).C(i4);
                sh1 sh1Var = (sh1) rh1VarA.e();
                nh1VarC.c();
                ((oh1) nh1VarC.f6964b).E(sh1Var);
                byte[] bArrB = ((pn1) ic1Var.O.f11737b).b();
                oo1 oo1VarT = qo1.t(bArrB, 0, bArrB.length);
                nh1VarC.c();
                ((oh1) nh1VarC.f6964b).F(oo1VarT);
                oh1 oh1Var = (oh1) nh1VarC.e();
                jh1VarD.c();
                ((kh1) jh1VarD.f6964b).E(oh1Var);
                yi1 yi1VarD = aj1.D();
                nc1 nc1Var = ic1Var.N;
                ej1 ej1VarD = rd1.d(nc1Var);
                yi1VarD.c();
                ((aj1) yi1VarD.f6964b).F(ej1VarD);
                byte[] bArrB2 = ((pn1) ic1Var.P.f11737b).b();
                oo1 oo1VarT2 = qo1.t(bArrB2, 0, bArrB2.length);
                yi1VarD.c();
                ((aj1) yi1VarD.f6964b).G(oo1VarT2);
                aj1 aj1Var = (aj1) yi1VarD.e();
                jh1VarD.c();
                ((kh1) jh1VarD.f6964b).F(aj1Var);
                return n8.b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((kh1) jh1VarD.e()).a(), vb1.f13846d, rd1.a(nc1Var.f10865e), ic1Var.R);
            case 13:
                oc1 oc1Var = (oc1) ttVar;
                rf1 rf1Var3 = sd1.f12804a;
                th1 th1VarD = uh1.D();
                rc1 rc1Var = oc1Var.N;
                xh1 xh1VarA = yh1.A();
                int i10 = rc1Var.f12395b;
                xh1VarA.c();
                ((yh1) xh1VarA.f6964b).C(i10);
                yh1 yh1Var = (yh1) xh1VarA.e();
                th1VarD.c();
                ((uh1) th1VarD.f6964b).E(yh1Var);
                byte[] bArrB3 = ((pn1) oc1Var.O.f11737b).b();
                oo1 oo1VarT3 = qo1.t(bArrB3, 0, bArrB3.length);
                th1VarD.c();
                ((uh1) th1VarD.f6964b).F(oo1VarT3);
                return n8.b("type.googleapis.com/google.crypto.tink.AesEaxKey", ((uh1) th1VarD.e()).a(), vb1.f13846d, sd1.a(oc1Var.N.f12396c), oc1Var.Q);
            case 17:
                sc1 sc1Var = (sc1) ttVar;
                rf1 rf1Var4 = ud1.f13569a;
                zh1 zh1VarC = ai1.C();
                byte[] bArrB4 = ((pn1) sc1Var.O.f11737b).b();
                oo1 oo1VarT4 = qo1.t(bArrB4, 0, bArrB4.length);
                zh1VarC.c();
                ((ai1) zh1VarC.f6964b).D(oo1VarT4);
                return n8.b("type.googleapis.com/google.crypto.tink.AesGcmKey", ((ai1) zh1VarC.e()).a(), vb1.f13846d, ud1.a(sc1Var.N.f13567b), sc1Var.Q);
            case 21:
                vc1 vc1Var = (vc1) ttVar;
                rf1 rf1Var5 = wd1.f14170a;
                di1 di1VarC = ei1.C();
                byte[] bArrB5 = ((pn1) vc1Var.O.f11737b).b();
                oo1 oo1VarT5 = qo1.t(bArrB5, 0, bArrB5.length);
                di1VarC.c();
                ((ei1) di1VarC.f6964b).D(oo1VarT5);
                return n8.b("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((ei1) di1VarC.e()).a(), vb1.f13846d, wd1.a(vc1Var.N.f14520b), vc1Var.Q);
            case 25:
                yc1 yc1Var = (yc1) ttVar;
                rf1 rf1Var6 = yd1.f14845a;
                hi1 hi1VarC = ii1.C();
                byte[] bArrB6 = ((pn1) yc1Var.O.f11737b).b();
                oo1 oo1VarT6 = qo1.t(bArrB6, 0, bArrB6.length);
                hi1VarC.c();
                ((ii1) hi1VarC.f6964b).D(oo1VarT6);
                return n8.b("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", ((ii1) hi1VarC.e()).a(), vb1.f13846d, yd1.a(yc1Var.N.f6205a), yc1Var.Q);
            default:
                ld1 ld1Var = (ld1) ttVar;
                rf1 rf1Var7 = ie1.f9030a;
                tk1 tk1VarD = uk1.D();
                byte[] bArrB7 = ((pn1) ld1Var.O.f11737b).b();
                oo1 oo1VarT7 = qo1.t(bArrB7, 0, bArrB7.length);
                tk1VarD.c();
                ((uk1) tk1VarD.f6964b).F(oo1VarT7);
                xk1 xk1VarA = zk1.A();
                nd1 nd1Var = ld1Var.N;
                int i11 = nd1Var.f10869b;
                xk1VarA.c();
                ((zk1) xk1VarA.f6964b).C(i11);
                zk1 zk1Var = (zk1) xk1VarA.e();
                tk1VarD.c();
                ((uk1) tk1VarD.f6964b).E(zk1Var);
                return n8.b("type.googleapis.com/google.crypto.tink.XAesGcmKey", ((uk1) tk1VarD.e()).a(), vb1.f13846d, ie1.a(nd1Var.f10868a), ld1Var.Q);
        }
    }

    @Override // com.google.android.gms.internal.ads.ze1
    public tt b(n8 n8Var) throws GeneralSecurityException {
        vb1 vb1Var;
        switch (this.f7994a) {
            case 0:
                rf1 rf1Var = gd1.f8257a;
                if (!((String) n8Var.f10801b).equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
                }
                try {
                    qo1 qo1Var = (qo1) n8Var.f10802c;
                    yo1 yo1Var = yo1.f15347a;
                    int i4 = jo1.f9456a;
                    tj1 tj1VarB = tj1.B(qo1Var, yo1.f15348b);
                    if (tj1VarB.z() != 0) {
                        String strValueOf = String.valueOf(tj1VarB);
                        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 49);
                        sb2.append("KmsAeadKey are only accepted with version 0, got ");
                        sb2.append(strValueOf);
                        throw new GeneralSecurityException(sb2.toString());
                    }
                    String strZ = tj1VarB.A().z();
                    wb1 wb1Var = (wb1) n8Var.f10804e;
                    if (wb1Var == wb1.f14154d) {
                        vb1Var = vb1.f13852k;
                    } else {
                        if (wb1Var != wb1.f14156f) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(wb1Var.f14158b));
                        }
                        vb1Var = vb1.f13853l;
                    }
                    return dd1.I(new ed1(strZ, vb1Var), (Integer) n8Var.f10805f);
                } catch (qp1 e10) {
                    throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e10);
                }
            case 4:
                rf1 rf1Var2 = jd1.f9380a;
                if (!((String) n8Var.f10801b).equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
                }
                try {
                    qo1 qo1Var2 = (qo1) n8Var.f10802c;
                    yo1 yo1Var2 = yo1.f15347a;
                    int i10 = jo1.f9456a;
                    xj1 xj1VarB = xj1.B(qo1Var2, yo1.f15348b);
                    if (xj1VarB.z() != 0) {
                        String strValueOf2 = String.valueOf(xj1VarB);
                        StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 58);
                        sb3.append("KmsEnvelopeAeadKeys are only accepted with version 0, got ");
                        sb3.append(strValueOf2);
                        throw new GeneralSecurityException(sb3.toString());
                    }
                    ak1 ak1VarA = xj1VarB.A();
                    wb1 wb1Var2 = (wb1) n8Var.f10804e;
                    wb1 wb1Var3 = wb1.f14154d;
                    if (wb1Var2 != wb1Var3 && wb1Var2 != (wb1Var3 = wb1.f14156f)) {
                        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(wb1Var2.f14158b));
                    }
                    return hd1.I(jd1.c(ak1VarA, wb1Var3), (Integer) n8Var.f10805f);
                } catch (qp1 e11) {
                    throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e11);
                }
            case 10:
                rf1 rf1Var3 = rd1.f12398a;
                if (!((String) n8Var.f10801b).equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
                }
                try {
                    qo1 qo1Var3 = (qo1) n8Var.f10802c;
                    yo1 yo1Var3 = yo1.f15347a;
                    int i11 = jo1.f9456a;
                    kh1 kh1VarC = kh1.C(qo1Var3, yo1.f15348b);
                    if (kh1VarC.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    if (kh1VarC.A().z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
                    }
                    if (kh1VarC.B().z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
                    }
                    fj fjVar = new fj(6);
                    fjVar.b(kh1VarC.A().B().f());
                    fjVar.g(kh1VarC.B().B().f());
                    fjVar.j(kh1VarC.A().A().z());
                    fjVar.k(kh1VarC.B().A().A());
                    fjVar.f8025e = rd1.c(kh1VarC.B().A().z());
                    fjVar.f8026f = rd1.b((wb1) n8Var.f10804e);
                    nc1 nc1VarM = fjVar.m();
                    hx hxVar = new hx(29);
                    hxVar.f8821b = nc1VarM;
                    hxVar.f8822c = new ps0(pn1.a(kh1VarC.A().B().a()), 9);
                    hxVar.f8823d = new ps0(pn1.a(kh1VarC.B().B().a()), 9);
                    hxVar.f8824e = (Integer) n8Var.f10805f;
                    return hxVar.t();
                } catch (qp1 unused) {
                    throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
                }
            case 14:
                rf1 rf1Var4 = sd1.f12804a;
                if (!((String) n8Var.f10801b).equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
                }
                try {
                    qo1 qo1Var4 = (qo1) n8Var.f10802c;
                    yo1 yo1Var4 = yo1.f15347a;
                    int i12 = jo1.f9456a;
                    uh1 uh1VarC = uh1.C(qo1Var4, yo1.f15348b);
                    if (uh1VarC.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    qc1 qc1Var = new qc1(0);
                    qc1Var.a(uh1VarC.B().f());
                    qc1Var.c(uh1VarC.A().z());
                    qc1Var.d();
                    qc1Var.f11992e = sd1.b((wb1) n8Var.f10804e);
                    rc1 rc1VarE = qc1Var.e();
                    ju0 ju0Var = new ju0(5, false);
                    ju0Var.f9494b = rc1VarE;
                    ju0Var.f9495c = new ps0(pn1.a(uh1VarC.B().a()), 9);
                    ju0Var.f9496d = (Integer) n8Var.f10805f;
                    return ju0Var.j();
                } catch (qp1 unused2) {
                    throw new GeneralSecurityException("Parsing AesEaxKey failed");
                }
            case 18:
                rf1 rf1Var5 = ud1.f13569a;
                if (!((String) n8Var.f10801b).equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
                }
                try {
                    qo1 qo1Var5 = (qo1) n8Var.f10802c;
                    yo1 yo1Var5 = yo1.f15347a;
                    int i13 = jo1.f9456a;
                    ai1 ai1VarB = ai1.B(qo1Var5, yo1.f15348b);
                    if (ai1VarB.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    qc1 qc1Var2 = new qc1(1);
                    qc1Var2.a(ai1VarB.A().f());
                    qc1Var2.b();
                    qc1Var2.d();
                    qc1Var2.f11992e = ud1.b((wb1) n8Var.f10804e);
                    uc1 uc1VarF = qc1Var2.f();
                    ju0 ju0Var2 = new ju0(6, false);
                    ju0Var2.f9494b = uc1VarF;
                    ju0Var2.f9495c = new ps0(pn1.a(ai1VarB.A().a()), 9);
                    ju0Var2.f9496d = (Integer) n8Var.f10805f;
                    return ju0Var2.k();
                } catch (qp1 unused3) {
                    throw new GeneralSecurityException("Parsing AesGcmKey failed");
                }
            case 22:
                rf1 rf1Var6 = wd1.f14170a;
                if (!((String) n8Var.f10801b).equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
                }
                try {
                    qo1 qo1Var6 = (qo1) n8Var.f10802c;
                    yo1 yo1Var6 = yo1.f15347a;
                    int i14 = jo1.f9456a;
                    ei1 ei1VarB = ei1.B(qo1Var6, yo1.f15348b);
                    if (ei1VarB.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    int iF = ei1VarB.A().f();
                    if (iF != 16 && iF != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(iF)));
                    }
                    xc1 xc1Var = new xc1(iF, wd1.b((wb1) n8Var.f10804e));
                    ju0 ju0Var3 = new ju0(7, false);
                    ju0Var3.f9494b = xc1Var;
                    ju0Var3.f9495c = new ps0(pn1.a(ei1VarB.A().a()), 9);
                    ju0Var3.f9496d = (Integer) n8Var.f10805f;
                    return ju0Var3.l();
                } catch (qp1 unused4) {
                    throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
                }
            default:
                rf1 rf1Var7 = yd1.f14845a;
                if (!((String) n8Var.f10801b).equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
                }
                try {
                    qo1 qo1Var7 = (qo1) n8Var.f10802c;
                    yo1 yo1Var7 = yo1.f15347a;
                    int i15 = jo1.f9456a;
                    ii1 ii1VarB = ii1.B(qo1Var7, yo1.f15348b);
                    if (ii1VarB.z() == 0) {
                        return yc1.I(yd1.b((wb1) n8Var.f10804e), new ps0(pn1.a(ii1VarB.A().a()), 9), (Integer) n8Var.f10805f);
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (qp1 unused5) {
                    throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.sf1
    public ju0 c(ub1 ub1Var) throws GeneralSecurityException {
        switch (this.f7994a) {
            case 1:
                ed1 ed1Var = (ed1) ub1Var;
                rf1 rf1Var = gd1.f8257a;
                wb1 wb1VarA = gd1.a(ed1Var.f7629b);
                uj1 uj1VarB = vj1.B();
                String str = ed1Var.f7628a;
                uj1VarB.c();
                ((vj1) uj1VarB.f6964b).D(str);
                return ju0.c(wb1VarA, ((vj1) uj1VarB.e()).a(), "type.googleapis.com/google.crypto.tink.KmsAeadKey");
            case 5:
                id1 id1Var = (id1) ub1Var;
                rf1 rf1Var2 = jd1.f9380a;
                return ju0.c(jd1.a(id1Var.f9020a), jd1.b(id1Var).a(), "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
            case 11:
                nc1 nc1Var = (nc1) ub1Var;
                rf1 rf1Var3 = rd1.f12398a;
                wb1 wb1VarA2 = rd1.a(nc1Var.f10865e);
                lh1 lh1VarC = mh1.C();
                ph1 ph1VarB = qh1.B();
                rh1 rh1VarA = sh1.A();
                int i4 = nc1Var.f10863c;
                rh1VarA.c();
                ((sh1) rh1VarA.f6964b).C(i4);
                sh1 sh1Var = (sh1) rh1VarA.e();
                ph1VarB.c();
                ((qh1) ph1VarB.f6964b).D(sh1Var);
                int i10 = nc1Var.f10861a;
                ph1VarB.c();
                ((qh1) ph1VarB.f6964b).E(i10);
                qh1 qh1Var = (qh1) ph1VarB.e();
                lh1VarC.c();
                ((mh1) lh1VarC.f6964b).D(qh1Var);
                bj1 bj1VarD = cj1.D();
                ej1 ej1VarD = rd1.d(nc1Var);
                bj1VarD.c();
                ((cj1) bj1VarD.f6964b).F(ej1VarD);
                int i11 = nc1Var.f10862b;
                bj1VarD.c();
                ((cj1) bj1VarD.f6964b).G(i11);
                cj1 cj1Var = (cj1) bj1VarD.e();
                lh1VarC.c();
                ((mh1) lh1VarC.f6964b).E(cj1Var);
                return ju0.c(wb1VarA2, ((mh1) lh1VarC.e()).a(), "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
            case 15:
                rc1 rc1Var = (rc1) ub1Var;
                rf1 rf1Var4 = sd1.f12804a;
                wb1 wb1VarA3 = sd1.a(rc1Var.f12396c);
                vh1 vh1VarC = wh1.C();
                xh1 xh1VarA = yh1.A();
                int i12 = rc1Var.f12395b;
                xh1VarA.c();
                ((yh1) xh1VarA.f6964b).C(i12);
                yh1 yh1Var = (yh1) xh1VarA.e();
                vh1VarC.c();
                ((wh1) vh1VarC.f6964b).D(yh1Var);
                int i13 = rc1Var.f12394a;
                vh1VarC.c();
                ((wh1) vh1VarC.f6964b).E(i13);
                return ju0.c(wb1VarA3, ((wh1) vh1VarC.e()).a(), "type.googleapis.com/google.crypto.tink.AesEaxKey");
            case 19:
                uc1 uc1Var = (uc1) ub1Var;
                rf1 rf1Var5 = ud1.f13569a;
                wb1 wb1VarA4 = ud1.a(uc1Var.f13567b);
                bi1 bi1VarC = ci1.C();
                int i14 = uc1Var.f13566a;
                bi1VarC.c();
                ((ci1) bi1VarC.f6964b).D(i14);
                return ju0.c(wb1VarA4, ((ci1) bi1VarC.e()).a(), "type.googleapis.com/google.crypto.tink.AesGcmKey");
            case 23:
                xc1 xc1Var = (xc1) ub1Var;
                rf1 rf1Var6 = wd1.f14170a;
                wb1 wb1VarA5 = wd1.a(xc1Var.f14520b);
                fi1 fi1VarC = gi1.C();
                int i15 = xc1Var.f14519a;
                fi1VarC.c();
                ((gi1) fi1VarC.f6964b).D(i15);
                return ju0.c(wb1VarA5, ((gi1) fi1VarC.e()).a(), "type.googleapis.com/google.crypto.tink.AesGcmSivKey");
            default:
                rf1 rf1Var7 = yd1.f14845a;
                return ju0.c(yd1.a(((ad1) ub1Var).f6205a), ji1.A().a(), "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        }
    }

    @Override // com.google.android.gms.internal.ads.qf1
    public ub1 e(ju0 ju0Var) throws GeneralSecurityException {
        ob1 ob1Var;
        switch (this.f7994a) {
            case 2:
                rf1 rf1Var = jd1.f9380a;
                String str = (String) ju0Var.f9494b;
                if (!str.equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
                }
                try {
                    qo1 qo1Var = (qo1) ju0Var.f9495c;
                    yo1 yo1Var = yo1.f15347a;
                    int i4 = jo1.f9456a;
                    return jd1.c(ak1.B(qo1Var, yo1.f15348b), (wb1) ju0Var.f9496d);
                } catch (qp1 e10) {
                    throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e10);
                }
            case 8:
                rf1 rf1Var2 = rd1.f12398a;
                String str2 = (String) ju0Var.f9494b;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ".concat(String.valueOf(str2)));
                }
                try {
                    qo1 qo1Var2 = (qo1) ju0Var.f9495c;
                    yo1 yo1Var2 = yo1.f15347a;
                    int i10 = jo1.f9456a;
                    mh1 mh1VarB = mh1.B(qo1Var2, yo1.f15348b);
                    if (mh1VarB.A().B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    fj fjVar = new fj(6);
                    fjVar.b(mh1VarB.z().A());
                    fjVar.g(mh1VarB.A().A());
                    fjVar.j(mh1VarB.z().z().z());
                    fjVar.k(mh1VarB.A().z().A());
                    fjVar.f8025e = rd1.c(mh1VarB.A().z().z());
                    fjVar.f8026f = rd1.b((wb1) ju0Var.f9496d);
                    return fjVar.m();
                } catch (qp1 e11) {
                    throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e11);
                }
            case 12:
                rf1 rf1Var3 = sd1.f12804a;
                String str3 = (String) ju0Var.f9494b;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ".concat(String.valueOf(str3)));
                }
                try {
                    qo1 qo1Var3 = (qo1) ju0Var.f9495c;
                    yo1 yo1Var3 = yo1.f15347a;
                    int i11 = jo1.f9456a;
                    wh1 wh1VarB = wh1.B(qo1Var3, yo1.f15348b);
                    qc1 qc1Var = new qc1(0);
                    qc1Var.a(wh1VarB.A());
                    qc1Var.c(wh1VarB.z().z());
                    qc1Var.d();
                    qc1Var.f11992e = sd1.b((wb1) ju0Var.f9496d);
                    return qc1Var.e();
                } catch (qp1 e12) {
                    throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e12);
                }
            case 16:
                rf1 rf1Var4 = ud1.f13569a;
                String str4 = (String) ju0Var.f9494b;
                if (!str4.equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(str4)));
                }
                try {
                    qo1 qo1Var4 = (qo1) ju0Var.f9495c;
                    yo1 yo1Var4 = yo1.f15347a;
                    int i12 = jo1.f9456a;
                    ci1 ci1VarB = ci1.B(qo1Var4, yo1.f15348b);
                    if (ci1VarB.A() != 0) {
                        throw new GeneralSecurityException("Only version 0 parameters are accepted");
                    }
                    qc1 qc1Var2 = new qc1(1);
                    qc1Var2.a(ci1VarB.z());
                    qc1Var2.b();
                    qc1Var2.d();
                    qc1Var2.f11992e = ud1.b((wb1) ju0Var.f9496d);
                    return qc1Var2.f();
                } catch (qp1 e13) {
                    throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e13);
                }
            case 20:
                rf1 rf1Var5 = wd1.f14170a;
                String str5 = (String) ju0Var.f9494b;
                if (!str5.equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ".concat(String.valueOf(str5)));
                }
                try {
                    qo1 qo1Var5 = (qo1) ju0Var.f9495c;
                    yo1 yo1Var5 = yo1.f15347a;
                    int i13 = jo1.f9456a;
                    gi1 gi1VarB = gi1.B(qo1Var5, yo1.f15348b);
                    if (gi1VarB.A() != 0) {
                        throw new GeneralSecurityException("Only version 0 parameters are accepted");
                    }
                    int iZ = gi1VarB.z();
                    if (iZ == 16 || iZ == 32) {
                        return new xc1(iZ, wd1.b((wb1) ju0Var.f9496d));
                    }
                    throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(iZ)));
                } catch (qp1 e14) {
                    throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e14);
                }
            case 24:
                rf1 rf1Var6 = yd1.f14845a;
                String str6 = (String) ju0Var.f9494b;
                if (!str6.equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(str6)));
                }
                try {
                    qo1 qo1Var6 = (qo1) ju0Var.f9495c;
                    yo1 yo1Var6 = yo1.f15347a;
                    int i14 = jo1.f9456a;
                    ji1.z(qo1Var6, yo1.f15348b);
                    return new ad1(yd1.b((wb1) ju0Var.f9496d));
                } catch (qp1 e15) {
                    throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e15);
                }
            default:
                rf1 rf1Var7 = ie1.f9030a;
                String str7 = (String) ju0Var.f9494b;
                if (!str7.equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(str7)));
                }
                try {
                    qo1 qo1Var7 = (qo1) ju0Var.f9495c;
                    yo1 yo1Var7 = yo1.f15347a;
                    int i15 = jo1.f9456a;
                    wk1 wk1VarB = wk1.B(qo1Var7, yo1.f15348b);
                    if (wk1VarB.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 parameters are accepted");
                    }
                    wb1 wb1Var = (wb1) ju0Var.f9496d;
                    if (wb1Var == wb1.f14154d) {
                        ob1Var = ob1.f11279l;
                    } else {
                        if (wb1Var != wb1.f14156f) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(wb1Var.f14158b));
                        }
                        ob1Var = ob1.f11280m;
                    }
                    return nd1.b(ob1Var, wk1VarB.A().z());
                } catch (qp1 e16) {
                    throw new GeneralSecurityException("Parsing XAesGcmParameters failed: ", e16);
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.xf1, com.google.android.gms.internal.ads.bf1
    public Object a(tt ttVar) {
        switch (this.f7994a) {
            case 6:
                ld1 ld1Var = (ld1) ttVar;
                ld1Var.getClass();
                return new ge1(((pn1) ld1Var.O.f11737b).b(), ld1Var.P, ld1Var.N.f10869b);
            default:
                od1 od1Var = (od1) ttVar;
                wf1 wf1Var = pd1.f11626a;
                try {
                    xd1.b();
                    return new je1(((pn1) od1Var.O.f11737b).b(), od1Var.P.b(), xd1.b().getProvider());
                } catch (GeneralSecurityException unused) {
                    return new de1(3, ((pn1) od1Var.O.f11737b).b(), od1Var.P.b());
                }
        }
    }
}
