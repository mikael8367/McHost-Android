package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class eg1 implements xb1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f7649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f7650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f7651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f7652d;

    public /* synthetic */ eg1(qc1 qc1Var) {
        this.f7649a = new HashMap((HashMap) qc1Var.f11989b);
        this.f7650b = new HashMap((HashMap) qc1Var.f11990c);
        this.f7651c = new HashMap((HashMap) qc1Var.f11991d);
        this.f7652d = new HashMap((HashMap) qc1Var.f11992e);
    }

    @Override // com.google.android.gms.internal.ads.xb1
    public final tt b(n8 n8Var) throws GeneralSecurityException {
        String str = (String) n8Var.f10801b;
        HashMap map = this.f7650b;
        if (map.containsKey(str)) {
            return ((ye1) map.get(str)).f14856b.b(n8Var);
        }
        throw new GeneralSecurityException(a4.a.j(new StringBuilder(String.valueOf(str).length() + 47), "No Key Parser for requested key type ", str, " available"));
    }

    @Override // com.google.android.gms.internal.ads.xb1
    public final ju0 c(ub1 ub1Var) throws GeneralSecurityException {
        Class<?> cls = ub1Var.getClass();
        HashMap map = this.f7651c;
        if (map.containsKey(cls)) {
            return ((rf1) map.get(ub1Var.getClass())).f12419b.c(ub1Var);
        }
        String strValueOf = String.valueOf(ub1Var.getClass());
        throw new GeneralSecurityException(a4.a.j(new StringBuilder(strValueOf.length() + 39), "No Key Format serializer for ", strValueOf, " available"));
    }

    @Override // com.google.android.gms.internal.ads.xb1
    public final n8 d(tt ttVar) throws GeneralSecurityException {
        Class<?> cls = ttVar.getClass();
        HashMap map = this.f7649a;
        if (map.containsKey(cls)) {
            return ((af1) map.get(ttVar.getClass())).f6211b.a(ttVar);
        }
        String strValueOf = String.valueOf(ttVar.getClass());
        throw new GeneralSecurityException(a4.a.j(new StringBuilder(strValueOf.length() + 32), "No Key serializer for ", strValueOf, " available"));
    }

    @Override // com.google.android.gms.internal.ads.xb1
    public final ub1 e(ju0 ju0Var) throws GeneralSecurityException {
        String str = (String) ju0Var.f9494b;
        HashMap map = this.f7652d;
        if (map.containsKey(str)) {
            return ((pf1) map.get(str)).f11646b.e(ju0Var);
        }
        throw new GeneralSecurityException(a4.a.j(new StringBuilder(String.valueOf(str).length() + 54), "No Parameters Parser for requested key type ", str, " available"));
    }
}
