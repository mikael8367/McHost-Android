package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z2 f18164c = new z2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f18166b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p2 f18165a = new p2();

    public final c3 a(Class cls) {
        c3 c3VarS;
        Charset charset = j2.f18014a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.f18166b;
        c3 c3Var = (c3) concurrentHashMap.get(cls);
        if (c3Var != null) {
            return c3Var;
        }
        p2 p2Var = this.f18165a;
        p2Var.getClass();
        a2 a2Var = d3.f17972a;
        if (!c2.class.isAssignableFrom(cls)) {
            int i4 = q1.f18081a;
        }
        b3 b3VarZzb = ((p2) p2Var.f18072a).zzb(cls);
        if ((b3VarZzb.f17898d & 2) == 2) {
            int i10 = q1.f18081a;
            a2 a2Var2 = d3.f17972a;
            a2 a2Var3 = x1.f18145a;
            c3VarS = new x2(a2Var2, b3VarZzb.f17895a);
        } else {
            int i11 = q1.f18081a;
            int i12 = y2.f18152a;
            int i13 = n2.f18056a;
            a2 a2Var4 = d3.f17972a;
            a2 a2Var5 = b3VarZzb.a() + (-1) != 1 ? x1.f18145a : null;
            int i14 = s2.f18092a;
            c3VarS = w2.s(b3VarZzb, a2Var4, a2Var5);
        }
        c3 c3Var2 = (c3) concurrentHashMap.putIfAbsent(cls, c3VarS);
        return c3Var2 != null ? c3Var2 : c3VarS;
    }
}
