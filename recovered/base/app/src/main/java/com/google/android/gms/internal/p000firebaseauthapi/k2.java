package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.concurrent.ConcurrentHashMap;
import t.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k2 f16567c = new k2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f16569b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i7 f16568a = new i7(8);

    public final l2 a(Class cls) {
        l2 l2VarM;
        ConcurrentHashMap concurrentHashMap = this.f16569b;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (l2) obj;
        }
        i7 i7Var = this.f16568a;
        i7Var.getClass();
        p3 p3Var = g3.f16444a;
        u1.class.isAssignableFrom(cls);
        ((p3) i7Var.f16515b).getClass();
        if (!u1.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            m2 m2Var = (m2) u1.g(cls.asSubclass(u1.class)).h(3);
            if ((m2Var.f16640d & 2) == 2) {
                l2VarM = new h2(m2Var.f16637a);
            } else {
                if (c2.f16272a[f.d(m2Var.a())] == 1) {
                    p3Var = null;
                }
                l2VarM = e2.m(m2Var, p3Var);
            }
            byte[] bArr = w1.f16916a;
            l2 l2Var = (l2) concurrentHashMap.putIfAbsent(cls, l2VarM);
            return l2Var != null ? l2Var : l2VarM;
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }
}
