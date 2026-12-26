package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jc1 implements we1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ jc1 f9354b = new jc1(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ jc1 f9355c = new jc1(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ jc1 f9356d = new jc1(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ jc1 f9357e = new jc1(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ jc1 f9358f = new jc1(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ jc1 f9359g = new jc1(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ jc1 f9360h = new jc1(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ jc1 f9361i = new jc1(7);
    public static final /* synthetic */ jc1 j = new jc1(8);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ jc1 f9362k = new jc1(9);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ jc1 f9363l = new jc1(10);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ jc1 f9364m = new jc1(11);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ jc1 f9365n = new jc1(12);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ jc1 f9366o = new jc1(13);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ jc1 f9367p = new jc1(14);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ jc1 f9368q = new jc1(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9369a;

    public /* synthetic */ jc1(int i4) {
        this.f9369a = i4;
    }

    @Override // com.google.android.gms.internal.ads.we1
    public final tt a(ub1 ub1Var, Integer num) throws GeneralSecurityException {
        switch (this.f9369a) {
            case 0:
                nc1 nc1Var = (nc1) ub1Var;
                wf1 wf1Var = lc1.f10099a;
                int i4 = nc1Var.f10861a;
                if (i4 != 16 && i4 != 32) {
                    throw new GeneralSecurityException("AES key size must be 16 or 32 bytes");
                }
                hx hxVar = new hx(29);
                hxVar.f8821b = nc1Var;
                hxVar.f8824e = num;
                hxVar.f8822c = ps0.a(i4);
                hxVar.f8823d = ps0.a(nc1Var.f10862b);
                return hxVar.t();
            case 1:
                rc1 rc1Var = (rc1) ub1Var;
                wf1 wf1Var2 = pc1.f11619a;
                int i10 = rc1Var.f12394a;
                if (i10 == 24) {
                    throw new GeneralSecurityException("192 bit AES EAX Parameters are not valid");
                }
                ju0 ju0Var = new ju0(5, false);
                ju0Var.f9494b = rc1Var;
                ju0Var.f9496d = num;
                ju0Var.f9495c = ps0.a(i10);
                return ju0Var.j();
            case 2:
                uc1 uc1Var = (uc1) ub1Var;
                wf1 wf1Var3 = tc1.f13204a;
                int i11 = uc1Var.f13566a;
                if (i11 == 24) {
                    throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
                }
                ju0 ju0Var2 = new ju0(6, false);
                ju0Var2.f9494b = uc1Var;
                ju0Var2.f9496d = num;
                ju0Var2.f9495c = ps0.a(i11);
                return ju0Var2.k();
            case 3:
                xc1 xc1Var = (xc1) ub1Var;
                wf1 wf1Var4 = wc1.f14167a;
                ju0 ju0Var3 = new ju0(7, false);
                ju0Var3.f9494b = xc1Var;
                ju0Var3.f9496d = num;
                ju0Var3.f9495c = ps0.a(xc1Var.f14519a);
                return ju0Var3.l();
            case 4:
                wf1 wf1Var5 = zc1.f15625a;
                return yc1.I(((ad1) ub1Var).f6205a, ps0.a(32), num);
            case 5:
                wf1 wf1Var6 = bd1.f6547a;
                return dd1.I((ed1) ub1Var, num);
            case 6:
                df1 df1Var = cd1.f6855a;
                return hd1.I((id1) ub1Var, num);
            case 7:
                return ld1.I((nd1) ub1Var, ps0.a(32), num);
            case 8:
                wf1 wf1Var7 = pd1.f11626a;
                return od1.I(((qd1) ub1Var).f12030a, ps0.a(32), num);
            case 9:
                if1 if1Var = if1.f9037b;
                ju0 ju0Var4 = ((gf1) ub1Var).f8268a;
                xe1 xe1Var = xe1.f14558d;
                String str = (String) ju0Var4.f9494b;
                df1 df1VarD = xe1Var.d(str);
                if (!((Boolean) xe1Var.f14560b.get(str)).booleanValue()) {
                    throw new GeneralSecurityException("Creating new keys is not allowed.");
                }
                ju0 ju0VarC = ju0.c(wb1.f14156f, (qo1) ju0Var4.f9495c, df1VarD.f7263a);
                nf1 nf1Var = nf1.f10886b;
                n8 n8VarD = ((eg1) nf1Var.f10887a.get()).d(if1.f9037b.b(((eg1) nf1Var.f10887a.get()).e(ju0VarC), null));
                fj1 fj1VarB = gj1.B();
                String str2 = (String) n8VarD.f10801b;
                fj1VarB.c();
                ((gj1) fj1VarB.f6964b).D(str2);
                qo1 qo1Var = (qo1) n8VarD.f10802c;
                fj1VarB.c();
                ((gj1) fj1VarB.f6964b).E(qo1Var);
                int iR = r41.r((vb1) n8VarD.f10803d);
                fj1VarB.c();
                ((gj1) fj1VarB.f6964b).G(iR);
                gj1 gj1Var = (gj1) fj1VarB.e();
                return new ff1(n8.b(gj1Var.z(), gj1Var.A(), r41.A(gj1Var.F()), (wb1) ju0Var4.f9496d, num));
            case 10:
                ig1 ig1Var = (ig1) ub1Var;
                wf1 wf1Var8 = hg1.f8653a;
                int i12 = ig1Var.f9056a;
                if (i12 != 32) {
                    throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
                }
                ju0 ju0Var5 = new ju0(9, false);
                ju0Var5.f9494b = ig1Var;
                ju0Var5.f9495c = ps0.a(i12);
                ju0Var5.f9496d = num;
                return ju0Var5.m();
            case 11:
                og1 og1Var = (og1) ub1Var;
                wf1 wf1Var9 = mg1.f10604a;
                ju0 ju0Var6 = new ju0(11, false);
                ju0Var6.f9494b = og1Var;
                ju0Var6.f9495c = ps0.a(og1Var.f11321a);
                ju0Var6.f9496d = num;
                return ju0Var6.o();
            case 12:
                el1 el1Var = (el1) ub1Var;
                if (ne1.a() && !ne1.b().booleanValue()) {
                    throw new GeneralSecurityException("Cannot create EcdsaPrivateKey in FIPS mode without FIPS module");
                }
                ECParameterSpec eCParameterSpec = el1Var.f7667b.f7319b;
                KeyPairGenerator keyPairGenerator = (KeyPairGenerator) dn1.f7344f.f7346a.zza("EC");
                keyPairGenerator.initialize(eCParameterSpec);
                KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                ECPublicKey eCPublicKey = (ECPublicKey) keyPairGenerateKeyPair.getPublic();
                ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairGenerateKeyPair.getPrivate();
                ju0 ju0Var7 = new ju0(12, false);
                ju0Var7.f9494b = el1Var;
                ju0Var7.f9496d = num;
                ju0Var7.f9495c = eCPublicKey.getW();
                gl1 gl1VarP = ju0Var7.p();
                u50 u50Var = new u50(20);
                u50Var.f13491b = gl1VarP;
                u50Var.f13492c = new tk0(eCPrivateKey.getS(), 12);
                return u50Var.z();
            case 13:
                il1 il1Var = (il1) ub1Var;
                if (ne1.a()) {
                    throw new GeneralSecurityException("Cannot create a new Ed25519 Key as FIPS mode is enabled.");
                }
                byte[] bArrA = dg1.a(32);
                if (bArrA.length != 32) {
                    throw new IllegalArgumentException("Given secret seed length is not 32");
                }
                return jl1.I(ll1.I(il1Var.f9079a, pn1.a(Arrays.copyOf(hf1.l(hf1.q(bArrA)), 32)), num), new ps0(pn1.a(Arrays.copyOf(bArrA, bArrA.length)), 9));
            case 14:
                rl1 rl1Var = (rl1) ub1Var;
                KeyPairGenerator keyPairGenerator2 = (KeyPairGenerator) dn1.f7344f.f7346a.zza("RSA");
                keyPairGenerator2.initialize(new RSAKeyGenParameterSpec(rl1Var.f12441a, new BigInteger(1, rl1Var.f12442b.toByteArray())));
                KeyPair keyPairGenerateKeyPair2 = keyPairGenerator2.generateKeyPair();
                RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair2.getPublic();
                RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair2.getPrivate();
                ju0 ju0Var8 = new ju0(13, false);
                ju0Var8.f9494b = rl1Var;
                ju0Var8.f9495c = rSAPublicKey.getModulus();
                ju0Var8.f9496d = num;
                tl1 tl1VarQ = ju0Var8.q();
                y7 y7Var = new y7(false);
                y7Var.f14784a = tl1VarQ;
                tk0 tk0Var = new tk0(rSAPrivateCrtKey.getPrimeP(), 12);
                tk0 tk0Var2 = new tk0(rSAPrivateCrtKey.getPrimeQ(), 12);
                y7Var.f14786c = tk0Var;
                y7Var.f14787d = tk0Var2;
                y7Var.f14785b = new tk0(rSAPrivateCrtKey.getPrivateExponent(), 12);
                tk0 tk0Var3 = new tk0(rSAPrivateCrtKey.getPrimeExponentP(), 12);
                tk0 tk0Var4 = new tk0(rSAPrivateCrtKey.getPrimeExponentQ(), 12);
                y7Var.f14788e = tk0Var3;
                y7Var.f14789f = tk0Var4;
                y7Var.C = new tk0(rSAPrivateCrtKey.getCrtCoefficient(), 12);
                return y7Var.h();
            default:
                yl1 yl1Var = (yl1) ub1Var;
                KeyPairGenerator keyPairGenerator3 = (KeyPairGenerator) dn1.f7344f.f7346a.zza("RSA");
                keyPairGenerator3.initialize(new RSAKeyGenParameterSpec(yl1Var.f15323a, new BigInteger(1, yl1Var.f15324b.toByteArray())));
                KeyPair keyPairGenerateKeyPair3 = keyPairGenerator3.generateKeyPair();
                RSAPublicKey rSAPublicKey2 = (RSAPublicKey) keyPairGenerateKeyPair3.getPublic();
                RSAPrivateCrtKey rSAPrivateCrtKey2 = (RSAPrivateCrtKey) keyPairGenerateKeyPair3.getPrivate();
                ju0 ju0Var9 = new ju0(14, false);
                ju0Var9.f9494b = yl1Var;
                ju0Var9.f9495c = rSAPublicKey2.getModulus();
                ju0Var9.f9496d = num;
                am1 am1VarR = ju0Var9.r();
                y7 y7Var2 = new y7(false);
                y7Var2.f14784a = am1VarR;
                tk0 tk0Var5 = new tk0(rSAPrivateCrtKey2.getPrimeP(), 12);
                tk0 tk0Var6 = new tk0(rSAPrivateCrtKey2.getPrimeQ(), 12);
                y7Var2.f14786c = tk0Var5;
                y7Var2.f14787d = tk0Var6;
                y7Var2.f14785b = new tk0(rSAPrivateCrtKey2.getPrivateExponent(), 12);
                tk0 tk0Var7 = new tk0(rSAPrivateCrtKey2.getPrimeExponentP(), 12);
                tk0 tk0Var8 = new tk0(rSAPrivateCrtKey2.getPrimeExponentQ(), 12);
                y7Var2.f14788e = tk0Var7;
                y7Var2.f14789f = tk0Var8;
                y7Var2.C = new tk0(rSAPrivateCrtKey2.getCrtCoefficient(), 12);
                return y7Var2.i();
        }
    }
}
