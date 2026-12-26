package q1;

import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import t1.w2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements l0.i {
    public int J;
    public int K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.node.a f30171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l0.r f30172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b1 f30173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f30176f = new HashMap();
    public final HashMap C = new HashMap();
    public final y D = new y(this);
    public final w E = new w(this);
    public final HashMap F = new HashMap();
    public final a1 G = new a1();
    public final LinkedHashMap H = new LinkedHashMap();
    public final n0.f I = new n0.f(new Object[16]);
    public final String L = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    public d0(androidx.compose.ui.node.a aVar, b1 b1Var) {
        this.f30171a = aVar;
        this.f30173c = b1Var;
    }

    public static l0.t h(l0.t tVar, androidx.compose.ui.node.a aVar, boolean z2, l0.r rVar, t0.a aVar2) {
        if (tVar == null || tVar.M) {
            ViewGroup.LayoutParams layoutParams = w2.f32733a;
            tVar = new l0.t(rVar, new k9.e(aVar));
        }
        if (!z2) {
            tVar.j(aVar2);
            return tVar;
        }
        l0.o oVar = tVar.L;
        oVar.f26387y = 100;
        oVar.f26386x = true;
        tVar.j(aVar2);
        if (oVar.E || oVar.f26387y != 100) {
            throw new IllegalArgumentException("Cannot disable reuse from root if it was caused by other groups");
        }
        oVar.f26387y = -1;
        oVar.f26386x = false;
        return tVar;
    }

    public final void a(int i4) {
        boolean z2;
        boolean z8 = false;
        this.J = 0;
        int i10 = (((n0.c) this.f30171a.o()).f28275a.f28283c - this.K) - 1;
        if (i4 <= i10) {
            this.G.clear();
            if (i4 <= i10) {
                int i11 = i4;
                while (true) {
                    Object obj = this.f30176f.get((androidx.compose.ui.node.a) ((n0.c) this.f30171a.o()).get(i11));
                    kotlin.jvm.internal.m.c(obj);
                    this.G.f30165a.add(((v) obj).f30221a);
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f30173c.b(this.G);
            v0.g gVarH = v0.m.h((v0.g) v0.m.f33946a.l(), null, false);
            try {
                v0.g gVarJ = gVarH.j();
                z2 = false;
                while (i10 >= i4) {
                    try {
                        androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) ((n0.c) this.f30171a.o()).get(i10);
                        Object obj2 = this.f30176f.get(aVar);
                        kotlin.jvm.internal.m.c(obj2);
                        v vVar = (v) obj2;
                        Object obj3 = vVar.f30221a;
                        if (this.G.f30165a.contains(obj3)) {
                            this.J++;
                            if (((Boolean) vVar.f30226f.getValue()).booleanValue()) {
                                s1.m0 m0Var = aVar.T;
                                m0Var.f31872o.G = 3;
                                s1.j0 j0Var = m0Var.f31873p;
                                if (j0Var != null) {
                                    j0Var.E = 3;
                                }
                                vVar.f30226f.setValue(Boolean.FALSE);
                                z2 = true;
                            }
                        } else {
                            androidx.compose.ui.node.a aVar2 = this.f30171a;
                            aVar2.H = true;
                            this.f30176f.remove(aVar);
                            l0.t tVar = vVar.f30223c;
                            if (tVar != null) {
                                tVar.l();
                            }
                            this.f30171a.K(i10, 1);
                            aVar2.H = false;
                        }
                        this.C.remove(obj3);
                        i10--;
                    } catch (Throwable th2) {
                        v0.g.p(gVarJ);
                        throw th2;
                    }
                }
                v0.g.p(gVarJ);
                gVarH.c();
            } catch (Throwable th3) {
                gVarH.c();
                throw th3;
            }
        } else {
            z2 = false;
        }
        if (z2) {
            synchronized (v0.m.f33947b) {
                n0.b bVar = ((v0.b) v0.m.f33954i.get()).f33904h;
                if (bVar != null && bVar.e()) {
                    z8 = true;
                }
            }
            if (z8) {
                v0.m.a();
            }
        }
        d();
    }

    @Override // l0.i
    public final void b() {
        androidx.compose.ui.node.a aVar = this.f30171a;
        aVar.H = true;
        HashMap map = this.f30176f;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            l0.t tVar = ((v) it.next()).f30223c;
            if (tVar != null) {
                tVar.l();
            }
        }
        aVar.J();
        aVar.H = false;
        map.clear();
        this.C.clear();
        this.K = 0;
        this.J = 0;
        this.F.clear();
        d();
    }

    @Override // l0.i
    public final void c() {
        e(true);
    }

    public final void d() {
        int i4 = ((n0.c) this.f30171a.o()).f28275a.f28283c;
        HashMap map = this.f30176f;
        if (map.size() != i4) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + map.size() + ") and the children count on the SubcomposeLayout (" + i4 + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((i4 - this.J) - this.K < 0) {
            StringBuilder sbD = x8.b.d("Incorrect state. Total children ", i4, ". Reusable children ");
            sbD.append(this.J);
            sbD.append(". Precomposed children ");
            sbD.append(this.K);
            throw new IllegalArgumentException(sbD.toString().toString());
        }
        HashMap map2 = this.F;
        if (map2.size() == this.K) {
            return;
        }
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.K + ". Map size " + map2.size()).toString());
    }

    public final void e(boolean z2) {
        this.K = 0;
        this.F.clear();
        androidx.compose.ui.node.a aVar = this.f30171a;
        int i4 = ((n0.c) aVar.o()).f28275a.f28283c;
        if (this.J != i4) {
            this.J = i4;
            v0.g gVarH = v0.m.h((v0.g) v0.m.f33946a.l(), null, false);
            try {
                v0.g gVarJ = gVarH.j();
                for (int i10 = 0; i10 < i4; i10++) {
                    try {
                        androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) ((n0.c) aVar.o()).get(i10);
                        v vVar = (v) this.f30176f.get(aVar2);
                        if (vVar != null && ((Boolean) vVar.f30226f.getValue()).booleanValue()) {
                            s1.m0 m0Var = aVar2.T;
                            m0Var.f31872o.G = 3;
                            s1.j0 j0Var = m0Var.f31873p;
                            if (j0Var != null) {
                                j0Var.E = 3;
                            }
                            if (z2) {
                                l0.t tVar = vVar.f30223c;
                                if (tVar != null) {
                                    tVar.k();
                                }
                                vVar.f30226f = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                            } else {
                                vVar.f30226f.setValue(Boolean.FALSE);
                            }
                            vVar.f30221a = v0.f30227a;
                        }
                    } catch (Throwable th2) {
                        v0.g.p(gVarJ);
                        throw th2;
                    }
                }
                v0.g.p(gVarJ);
                gVarH.c();
                this.C.clear();
            } catch (Throwable th3) {
                gVarH.c();
                throw th3;
            }
        }
        d();
    }

    public final w0 f(Object obj, kg.e eVar) {
        androidx.compose.ui.node.a aVar = this.f30171a;
        if (!aVar.C()) {
            return new b0();
        }
        d();
        if (!this.C.containsKey(obj)) {
            this.H.remove(obj);
            HashMap map = this.F;
            Object objJ = map.get(obj);
            if (objJ == null) {
                objJ = j(obj);
                if (objJ != null) {
                    int i4 = ((n0.c) aVar.o()).f28275a.i(objJ);
                    int i10 = ((n0.c) aVar.o()).f28275a.f28283c;
                    aVar.H = true;
                    aVar.G(i4, i10, 1);
                    aVar.H = false;
                    this.K++;
                } else {
                    int i11 = ((n0.c) aVar.o()).f28275a.f28283c;
                    androidx.compose.ui.node.a aVar2 = new androidx.compose.ui.node.a(2);
                    aVar.H = true;
                    aVar.w(i11, aVar2);
                    aVar.H = false;
                    this.K++;
                    objJ = aVar2;
                }
                map.put(obj, objJ);
            }
            g((androidx.compose.ui.node.a) objJ, obj, eVar);
        }
        return new c0(this, obj);
    }

    public final void g(androidx.compose.ui.node.a aVar, Object obj, kg.e eVar) {
        boolean z2;
        HashMap map = this.f30176f;
        Object obj2 = map.get(aVar);
        Object obj3 = obj2;
        if (obj2 == null) {
            t0.a aVar2 = h.f30185a;
            v vVar = new v();
            vVar.f30221a = obj;
            vVar.f30222b = aVar2;
            vVar.f30223c = null;
            vVar.f30226f = l0.p.M(Boolean.TRUE, l0.o0.f26392e);
            map.put(aVar, vVar);
            obj3 = vVar;
        }
        v vVar2 = (v) obj3;
        l0.t tVar = vVar2.f30223c;
        if (tVar != null) {
            synchronized (tVar.f26425d) {
                z2 = tVar.I.f6013b > 0;
            }
        } else {
            z2 = true;
        }
        if (vVar2.f30222b != eVar || z2 || vVar2.f30224d) {
            vVar2.f30222b = eVar;
            v0.g gVarH = v0.m.h((v0.g) v0.m.f33946a.l(), null, false);
            try {
                v0.g gVarJ = gVarH.j();
                try {
                    androidx.compose.ui.node.a aVar3 = this.f30171a;
                    aVar3.H = true;
                    kg.e eVar2 = vVar2.f30222b;
                    l0.t tVar2 = vVar2.f30223c;
                    l0.r rVar = this.f30172b;
                    if (rVar == null) {
                        throw new IllegalStateException("parent composition reference not set");
                    }
                    vVar2.f30223c = h(tVar2, aVar, vVar2.f30225e, rVar, new t0.a(-1750409193, new f0.a0(8, vVar2, eVar2), true));
                    vVar2.f30225e = false;
                    aVar3.H = false;
                    v0.g.p(gVarJ);
                    gVarH.c();
                    vVar2.f30224d = false;
                } catch (Throwable th2) {
                    v0.g.p(gVarJ);
                    throw th2;
                }
            } catch (Throwable th3) {
                gVarH.c();
                throw th3;
            }
        }
    }

    @Override // l0.i
    public final void i() {
        e(false);
    }

    public final androidx.compose.ui.node.a j(Object obj) {
        HashMap map;
        int i4;
        if (this.J == 0) {
            return null;
        }
        androidx.compose.ui.node.a aVar = this.f30171a;
        int i10 = ((n0.c) aVar.o()).f28275a.f28283c - this.K;
        int i11 = i10 - this.J;
        int i12 = i10 - 1;
        int i13 = i12;
        while (true) {
            map = this.f30176f;
            if (i13 < i11) {
                i4 = -1;
                break;
            }
            Object obj2 = map.get((androidx.compose.ui.node.a) ((n0.c) aVar.o()).get(i13));
            kotlin.jvm.internal.m.c(obj2);
            if (((v) obj2).f30221a.equals(obj)) {
                i4 = i13;
                break;
            }
            i13--;
        }
        if (i4 == -1) {
            while (true) {
                if (i12 < i11) {
                    i13 = i12;
                    break;
                }
                Object obj3 = map.get((androidx.compose.ui.node.a) ((n0.c) aVar.o()).get(i12));
                kotlin.jvm.internal.m.c(obj3);
                v vVar = (v) obj3;
                Object obj4 = vVar.f30221a;
                if (obj4 == v0.f30227a || this.f30173c.c(obj, obj4)) {
                    vVar.f30221a = obj;
                    i13 = i12;
                    i4 = i13;
                    break;
                }
                i12--;
            }
        }
        if (i4 == -1) {
            return null;
        }
        if (i13 != i11) {
            aVar.H = true;
            aVar.G(i13, i11, 1);
            aVar.H = false;
        }
        this.J--;
        androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) ((n0.c) aVar.o()).get(i11);
        Object obj5 = map.get(aVar2);
        kotlin.jvm.internal.m.c(obj5);
        v vVar2 = (v) obj5;
        vVar2.f30226f = l0.p.M(Boolean.TRUE, l0.o0.f26392e);
        vVar2.f30225e = true;
        vVar2.f30224d = true;
        return aVar2;
    }
}
