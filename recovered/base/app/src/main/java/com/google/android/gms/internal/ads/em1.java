package com.google.android.gms.internal.ads;

import com.google.protobuf.CodedOutputStream;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class em1 {
    static {
        int i4 = ck1.zza;
        try {
            a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    public static void a() throws GeneralSecurityException {
        nl1 nl1Var = nl1.f10933a;
        mf1 mf1Var = mf1.f10594b;
        mf1Var.b(nl1.f10933a);
        mf1Var.a(nl1.f10934b);
        mf1Var.b(ol1.f11357a);
        mf1Var.a(ol1.f11358b);
        int i4 = hl1.f8684f;
        if (!bp1.t(i4)) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto module is not available.");
        }
        nf1 nf1Var = nf1.f10886b;
        nf1Var.c(hm1.f8693a);
        nf1Var.d(hm1.f8694b);
        nf1Var.a(hm1.f8695c);
        nf1Var.b(hm1.f8696d);
        nf1Var.a(hm1.f8697e);
        nf1Var.b(hm1.f8698f);
        lf1 lf1Var = lf1.f10213b;
        HashMap map = new HashMap();
        map.put("ECDSA_P256", ml1.f10628a);
        map.put("ECDSA_P256_IEEE_P1363", ml1.f10631d);
        qc1 qc1Var = new qc1(4);
        qc1Var.f11991d = ob1.f11281n;
        qc1Var.f11990c = dl1.f7315c;
        qc1Var.f11989b = vb1.f13857p;
        qc1Var.f11992e = wb1.U;
        map.put("ECDSA_P256_RAW", qc1Var.h());
        map.put("ECDSA_P256_IEEE_P1363_WITHOUT_PREFIX", ml1.f10633f);
        map.put("ECDSA_P384", ml1.f10629b);
        map.put("ECDSA_P384_IEEE_P1363", ml1.f10632e);
        qc1 qc1Var2 = new qc1(4);
        qc1Var2.f11991d = ob1.f11283p;
        dl1 dl1Var = dl1.f7316d;
        qc1Var2.f11990c = dl1Var;
        vb1 vb1Var = vb1.f13858q;
        qc1Var2.f11989b = vb1Var;
        wb1 wb1Var = wb1.R;
        qc1Var2.f11992e = wb1Var;
        map.put("ECDSA_P384_SHA512", qc1Var2.h());
        qc1 qc1Var3 = new qc1(4);
        qc1Var3.f11991d = ob1.f11282o;
        qc1Var3.f11990c = dl1Var;
        qc1Var3.f11989b = vb1Var;
        qc1Var3.f11992e = wb1Var;
        map.put("ECDSA_P384_SHA384", qc1Var3.h());
        map.put("ECDSA_P521", ml1.f10630c);
        map.put("ECDSA_P521_IEEE_P1363", ml1.f10634g);
        lf1Var.b(Collections.unmodifiableMap(map));
        mf1Var.a(hl1.f8679a);
        mf1Var.a(hl1.f8680b);
        if1 if1Var = if1.f9037b;
        if1Var.a(hl1.f8683e, el1.class);
        xe1 xe1Var = xe1.f14558d;
        xe1Var.c(hl1.f8681c, i4, true);
        xe1Var.c(hl1.f8682d, i4, false);
        int i10 = vl1.f13922f;
        if (!bp1.t(i10)) {
            throw new GeneralSecurityException("Can not use RSA SSA PKCS1 in FIPS-mode, as BoringCrypto module is not available.");
        }
        nf1Var.c(nm1.f10940a);
        nf1Var.d(nm1.f10941b);
        nf1Var.a(nm1.f10942c);
        nf1Var.b(nm1.f10943d);
        nf1Var.a(nm1.f10944e);
        nf1Var.b(nm1.f10945f);
        HashMap map2 = new HashMap();
        map2.put("RSA_SSA_PKCS1_3072_SHA256_F4", ml1.f10635h);
        BigInteger bigInteger = rl1.f12440e;
        pl1 pl1Var = new pl1();
        pl1Var.f11680c = ql1.f12093b;
        pl1Var.a(3072);
        BigInteger bigInteger2 = rl1.f12440e;
        pl1Var.f11679b = bigInteger2;
        ob1 ob1Var = ob1.f11287t;
        pl1Var.f11681d = ob1Var;
        map2.put("RSA_SSA_PKCS1_3072_SHA256_F4_RAW", pl1Var.b());
        map2.put("RSA_SSA_PKCS1_3072_SHA256_F4_WITHOUT_PREFIX", ml1.f10636i);
        map2.put("RSA_SSA_PKCS1_4096_SHA512_F4", ml1.j);
        pl1 pl1Var2 = new pl1();
        pl1Var2.f11680c = ql1.f12095d;
        pl1Var2.a(CodedOutputStream.DEFAULT_BUFFER_SIZE);
        pl1Var2.f11679b = bigInteger2;
        pl1Var2.f11681d = ob1Var;
        map2.put("RSA_SSA_PKCS1_4096_SHA512_F4_RAW", pl1Var2.b());
        lf1Var.b(map2);
        mf1Var.a(vl1.f13917a);
        mf1Var.a(vl1.f13918b);
        if1Var.a(vl1.f13921e, rl1.class);
        xe1Var.c(vl1.f13919c, i10, true);
        xe1Var.c(vl1.f13920d, i10, false);
        int i11 = dm1.f7333f;
        if (!bp1.t(i11)) {
            throw new GeneralSecurityException("Can not use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        nf1Var.c(qm1.f12101a);
        nf1Var.d(qm1.f12102b);
        nf1Var.a(qm1.f12103c);
        nf1Var.b(qm1.f12104d);
        nf1Var.a(qm1.f12105e);
        nf1Var.b(qm1.f12106f);
        HashMap map3 = new HashMap();
        BigInteger bigInteger3 = yl1.f15322g;
        wl1 wl1Var = new wl1();
        xl1 xl1Var = xl1.f14587b;
        wl1Var.f14241c = xl1Var;
        wl1Var.f14242d = xl1Var;
        wl1Var.b(32);
        wl1Var.a(3072);
        BigInteger bigInteger4 = yl1.f15322g;
        wl1Var.f14240b = bigInteger4;
        vb1 vb1Var2 = vb1.f13859r;
        wl1Var.f14244f = vb1Var2;
        map3.put("RSA_SSA_PSS_3072_SHA256_F4", wl1Var.c());
        wl1 wl1Var2 = new wl1();
        wl1Var2.f14241c = xl1Var;
        wl1Var2.f14242d = xl1Var;
        wl1Var2.b(32);
        wl1Var2.a(3072);
        wl1Var2.f14240b = bigInteger4;
        vb1 vb1Var3 = vb1.f13862u;
        wl1Var2.f14244f = vb1Var3;
        map3.put("RSA_SSA_PSS_3072_SHA256_F4_RAW", wl1Var2.c());
        map3.put("RSA_SSA_PSS_3072_SHA256_SHA256_32_F4", ml1.f10637k);
        wl1 wl1Var3 = new wl1();
        xl1 xl1Var2 = xl1.f14589d;
        wl1Var3.f14241c = xl1Var2;
        wl1Var3.f14242d = xl1Var2;
        wl1Var3.b(64);
        wl1Var3.a(CodedOutputStream.DEFAULT_BUFFER_SIZE);
        wl1Var3.f14240b = bigInteger4;
        wl1Var3.f14244f = vb1Var2;
        map3.put("RSA_SSA_PSS_4096_SHA512_F4", wl1Var3.c());
        wl1 wl1Var4 = new wl1();
        wl1Var4.f14241c = xl1Var2;
        wl1Var4.f14242d = xl1Var2;
        wl1Var4.b(64);
        wl1Var4.a(CodedOutputStream.DEFAULT_BUFFER_SIZE);
        wl1Var4.f14240b = bigInteger4;
        wl1Var4.f14244f = vb1Var3;
        map3.put("RSA_SSA_PSS_4096_SHA512_F4_RAW", wl1Var4.c());
        map3.put("RSA_SSA_PSS_4096_SHA512_SHA512_64_F4", ml1.f10638l);
        lf1Var.b(Collections.unmodifiableMap(map3));
        mf1Var.a(dm1.f7328a);
        mf1Var.a(dm1.f7329b);
        if1Var.a(dm1.f7332e, yl1.class);
        xe1Var.c(dm1.f7330c, i11, true);
        xe1Var.c(dm1.f7331d, i11, false);
        if (ne1.a()) {
            return;
        }
        wf1 wf1Var = kl1.f9853a;
        if (!bp1.t(1)) {
            throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
        }
        nf1Var.c(jm1.f9437a);
        nf1Var.d(jm1.f9438b);
        nf1Var.a(jm1.f9439c);
        nf1Var.b(jm1.f9440d);
        nf1Var.a(jm1.f9441e);
        nf1Var.b(jm1.f9442f);
        HashMap map4 = new HashMap();
        map4.put("ED25519", new il1(mc1.M));
        mc1 mc1Var = mc1.P;
        map4.put("ED25519_RAW", new il1(mc1Var));
        map4.put("ED25519WithRawOutput", new il1(mc1Var));
        lf1Var.b(Collections.unmodifiableMap(map4));
        if1Var.a(kl1.f9858f, il1.class);
        kf1.f9816b.a(kl1.f9857e, il1.class);
        mf1Var.a(kl1.f9853a);
        mf1Var.a(kl1.f9854b);
        xe1Var.a(kl1.f9855c, true);
        xe1Var.a(kl1.f9856d, false);
    }
}
