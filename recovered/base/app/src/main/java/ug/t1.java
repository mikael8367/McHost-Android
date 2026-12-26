package ug;

import af.y2;
import cf.a5;
import cf.hj;
import cf.sj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class t1 implements i1, r, a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f33601a = AtomicReferenceFieldUpdater.newUpdater(t1.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f33602b = AtomicReferenceFieldUpdater.newUpdater(t1.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public t1(boolean z2) {
        this._state$volatile = z2 ? e0.j : e0.f33539i;
    }

    public static q J(zg.j jVar) {
        while (jVar.h()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = zg.j.f37536b;
            zg.j jVarE = jVar.e();
            if (jVarE == null) {
                Object obj = atomicReferenceFieldUpdater.get(jVar);
                while (true) {
                    jVar = (zg.j) obj;
                    if (!jVar.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(jVar);
                }
            } else {
                jVar = jVarE;
            }
        }
        while (true) {
            jVar = jVar.g();
            if (!jVar.h()) {
                if (jVar instanceof q) {
                    return (q) jVar;
                }
                if (jVar instanceof w1) {
                    return null;
                }
            }
        }
    }

    public static String Q(Object obj) {
        if (!(obj instanceof o1)) {
            if (obj instanceof e1) {
                return ((e1) obj).isActive() ? "Active" : "New";
            }
            return obj instanceof w ? "Cancelled" : "Completed";
        }
        o1 o1Var = (o1) obj;
        if (o1Var.d()) {
            return "Cancelling";
        }
        return o1.f33586b.get(o1Var) == 1 ? "Completing" : "Active";
    }

    public static CancellationException R(t1 t1Var, Throwable th2) {
        CancellationException cancellationException = th2 instanceof CancellationException ? (CancellationException) th2 : null;
        return cancellationException == null ? new j1(t1Var.q(), th2, t1Var) : cancellationException;
    }

    public final w1 A(e1 e1Var) {
        w1 w1VarC = e1Var.c();
        if (w1VarC != null) {
            return w1VarC;
        }
        if (e1Var instanceof t0) {
            return new w1();
        }
        if (e1Var instanceof l1) {
            O((l1) e1Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + e1Var).toString());
    }

    public boolean B(Throwable th2) {
        return false;
    }

    public final void D(i1 i1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f33602b;
        y1 y1Var = y1.f33623a;
        if (i1Var == null) {
            atomicReferenceFieldUpdater.set(this, y1Var);
            return;
        }
        i1Var.start();
        p pVarAttachChild = i1Var.attachChild(this);
        atomicReferenceFieldUpdater.set(this, pVarAttachChild);
        if (isCompleted()) {
            pVarAttachChild.a();
            atomicReferenceFieldUpdater.set(this, y1Var);
        }
    }

    public final r0 E(boolean z2, l1 l1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        boolean z8;
        boolean zD;
        l1Var.f33572d = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f33601a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z10 = obj instanceof t0;
            y1 y1Var = y1.f33623a;
            z8 = true;
            if (!z10) {
                if (!(obj instanceof e1)) {
                    z8 = false;
                    break;
                }
                e1 e1Var = (e1) obj;
                w1 w1VarC = e1Var.c();
                if (w1VarC == null) {
                    O((l1) obj);
                } else {
                    if (l1Var.j()) {
                        o1 o1Var = e1Var instanceof o1 ? (o1) e1Var : null;
                        Throwable thB = o1Var != null ? o1Var.b() : null;
                        if (thB == null) {
                            zD = w1VarC.d(l1Var, 5);
                        } else if (z2) {
                            l1Var.k(thB);
                            return y1Var;
                        }
                    } else {
                        zD = w1VarC.d(l1Var, 1);
                    }
                    if (zD) {
                        break;
                    }
                }
            } else {
                t0 t0Var = (t0) obj;
                if (t0Var.f33600a) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, l1Var)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                } else {
                    N(t0Var);
                }
            }
            return y1Var;
        }
        if (z8) {
            return l1Var;
        }
        if (z2) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            w wVar = obj2 instanceof w ? (w) obj2 : null;
            l1Var.k(wVar != null ? wVar.f33614a : null);
        }
        return y1Var;
    }

    public boolean F() {
        return this instanceof h;
    }

    public final boolean G(Object obj) {
        Object objS;
        do {
            objS = S(f33601a.get(this), obj);
            if (objS == e0.f33534d) {
                return false;
            }
            if (objS == e0.f33535e) {
                return true;
            }
        } while (objS == e0.f33536f);
        j(objS);
        return true;
    }

    public final Object H(Object obj) {
        Object objS;
        do {
            objS = S(f33601a.get(this), obj);
            if (objS == e0.f33534d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                w wVar = obj instanceof w ? (w) obj : null;
                throw new IllegalStateException(str, wVar != null ? wVar.f33614a : null);
            }
        } while (objS == e0.f33536f);
        return objS;
    }

    public String I() {
        return getClass().getSimpleName();
    }

    public final void K(w1 w1Var, Throwable th2) {
        w1Var.d(new zg.i(4), 4);
        Object obj = zg.j.f37535a.get(w1Var);
        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        bb.m mVar = null;
        for (zg.j jVarG = (zg.j) obj; !jVarG.equals(w1Var); jVarG = jVarG.g()) {
            if ((jVarG instanceof l1) && ((l1) jVarG).j()) {
                try {
                    ((l1) jVarG).k(th2);
                } catch (Throwable th3) {
                    if (mVar != null) {
                        a5.f(mVar, th3);
                    } else {
                        mVar = new bb.m(17, "Exception in completion handler " + jVarG + " for " + this, th3);
                    }
                }
            }
        }
        if (mVar != null) {
            C(mVar);
        }
        p(th2);
    }

    public final void N(t0 t0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        w1 w1Var = new w1();
        Object d1Var = w1Var;
        if (!t0Var.f33600a) {
            d1Var = new d1(w1Var);
        }
        do {
            atomicReferenceFieldUpdater = f33601a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, t0Var, d1Var)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == t0Var);
    }

    public final void O(l1 l1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        w1 w1Var = new w1();
        l1Var.getClass();
        zg.j.f37536b.set(w1Var, l1Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = zg.j.f37535a;
        atomicReferenceFieldUpdater2.set(w1Var, l1Var);
        loop0: while (atomicReferenceFieldUpdater2.get(l1Var) == l1Var) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(l1Var, l1Var, w1Var)) {
                    w1Var.f(l1Var);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(l1Var) == l1Var);
        }
        zg.j jVarG = l1Var.g();
        do {
            atomicReferenceFieldUpdater = f33601a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, l1Var, jVarG)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == l1Var);
    }

    public final int P(Object obj) {
        boolean z2 = obj instanceof t0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f33601a;
        if (z2) {
            if (((t0) obj).f33600a) {
                return 0;
            }
            t0 t0Var = e0.j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, t0Var)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            M();
            return 1;
        }
        if (!(obj instanceof d1)) {
            return 0;
        }
        w1 w1Var = ((d1) obj).f33527a;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, w1Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        M();
        return 1;
    }

    public final Object S(Object obj, Object obj2) {
        if (!(obj instanceof e1)) {
            return e0.f33534d;
        }
        if (((obj instanceof t0) || (obj instanceof l1)) && !(obj instanceof q) && !(obj2 instanceof w)) {
            e1 e1Var = (e1) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f33601a;
            Object f1Var = obj2 instanceof e1 ? new f1((e1) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, e1Var, f1Var)) {
                if (atomicReferenceFieldUpdater.get(this) != e1Var) {
                    return e0.f33536f;
                }
            }
            L(obj2);
            s(e1Var, obj2);
            return obj2;
        }
        e1 e1Var2 = (e1) obj;
        w1 w1VarA = A(e1Var2);
        if (w1VarA == null) {
            return e0.f33536f;
        }
        o1 o1Var = e1Var2 instanceof o1 ? (o1) e1Var2 : null;
        if (o1Var == null) {
            o1Var = new o1(w1VarA, null);
        }
        synchronized (o1Var) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = o1.f33586b;
            if (atomicIntegerFieldUpdater.get(o1Var) == 1) {
                return e0.f33534d;
            }
            atomicIntegerFieldUpdater.set(o1Var, 1);
            if (o1Var != e1Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f33601a;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, e1Var2, o1Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != e1Var2) {
                        return e0.f33536f;
                    }
                }
            }
            boolean zD = o1Var.d();
            w wVar = obj2 instanceof w ? (w) obj2 : null;
            if (wVar != null) {
                o1Var.a(wVar.f33614a);
            }
            Throwable thB = zD ? null : o1Var.b();
            if (thB != null) {
                K(w1VarA, thB);
            }
            q qVarJ = J(w1VarA);
            if (qVarJ != null && T(o1Var, qVarJ, obj2)) {
                return e0.f33535e;
            }
            w1VarA.d(new zg.i(2), 2);
            q qVarJ2 = J(w1VarA);
            return (qVarJ2 == null || !T(o1Var, qVarJ2, obj2)) ? u(o1Var, obj2) : e0.f33535e;
        }
    }

    public final boolean T(o1 o1Var, q qVar, Object obj) {
        while (e0.x(qVar.f33593e, false, new n1(this, o1Var, qVar, obj)) == y1.f33623a) {
            qVar = J(qVar);
            if (qVar == null) {
                return false;
            }
        }
        return true;
    }

    @Override // ug.i1
    public final p attachChild(r rVar) {
        q qVar = new q(rVar);
        qVar.f33572d = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f33601a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof t0) {
                t0 t0Var = (t0) obj;
                if (t0Var.f33600a) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, qVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                        }
                    }
                    break loop0;
                }
                N(t0Var);
            } else {
                boolean z2 = obj instanceof e1;
                y1 y1Var = y1.f33623a;
                Throwable thB = null;
                if (!z2) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    w wVar = obj2 instanceof w ? (w) obj2 : null;
                    qVar.k(wVar != null ? wVar.f33614a : null);
                    return y1Var;
                }
                w1 w1VarC = ((e1) obj).c();
                if (w1VarC != null) {
                    if (w1VarC.d(qVar, 7)) {
                        break;
                    }
                    boolean zD = w1VarC.d(qVar, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof o1) {
                        thB = ((o1) obj3).b();
                    } else {
                        w wVar2 = obj3 instanceof w ? (w) obj3 : null;
                        if (wVar2 != null) {
                            thB = wVar2.f33614a;
                        }
                    }
                    qVar.k(thB);
                    if (zD) {
                        break;
                    }
                    return y1Var;
                }
                O((l1) obj);
            }
        }
        return qVar;
    }

    @Override // ug.i1
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new j1(q(), null, this);
        }
        o(cancellationException);
    }

    @Override // ag.h
    public final Object fold(Object obj, kg.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // ag.h
    public final ag.f get(ag.g gVar) {
        return sj.h(this, gVar);
    }

    @Override // ug.i1
    public final CancellationException getCancellationException() {
        Object obj = f33601a.get(this);
        if (!(obj instanceof o1)) {
            if (!(obj instanceof e1)) {
                return obj instanceof w ? R(this, ((w) obj).f33614a) : new j1(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        Throwable thB = ((o1) obj).b();
        if (thB == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = thB instanceof CancellationException ? (CancellationException) thB : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = q();
        }
        return new j1(strConcat, thB, this);
    }

    @Override // ug.i1
    public final rg.j getChildren() {
        return new hg.n(new f0.h0(null, this));
    }

    public Object getCompleted() {
        return v();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object obj = f33601a.get(this);
        if (obj instanceof e1) {
            throw new IllegalStateException("This job has not completed yet");
        }
        w wVar = obj instanceof w ? (w) obj : null;
        if (wVar != null) {
            return wVar.f33614a;
        }
        return null;
    }

    @Override // ag.f
    public final ag.g getKey() {
        return h1.f33558a;
    }

    @Override // ug.i1
    public final r0 invokeOnCompletion(kg.c cVar) {
        return E(true, new s0(cVar, 1));
    }

    @Override // ug.i1
    public boolean isActive() {
        Object obj = f33601a.get(this);
        return (obj instanceof e1) && ((e1) obj).isActive();
    }

    @Override // ug.i1
    public final boolean isCancelled() {
        Object obj = f33601a.get(this);
        if (obj instanceof w) {
            return true;
        }
        return (obj instanceof o1) && ((o1) obj).d();
    }

    @Override // ug.i1
    public final boolean isCompleted() {
        return !(f33601a.get(this) instanceof e1);
    }

    @Override // ug.i1
    public final Object join(ag.c cVar) {
        Object obj;
        vf.r rVar;
        do {
            obj = f33601a.get(this);
            boolean z2 = obj instanceof e1;
            rVar = vf.r.f34459a;
            if (!z2) {
                e0.o(cVar.getContext());
                return rVar;
            }
        } while (P(obj) < 0);
        m mVar = new m(1, hj.l(cVar));
        mVar.s();
        mVar.v(new j(e0.x(this, true, new o(mVar, 1)), 2));
        Object objR = mVar.r();
        bg.a aVar = bg.a.f2840a;
        if (objR != aVar) {
            objR = rVar;
        }
        return objR == aVar ? objR : rVar;
    }

    public void l(Object obj) {
        j(obj);
    }

    public final Object m(ag.c cVar) throws Throwable {
        Object obj;
        do {
            obj = f33601a.get(this);
            if (!(obj instanceof e1)) {
                if (obj instanceof w) {
                    throw ((w) obj).f33614a;
                }
                return e0.N(obj);
            }
        } while (P(obj) < 0);
        m1 m1Var = new m1(hj.l(cVar), this);
        m1Var.s();
        int i4 = 2;
        m1Var.v(new j(e0.x(this, true, new s0(m1Var, i4)), i4));
        Object objR = m1Var.r();
        bg.a aVar = bg.a.f2840a;
        return objR;
    }

    @Override // ag.h
    public final ag.h minusKey(ag.g gVar) {
        return sj.m(this, gVar);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r0
      0x003e: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v13 java.lang.Object) binds: [B:3:0x0008, B:16:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061 A[Catch: all -> 0x0067, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x004f, B:29:0x0061, B:34:0x0069, B:36:0x0072, B:37:0x0076), top: B:81:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0069 A[Catch: all -> 0x0067, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x004f, B:29:0x0061, B:34:0x0069, B:36:0x0072, B:37:0x0076), top: B:81:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0072 A[Catch: all -> 0x0067, TryCatch #0 {, blocks: (B:24:0x004f, B:29:0x0061, B:34:0x0069, B:36:0x0072, B:37:0x0076), top: B:81:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
    /* JADX WARN: Code duplicated, block: B:42:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x0095  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x0105 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x0106  */
    /* JADX WARN: Code duplicated, block: B:81:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x004e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[LOOP:2: B:56:0x00b4->B:98:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0042, please report this as an issue */
    public final boolean n(Object obj) {
        Throwable thT;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2;
        boolean z2;
        Throwable thB;
        ea.r rVar;
        e1 e1Var;
        w1 w1VarA;
        o1 o1Var;
        Object objS;
        Object objS2 = e0.f33534d;
        if (z()) {
            do {
                Object obj3 = f33601a.get(this);
                if (obj3 instanceof e1) {
                    if (obj3 instanceof o1) {
                        if (o1.f33586b.get((o1) obj3) == 1) {
                        }
                    }
                    objS2 = S(obj3, new w(t(obj), false));
                }
                objS2 = e0.f33534d;
                break;
            } while (objS2 == e0.f33536f);
            if (objS2 != e0.f33535e) {
                if (objS2 == e0.f33534d) {
                    thT = null;
                    loop1: while (true) {
                        atomicReferenceFieldUpdater = f33601a;
                        obj2 = atomicReferenceFieldUpdater.get(this);
                        if (obj2 instanceof o1) {
                            synchronized (obj2) {
                                if (o1.f33588d.get((o1) obj2) == e0.f33538h) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    rVar = e0.f33537g;
                                } else {
                                    boolean zD = ((o1) obj2).d();
                                    if (thT == null) {
                                        thT = t(obj);
                                    }
                                    ((o1) obj2).a(thT);
                                    thB = zD ? null : ((o1) obj2).b();
                                    if (thB != null) {
                                        K(((o1) obj2).f33589a, thB);
                                    }
                                    rVar = e0.f33534d;
                                }
                            }
                        } else if (obj2 instanceof e1) {
                            if (thT == null) {
                                thT = t(obj);
                            }
                            e1Var = (e1) obj2;
                            if (e1Var.isActive()) {
                                w1VarA = A(e1Var);
                                if (w1VarA == null) {
                                    continue;
                                } else {
                                    o1Var = new o1(w1VarA, thT);
                                    while (true) {
                                        if (atomicReferenceFieldUpdater.compareAndSet(this, e1Var, o1Var)) {
                                            K(w1VarA, thT);
                                            rVar = e0.f33534d;
                                        } else if (atomicReferenceFieldUpdater.get(this) != e1Var) {
                                        }
                                    }
                                }
                            } else {
                                objS = S(obj2, new w(thT, false));
                                if (objS != e0.f33534d) {
                                    throw new IllegalStateException(("Cannot happen in " + obj2).toString());
                                }
                                if (objS != e0.f33536f) {
                                    objS2 = objS;
                                    break;
                                }
                            }
                        } else {
                            rVar = e0.f33537g;
                        }
                        objS2 = rVar;
                        break;
                    }
                }
                if (objS2 != e0.f33534d && objS2 != e0.f33535e) {
                    if (objS2 == e0.f33537g) {
                        return false;
                    }
                    j(objS2);
                    return true;
                }
            }
        } else {
            if (objS2 == e0.f33534d) {
                thT = null;
                loop1: while (true) {
                    atomicReferenceFieldUpdater = f33601a;
                    obj2 = atomicReferenceFieldUpdater.get(this);
                    if (obj2 instanceof o1) {
                        synchronized (obj2) {
                            if (o1.f33588d.get((o1) obj2) == e0.f33538h) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                rVar = e0.f33537g;
                            } else {
                                boolean zD2 = ((o1) obj2).d();
                                if (thT == null) {
                                    thT = t(obj);
                                }
                                ((o1) obj2).a(thT);
                                if (zD2) {
                                }
                                if (thB != null) {
                                    K(((o1) obj2).f33589a, thB);
                                }
                                rVar = e0.f33534d;
                            }
                        }
                    } else if (obj2 instanceof e1) {
                        if (thT == null) {
                            thT = t(obj);
                        }
                        e1Var = (e1) obj2;
                        if (e1Var.isActive()) {
                            w1VarA = A(e1Var);
                            if (w1VarA == null) {
                                continue;
                            } else {
                                o1Var = new o1(w1VarA, thT);
                                while (true) {
                                    if (atomicReferenceFieldUpdater.compareAndSet(this, e1Var, o1Var)) {
                                        K(w1VarA, thT);
                                        rVar = e0.f33534d;
                                    } else if (atomicReferenceFieldUpdater.get(this) != e1Var) {
                                    }
                                }
                            }
                        } else {
                            objS = S(obj2, new w(thT, false));
                            if (objS != e0.f33534d) {
                                throw new IllegalStateException(("Cannot happen in " + obj2).toString());
                            }
                            if (objS != e0.f33536f) {
                                objS2 = objS;
                                break;
                            }
                        }
                    } else {
                        rVar = e0.f33537g;
                    }
                    objS2 = rVar;
                    break;
                }
            }
            if (objS2 != e0.f33534d) {
                if (objS2 == e0.f33537g) {
                    return false;
                }
                j(objS2);
                return true;
            }
        }
        return true;
    }

    public void o(CancellationException cancellationException) {
        n(cancellationException);
    }

    public final boolean p(Throwable th2) {
        if (F()) {
            return true;
        }
        boolean z2 = th2 instanceof CancellationException;
        p pVar = (p) f33602b.get(this);
        if (pVar == null || pVar == y1.f33623a) {
            return z2;
        }
        return pVar.b(th2) || z2;
    }

    @Override // ag.h
    public final ag.h plus(ag.h hVar) {
        return sj.q(this, hVar);
    }

    public String q() {
        return "Job was cancelled";
    }

    public boolean r(Throwable th2) {
        if (th2 instanceof CancellationException) {
            return true;
        }
        return n(th2) && x();
    }

    public final void s(e1 e1Var, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f33602b;
        p pVar = (p) atomicReferenceFieldUpdater.get(this);
        if (pVar != null) {
            pVar.a();
            atomicReferenceFieldUpdater.set(this, y1.f33623a);
        }
        bb.m mVar = null;
        w wVar = obj instanceof w ? (w) obj : null;
        Throwable th2 = wVar != null ? wVar.f33614a : null;
        if (e1Var instanceof l1) {
            try {
                ((l1) e1Var).k(th2);
                return;
            } catch (Throwable th3) {
                C(new bb.m(17, "Exception in completion handler " + e1Var + " for " + this, th3));
                return;
            }
        }
        w1 w1VarC = e1Var.c();
        if (w1VarC != null) {
            w1VarC.d(new zg.i(1), 1);
            Object obj2 = zg.j.f37535a.get(w1VarC);
            kotlin.jvm.internal.m.d(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            for (zg.j jVarG = (zg.j) obj2; !jVarG.equals(w1VarC); jVarG = jVarG.g()) {
                if (jVarG instanceof l1) {
                    try {
                        ((l1) jVarG).k(th2);
                    } catch (Throwable th4) {
                        if (mVar != null) {
                            a5.f(mVar, th4);
                        } else {
                            mVar = new bb.m(17, "Exception in completion handler " + jVarG + " for " + this, th4);
                        }
                    }
                }
            }
            if (mVar != null) {
                C(mVar);
            }
        }
    }

    @Override // ug.i1
    public final boolean start() {
        int iP;
        do {
            iP = P(f33601a.get(this));
            if (iP == 0) {
                return false;
            }
        } while (iP != 1);
        return true;
    }

    public final Throwable t(Object obj) {
        Throwable thB;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        t1 t1Var = (t1) ((a2) obj);
        Object obj2 = f33601a.get(t1Var);
        if (obj2 instanceof o1) {
            thB = ((o1) obj2).b();
        } else if (obj2 instanceof w) {
            thB = ((w) obj2).f33614a;
        } else {
            if (obj2 instanceof e1) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj2).toString());
            }
            thB = null;
        }
        CancellationException cancellationException = thB instanceof CancellationException ? (CancellationException) thB : null;
        return cancellationException == null ? new j1("Parent job is ".concat(Q(obj2)), thB, t1Var) : cancellationException;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(I() + '{' + Q(f33601a.get(this)) + '}');
        sb2.append('@');
        sb2.append(e0.t(this));
        return sb2.toString();
    }

    public final Object u(o1 o1Var, Object obj) {
        Throwable thW;
        w wVar = obj instanceof w ? (w) obj : null;
        Throwable th2 = wVar != null ? wVar.f33614a : null;
        synchronized (o1Var) {
            o1Var.d();
            ArrayList arrayListE = o1Var.e(th2);
            thW = w(o1Var, arrayListE);
            if (thW != null && arrayListE.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListE.size()));
                int size = arrayListE.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayListE.get(i4);
                    i4++;
                    Throwable th3 = (Throwable) obj2;
                    if (th3 != thW && th3 != thW && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                        a5.f(thW, th3);
                    }
                }
            }
        }
        if (thW != null && thW != th2) {
            obj = new w(thW, false);
        }
        if (thW != null && (p(thW) || B(thW))) {
            kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            w.f33613b.compareAndSet((w) obj, 0, 1);
        }
        L(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f33601a;
        Object f1Var = obj instanceof e1 ? new f1((e1) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, o1Var, f1Var) && atomicReferenceFieldUpdater.get(this) == o1Var) {
        }
        s(o1Var, obj);
        return obj;
    }

    public final Object v() throws Throwable {
        Object obj = f33601a.get(this);
        if (obj instanceof e1) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (obj instanceof w) {
            throw ((w) obj).f33614a;
        }
        return e0.N(obj);
    }

    public final Throwable w(o1 o1Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (o1Var.d()) {
                return new j1(q(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i4 = 0;
        int i10 = 0;
        do {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i10);
            i10++;
        } while (((Throwable) obj) instanceof CancellationException);
        Throwable th2 = (Throwable) obj;
        if (th2 != null) {
            return th2;
        }
        Throwable th3 = (Throwable) arrayList.get(0);
        if (th3 instanceof f2) {
            int size2 = arrayList.size();
            while (i4 < size2) {
                Object obj3 = arrayList.get(i4);
                i4++;
                Throwable th4 = (Throwable) obj3;
                if (th4 != th3 && (th4 instanceof f2)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th5 = (Throwable) obj2;
            if (th5 != null) {
                return th5;
            }
        }
        return th3;
    }

    public boolean x() {
        return true;
    }

    public final y2 y() {
        q1 q1Var = q1.f33595a;
        kotlin.jvm.internal.f0.c(3, q1Var);
        r1 r1Var = r1.f33596a;
        kotlin.jvm.internal.f0.c(3, r1Var);
        return new y2(this, q1Var, r1Var, null);
    }

    public boolean z() {
        return this instanceof t;
    }

    @Override // ug.i1
    public final r0 invokeOnCompletion(boolean z2, boolean z8, kg.c cVar) {
        l1 s0Var;
        if (z2) {
            s0Var = new g1(cVar);
        } else {
            s0Var = new s0(cVar, 1);
        }
        return E(z8, s0Var);
    }

    public void M() {
    }

    public void C(bb.m mVar) {
        throw mVar;
    }

    public void L(Object obj) {
    }

    public void j(Object obj) {
    }
}
