package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u0 f1397c = new u0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f1399b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f1398a = new g0();

    public final x0 a(Class cls) {
        x0 x0VarW;
        Class cls2;
        y.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f1399b;
        x0 x0Var = (x0) concurrentHashMap.get(cls);
        if (x0Var != null) {
            return x0Var;
        }
        g0 g0Var = this.f1398a;
        g0Var.getClass();
        Class cls3 = y0.f1409a;
        if (!w.class.isAssignableFrom(cls) && (cls2 = y0.f1409a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        w0 w0VarA = ((f0) g0Var.f1297a).a(cls);
        int i4 = w0VarA.f1406d;
        a aVar = w0VarA.f1403a;
        if ((i4 & 2) == 2) {
            if (w.class.isAssignableFrom(cls)) {
                x0VarW = new p0(y0.f1411c, q.f1369a, aVar);
            } else {
                f1 f1Var = y0.f1410b;
                p pVar = q.f1370b;
                if (pVar == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                x0VarW = new p0(f1Var, pVar, aVar);
            }
        } else if (w.class.isAssignableFrom(cls)) {
            p pVar2 = null;
            q0 q0Var = r0.f1375b;
            d0 d0Var = e0.f1282b;
            f1 f1Var2 = y0.f1411c;
            if (t.f.d(w0VarA.a()) != 1) {
                pVar2 = q.f1369a;
            }
            p pVar3 = pVar2;
            k0 k0Var = l0.f1335b;
            if (!(w0VarA instanceof w0)) {
                int[] iArr = o0.f1352n;
                w0VarA.getClass();
                throw new ClassCastException();
            }
            x0VarW = o0.w(w0VarA, q0Var, d0Var, f1Var2, pVar3, k0Var);
        } else {
            p pVar4 = null;
            q0 q0Var2 = r0.f1374a;
            d0 d0Var2 = e0.f1281a;
            f1 f1Var3 = y0.f1410b;
            if (t.f.d(w0VarA.a()) != 1 && (pVar4 = q.f1370b) == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            p pVar5 = pVar4;
            k0 k0Var2 = l0.f1334a;
            if (!(w0VarA instanceof w0)) {
                int[] iArr2 = o0.f1352n;
                w0VarA.getClass();
                throw new ClassCastException();
            }
            x0VarW = o0.w(w0VarA, q0Var2, d0Var2, f1Var3, pVar5, k0Var2);
        }
        x0 x0Var2 = (x0) concurrentHashMap.putIfAbsent(cls, x0VarW);
        return x0Var2 != null ? x0Var2 : x0VarW;
    }
}
