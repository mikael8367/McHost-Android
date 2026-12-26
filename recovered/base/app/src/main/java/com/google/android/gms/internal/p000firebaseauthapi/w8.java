package com.google.android.gms.internal.p000firebaseauthapi;

import af.y2;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import s.f0;
import we.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w8 implements n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f16929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f16930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f16931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f16932d;

    public w8(y2 y2Var) {
        this.f16929a = new HashMap((HashMap) y2Var.f943a);
        this.f16930b = new HashMap((HashMap) y2Var.f944b);
        this.f16931c = new HashMap((HashMap) y2Var.f945c);
        this.f16932d = new HashMap((HashMap) y2Var.f946d);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.n3
    public final d b(g3 g3Var) {
        Class<?> cls = g3Var.getClass();
        HashMap map = this.f16929a;
        if (map.containsKey(cls)) {
            return ((w7) map.get(g3Var.getClass())).f16928b.b(g3Var);
        }
        throw new GeneralSecurityException(f0.o("No Key serializer for ", String.valueOf(g3Var.getClass()), " available"));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.n3
    public final g3 c(d dVar) {
        String str = (String) dVar.f34990b;
        HashMap map = this.f16930b;
        if (map.containsKey(str)) {
            return ((u7) map.get(str)).f16875b.c(dVar);
        }
        throw new GeneralSecurityException(f0.o("No Key Parser for requested key type ", str, " available"));
    }
}
