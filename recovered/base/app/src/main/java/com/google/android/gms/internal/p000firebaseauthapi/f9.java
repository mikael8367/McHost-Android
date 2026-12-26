package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.internal.n;
import com.google.android.gms.internal.ads.hc;
import ic.v;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f9 {
    static {
        int i4 = ve.f16908a;
        try {
            a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    public static void a() throws GeneralSecurityException {
        h8 h8Var = h8.f16478b;
        h8Var.c(u3.f16869k);
        h8Var.b(u3.f16870l);
        h8Var.c(u3.j);
        int i4 = c9.f16291f;
        if (!hc.b(i4)) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        n nVar = j9.f16546a;
        g8 g8Var = g8.f16459b;
        g8Var.f(j9.f16547b);
        g8Var.e(j9.f16548c);
        g8Var.d(j9.f16549d);
        g8Var.c(j9.f16550e);
        h8Var.b(c9.f16286a);
        h8Var.b(c9.f16287b);
        f8 f8Var = f8.f16432b;
        HashMap map = new HashMap();
        map.put("HMAC_SHA256_128BITTAG", h9.f16480a);
        v vVarB = e9.b();
        vVarB.f23813b = 32;
        vVarB.f23814c = 16;
        e3 e3Var = e3.F0;
        vVarB.f23816e = e3Var;
        d9 d9Var = d9.f16329d;
        vVarB.f23815d = d9Var;
        map.put("HMAC_SHA256_128BITTAG_RAW", vVarB.i());
        v vVarB2 = e9.b();
        vVarB2.f23813b = 32;
        vVarB2.f23814c = 32;
        e3 e3Var2 = e3.C0;
        vVarB2.f23816e = e3Var2;
        vVarB2.f23815d = d9Var;
        map.put("HMAC_SHA256_256BITTAG", vVarB2.i());
        v vVarB3 = e9.b();
        vVarB3.f23813b = 32;
        vVarB3.f23814c = 32;
        vVarB3.f23816e = e3Var;
        vVarB3.f23815d = d9Var;
        map.put("HMAC_SHA256_256BITTAG_RAW", vVarB3.i());
        v vVarB4 = e9.b();
        vVarB4.f23813b = 64;
        vVarB4.f23814c = 16;
        vVarB4.f23816e = e3Var2;
        d9 d9Var2 = d9.f16331f;
        vVarB4.f23815d = d9Var2;
        map.put("HMAC_SHA512_128BITTAG", vVarB4.i());
        v vVarB5 = e9.b();
        vVarB5.f23813b = 64;
        vVarB5.f23814c = 16;
        vVarB5.f23816e = e3Var;
        vVarB5.f23815d = d9Var2;
        map.put("HMAC_SHA512_128BITTAG_RAW", vVarB5.i());
        v vVarB6 = e9.b();
        vVarB6.f23813b = 64;
        vVarB6.f23814c = 32;
        vVarB6.f23816e = e3Var2;
        vVarB6.f23815d = d9Var2;
        map.put("HMAC_SHA512_256BITTAG", vVarB6.i());
        v vVarB7 = e9.b();
        vVarB7.f23813b = 64;
        vVarB7.f23814c = 32;
        vVarB7.f23816e = e3Var;
        vVarB7.f23815d = d9Var2;
        map.put("HMAC_SHA512_256BITTAG_RAW", vVarB7.i());
        map.put("HMAC_SHA512_512BITTAG", h9.f16481b);
        v vVarB8 = e9.b();
        vVarB8.f23813b = 64;
        vVarB8.f23814c = 64;
        vVarB8.f23816e = e3Var;
        vVarB8.f23815d = d9Var2;
        map.put("HMAC_SHA512_512BITTAG_RAW", vVarB8.i());
        f8Var.b(Collections.unmodifiableMap(map));
        d8 d8Var = d8.f16325b;
        d8Var.b(c9.f16290e, e9.class);
        e8.f16396b.a(c9.f16289d, e9.class);
        s7 s7Var = s7.f16812d;
        s7Var.b(c9.f16288c, i4, true);
        if (q5.a()) {
            return;
        }
        y3 y3Var = z8.f17020a;
        if (!hc.c(1)) {
            throw new GeneralSecurityException("Registering AES CMAC is not supported in FIPS mode");
        }
        g8Var.f(g3.U);
        g8Var.e(g3.V);
        g8Var.d(g3.W);
        g8Var.c(g3.X);
        d8Var.b(z8.f17020a, a9.class);
        h8Var.b(z8.f17021b);
        h8Var.b(z8.f17022c);
        HashMap map2 = new HashMap();
        a9 a9Var = h9.f16482c;
        map2.put("AES_CMAC", a9Var);
        map2.put("AES256_CMAC", a9Var);
        v6 v6VarB = a9.b();
        v6VarB.j(32);
        v6VarB.k(16);
        v6VarB.f16905d = e3.B0;
        map2.put("AES256_CMAC_RAW", v6VarB.h());
        f8Var.b(Collections.unmodifiableMap(map2));
        s7Var.c(z8.f17023d, true);
    }
}
