package zg;

import cf.a5;
import cf.n5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s.f0;
import ug.a0;
import ug.d2;
import ug.e0;
import ug.h1;
import ug.i1;
import ug.j2;
import ug.l0;
import ug.y;
import ug.z0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ea.r f37514a = new ea.r("CLOSED", 4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ea.r f37515b = new ea.r("UNDEFINED", 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ea.r f37516c = new ea.r("REUSABLE_CLAIMED", 4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ea.r f37517d = new ea.r("NO_THREAD_ELEMENTS", 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p3.b f37518e = new p3.b(23);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p3.b f37519f = new p3.b(24);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p3.b f37520g = new p3.b(25);

    public static final void a(int i4) {
        if (i4 < 1) {
            throw new IllegalArgumentException(l.c.e(i4, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final Object b(r rVar, long j, kg.e eVar) {
        while (true) {
            if (rVar.f37551c >= j && !rVar.d()) {
                return rVar;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f37521a;
            Object obj = atomicReferenceFieldUpdater.get(rVar);
            ea.r rVar2 = f37514a;
            if (obj == rVar2) {
                return rVar2;
            }
            r rVar3 = (r) ((c) obj);
            if (rVar3 == null) {
                rVar3 = (r) eVar.invoke(Long.valueOf(rVar.f37551c + 1), rVar);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(rVar, null, rVar3)) {
                        if (rVar.d()) {
                            rVar.e();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(rVar) == null);
            }
            rVar = rVar3;
        }
    }

    public static final r c(Object obj) {
        if (obj != f37514a) {
            return (r) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final void d(ag.h hVar, Throwable th2) {
        Throwable runtimeException;
        Iterator it = e.f37524a.iterator();
        while (it.hasNext()) {
            try {
                ((a0) it.next()).handleException(hVar, th2);
            } catch (Throwable th3) {
                if (th2 == th3) {
                    runtimeException = th2;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                    a5.f(runtimeException, th2);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            a5.f(th2, new f(hVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
    }

    public static final boolean e(Object obj) {
        return obj == f37514a;
    }

    public static final Object f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void g(ag.h hVar, Object obj) {
        if (obj == f37517d) {
            return;
        }
        if (!(obj instanceof x)) {
            Object objFold = hVar.fold(null, f37519f);
            kotlin.jvm.internal.m.d(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            ((u) objFold).a(obj);
            return;
        }
        x xVar = (x) obj;
        u[] uVarArr = xVar.f37562c;
        int length = uVarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i4 = length - 1;
            u uVar = uVarArr[length];
            kotlin.jvm.internal.m.c(uVar);
            uVar.a(xVar.f37561b[length]);
            if (i4 < 0) {
                return;
            } else {
                length = i4;
            }
        }
    }

    public static final void h(ag.c cVar, Object obj) throws l0 {
        if (!(cVar instanceof g)) {
            cVar.resumeWith(obj);
            return;
        }
        g gVar = (g) cVar;
        y yVar = gVar.f37526d;
        cg.c cVar2 = gVar.f37527e;
        Throwable thB = vf.i.b(obj);
        Object wVar = thB == null ? obj : new ug.w(thB, false);
        if (j(yVar, cVar2.getContext())) {
            gVar.f37528f = wVar;
            gVar.f33580c = 1;
            i(yVar, cVar2.getContext(), gVar);
            return;
        }
        z0 z0VarA = d2.a();
        if (z0VarA.f33626b >= 4294967296L) {
            gVar.f37528f = wVar;
            gVar.f33580c = 1;
            z0VarA.q0(gVar);
            return;
        }
        z0VarA.s0(true);
        try {
            i1 i1Var = (i1) cVar2.getContext().get(h1.f33558a);
            if (i1Var == null || i1Var.isActive()) {
                Object obj2 = gVar.C;
                ag.h context = cVar2.getContext();
                Object objN = n(context, obj2);
                j2 j2VarO = objN != f37517d ? e0.O(cVar2, context, objN) : null;
                try {
                    cVar2.resumeWith(obj);
                    if (j2VarO == null || j2VarO.Z()) {
                        g(context, objN);
                    }
                } catch (Throwable th2) {
                    if (j2VarO == null || j2VarO.Z()) {
                        g(context, objN);
                    }
                    throw th2;
                }
            } else {
                gVar.resumeWith(n5.i(i1Var.getCancellationException()));
            }
            while (z0VarA.u0()) {
            }
        } catch (Throwable th3) {
            try {
                gVar.j(th3);
            } finally {
                z0VarA.p0(true);
            }
        }
    }

    public static final void i(y yVar, ag.h hVar, Runnable runnable) throws l0 {
        try {
            yVar.l0(hVar, runnable);
        } catch (Throwable th2) {
            throw new l0(th2, yVar, hVar);
        }
    }

    public static final boolean j(y yVar, ag.h hVar) throws l0 {
        try {
            return yVar.n0(hVar);
        } catch (Throwable th2) {
            throw new l0(th2, yVar, hVar);
        }
    }

    public static final long k(String str, long j, long j10, long j11) {
        String property;
        int i4 = t.f37553a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long lC0 = sg.r.c0(property);
        if (lC0 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lC0.longValue();
        if (j10 <= jLongValue && jLongValue <= j11) {
            return jLongValue;
        }
        StringBuilder sb2 = new StringBuilder("System property '");
        sb2.append(str);
        sb2.append("' should be in range ");
        sb2.append(j10);
        f0.x(sb2, "..", j11, ", but is '");
        sb2.append(jLongValue);
        sb2.append('\'');
        throw new IllegalStateException(sb2.toString().toString());
    }

    public static int l(int i4, int i10, String str) {
        return (int) k(str, i4, 1, (i10 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    public static final Object m(ag.h hVar) {
        Object objFold = hVar.fold(0, f37518e);
        kotlin.jvm.internal.m.c(objFold);
        return objFold;
    }

    public static final Object n(ag.h hVar, Object obj) {
        if (obj == null) {
            obj = m(hVar);
        }
        if (obj == 0) {
            return f37517d;
        }
        return obj instanceof Integer ? hVar.fold(new x(((Number) obj).intValue(), hVar), f37520g) : ((u) obj).b(hVar);
    }
}
