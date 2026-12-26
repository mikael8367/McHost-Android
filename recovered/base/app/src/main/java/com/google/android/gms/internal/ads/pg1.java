package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class pg1 {
    static {
        int i4 = ck1.zza;
        try {
            a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    public static void a() throws GeneralSecurityException {
        sg1 sg1Var = sg1.f12842a;
        mf1 mf1Var = mf1.f10594b;
        mf1Var.b(sg1.f12842a);
        mf1Var.a(sg1.f12843b);
        mf1Var.b(kg1.f9827a);
        int i4 = mg1.f10609f;
        if (!bp1.t(i4)) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        u50 u50Var = wg1.f14205a;
        nf1 nf1Var = nf1.f10886b;
        nf1Var.c(wg1.f14206b);
        nf1Var.d(wg1.f14207c);
        nf1Var.a(wg1.f14208d);
        nf1Var.b(wg1.f14209e);
        mf1Var.a(mg1.f10604a);
        mf1Var.a(mg1.f10605b);
        lf1 lf1Var = lf1.f10213b;
        HashMap map = new HashMap();
        map.put("HMAC_SHA256_128BITTAG", tg1.f13251a);
        qc1 qc1Var = new qc1(3);
        qc1Var.a(32);
        qc1Var.c(16);
        mc1 mc1Var = mc1.L;
        qc1Var.f11992e = mc1Var;
        ng1 ng1Var = ng1.f10894d;
        qc1Var.f11991d = ng1Var;
        map.put("HMAC_SHA256_128BITTAG_RAW", qc1Var.g());
        qc1 qc1Var2 = new qc1(3);
        qc1Var2.a(32);
        qc1Var2.c(32);
        mc1 mc1Var2 = mc1.I;
        qc1Var2.f11992e = mc1Var2;
        qc1Var2.f11991d = ng1Var;
        map.put("HMAC_SHA256_256BITTAG", qc1Var2.g());
        qc1 qc1Var3 = new qc1(3);
        qc1Var3.a(32);
        qc1Var3.c(32);
        qc1Var3.f11992e = mc1Var;
        qc1Var3.f11991d = ng1Var;
        map.put("HMAC_SHA256_256BITTAG_RAW", qc1Var3.g());
        qc1 qc1Var4 = new qc1(3);
        qc1Var4.a(64);
        qc1Var4.c(16);
        qc1Var4.f11992e = mc1Var2;
        ng1 ng1Var2 = ng1.f10896f;
        qc1Var4.f11991d = ng1Var2;
        map.put("HMAC_SHA512_128BITTAG", qc1Var4.g());
        qc1 qc1Var5 = new qc1(3);
        qc1Var5.a(64);
        qc1Var5.c(16);
        qc1Var5.f11992e = mc1Var;
        qc1Var5.f11991d = ng1Var2;
        map.put("HMAC_SHA512_128BITTAG_RAW", qc1Var5.g());
        qc1 qc1Var6 = new qc1(3);
        qc1Var6.a(64);
        qc1Var6.c(32);
        qc1Var6.f11992e = mc1Var2;
        qc1Var6.f11991d = ng1Var2;
        map.put("HMAC_SHA512_256BITTAG", qc1Var6.g());
        qc1 qc1Var7 = new qc1(3);
        qc1Var7.a(64);
        qc1Var7.c(32);
        qc1Var7.f11992e = mc1Var;
        qc1Var7.f11991d = ng1Var2;
        map.put("HMAC_SHA512_256BITTAG_RAW", qc1Var7.g());
        map.put("HMAC_SHA512_512BITTAG", tg1.f13252b);
        qc1 qc1Var8 = new qc1(3);
        qc1Var8.a(64);
        qc1Var8.c(64);
        qc1Var8.f11992e = mc1Var;
        qc1Var8.f11991d = ng1Var2;
        map.put("HMAC_SHA512_512BITTAG_RAW", qc1Var8.g());
        lf1Var.b(Collections.unmodifiableMap(map));
        if1 if1Var = if1.f9037b;
        if1Var.a(mg1.f10608e, og1.class);
        kf1.f9816b.a(mg1.f10607d, og1.class);
        xe1 xe1Var = xe1.f14558d;
        xe1Var.c(mg1.f10606c, i4, true);
        if (ne1.a()) {
            return;
        }
        wf1 wf1Var = hg1.f8653a;
        if (!bp1.t(1)) {
            throw new GeneralSecurityException("Registering AES CMAC is not supported in FIPS mode");
        }
        nf1Var.c(ug1.f13586a);
        nf1Var.d(ug1.f13587b);
        nf1Var.a(ug1.f13588c);
        nf1Var.b(ug1.f13589d);
        if1Var.a(jc1.f9363l, ig1.class);
        mf1Var.a(hg1.f8653a);
        mf1Var.a(hg1.f8654b);
        HashMap map2 = new HashMap();
        ig1 ig1Var = tg1.f13253c;
        map2.put("AES_CMAC", ig1Var);
        map2.put("AES256_CMAC", ig1Var);
        ju0 ju0Var = new ju0(10);
        ju0Var.d(32);
        ju0Var.g(16);
        ju0Var.f9496d = wb1.Q;
        map2.put("AES256_CMAC_RAW", ju0Var.n());
        lf1Var.b(Collections.unmodifiableMap(map2));
        xe1Var.a(hg1.f8655c, true);
    }
}
