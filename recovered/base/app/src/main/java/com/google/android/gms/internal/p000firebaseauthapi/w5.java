package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class w5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l8 f16922a = new l8(t5.class, new m5(7));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j8 f16923b = new j8("type.googleapis.com/google.crypto.tink.AesSivKey", new m5(6));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w7 f16924c = new w7(r5.class, new m5(9));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u7 f16925d = new u7("type.googleapis.com/google.crypto.tink.AesSivKey", new m5(8));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map f16926e;

    static {
        HashMap map = new HashMap();
        map.put(e3.f16371r0, m3.f16644e);
        map.put(e3.f16369p0, m3.f16642c);
        map.put(e3.f16370q0, m3.f16645f);
        f16926e = Collections.unmodifiableMap(map);
    }

    public static e3 a(m3 m3Var) throws GeneralSecurityException {
        e3 e3Var = e3.f16370q0;
        if (m3Var == m3.f16644e) {
            return e3.f16371r0;
        }
        if (m3Var == m3.f16642c) {
            return e3.f16369p0;
        }
        if (m3Var == m3.f16645f || m3Var == m3.f16643d) {
            return e3Var;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(m3Var)));
    }
}
