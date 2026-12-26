package l0;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m1 extends r {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final xg.h1 f26339v = xg.k.c(r0.b.f31217d);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final AtomicReference f26340w = new AtomicReference(Boolean.FALSE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f26341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f26342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ug.i1 f26343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f26344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f26345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f26346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public n0.b f26347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f26348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f26349i;
    public final ArrayList j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f26350k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f26351l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f26352m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinkedHashSet f26353n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ug.m f26354o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public xc.c f26355p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f26356q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final xg.h1 f26357r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ug.k1 f26358s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ag.h f26359t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final o0 f26360u;

    public m1(ag.h hVar) {
        f fVar = new f(new a2.a(this, 22));
        this.f26341a = fVar;
        this.f26342b = new Object();
        this.f26345e = new ArrayList();
        this.f26347g = new n0.b();
        this.f26348h = new ArrayList();
        this.f26349i = new ArrayList();
        this.j = new ArrayList();
        this.f26350k = new LinkedHashMap();
        this.f26351l = new LinkedHashMap();
        this.f26357r = xg.k.c(j1.f26305c);
        ug.k1 k1Var = new ug.k1((ug.i1) hVar.get(ug.h1.f33558a));
        k1Var.invokeOnCompletion(new b0.d(this, 11));
        this.f26358s = k1Var;
        this.f26359t = hVar.plus(fVar).plus(k1Var);
        this.f26360u = new o0(7);
    }

    public static final t o(m1 m1Var, t tVar, n0.b bVar) {
        LinkedHashSet linkedHashSet;
        v0.c cVarA;
        if (!tVar.L.E && !tVar.M && ((linkedHashSet = m1Var.f26353n) == null || !linkedHashSet.contains(tVar))) {
            b0.d dVar = new b0.d(tVar, 12);
            af.x1 x1Var = new af.x1(23, tVar, bVar);
            v0.g gVarJ = v0.m.j();
            v0.c cVar = gVarJ instanceof v0.c ? (v0.c) gVarJ : null;
            if (cVar == null || (cVarA = cVar.A(dVar, x1Var)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                v0.g gVarJ2 = cVarA.j();
                if (bVar != null) {
                    try {
                        if (bVar.e()) {
                            a0.g gVar = new a0.g(14, bVar, tVar);
                            o oVar = tVar.L;
                            if (oVar.E) {
                                p.z("Preparing a composition while composing is not supported");
                                throw null;
                            }
                            oVar.E = true;
                            try {
                                gVar.invoke();
                                oVar.E = false;
                            } catch (Throwable th2) {
                                oVar.E = false;
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        v0.g.p(gVarJ2);
                        throw th3;
                    }
                }
                boolean zT = tVar.t();
                v0.g.p(gVarJ2);
                q(cVarA);
                if (zT) {
                    return tVar;
                }
            } catch (Throwable th4) {
                q(cVarA);
                throw th4;
            }
        }
        return null;
    }

    public static final boolean p(m1 m1Var) {
        List listV;
        synchronized (m1Var.f26342b) {
            boolean z2 = true;
            if (m1Var.f26347g.isEmpty()) {
                if (m1Var.f26348h.isEmpty() && !m1Var.t()) {
                    z2 = false;
                }
                return z2;
            }
            n0.b bVar = m1Var.f26347g;
            m1Var.f26347g = new n0.b();
            synchronized (m1Var.f26342b) {
                listV = m1Var.v();
            }
            try {
                int size = listV.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((t) listV.get(i4)).v(bVar);
                    if (((j1) m1Var.f26357r.getValue()).compareTo(j1.f26304b) <= 0) {
                        break;
                    }
                }
                m1Var.f26347g = new n0.b();
                synchronized (m1Var.f26342b) {
                    if (m1Var.s() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    if (m1Var.f26348h.isEmpty() && !m1Var.t()) {
                        z2 = false;
                    }
                }
                return z2;
            } catch (Throwable th2) {
                synchronized (m1Var.f26342b) {
                    m1Var.f26347g.a(bVar);
                    throw th2;
                }
            }
        }
    }

    public static void q(v0.c cVar) {
        try {
            if (cVar.v() instanceof v0.h) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            cVar.c();
        } catch (Throwable th2) {
            cVar.c();
            throw th2;
        }
    }

    public static final void w(ArrayList arrayList, m1 m1Var, t tVar) {
        arrayList.clear();
        synchronized (m1Var.f26342b) {
            Iterator it = m1Var.j.iterator();
            if (it.hasNext()) {
                ((s0) it.next()).getClass();
                throw null;
            }
        }
    }

    @Override // l0.r
    public final void a(t tVar, t0.a aVar) throws Exception {
        v0.c cVarA;
        boolean z2 = tVar.L.E;
        try {
            b0.d dVar = new b0.d(tVar, 12);
            af.x1 x1Var = new af.x1(23, tVar, (Object) null);
            v0.g gVarJ = v0.m.j();
            v0.c cVar = gVarJ instanceof v0.c ? (v0.c) gVarJ : null;
            if (cVar == null || (cVarA = cVar.A(dVar, x1Var)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                v0.g gVarJ2 = cVarA.j();
                try {
                    tVar.i(aVar);
                    v0.g.p(gVarJ2);
                    q(cVarA);
                    if (!z2) {
                        v0.m.j().m();
                    }
                    synchronized (this.f26342b) {
                        if (((j1) this.f26357r.getValue()).compareTo(j1.f26304b) > 0 && !v().contains(tVar)) {
                            this.f26345e.add(tVar);
                            this.f26346f = null;
                        }
                    }
                    try {
                        synchronized (this.f26342b) {
                            ArrayList arrayList = this.j;
                            if (arrayList.size() > 0) {
                                ((s0) arrayList.get(0)).getClass();
                                throw null;
                            }
                        }
                        try {
                            tVar.d();
                            tVar.f();
                            if (z2) {
                                return;
                            }
                            v0.m.j().m();
                        } catch (Exception e10) {
                            y(e10, null);
                        }
                    } catch (Exception e11) {
                        y(e11, tVar);
                    }
                } catch (Throwable th2) {
                    v0.g.p(gVarJ2);
                    throw th2;
                }
            } catch (Throwable th3) {
                q(cVarA);
                throw th3;
            }
        } catch (Exception e12) {
            y(e12, tVar);
        }
    }

    @Override // l0.r
    public final boolean c() {
        return false;
    }

    @Override // l0.r
    public final boolean d() {
        return false;
    }

    @Override // l0.r
    public final int f() {
        return 1000;
    }

    @Override // l0.r
    public final ag.h g() {
        return this.f26359t;
    }

    @Override // l0.r
    public final void h(t tVar) {
        ug.l lVarS;
        synchronized (this.f26342b) {
            if (this.f26348h.contains(tVar)) {
                lVarS = null;
            } else {
                this.f26348h.add(tVar);
                lVarS = s();
            }
        }
        if (lVarS != null) {
            ((ug.m) lVarS).resumeWith(vf.r.f34459a);
        }
    }

    @Override // l0.r
    public final void k(t tVar) {
        synchronized (this.f26342b) {
            try {
                LinkedHashSet linkedHashSet = this.f26353n;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f26353n = linkedHashSet;
                }
                linkedHashSet.add(tVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // l0.r
    public final void n(t tVar) {
        synchronized (this.f26342b) {
            this.f26345e.remove(tVar);
            this.f26346f = null;
            this.f26348h.remove(tVar);
            this.f26349i.remove(tVar);
        }
    }

    public final void r() {
        synchronized (this.f26342b) {
            if (((j1) this.f26357r.getValue()).compareTo(j1.f26307e) >= 0) {
                xg.h1 h1Var = this.f26357r;
                j1 j1Var = j1.f26304b;
                h1Var.getClass();
                h1Var.k(null, j1Var);
            }
        }
        this.f26358s.cancel(null);
    }

    public final ug.l s() {
        xg.h1 h1Var = this.f26357r;
        int iCompareTo = ((j1) h1Var.getValue()).compareTo(j1.f26304b);
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.f26349i;
        ArrayList arrayList3 = this.f26348h;
        if (iCompareTo <= 0) {
            this.f26345e.clear();
            this.f26346f = wf.t.f35060a;
            this.f26347g = new n0.b();
            arrayList3.clear();
            arrayList2.clear();
            arrayList.clear();
            this.f26352m = null;
            ug.m mVar = this.f26354o;
            if (mVar != null) {
                mVar.h(null);
            }
            this.f26354o = null;
            this.f26355p = null;
            return null;
        }
        xc.c cVar = this.f26355p;
        j1 j1Var = j1.f26308f;
        j1 j1Var2 = j1.f26305c;
        if (cVar == null) {
            if (this.f26343c == null) {
                this.f26347g = new n0.b();
                arrayList3.clear();
                if (t()) {
                    j1Var2 = j1.f26306d;
                }
            } else {
                j1Var2 = (arrayList3.isEmpty() && !this.f26347g.e() && arrayList2.isEmpty() && arrayList.isEmpty() && !t()) ? j1.f26307e : j1Var;
            }
        }
        h1Var.getClass();
        h1Var.k(null, j1Var2);
        if (j1Var2 != j1Var) {
            return null;
        }
        ug.m mVar2 = this.f26354o;
        this.f26354o = null;
        return mVar2;
    }

    public final boolean t() {
        boolean zIsEmpty;
        if (this.f26356q) {
            return false;
        }
        f fVar = this.f26341a;
        synchronized (fVar.f26263b) {
            zIsEmpty = fVar.f26265d.isEmpty();
        }
        return !zIsEmpty;
    }

    public final boolean u() {
        boolean z2;
        synchronized (this.f26342b) {
            z2 = this.f26347g.e() || !this.f26348h.isEmpty() || t();
        }
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final List v() {
        Object obj = this.f26346f;
        ?? r7 = obj;
        if (obj == null) {
            ArrayList arrayList = this.f26345e;
            Object arrayList2 = arrayList.isEmpty() ? wf.t.f35060a : new ArrayList(arrayList);
            this.f26346f = arrayList2;
            r7 = arrayList2;
        }
        return r7;
    }

    public final List x(List list, n0.b bVar) {
        v0.c cVarA;
        ArrayList arrayList;
        Object obj;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            Object obj2 = list.get(i4);
            ((s0) obj2).getClass();
            Object arrayList2 = map.get(null);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(null, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj2);
        }
        for (Map.Entry entry : map.entrySet()) {
            t tVar = (t) entry.getKey();
            List list2 = (List) entry.getValue();
            p.T(!tVar.L.E);
            b0.d dVar = new b0.d(tVar, 12);
            af.x1 x1Var = new af.x1(23, tVar, bVar);
            v0.g gVarJ = v0.m.j();
            v0.c cVar = gVarJ instanceof v0.c ? (v0.c) gVarJ : null;
            if (cVar == null || (cVarA = cVar.A(dVar, x1Var)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                v0.g gVarJ2 = cVarA.j();
                try {
                    synchronized (this.f26342b) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            s0 s0Var = (s0) list2.get(i10);
                            LinkedHashMap linkedHashMap = this.f26350k;
                            s0Var.getClass();
                            List list3 = (List) linkedHashMap.get(null);
                            if (list3 != null) {
                                Object objA0 = wf.r.a0(list3);
                                if (list3.isEmpty()) {
                                    linkedHashMap.remove(null);
                                }
                                obj = objA0;
                            } else {
                                obj = null;
                            }
                            arrayList.add(new vf.g(s0Var, obj));
                        }
                    }
                    tVar.o(arrayList);
                    v0.g.p(gVarJ2);
                    q(cVarA);
                } catch (Throwable th2) {
                    v0.g.p(gVarJ2);
                    throw th2;
                }
            } catch (Throwable th3) {
                q(cVarA);
                throw th3;
            }
        }
        return wf.m.N0(map.keySet());
    }

    public final void y(Exception exc, t tVar) throws Exception {
        if (!((Boolean) f26340w.get()).booleanValue() || (exc instanceof j)) {
            synchronized (this.f26342b) {
                xc.c cVar = this.f26355p;
                if (cVar != null) {
                    throw ((Exception) cVar.f35910b);
                }
                this.f26355p = new xc.c(exc, 23);
            }
            throw exc;
        }
        synchronized (this.f26342b) {
            try {
                int i4 = b.f26232b;
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", exc);
                this.f26349i.clear();
                this.f26348h.clear();
                this.f26347g = new n0.b();
                this.j.clear();
                this.f26350k.clear();
                this.f26351l.clear();
                this.f26355p = new xc.c(exc, 23);
                if (tVar != null) {
                    ArrayList arrayList = this.f26352m;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.f26352m = arrayList;
                    }
                    if (!arrayList.contains(tVar)) {
                        arrayList.add(tVar);
                    }
                    this.f26345e.remove(tVar);
                    this.f26346f = null;
                }
                s();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // l0.r
    public final void i(Set set) {
    }
}
