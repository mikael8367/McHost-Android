package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class wg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u50 f14205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final rf1 f14206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final pf1 f14207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final af1 f14208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ye1 f14209e;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        xi1 xi1Var = xi1.SHA1;
        ng1 ng1Var = ng1.f10892b;
        map.put(xi1Var, ng1Var);
        map2.put(ng1Var, xi1Var);
        xi1 xi1Var2 = xi1.SHA224;
        ng1 ng1Var2 = ng1.f10893c;
        map.put(xi1Var2, ng1Var2);
        map2.put(ng1Var2, xi1Var2);
        xi1 xi1Var3 = xi1.SHA256;
        ng1 ng1Var3 = ng1.f10894d;
        map.put(xi1Var3, ng1Var3);
        map2.put(ng1Var3, xi1Var3);
        xi1 xi1Var4 = xi1.SHA384;
        ng1 ng1Var4 = ng1.f10895e;
        map.put(xi1Var4, ng1Var4);
        map2.put(ng1Var4, xi1Var4);
        xi1 xi1Var5 = xi1.SHA512;
        ng1 ng1Var5 = ng1.f10896f;
        map.put(xi1Var5, ng1Var5);
        map2.put(ng1Var5, xi1Var5);
        f14205a = new u50(18, (Object) Collections.unmodifiableMap(map), (Object) Collections.unmodifiableMap(map2), false);
        f14206b = new rf1(og1.class, he1.S);
        f14207c = new pf1("type.googleapis.com/google.crypto.tink.HmacKey", he1.P);
        f14208d = new af1(lg1.class, he1.Q);
        f14209e = new ye1("type.googleapis.com/google.crypto.tink.HmacKey", he1.R);
    }

    public static wb1 a(mc1 mc1Var) {
        if (mc1Var == mc1.L) {
            return wb1.f14156f;
        }
        if (mc1Var == mc1.I) {
            return wb1.f14154d;
        }
        if (mc1Var == mc1.K) {
            return wb1.f14155e;
        }
        if (mc1Var == mc1.J) {
            return wb1.C;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(mc1Var)));
    }

    public static mc1 b(wb1 wb1Var) throws GeneralSecurityException {
        if (wb1Var == wb1.f14156f) {
            return mc1.L;
        }
        if (wb1Var == wb1.f14154d) {
            return mc1.I;
        }
        if (wb1Var == wb1.f14155e) {
            return mc1.K;
        }
        if (wb1Var == wb1.C) {
            return mc1.J;
        }
        throw new GeneralSecurityException("unknown OutputPrefixType: ".concat(wb1Var.f14158b));
    }
}
