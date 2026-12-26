package ch;

import af.y2;
import cf.hj;
import cf.n5;
import cf.th;
import cg.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.m;
import ug.k;
import ug.l;
import ug.l0;
import ug.l2;
import zg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements k, f, l2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5483f = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "state$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ag.h f5484a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f5486c;
    private volatile /* synthetic */ Object state$volatile = g.f5489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f5485b = new ArrayList(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5487d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5488e = g.f5492d;

    public e(ag.h hVar) {
        this.f5484a = hVar;
    }

    @Override // ug.l2
    public final void a(r rVar, int i4) {
        this.f5486c = rVar;
        this.f5487d = i4;
    }

    @Override // ug.k
    public final void b(Throwable th2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5483f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == g.f5490b) {
                return;
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, g.f5491c)) {
                    ArrayList arrayList = this.f5485b;
                    if (arrayList == null) {
                        return;
                    }
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj2 = arrayList.get(i4);
                        i4++;
                        ((c) obj2).a();
                    }
                    this.f5488e = g.f5492d;
                    this.f5485b = null;
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public final Object c(cg.c cVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5483f;
        Object obj = atomicReferenceFieldUpdater.get(this);
        m.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        c cVar2 = (c) obj;
        Object obj2 = this.f5488e;
        ArrayList arrayList = this.f5485b;
        if (arrayList != null) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj3 = arrayList.get(i4);
                i4++;
                c cVar3 = (c) obj3;
                if (cVar3 != cVar2) {
                    cVar3.a();
                }
            }
            atomicReferenceFieldUpdater.set(this, g.f5490b);
            this.f5488e = g.f5492d;
            this.f5485b = null;
        }
        return ((kg.e) cVar2.f5474d).invoke(cVar2.f5473c.invoke(cVar2.f5471a, null, obj2), cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(cg.c cVar) throws l0 {
        d dVar;
        Object obj;
        e eVar;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i4 = dVar.f5482d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dVar.f5482d = i4 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object obj2 = dVar.f5480b;
        bg.a aVar = bg.a.f2840a;
        int i10 = dVar.f5482d;
        if (i10 == 0) {
            n5.y(obj2);
            dVar.f5479a = this;
            dVar.f5482d = 1;
            ug.m mVar = new ug.m(1, hj.l(dVar));
            mVar.s();
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5483f;
                Object obj3 = atomicReferenceFieldUpdater.get(this);
                obj = vf.r.f34459a;
                ea.r rVar = g.f5489a;
                if (obj3 == rVar) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, mVar)) {
                            mVar.v(this);
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj3);
                } else {
                    if (!(obj3 instanceof List)) {
                        if (!(obj3 instanceof c)) {
                            throw new IllegalStateException(("unexpected state: " + obj3).toString());
                        }
                        Object obj4 = this.f5488e;
                        kg.f fVar = ((c) obj3).f5475e;
                        mVar.c(obj, fVar != null ? (kg.f) fVar.invoke(this, null, obj4) : null);
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, rVar)) {
                            Iterator it = ((Iterable) obj3).iterator();
                            while (it.hasNext()) {
                                c cVarE = e(it.next());
                                m.c(cVarE);
                                cVarE.f5476f = null;
                                cVarE.f5477g = -1;
                                g(cVarE, true);
                            }
                            break;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj3);
                }
            }
            Object objR = mVar.r();
            if (objR == bg.a.f2840a) {
                obj = objR;
            }
            if (obj != aVar) {
                eVar = this;
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj2);
            return obj2;
        }
        eVar = dVar.f5479a;
        n5.y(obj2);
        dVar.f5479a = null;
        dVar.f5482d = 2;
        Object objC = eVar.c(dVar);
        return objC == aVar ? aVar : objC;
    }

    public final c e(Object obj) {
        ArrayList arrayList = this.f5485b;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList.get(i4);
            i4++;
            if (((c) obj3).f5471a == obj) {
                obj2 = obj3;
                break;
            }
        }
        c cVar = (c) obj2;
        if (cVar != null) {
            return cVar;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(b bVar, kg.e eVar) {
        y2 y2Var = (y2) bVar;
        g(new c(this, y2Var.f943a, (kg.f) y2Var.f944b, (kg.f) y2Var.f945c, (i) eVar, (kg.f) y2Var.f946d), false);
    }

    public final void g(c cVar, boolean z2) {
        Object obj = cVar.f5471a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5483f;
        if (atomicReferenceFieldUpdater.get(this) instanceof c) {
            return;
        }
        if (!z2) {
            ArrayList arrayList = this.f5485b;
            m.c(arrayList);
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    if (((c) obj2).f5471a == obj) {
                        throw new IllegalStateException(("Cannot use select clauses on the same object: " + obj).toString());
                    }
                }
            }
        }
        cVar.f5472b.invoke(obj, this, null);
        if (this.f5488e != g.f5492d) {
            atomicReferenceFieldUpdater.set(this, cVar);
            return;
        }
        if (!z2) {
            ArrayList arrayList2 = this.f5485b;
            m.c(arrayList2);
            arrayList2.add(cVar);
        }
        cVar.f5476f = this.f5486c;
        cVar.f5477g = this.f5487d;
        this.f5486c = null;
        this.f5487d = -1;
    }

    public final int h(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5483f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof l)) {
                if (m.a(obj3, g.f5490b) || (obj3 instanceof c)) {
                    return 3;
                }
                if (m.a(obj3, g.f5491c)) {
                    return 2;
                }
                if (m.a(obj3, g.f5489a)) {
                    List listE = th.E(obj);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, listE)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        }
                    }
                    return 1;
                }
                if (!(obj3 instanceof List)) {
                    throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                }
                ArrayList arrayListB0 = wf.m.B0((Collection) obj3, obj);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, arrayListB0)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj3) {
                    }
                }
                return 1;
            }
            c cVarE = e(obj);
            if (cVarE == null) {
                continue;
            } else {
                kg.f fVar = cVarE.f5475e;
                kg.f fVar2 = fVar != null ? (kg.f) fVar.invoke(this, null, obj2) : null;
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, cVarE)) {
                        l lVar = (l) obj3;
                        this.f5488e = obj2;
                        ea.r rVarD = lVar.d(vf.r.f34459a, fVar2);
                        if (rVarD == null) {
                            this.f5488e = g.f5492d;
                            return 2;
                        }
                        lVar.i(rVarD);
                        return 0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj3);
            }
        }
    }
}
