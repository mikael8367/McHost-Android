package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.hc;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class u5 {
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
        h8Var.c(u3.f16863d);
        h8Var.b(u3.f16864e);
        if (q5.a()) {
            return;
        }
        p8 p8Var = s5.f16807a;
        if (!hc.c(1)) {
            throw new GeneralSecurityException("Registering AES SIV is not supported in FIPS mode");
        }
        l8 l8Var = w5.f16922a;
        g8 g8Var = g8.f16459b;
        g8Var.f(w5.f16922a);
        g8Var.e(w5.f16923b);
        g8Var.d(w5.f16924c);
        g8Var.c(w5.f16925d);
        h8Var.b(s5.f16807a);
        f8 f8Var = f8.f16432b;
        HashMap map = new HashMap();
        map.put("AES256_SIV", v5.f16900a);
        f fVarB = t5.b();
        fVarB.t(64);
        fVarB.f16407c = e3.f16371r0;
        map.put("AES256_SIV_RAW", fVarB.q());
        f8Var.b(Collections.unmodifiableMap(map));
        e8.f16396b.a(s5.f16809c, t5.class);
        d8.f16325b.b(s5.f16810d, t5.class);
        s7.f16812d.c(s5.f16808b, true);
    }
}
