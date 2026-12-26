package com.google.android.gms.internal.ads;

import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class nn1 {
    public static final xp1 a(Object obj, Object obj2) {
        xp1 xp1VarC = (xp1) obj;
        xp1 xp1Var = (xp1) obj2;
        if (!xp1Var.isEmpty()) {
            if (!xp1VarC.f14617a) {
                xp1VarC = xp1VarC.c();
            }
            xp1VarC.e();
            if (!xp1Var.isEmpty()) {
                xp1VarC.putAll(xp1Var);
            }
        }
        return xp1VarC;
    }

    public static String b(gn1 gn1Var) throws GeneralSecurityException {
        int iOrdinal = gn1Var.ordinal();
        if (iOrdinal == 0) {
            return AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1;
        }
        if (iOrdinal == 1) {
            return "SHA-224";
        }
        if (iOrdinal == 2) {
            return "SHA-256";
        }
        if (iOrdinal == 3) {
            return "SHA-384";
        }
        if (iOrdinal == 4) {
            return "SHA-512";
        }
        throw new GeneralSecurityException("Unsupported hash ".concat(gn1Var.toString()));
    }

    public static void c(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }

    public static void d(Object obj, Class cls) {
        if (obj == null) {
            throw new IllegalStateException(String.valueOf(cls.getCanonicalName()).concat(" must be set"));
        }
    }
}
