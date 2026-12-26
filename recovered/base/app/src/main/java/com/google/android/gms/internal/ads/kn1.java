package com.google.android.gms.internal.ads;

import android.os.Build;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class kn1 implements ac1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f9875a = new byte[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f9876b = {0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u50 f9877c;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        gn1 gn1Var = gn1.f8326a;
        ql1 ql1Var = ql1.f12093b;
        map.put(gn1Var, ql1Var);
        map2.put(ql1Var, gn1Var);
        gn1 gn1Var2 = gn1.f8327b;
        ql1 ql1Var2 = ql1.f12094c;
        map.put(gn1Var2, ql1Var2);
        map2.put(ql1Var2, gn1Var2);
        gn1 gn1Var3 = gn1.f8328c;
        ql1 ql1Var3 = ql1.f12095d;
        map.put(gn1Var3, ql1Var3);
        map2.put(ql1Var3, gn1Var3);
        f9877c = new u50(18, (Object) Collections.unmodifiableMap(map), (Object) Collections.unmodifiableMap(map2), false);
    }

    public static ac1 b(tl1 tl1Var) {
        try {
            int i4 = fg1.f8007a;
            if (Objects.equals(System.getProperty("java.vendor"), "The Android Project")) {
                (!Objects.equals(System.getProperty("java.vendor"), "The Android Project") ? null : Integer.valueOf(Build.VERSION.SDK_INT)).getClass();
            }
            Provider providerJ = r41.j();
            if (providerJ != null) {
                return pm1.c(tl1Var, providerJ);
            }
            throw new NoSuchProviderException("RSA-PKCS1.5 using Conscrypt is not supported.");
        } catch (NoSuchProviderException unused) {
            KeyFactory keyFactory = (KeyFactory) dn1.f7345g.f7346a.zza("RSA");
            BigInteger bigInteger = tl1Var.O;
            rl1 rl1Var = tl1Var.N;
            return new lm1((RSAPublicKey) keyFactory.generatePublic(new RSAPublicKeySpec(bigInteger, rl1Var.f12442b)), (gn1) f9877c.v(rl1Var.f12444d), tl1Var.P.b(), rl1Var.f12443c.equals(ob1.f11286s) ? f9876b : f9875a);
        }
    }
}
