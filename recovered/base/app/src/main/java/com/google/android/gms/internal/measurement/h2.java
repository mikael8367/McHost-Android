package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h2 f17271c = new h2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f17273b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m6 f17272a = new m6(1);

    public final k2 a(Class cls) {
        k2 k2VarX;
        ConcurrentHashMap concurrentHashMap = this.f17273b;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (k2) obj;
        }
        m6 m6Var = this.f17272a;
        m6Var.getClass();
        c1 c1Var = l2.f17401a;
        if (!f1.class.isAssignableFrom(cls)) {
            int i4 = n0.f17470a;
        }
        j2 j2VarZzc = ((m6) m6Var.f17458b).zzc(cls);
        if ((j2VarZzc.f17356d & 2) == 2) {
            int i10 = n0.f17470a;
            c1 c1Var2 = l2.f17401a;
            c1 c1Var3 = y0.f17810a;
            k2VarX = new d2(c1Var2, j2VarZzc.f17353a);
        } else {
            int i11 = n0.f17470a;
            int i12 = e2.f17139a;
            int i13 = u1.f17678a;
            c1 c1Var4 = l2.f17401a;
            c1 c1Var5 = j2VarZzc.a() + (-1) != 1 ? y0.f17810a : null;
            int i14 = y1.f17811a;
            k2VarX = c2.x(j2VarZzc, c1Var4, c1Var5);
        }
        k2 k2Var = (k2) concurrentHashMap.putIfAbsent(cls, k2VarX);
        return k2Var != null ? k2Var : k2VarX;
    }
}
