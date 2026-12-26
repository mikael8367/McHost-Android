package ug;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class m extends n0 implements l, cg.d, l2 {
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ag.c f33574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ag.h f33575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f33573f = AtomicIntegerFieldUpdater.newUpdater(m.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater C = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater D = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_parentHandle$volatile");

    public m(int i4, ag.c cVar) {
        super(i4);
        this.f33574d = cVar;
        this.f33575e = cVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = b.f33514a;
    }

    public static Object C(z1 z1Var, Object obj, int i4, kg.f fVar) {
        if (obj instanceof w) {
            return obj;
        }
        if (i4 != 1 && i4 != 2) {
            return obj;
        }
        if (fVar != null || (z1Var instanceof k)) {
            return new v(obj, z1Var instanceof k ? (k) z1Var : null, fVar, (Throwable) null, 16);
        }
        return obj;
    }

    public static void x(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public final void A(Object obj, int i4, kg.f fVar) throws l0 {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof z1)) {
                if (obj2 instanceof n) {
                    n nVar = (n) obj2;
                    if (n.f33579c.compareAndSet(nVar, 0, 1)) {
                        if (fVar != null) {
                            m(fVar, nVar.f33614a, obj);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object objC = C((z1) obj2, obj, i4, fVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objC)) {
                    if (!w()) {
                        o();
                    }
                    p(i4);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    public final void B(y yVar) {
        ag.c cVar = this.f33574d;
        zg.g gVar = cVar instanceof zg.g ? (zg.g) cVar : null;
        A(vf.r.f34459a, (gVar != null ? gVar.f37526d : null) == yVar ? 4 : this.f33580c, null);
    }

    public final ea.r D(Object obj, kg.f fVar) {
        ea.r rVar = e0.f33531a;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof z1)) {
                return null;
            }
            Object objC = C((z1) obj2, obj, this.f33580c, fVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objC)) {
                    if (!w()) {
                        o();
                    }
                    return rVar;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // ug.l2
    public final void a(zg.r rVar, int i4) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        do {
            atomicIntegerFieldUpdater = f33573f;
            i10 = atomicIntegerFieldUpdater.get(this);
            if ((i10 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, ((i10 >> 29) << 29) + i4));
        v(rVar);
    }

    @Override // ug.n0
    public final void b(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof z1) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof w) {
                return;
            }
            if (!(obj instanceof v)) {
                cancellationException2 = cancellationException;
                v vVar = new v(obj, (k) null, (kg.f) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, vVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            v vVar2 = (v) obj;
            if (vVar2.f33610e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            v vVarA = v.a(vVar2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, vVarA)) {
                    k kVar = vVar2.f33607b;
                    if (kVar != null) {
                        l(kVar, cancellationException);
                    }
                    kg.f fVar = vVar2.f33608c;
                    if (fVar != null) {
                        m(fVar, cancellationException, vVar2.f33606a);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
            cancellationException2 = cancellationException;
            cancellationException = cancellationException2;
        }
    }

    @Override // ug.l
    public final void c(Object obj, kg.f fVar) throws l0 {
        A(obj, this.f33580c, fVar);
    }

    @Override // ug.l
    public final ea.r d(Object obj, kg.f fVar) {
        return D(obj, fVar);
    }

    @Override // ug.n0
    public final ag.c e() {
        return this.f33574d;
    }

    @Override // ug.n0
    public final Throwable f(Object obj) {
        Throwable thF = super.f(obj);
        if (thF != null) {
            return thF;
        }
        return null;
    }

    @Override // ug.n0
    public final Object g(Object obj) {
        return obj instanceof v ? ((v) obj).f33606a : obj;
    }

    @Override // cg.d
    public final cg.d getCallerFrame() {
        ag.c cVar = this.f33574d;
        if (cVar instanceof cg.d) {
            return (cg.d) cVar;
        }
        return null;
    }

    @Override // ag.c
    public final ag.h getContext() {
        return this.f33575e;
    }

    @Override // ug.l
    public final boolean h(Throwable th2) {
        Throwable cancellationException;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof z1)) {
                return false;
            }
            boolean z2 = (obj instanceof k) || (obj instanceof zg.r);
            if (th2 == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th2;
            }
            n nVar = new n(cancellationException, z2);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, nVar)) {
                    z1 z1Var = (z1) obj;
                    if (z1Var instanceof k) {
                        l((k) obj, th2);
                    } else if (z1Var instanceof zg.r) {
                        n((zg.r) obj, th2);
                    }
                    if (!w()) {
                        o();
                    }
                    p(this.f33580c);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    @Override // ug.l
    public final void i(Object obj) throws l0 {
        p(this.f33580c);
    }

    @Override // ug.l
    public final boolean isActive() {
        return C.get(this) instanceof z1;
    }

    @Override // ug.n0
    public final Object k() {
        return C.get(this);
    }

    public final void l(k kVar, Throwable th2) {
        try {
            kVar.b(th2);
        } catch (Throwable th3) {
            e0.w(this.f33575e, new bb.m(17, "Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    public final void m(kg.f fVar, Throwable th2, Object obj) {
        ag.h hVar = this.f33575e;
        try {
            fVar.invoke(th2, obj, hVar);
        } catch (Throwable th3) {
            e0.w(hVar, new bb.m(17, "Exception in resume onCancellation handler for " + this, th3));
        }
    }

    public final void n(zg.r rVar, Throwable th2) {
        ag.h hVar = this.f33575e;
        int i4 = f33573f.get(this) & 536870911;
        if (i4 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            rVar.h(i4, hVar);
        } catch (Throwable th3) {
            e0.w(hVar, new bb.m(17, "Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    public final void o() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = D;
        r0 r0Var = (r0) atomicReferenceFieldUpdater.get(this);
        if (r0Var == null) {
            return;
        }
        r0Var.a();
        atomicReferenceFieldUpdater.set(this, y1.f33623a);
    }

    public final void p(int i4) throws l0 {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        do {
            atomicIntegerFieldUpdater = f33573f;
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z2 = i4 == 4;
                ag.c cVar = this.f33574d;
                if (!z2 && (cVar instanceof zg.g)) {
                    boolean z8 = i4 == 1 || i4 == 2;
                    int i12 = this.f33580c;
                    if (z8 == (i12 == 1 || i12 == 2)) {
                        zg.g gVar = (zg.g) cVar;
                        y yVar = gVar.f37526d;
                        ag.h context = gVar.f37527e.getContext();
                        if (zg.b.j(yVar, context)) {
                            zg.b.i(yVar, context, this);
                            return;
                        }
                        z0 z0VarA = d2.a();
                        if (z0VarA.f33626b >= 4294967296L) {
                            z0VarA.q0(this);
                            return;
                        }
                        z0VarA.s0(true);
                        try {
                            e0.H(this, cVar, true);
                            do {
                            } while (z0VarA.u0());
                        } catch (Throwable th2) {
                            try {
                                j(th2);
                            } finally {
                                z0VarA.p0(true);
                            }
                        }
                        return;
                    }
                }
                e0.H(this, cVar, z2);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
    }

    public Throwable q(t1 t1Var) {
        return t1Var.getCancellationException();
    }

    public final Object r() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        i1 i1Var;
        boolean zW = w();
        do {
            atomicIntegerFieldUpdater = f33573f;
            i4 = atomicIntegerFieldUpdater.get(this);
            int i10 = i4 >> 29;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zW) {
                    z();
                }
                Object obj = C.get(this);
                if (obj instanceof w) {
                    throw ((w) obj).f33614a;
                }
                int i11 = this.f33580c;
                if ((i11 != 1 && i11 != 2) || (i1Var = (i1) this.f33575e.get(h1.f33558a)) == null || i1Var.isActive()) {
                    return g(obj);
                }
                CancellationException cancellationException = i1Var.getCancellationException();
                b(cancellationException);
                throw cancellationException;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, 536870912 + (536870911 & i4)));
        if (((r0) D.get(this)) == null) {
            t();
        }
        if (zW) {
            z();
        }
        return bg.a.f2840a;
    }

    @Override // ag.c
    public final void resumeWith(Object obj) {
        Throwable thB = vf.i.b(obj);
        if (thB != null) {
            obj = new w(thB, false);
        }
        A(obj, this.f33580c, null);
    }

    public final void s() {
        r0 r0VarT = t();
        if (r0VarT == null || (C.get(this) instanceof z1)) {
            return;
        }
        r0VarT.a();
        D.set(this, y1.f33623a);
    }

    public final r0 t() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        i1 i1Var = (i1) this.f33575e.get(h1.f33558a);
        if (i1Var == null) {
            return null;
        }
        r0 r0VarX = e0.x(i1Var, true, new o(this, 0));
        do {
            atomicReferenceFieldUpdater = D;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, r0VarX)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return r0VarX;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(y());
        sb2.append('(');
        sb2.append(e0.L(this.f33574d));
        sb2.append("){");
        Object obj = C.get(this);
        if (obj instanceof z1) {
            str = "Active";
        } else {
            str = obj instanceof n ? "Cancelled" : "Completed";
        }
        sb2.append(str);
        sb2.append("}@");
        sb2.append(e0.t(this));
        return sb2.toString();
    }

    public final void u(kg.c cVar) {
        v(new j(cVar, 1));
    }

    public final void v(z1 z1Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, z1Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if ((obj instanceof k) || (obj instanceof zg.r)) {
                x(z1Var, obj);
                throw null;
            }
            if (obj instanceof w) {
                w wVar = (w) obj;
                if (!w.f33613b.compareAndSet(wVar, 0, 1)) {
                    x(z1Var, obj);
                    throw null;
                }
                if (obj instanceof n) {
                    Throwable th2 = wVar.f33614a;
                    if (z1Var instanceof k) {
                        l((k) z1Var, th2);
                        return;
                    } else {
                        kotlin.jvm.internal.m.d(z1Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                        n((zg.r) z1Var, th2);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof v)) {
                if (z1Var instanceof zg.r) {
                    return;
                }
                kotlin.jvm.internal.m.d(z1Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                v vVar = new v(obj, (k) z1Var, (kg.f) null, (Throwable) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, vVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            v vVar2 = (v) obj;
            if (vVar2.f33607b != null) {
                x(z1Var, obj);
                throw null;
            }
            if (z1Var instanceof zg.r) {
                return;
            }
            kotlin.jvm.internal.m.d(z1Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
            k kVar = (k) z1Var;
            Throwable th3 = vVar2.f33610e;
            if (th3 != null) {
                l(kVar, th3);
                return;
            }
            v vVarA = v.a(vVar2, kVar, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, vVarA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
            return;
        }
    }

    public final boolean w() {
        if (this.f33580c != 2) {
            return false;
        }
        ag.c cVar = this.f33574d;
        kotlin.jvm.internal.m.d(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return zg.g.D.get((zg.g) cVar) != null;
    }

    public String y() {
        return "CancellableContinuation";
    }

    public final void z() {
        ag.c cVar = this.f33574d;
        Throwable th2 = null;
        zg.g gVar = cVar instanceof zg.g ? (zg.g) cVar : null;
        if (gVar != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = zg.g.D;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(gVar);
                ea.r rVar = zg.b.f37516c;
                if (obj != rVar) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th2 = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(gVar, rVar, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(gVar) == rVar);
            }
            if (th2 == null) {
                return;
            }
            o();
            h(th2);
        }
    }
}
