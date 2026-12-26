package com.google.android.gms.internal.p000firebaseauthapi;

import af.y2;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.hc;
import ic.v;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import v7.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class r3 {
    static {
        int i4 = ve.f16908a;
        try {
            a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    public static void a() {
        h8 h8Var = h8.f16478b;
        h8Var.c(u3.f16861b);
        h8Var.b(u3.f16862c);
        f9.a();
        int i4 = x3.f16948e;
        if (!hc.b(i4)) {
            throw new GeneralSecurityException("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        g8 g8Var = g8.f16459b;
        g8Var.f(g3.C);
        g8Var.e(g3.D);
        g8Var.d(g3.E);
        g8Var.c(g3.F);
        h8Var.b(x3.f16944a);
        f8 f8Var = f8.f16432b;
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256", v4.f16895e);
        n nVarB = a4.b();
        nVarB.w(16);
        nVarB.y(32);
        nVarB.E(16);
        nVarB.B(16);
        e3 e3Var = e3.L;
        nVarB.f34147e = e3Var;
        e3 e3Var2 = e3.I;
        nVarB.f34148f = e3Var2;
        map.put("AES128_CTR_HMAC_SHA256_RAW", nVarB.s());
        map.put("AES256_CTR_HMAC_SHA256", v4.f16896f);
        n nVarB2 = a4.b();
        nVarB2.w(32);
        nVarB2.y(32);
        nVarB2.E(32);
        nVarB2.B(16);
        nVarB2.f34147e = e3Var;
        nVarB2.f34148f = e3Var2;
        map.put("AES256_CTR_HMAC_SHA256_RAW", nVarB2.s());
        f8Var.b(Collections.unmodifiableMap(map));
        e8 e8Var = e8.f16396b;
        e8Var.a(x3.f16946c, a4.class);
        d8 d8Var = d8.f16325b;
        d8Var.b(x3.f16947d, a4.class);
        s7 s7Var = s7.f16812d;
        s7Var.b(x3.f16945b, i4, true);
        int i10 = f4.f16421e;
        if (!hc.b(i10)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        g8Var.f(g3.G);
        g8Var.e(g3.H);
        g8Var.d(g3.I);
        g8Var.c(g3.J);
        h8Var.b(f4.f16417a);
        HashMap map2 = new HashMap();
        map2.put("AES128_GCM", v4.f16891a);
        v vVarB = g4.b();
        vVarB.k();
        vVarB.l(16);
        vVarB.m();
        e3 e3Var3 = e3.T;
        vVarB.f23816e = e3Var3;
        map2.put("AES128_GCM_RAW", vVarB.h());
        map2.put("AES256_GCM", v4.f16892b);
        v vVarB2 = g4.b();
        vVarB2.k();
        vVarB2.l(32);
        vVarB2.m();
        vVarB2.f23816e = e3Var3;
        map2.put("AES256_GCM_RAW", vVarB2.h());
        f8Var.b(Collections.unmodifiableMap(map2));
        e8Var.a(f4.f16419c, g4.class);
        d8Var.b(f4.f16420d, g4.class);
        s7Var.b(f4.f16418b, i10, true);
        if (q5.a()) {
            return;
        }
        p8 p8Var = c4.f16273a;
        if (!hc.c(1)) {
            throw new GeneralSecurityException("Registering AES EAX is not supported in FIPS mode");
        }
        g8Var.f(b8.f16243i);
        g8Var.e(b8.j);
        g8Var.d(b8.f16244k);
        g8Var.c(b8.f16245l);
        h8Var.b(c4.f16273a);
        HashMap map3 = new HashMap();
        map3.put("AES128_EAX", v4.f16893c);
        y2 y2VarB = d4.b();
        y2VarB.q(16);
        y2VarB.r(16);
        y2VarB.t();
        e3 e3Var4 = e3.Q;
        y2VarB.f946d = e3Var4;
        map3.put("AES128_EAX_RAW", y2VarB.p());
        map3.put("AES256_EAX", v4.f16894d);
        y2 y2VarB2 = d4.b();
        y2VarB2.q(16);
        y2VarB2.r(32);
        y2VarB2.t();
        y2VarB2.f946d = e3Var4;
        map3.put("AES256_EAX_RAW", y2VarB2.p());
        f8Var.b(Collections.unmodifiableMap(map3));
        d8Var.b(c4.f16275c, d4.class);
        s7Var.c(c4.f16274b, true);
        p8 p8Var2 = i4.f16502a;
        if (!hc.c(1)) {
            throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
        }
        g8Var.f(b8.f16246m);
        g8Var.e(b8.f16247n);
        g8Var.d(b8.f16248o);
        g8Var.c(b8.f16249p);
        HashMap map4 = new HashMap();
        bc0 bc0VarB = j4.b();
        bc0VarB.m(16);
        e3 e3Var5 = e3.U;
        bc0VarB.f6536c = e3Var5;
        map4.put("AES128_GCM_SIV", bc0VarB.f());
        bc0 bc0VarB2 = j4.b();
        bc0VarB2.m(16);
        e3 e3Var6 = e3.W;
        bc0VarB2.f6536c = e3Var6;
        map4.put("AES128_GCM_SIV_RAW", bc0VarB2.f());
        bc0 bc0VarB3 = j4.b();
        bc0VarB3.m(32);
        bc0VarB3.f6536c = e3Var5;
        map4.put("AES256_GCM_SIV", bc0VarB3.f());
        bc0 bc0VarB4 = j4.b();
        bc0VarB4.m(32);
        bc0VarB4.f6536c = e3Var6;
        map4.put("AES256_GCM_SIV_RAW", bc0VarB4.f());
        f8Var.b(Collections.unmodifiableMap(map4));
        e8Var.a(i4.f16504c, j4.class);
        d8Var.b(i4.f16503b, j4.class);
        h8Var.b(i4.f16502a);
        s7Var.c(i4.f16505d, true);
        p8 p8Var3 = l4.f16590a;
        if (!hc.c(1)) {
            throw new GeneralSecurityException("Registering ChaCha20Poly1305 is not supported in FIPS mode");
        }
        g8Var.f(g3.K);
        g8Var.e(g3.L);
        g8Var.d(g3.M);
        g8Var.c(g3.N);
        h8Var.b(l4.f16590a);
        d8Var.b(l4.f16591b, m4.class);
        HashMap map5 = new HashMap();
        map5.put("CHACHA20_POLY1305", new m4(e3.X));
        map5.put("CHACHA20_POLY1305_RAW", new m4(e3.Z));
        f8Var.b(Collections.unmodifiableMap(map5));
        s7Var.c(l4.f16592c, true);
        p8 p8Var4 = n4.f16661a;
        if (!hc.c(1)) {
            throw new GeneralSecurityException("Registering KMS AEAD is not supported in FIPS mode");
        }
        g8Var.f(b8.f16237c);
        g8Var.e(b8.f16238d);
        g8Var.d(b8.f16239e);
        g8Var.c(b8.f16240f);
        h8Var.b(n4.f16661a);
        d8Var.b(n4.f16663c, q4.class);
        s7Var.c(n4.f16662b, true);
        x7 x7Var = o4.f16683a;
        if (!hc.c(1)) {
            throw new GeneralSecurityException("Registering KMS Envelope AEAD is not supported in FIPS mode");
        }
        g8Var.f(g3.f16446c);
        g8Var.e(g3.f16447d);
        g8Var.d(g3.f16448e);
        g8Var.c(g3.f16449f);
        d8Var.b(o4.f16684b, s4.class);
        h8Var.b(o4.f16685c);
        s7Var.c(o4.f16683a, true);
        p8 p8Var5 = z4.f17010a;
        if (!hc.c(1)) {
            throw new GeneralSecurityException("Registering XChaCha20Poly1305 is not supported in FIPS mode");
        }
        g8Var.f(g3.O);
        g8Var.e(g3.P);
        g8Var.d(g3.Q);
        g8Var.c(g3.R);
        h8Var.b(z4.f17010a);
        HashMap map6 = new HashMap();
        map6.put("XCHACHA20_POLY1305", new a5(e3.f16366m0));
        map6.put("XCHACHA20_POLY1305_RAW", new a5(e3.f16368o0));
        f8Var.b(Collections.unmodifiableMap(map6));
        d8Var.b(z4.f17013d, a5.class);
        e8Var.a(z4.f17012c, a5.class);
        s7Var.c(z4.f17011b, true);
        g8Var.f(b8.f16250q);
        g8Var.e(b8.f16251r);
        g8Var.d(b8.f16252s);
        g8Var.c(b8.f16253t);
        HashMap map7 = new HashMap();
        map7.put("XAES_256_GCM_192_BIT_NONCE", v4.f16897g);
        map7.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", v4.f16898h);
        map7.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", v4.f16899i);
        map7.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", v4.j);
        f8Var.b(Collections.unmodifiableMap(map7));
        h8Var.b(b8.f16242h);
        d8Var.b(b8.f16241g, x4.class);
    }
}
