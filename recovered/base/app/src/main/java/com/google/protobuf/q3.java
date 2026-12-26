package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q3 f18556c = new q3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f18558b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v2 f18557a = new v2(0);

    public final x3 a(Class cls) {
        x3 x3VarB;
        Class cls2;
        Internal.checkNotNull(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f18558b;
        x3 x3Var = (x3) concurrentHashMap.get(cls);
        if (x3Var != null) {
            return x3Var;
        }
        v2 v2Var = this.f18557a;
        v2Var.getClass();
        Class cls3 = y3.f18668a;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = y3.f18668a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
        a3 a3VarA = ((b3) v2Var.f18597a).a(cls);
        if (a3VarA.a()) {
            if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
                x3VarB = new f3(y3.f18670c, l1.f18530a, a3VarA.b());
            } else {
                q4 q4Var = y3.f18669b;
                i1 i1Var = l1.f18531b;
                if (i1Var == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                x3VarB = new f3(q4Var, i1Var, a3VarA.b());
            }
        } else if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            x3VarB = t2.f18583a[a3VarA.getSyntax().ordinal()] != 1 ? e3.B(a3VarA, j3.f18506b, q2.f18555b, y3.f18670c, l1.f18530a, z2.f18685b) : e3.B(a3VarA, j3.f18506b, q2.f18555b, y3.f18670c, null, z2.f18685b);
        } else if (t2.f18583a[a3VarA.getSyntax().ordinal()] != 1) {
            i3 i3Var = j3.f18505a;
            o2 o2Var = q2.f18554a;
            q4 q4Var2 = y3.f18669b;
            i1 i1Var2 = l1.f18531b;
            if (i1Var2 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            x3VarB = e3.B(a3VarA, i3Var, o2Var, q4Var2, i1Var2, z2.f18684a);
        } else {
            x3VarB = e3.B(a3VarA, j3.f18505a, q2.f18554a, y3.f18669b, null, z2.f18684a);
        }
        Internal.checkNotNull(cls, "messageType");
        Internal.checkNotNull(x3VarB, "schema");
        x3 x3Var2 = (x3) concurrentHashMap.putIfAbsent(cls, x3VarB);
        return x3Var2 != null ? x3Var2 : x3VarB;
    }
}
