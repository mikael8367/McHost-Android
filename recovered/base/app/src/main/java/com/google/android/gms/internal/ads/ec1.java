package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ec1 {
    static {
        int i4 = ck1.zza;
        try {
            a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    public static void a() {
        hc1 hc1Var = hc1.f8611a;
        mf1 mf1Var = mf1.f10594b;
        mf1Var.b(hc1.f8611a);
        mf1Var.a(hc1.f8612b);
        pg1.a();
        int i4 = lc1.f10103e;
        if (!bp1.t(i4)) {
            throw new GeneralSecurityException("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        nf1 nf1Var = nf1.f10886b;
        nf1Var.c(rd1.f12398a);
        nf1Var.d(rd1.f12399b);
        nf1Var.a(rd1.f12400c);
        nf1Var.b(rd1.f12401d);
        mf1Var.a(lc1.f10099a);
        lf1 lf1Var = lf1.f10213b;
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256", kd1.f9800e);
        fj fjVar = new fj(6);
        fjVar.b(16);
        fjVar.g(32);
        fjVar.k(16);
        fjVar.j(16);
        mc1 mc1Var = mc1.f10571e;
        fjVar.f8025e = mc1Var;
        ob1 ob1Var = ob1.f11276h;
        fjVar.f8026f = ob1Var;
        map.put("AES128_CTR_HMAC_SHA256_RAW", fjVar.m());
        map.put("AES256_CTR_HMAC_SHA256", kd1.f9801f);
        fj fjVar2 = new fj(6);
        fjVar2.b(32);
        fjVar2.g(32);
        fjVar2.k(32);
        fjVar2.j(16);
        fjVar2.f8025e = mc1Var;
        fjVar2.f8026f = ob1Var;
        map.put("AES256_CTR_HMAC_SHA256_RAW", fjVar2.m());
        lf1Var.b(Collections.unmodifiableMap(map));
        kf1 kf1Var = kf1.f9816b;
        kf1Var.a(lc1.f10101c, nc1.class);
        if1 if1Var = if1.f9037b;
        if1Var.a(lc1.f10102d, nc1.class);
        xe1 xe1Var = xe1.f14558d;
        xe1Var.c(lc1.f10100b, i4, true);
        int i10 = tc1.f13208e;
        if (!bp1.t(i10)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        nf1Var.c(ud1.f13569a);
        nf1Var.d(ud1.f13570b);
        nf1Var.a(ud1.f13571c);
        nf1Var.b(ud1.f13572d);
        mf1Var.a(tc1.f13204a);
        HashMap map2 = new HashMap();
        map2.put("AES128_GCM", kd1.f9796a);
        qc1 qc1Var = new qc1(1);
        qc1Var.b();
        qc1Var.a(16);
        qc1Var.d();
        wb1 wb1Var = wb1.G;
        qc1Var.f11992e = wb1Var;
        map2.put("AES128_GCM_RAW", qc1Var.f());
        map2.put("AES256_GCM", kd1.f9797b);
        qc1 qc1Var2 = new qc1(1);
        qc1Var2.b();
        qc1Var2.a(32);
        qc1Var2.d();
        qc1Var2.f11992e = wb1Var;
        map2.put("AES256_GCM_RAW", qc1Var2.f());
        lf1Var.b(Collections.unmodifiableMap(map2));
        kf1Var.a(tc1.f13206c, uc1.class);
        if1Var.a(tc1.f13207d, uc1.class);
        xe1Var.c(tc1.f13205b, i10, true);
        if (ne1.a()) {
            return;
        }
        wf1 wf1Var = pc1.f11619a;
        if (!bp1.t(1)) {
            throw new GeneralSecurityException("Registering AES EAX is not supported in FIPS mode");
        }
        nf1Var.c(sd1.f12804a);
        nf1Var.d(sd1.f12805b);
        nf1Var.a(sd1.f12806c);
        nf1Var.b(sd1.f12807d);
        mf1Var.a(pc1.f11619a);
        HashMap map3 = new HashMap();
        map3.put("AES128_EAX", kd1.f9798c);
        qc1 qc1Var3 = new qc1(0);
        qc1Var3.c(16);
        qc1Var3.a(16);
        qc1Var3.d();
        vb1 vb1Var = vb1.j;
        qc1Var3.f11992e = vb1Var;
        map3.put("AES128_EAX_RAW", qc1Var3.e());
        map3.put("AES256_EAX", kd1.f9799d);
        qc1 qc1Var4 = new qc1(0);
        qc1Var4.c(16);
        qc1Var4.a(32);
        qc1Var4.d();
        qc1Var4.f11992e = vb1Var;
        map3.put("AES256_EAX_RAW", qc1Var4.e());
        lf1Var.b(Collections.unmodifiableMap(map3));
        if1Var.a(pc1.f11621c, rc1.class);
        xe1Var.a(pc1.f11620b, true);
        wf1 wf1Var2 = wc1.f14167a;
        mc1 mc1Var2 = mc1.F;
        if (!bp1.t(1)) {
            throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
        }
        nf1Var.c(wd1.f14170a);
        nf1Var.d(wd1.f14171b);
        nf1Var.a(wd1.f14172c);
        nf1Var.b(wd1.f14173d);
        HashMap map4 = new HashMap();
        mc1 mc1Var3 = mc1.D;
        map4.put("AES128_GCM_SIV", new xc1(16, mc1Var3));
        map4.put("AES128_GCM_SIV_RAW", new xc1(16, mc1Var2));
        map4.put("AES256_GCM_SIV", new xc1(32, mc1Var3));
        map4.put("AES256_GCM_SIV_RAW", new xc1(32, mc1Var2));
        lf1Var.b(Collections.unmodifiableMap(map4));
        kf1Var.a(kc1.f9779c, xc1.class);
        if1Var.a(jc1.f9357e, xc1.class);
        mf1Var.a(wc1.f14167a);
        xe1Var.a(wc1.f14168b, true);
        wf1 wf1Var3 = zc1.f15625a;
        if (!bp1.t(1)) {
            throw new GeneralSecurityException("Registering ChaCha20Poly1305 is not supported in FIPS mode");
        }
        nf1Var.c(yd1.f14845a);
        nf1Var.d(yd1.f14846b);
        nf1Var.a(yd1.f14847c);
        nf1Var.b(yd1.f14848d);
        mf1Var.a(zc1.f15625a);
        if1Var.a(jc1.f9358f, ad1.class);
        HashMap map5 = new HashMap();
        map5.put("CHACHA20_POLY1305", new ad1(ob1.f11277i));
        map5.put("CHACHA20_POLY1305_RAW", new ad1(ob1.f11278k));
        lf1Var.b(Collections.unmodifiableMap(map5));
        xe1Var.a(zc1.f15626b, true);
        wf1 wf1Var4 = bd1.f6547a;
        if (!bp1.t(1)) {
            throw new GeneralSecurityException("Registering KMS AEAD is not supported in FIPS mode");
        }
        nf1Var.c(gd1.f8257a);
        nf1Var.d(gd1.f8258b);
        nf1Var.a(gd1.f8259c);
        nf1Var.b(gd1.f8260d);
        mf1Var.a(bd1.f6547a);
        if1Var.a(bd1.f6549c, ed1.class);
        xe1Var.a(bd1.f6548b, true);
        df1 df1Var = cd1.f6855a;
        if (!bp1.t(1)) {
            throw new GeneralSecurityException("Registering KMS Envelope AEAD is not supported in FIPS mode");
        }
        nf1Var.c(jd1.f9380a);
        nf1Var.d(jd1.f9381b);
        nf1Var.a(jd1.f9382c);
        nf1Var.b(jd1.f9383d);
        if1Var.a(cd1.f6856b, id1.class);
        mf1Var.a(cd1.f6857c);
        xe1Var.a(cd1.f6855a, true);
        wf1 wf1Var5 = pd1.f11626a;
        if (!bp1.t(1)) {
            throw new GeneralSecurityException("Registering XChaCha20Poly1305 is not supported in FIPS mode");
        }
        nf1Var.c(ke1.f9808a);
        nf1Var.d(ke1.f9809b);
        nf1Var.a(ke1.f9810c);
        nf1Var.b(ke1.f9811d);
        mf1Var.a(pd1.f11626a);
        HashMap map6 = new HashMap();
        map6.put("XCHACHA20_POLY1305", new qd1(vb1.f13854m));
        map6.put("XCHACHA20_POLY1305_RAW", new qd1(vb1.f13856o));
        lf1Var.b(Collections.unmodifiableMap(map6));
        if1Var.a(pd1.f11629d, qd1.class);
        kf1Var.a(pd1.f11628c, qd1.class);
        xe1Var.a(pd1.f11627b, true);
        wf1 wf1Var6 = md1.f10584a;
        nf1Var.c(ie1.f9030a);
        nf1Var.d(ie1.f9031b);
        nf1Var.a(ie1.f9032c);
        nf1Var.b(ie1.f9033d);
        HashMap map7 = new HashMap();
        map7.put("XAES_256_GCM_192_BIT_NONCE", kd1.f9802g);
        map7.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", kd1.f9803h);
        map7.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", kd1.f9804i);
        map7.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", kd1.j);
        lf1Var.b(Collections.unmodifiableMap(map7));
        mf1Var.a(md1.f10584a);
        if1Var.a(jc1.f9361i, nd1.class);
    }
}
