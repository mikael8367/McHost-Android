package d0;

import cf.jg;
import cf.th;
import j0.k3;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19197b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(Object obj, int i4) {
        super(2);
        this.f19196a = i4;
        this.f19197b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v72, types: [java.lang.Object, kg.f, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r9v73, types: [kg.c, kotlin.jvm.internal.n] */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.l lVarS;
        Collection collectionA0;
        switch (this.f19196a) {
            case 0:
                long jLongValue = ((Number) obj2).longValue();
                if (f0.e1.a((f0.b1) this.f19197b, jLongValue)) {
                    return Long.valueOf(jLongValue);
                }
                return null;
            case 1:
                ((Number) obj2).intValue();
                z0.g((f0.k1) this.f19197b, (l0.o) obj, l0.p.X(9));
                return vf.r.f34459a;
            case 2:
                ((h1) this.f19197b).e(((c1.c) obj2).f2940a);
                return vf.r.f34459a;
            case 3:
                q1.r rVar = (q1.r) this.f19197b;
                q1.r rVarC = ((f0.o) obj).c();
                q1.r rVarC2 = ((f0.o) obj2).c();
                long jK = rVarC != null ? rVar.k(rVarC, c1.c.f2936b) : c1.c.f2936b;
                long jK2 = rVarC2 != null ? rVar.k(rVarC2, c1.c.f2936b) : c1.c.f2936b;
                return Integer.valueOf(c1.c.e(jK) == c1.c.e(jK2) ? jg.i(Float.valueOf(c1.c.d(jK)), Float.valueOf(c1.c.d(jK2))) : jg.i(Float.valueOf(c1.c.e(jK)), Float.valueOf(c1.c.e(jK2))));
            case 4:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x.d dVar = x.i.f35175b;
                    x0.f fVar = x0.b.F;
                    kg.f fVar2 = (kg.f) this.f19197b;
                    oVar.W(693286680);
                    x0.l lVar = x0.l.f35300a;
                    q1.h0 h0VarA = x.a1.a(dVar, fVar, oVar);
                    oVar.W(-1323940314);
                    int i4 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(lVar);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar, i4, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                    fVar2.invoke(x.f0.f35158c, oVar, 6);
                    oVar.s(false);
                    com.google.android.recaptcha.internal.a.t(oVar, true, false, false);
                }
                return vf.r.f34459a;
            case 5:
                ((Number) obj2).intValue();
                ((k3) this.f19197b).a(l0.p.X(9), (l0.o) obj);
                return vf.r.f34459a;
            case 6:
                Set set = (Set) obj;
                l0.m1 m1Var = (l0.m1) this.f19197b;
                synchronized (m1Var.f26342b) {
                    try {
                        if (((l0.j1) m1Var.f26357r.getValue()).compareTo(l0.j1.f26307e) >= 0) {
                            if (set instanceof n0.b) {
                                n0.b bVar = (n0.b) set;
                                Object[] objArr = bVar.f28274b;
                                int i10 = bVar.f28273a;
                                for (int i11 = 0; i11 < i10; i11++) {
                                    Object obj3 = objArr[i11];
                                    kotlin.jvm.internal.m.d(obj3, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                                    if (!(obj3 instanceof v0.a0) || ((v0.a0) obj3).f(1)) {
                                        m1Var.f26347g.add(obj3);
                                    }
                                }
                            } else {
                                for (Object obj4 : set) {
                                    if (!(obj4 instanceof v0.a0) || ((v0.a0) obj4).f(1)) {
                                        m1Var.f26347g.add(obj4);
                                    }
                                }
                            }
                            lVarS = m1Var.s();
                        } else {
                            lVarS = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (lVarS != null) {
                    ((ug.m) lVarS).resumeWith(vf.r.f34459a);
                }
                return vf.r.f34459a;
            case 7:
                Set set2 = (Set) obj;
                Set set3 = set2;
                if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                    for (Object obj5 : set3) {
                        if (!(obj5 instanceof v0.a0) || ((v0.a0) obj5).f(4)) {
                            ((wg.h) this.f19197b).f(set2);
                        }
                    }
                }
                return vf.r.f34459a;
            case 8:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    List list = (List) this.f19197b;
                    int size = list.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        kg.e eVar = (kg.e) list.get(i12);
                        int i13 = oVar2.P;
                        s1.k.f31854y.getClass();
                        s1.i iVar2 = s1.j.f31844c;
                        oVar2.W(-692256719);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar2);
                        } else {
                            oVar2.l0();
                        }
                        s1.h hVar2 = s1.j.f31848g;
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i13))) {
                            l.c.r(i13, oVar2, i13, hVar2);
                        }
                        eVar.invoke(oVar2, 0);
                        oVar2.s(true);
                        oVar2.s(false);
                    }
                }
                return vf.r.f34459a;
            case 9:
                ((Number) obj2).intValue();
                ((q2.o) this.f19197b).a(l0.p.X(9), (l0.o) obj);
                return vf.r.f34459a;
            case 10:
                ((Number) obj2).intValue();
                ((q2.u) this.f19197b).a(l0.p.X(9), (l0.o) obj);
                return vf.r.f34459a;
            case 11:
                s.u uVar = (s.u) obj;
                s.u uVar2 = (s.u) obj2;
                s.u uVar3 = s.u.f31766c;
                return Boolean.valueOf(uVar == uVar3 && uVar2 == uVar3 && !((s.d0) this.f19197b).f31705a.f31747d);
            case 12:
                ((Number) obj2).intValue();
                s5.r.a((s4.l) this.f19197b, (l0.o) obj, l0.p.X(1));
                return vf.r.f34459a;
            case 13:
                ((Number) obj2).intValue();
                ((t.d0) this.f19197b).a(l0.p.X(9), (l0.o) obj);
                return vf.r.f34459a;
            case 14:
                l0.o oVar3 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    ((t1.a) this.f19197b).a(8, oVar3);
                }
                return vf.r.f34459a;
            case 15:
                ((Number) obj2).intValue();
                ((t1.b1) this.f19197b).a(l0.p.X(9), (l0.o) obj);
                return vf.r.f34459a;
            case 16:
                u0.b bVar2 = (u0.b) obj;
                l0.t0 t0Var = (l0.t0) obj2;
                if (!(t0Var instanceof v0.o)) {
                    throw new IllegalArgumentException("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
                }
                Object objE = ((u0.m) this.f19197b).e(bVar2, t0Var.getValue());
                if (objE == null) {
                    return null;
                }
                l0.b2 b2VarC = ((v0.o) t0Var).c();
                kotlin.jvm.internal.m.d(b2VarC, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>");
                return l0.p.M(objE, b2VarC);
            case 17:
                Collection collection = (Set) obj;
                v0.w wVar = (v0.w) this.f19197b;
                AtomicReference atomicReference = wVar.f33985b;
                while (true) {
                    Object obj6 = atomicReference.get();
                    if (obj6 == null) {
                        collectionA0 = collection;
                    } else if (obj6 instanceof Set) {
                        collectionA0 = th.F(obj6, collection);
                    } else {
                        if (!(obj6 instanceof List)) {
                            l0.p.z("Unexpected notification");
                            throw null;
                        }
                        collectionA0 = wf.m.A0(th.E(collection), (Collection) obj6);
                    }
                    do {
                        if (atomicReference.compareAndSet(obj6, collectionA0)) {
                            if (v0.w.a(wVar)) {
                                wVar.f33984a.invoke(new s1.f0(wVar, 16));
                            }
                            return vf.r.f34459a;
                        }
                    } while (atomicReference.get() == obj6);
                }
                break;
            case 18:
                return new m2.i(cf.c1.a(0, ((x0.f) this.f19197b).a(0, (int) (((m2.k) obj).f28117a & 4294967295L))));
            default:
                x0.o oVar4 = (x0.o) obj;
                x0.o oVarC = (x0.m) obj2;
                l0.o oVar5 = (l0.o) this.f19197b;
                if (oVarC instanceof x0.j) {
                    ?? r10 = ((x0.j) oVarC).f35298c;
                    kotlin.jvm.internal.f0.c(3, r10);
                    oVarC = x0.a.c(oVar5, (x0.o) r10.invoke(x0.l.f35300a, oVar5, 0));
                }
                return oVar4.j(oVarC);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(Object obj, int i4, int i10) {
        super(2);
        this.f19196a = i10;
        this.f19197b = obj;
    }
}
