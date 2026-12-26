package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.util.LinkedHashMap;
import javax.crypto.Mac;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class hn1 implements ah1 {
    public static final mp1 b(long j, Object obj) {
        mp1 mp1Var = (mp1) uq1.f(j, obj);
        if (((io1) mp1Var).f9117a) {
            return mp1Var;
        }
        int size = mp1Var.size();
        mp1 mp1VarZzh = mp1Var.zzh(size == 0 ? 10 : size + size);
        uq1.g(obj, j, mp1VarZzh);
        return mp1VarZzh;
    }

    public static ah1 c(yg1 yg1Var) {
        ps0 ps0Var = yg1Var.O;
        bh1 bh1Var = new bh1(((pn1) ps0Var.f11737b).b());
        try {
            Provider providerJ = r41.j();
            if (providerJ == null) {
                throw new GeneralSecurityException("Conscrypt not available");
            }
            Mac.getInstance("AESCMAC", providerJ);
            return new bc0(18, bh1Var, new ch1(((pn1) ps0Var.f11737b).b(), providerJ, 0));
        } catch (GeneralSecurityException unused) {
            return bh1Var;
        }
    }

    public static LinkedHashMap d(int i4) {
        int i10;
        if (i4 < 3) {
            i10 = i4 + 1;
        } else {
            i10 = i4 < 1073741824 ? (int) ((i4 / 0.75f) + 1.0f) : Integer.MAX_VALUE;
        }
        return new LinkedHashMap(i10);
    }
}
