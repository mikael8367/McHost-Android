package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.internal.n;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class j9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f16546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l8 f16547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j8 f16548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w7 f16549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u7 f16550e;

    static {
        f fVarB = n.b();
        fVarB.v(tc.SHA1, d9.f16327b);
        fVarB.v(tc.SHA224, d9.f16328c);
        fVarB.v(tc.SHA256, d9.f16329d);
        fVarB.v(tc.SHA384, d9.f16330e);
        fVarB.v(tc.SHA512, d9.f16331f);
        f16546a = fVarB.o();
        f16547b = new l8(e9.class, new u6(18));
        f16548c = new j8("type.googleapis.com/google.crypto.tink.HmacKey", new u6(17));
        f16549d = new w7(b9.class, new u6(20));
        f16550e = new u7("type.googleapis.com/google.crypto.tink.HmacKey", new u6(19));
    }

    public static e3 a(m3 m3Var) throws GeneralSecurityException {
        if (m3Var == m3.f16644e) {
            return e3.F0;
        }
        if (m3Var == m3.f16642c) {
            return e3.C0;
        }
        if (m3Var == m3.f16643d) {
            return e3.E0;
        }
        if (m3Var == m3.f16645f) {
            return e3.D0;
        }
        throw new GeneralSecurityException("unknown OutputPrefixType: ".concat(String.valueOf(m3Var)));
    }

    public static m3 b(e3 e3Var) {
        if (e3Var == e3.F0) {
            return m3.f16644e;
        }
        if (e3Var == e3.C0) {
            return m3.f16642c;
        }
        if (e3Var == e3.E0) {
            return m3.f16643d;
        }
        if (e3Var == e3.D0) {
            return m3.f16645f;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(e3Var)));
    }
}
