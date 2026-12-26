package com.google.android.gms.internal.ads;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dq1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final dq1 f7363b = new dq1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f7364a = new ConcurrentHashMap();

    public final jq1 a(Class cls) {
        jq1 jq1VarW;
        ConcurrentHashMap concurrentHashMap = this.f7364a;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (jq1) obj;
        }
        en1 en1Var = iz.f9224u;
        int i4 = jo1.f9456a;
        if (!fp1.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            fq1 fq1Var = (fq1) fp1.s(cls.asSubclass(fp1.class)).v(3, null);
            if ((fq1Var.f8075d & 2) == 2) {
                jq1VarW = new aq1(fq1Var.f8072a);
            } else {
                if (fq1Var.a() - 1 == 1) {
                    en1Var = null;
                }
                jq1VarW = zp1.w(fq1Var, en1Var);
            }
            jq1 jq1Var = (jq1) concurrentHashMap.putIfAbsent(cls, jq1VarW);
            return jq1Var != null ? jq1Var : jq1VarW;
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }
}
