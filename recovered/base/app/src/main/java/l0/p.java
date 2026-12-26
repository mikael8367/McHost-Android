package l0;

import com.google.android.gms.internal.ads.lc;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u0 f26395a = new u0("provider");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u0 f26396b = new u0("provider");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u0 f26397c = new u0("compositionLocalMap");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u0 f26398d = new u0("providers");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u0 f26399e = new u0("reference");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b2.j f26400f = new b2.j(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f26401g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d0 f26402h = new d0();

    public static final zg.d A(o oVar) {
        ag.h hVarG = oVar.f26365b.g();
        return ug.e0.b(hVarG.plus(new ug.k1((ug.i1) hVarG.get(ug.h1.f33558a))).plus(ag.i.f965a));
    }

    public static final void B(w1 w1Var, we.d dVar) {
        ArrayList arrayList = (ArrayList) dVar.f34992d;
        int i4 = w1Var.f26464r;
        int i10 = w1Var.f26465s;
        while (i4 < i10) {
            Object objU = w1Var.u(i4);
            if (objU instanceof i) {
                arrayList.add((i) objU);
            }
            int iC = w1Var.C(w1Var.f26449b, w1Var.n(i4));
            int i11 = i4 + 1;
            int iF = w1Var.f(w1Var.f26449b, w1Var.n(i11));
            for (int i12 = iC; i12 < iF; i12++) {
                int i13 = i12 - iC;
                Object obj = w1Var.f26450c[w1Var.g(i12)];
                boolean z2 = obj instanceof o1;
                o0 o0Var = k.f26310a;
                if (z2) {
                    n1 n1Var = ((o1) obj).f26394a;
                    if (n1Var instanceof l) {
                        continue;
                    } else {
                        if (obj != w1Var.A(i4, o0Var, i13)) {
                            z("Slot table is out of sync");
                            throw null;
                        }
                        arrayList.add(n1Var);
                    }
                } else if (!(obj instanceof i1)) {
                    continue;
                } else {
                    if (obj != w1Var.A(i4, o0Var, i13)) {
                        z("Slot table is out of sync");
                        throw null;
                    }
                    i1 i1Var = (i1) obj;
                    t tVar = i1Var.f26294b;
                    if (tVar != null) {
                        tVar.u();
                    }
                    i1Var.f26294b = null;
                    i1Var.f26298f = null;
                    i1Var.f26299g = null;
                }
            }
            i4 = i11;
        }
    }

    public static final n0.f C() {
        ze.f fVar = c2.f26245b;
        n0.f fVar2 = (n0.f) fVar.l();
        if (fVar2 != null) {
            return fVar2;
        }
        n0.f fVar3 = new n0.f(new n[0]);
        fVar.w(fVar3);
        return fVar3;
    }

    public static final a0 D(kg.a aVar) {
        ze.f fVar = c2.f26244a;
        return new a0(aVar, null);
    }

    public static final int E(int i4, List list) {
        int size = list.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            int iG = kotlin.jvm.internal.m.g(((i0) list.get(i11)).f26291b, i4);
            if (iG < 0) {
                i10 = i11 + 1;
            } else {
                if (iG <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final int F(o oVar) {
        return oVar.P;
    }

    public static final p0 G(ag.h hVar) {
        p0 p0Var = (p0) hVar.get(o0.f26389b);
        if (p0Var != null) {
            return p0Var;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    public static final void H(o oVar, kg.e eVar) {
        kotlin.jvm.internal.m.d(eVar, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        kotlin.jvm.internal.f0.c(2, eVar);
        eVar.invoke(oVar, 1);
    }

    public static List I(w1 w1Var, int i4, w1 w1Var2, boolean z2, boolean z8, boolean z10) {
        List list;
        boolean z11;
        c cVarF;
        HashMap map;
        int iO = w1Var.o(i4);
        int i10 = i4 + iO;
        int iF = w1Var.f(w1Var.f26449b, w1Var.n(i4));
        int iF2 = w1Var.f(w1Var.f26449b, w1Var.n(i10));
        int i11 = iF2 - iF;
        boolean z12 = i4 >= 0 && (w1Var.f26449b[(w1Var.n(i4) * 5) + 1] & 201326592) != 0;
        w1Var2.p(iO);
        w1Var2.q(i11, w1Var2.f26464r);
        if (w1Var.f26453f < i10) {
            w1Var.s(i10);
        }
        if (w1Var.j < iF2) {
            w1Var.t(iF2, i10);
        }
        int[] iArr = w1Var2.f26449b;
        int i12 = w1Var2.f26464r;
        int i13 = i12 * 5;
        wf.l.x(i13, i4 * 5, i10 * 5, w1Var.f26449b, iArr);
        Object[] objArr = w1Var2.f26450c;
        int i14 = w1Var2.f26455h;
        wf.l.y(i14, iF, iF2, w1Var.f26450c, objArr);
        int i15 = w1Var2.f26466t;
        iArr[i13 + 2] = i15;
        int i16 = i12 - i4;
        int i17 = i12 + iO;
        int iF3 = i14 - w1Var2.f(iArr, i12);
        int i18 = w1Var2.f26458l;
        int i19 = w1Var2.f26457k;
        int length = objArr.length;
        int i20 = i18;
        int i21 = i12;
        while (i21 < i17) {
            if (i21 != i12) {
                int i22 = (i21 * 5) + 2;
                iArr[i22] = iArr[i22] + i16;
            }
            boolean z13 = z12;
            int iF4 = w1Var2.f(iArr, i21) + iF3;
            if (iF4 > (i20 < i21 ? 0 : w1Var2.j)) {
                iF4 = -(((length - i19) - iF4) + 1);
            }
            iArr[(i21 * 5) + 4] = iF4;
            if (i21 == i20) {
                i20++;
            }
            i21++;
            i14 = i14;
            z12 = z13;
        }
        boolean z14 = z12;
        int i23 = i14;
        w1Var2.f26458l = i20;
        int iQ = q(w1Var.f26451d, i4, w1Var.m());
        int iQ2 = q(w1Var.f26451d, i10, w1Var.m());
        if (iQ < iQ2) {
            ArrayList arrayList = w1Var.f26451d;
            ArrayList arrayList2 = new ArrayList(iQ2 - iQ);
            int i24 = iQ;
            while (i24 < iQ2) {
                int i25 = i24;
                c cVar = (c) arrayList.get(i24);
                int i26 = i16;
                cVar.f26240a += i26;
                arrayList2.add(cVar);
                i24 = i25 + 1;
                i16 = i26;
            }
            w1Var2.f26451d.addAll(q(w1Var2.f26451d, w1Var2.f26464r, w1Var2.m()), arrayList2);
            arrayList.subList(iQ, iQ2).clear();
            list = arrayList2;
        } else {
            list = wf.t.f35060a;
        }
        if (!list.isEmpty() && (map = w1Var.f26452e) != null) {
            HashMap map2 = w1Var2.f26452e;
            int size = list.size();
            for (int i27 = 0; i27 < size; i27++) {
            }
            if (map.isEmpty()) {
                w1Var.f26452e = null;
            }
        }
        int i28 = w1Var2.f26466t;
        HashMap map3 = w1Var2.f26452e;
        if (map3 != null && (cVarF = w1Var2.F(i15)) != null) {
        }
        int iV = w1Var.v(w1Var.f26449b, i4);
        if (!z10) {
            z11 = false;
        } else if (z2) {
            boolean z15 = iV >= 0;
            if (z15) {
                w1Var.D();
                w1Var.a(iV - w1Var.f26464r);
                w1Var.D();
            }
            w1Var.a(i4 - w1Var.f26464r);
            boolean zX = w1Var.x();
            if (z15) {
                w1Var.B();
                w1Var.h();
                w1Var.B();
                w1Var.h();
            }
            z11 = zX;
        } else {
            boolean zY = w1Var.y(i4, iO);
            w1Var.z(iF, i11, i4 - 1);
            z11 = zY;
        }
        if (z11) {
            z("Unexpectedly removed anchors");
            throw null;
        }
        w1Var2.f26460n += p(iArr, i12) ? 1 : r(iArr, i12);
        if (z8) {
            w1Var2.f26464r = i17;
            w1Var2.f26455h = i23 + i11;
        }
        if (z14) {
            w1Var2.H(i15);
        }
        return list;
    }

    public static final w0 J(float f10) {
        int i4 = b.f26232b;
        return new w0(f10);
    }

    public static final x0 K(int i4) {
        int i10 = b.f26232b;
        return new x0(i4);
    }

    public static final y0 L(long j) {
        int i4 = b.f26232b;
        return new y0(j);
    }

    public static final a1 M(Object obj, b2 b2Var) {
        int i4 = b.f26232b;
        return new a1(obj, b2Var);
    }

    public static final t0 O(Object obj, kg.e eVar, o oVar) throws Throwable {
        Object objC = t.f.c(10454275, -492369756, oVar);
        if (objC == k.f26310a) {
            objC = M(obj, o0.f26392e);
            oVar.i0(objC);
        }
        oVar.s(false);
        t0 t0Var = (t0) objC;
        h(vf.r.f34459a, new d2(eVar, t0Var, null, 0), oVar);
        oVar.s(false);
        return t0Var;
    }

    public static final Object P(e1 e1Var, g1 g1Var) {
        kotlin.jvm.internal.m.d(g1Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        if (!e1Var.containsKey(g1Var)) {
            return g1Var.f26281a.f26338a.getValue();
        }
        h2 h2Var = (h2) e1Var.get(g1Var);
        if (h2Var != null) {
            return h2Var.getValue();
        }
        return null;
    }

    public static final m Q(o oVar) {
        oVar.W(-1165786124);
        m mVarC = oVar.c();
        oVar.s(false);
        return mVarC;
    }

    public static final t0 R(Object obj, o oVar) {
        Object objC = t.f.c(-1058319986, -492369756, oVar);
        if (objC == k.f26310a) {
            objC = M(obj, o0.f26392e);
            oVar.i0(objC);
        }
        oVar.s(false);
        t0 t0Var = (t0) objC;
        t0Var.setValue(obj);
        oVar.s(false);
        return t0Var;
    }

    public static final void S(w1 w1Var, we.d dVar) {
        ArrayList arrayList = (ArrayList) dVar.f34992d;
        int iF = w1Var.f(w1Var.f26449b, w1Var.n(w1Var.f26464r));
        int[] iArr = w1Var.f26449b;
        int i4 = w1Var.f26464r;
        v1 v1Var = new v1(iF, w1Var.f(iArr, w1Var.n(w1Var.o(i4) + i4)), w1Var);
        while (v1Var.hasNext()) {
            Object next = v1Var.next();
            if (next instanceof i) {
                i iVar = (i) next;
                q.q qVar = (q.q) dVar.f34994f;
                if (qVar == null) {
                    int i10 = q.t.f30116a;
                    qVar = new q.q();
                    dVar.f34994f = qVar;
                }
                qVar.f30110b[qVar.d(iVar)] = iVar;
                arrayList.add(iVar);
            }
            if (next instanceof o1) {
                arrayList.add(((o1) next).f26394a);
            }
            if (next instanceof i1) {
                i1 i1Var = (i1) next;
                t tVar = i1Var.f26294b;
                if (tVar != null) {
                    tVar.u();
                }
                i1Var.f26294b = null;
                i1Var.f26298f = null;
                i1Var.f26299g = null;
            }
        }
        w1Var.x();
    }

    public static final void T(boolean z2) {
        if (z2) {
            return;
        }
        z("Check failed");
        throw null;
    }

    public static final int U(ArrayList arrayList, int i4, int i10) {
        int size = arrayList.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            int i13 = ((c) arrayList.get(i12)).f26240a;
            if (i13 < 0) {
                i13 += i10;
            }
            int iG = kotlin.jvm.internal.m.g(i13, i4);
            if (iG < 0) {
                i11 = i12 + 1;
            } else {
                if (iG <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final void V(Object obj, kg.e eVar, o oVar) {
        if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), obj)) {
            oVar.i0(obj);
            oVar.b(obj, eVar);
        }
    }

    public static final d6.f W(kg.a aVar) {
        return new d6.f(new af.t1(aVar, null));
    }

    public static final int X(int i4) {
        int i10 = 306783378 & i4;
        int i11 = 613566756 & i4;
        return (i4 & (-920350135)) | (i11 >> 1) | i10 | ((i10 << 1) & i11);
    }

    public static final t0.d Y(h1[] h1VarArr, e1 e1Var, e1 e1Var2) {
        t0.d dVar = t0.d.f32500d;
        t0.c cVar = new t0.c(dVar);
        cVar.C = dVar;
        for (h1 h1Var : h1VarArr) {
            g1 g1Var = h1Var.f26287a;
            if (h1Var.f26289c || !e1Var.containsKey(g1Var)) {
                cVar.put(g1Var, g1Var.b(h1Var.f26288b, (h2) e1Var2.get(g1Var)));
            }
        }
        return cVar.build();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00de  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(h1 h1Var, kg.e eVar, o oVar, int i4) {
        h2 h2Var;
        e1 dVar;
        boolean z2;
        e1 e1Var;
        i1 i1VarW;
        e1 e1Var2;
        oVar.X(-1350970552);
        lc lcVar = oVar.f26385w;
        e1 e1VarO = oVar.o();
        oVar.T(201, f26396b);
        Object objM = oVar.M();
        if (kotlin.jvm.internal.m.a(objM, k.f26310a)) {
            h2Var = null;
        } else {
            kotlin.jvm.internal.m.d(objM, "null cannot be cast to non-null type androidx.compose.runtime.State<kotlin.Any?>");
            h2Var = (h2) objM;
        }
        g1 g1Var = h1Var.f26287a;
        Object objB = g1Var.b(h1Var.f26288b, h2Var);
        boolean zEquals = objB.equals(h2Var);
        if (!zEquals) {
            oVar.i0(objB);
        }
        if (!oVar.O) {
            s1 s1Var = oVar.F;
            Object objB2 = s1Var.b(s1Var.f26412b, s1Var.f26417g);
            kotlin.jvm.internal.m.d(objB2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            e1 e1Var3 = (e1) objB2;
            if (!(oVar.E() && zEquals) && (h1Var.f26289c || !e1VarO.containsKey(g1Var))) {
                t0.d dVar2 = (t0.d) e1VarO;
                a8.g gVarU = dVar2.f30131a.u(g1Var, g1Var.hashCode(), 0, objB);
                dVar = dVar2;
                if (gVarU != null) {
                    dVar = new t0.d((q0.m) gVarU.f296c, dVar2.f30132b + gVarU.f295b);
                }
            } else {
                dVar = e1Var3;
            }
            e1Var2 = dVar;
            if (oVar.f26386x || e1Var3 != dVar) {
                z2 = true;
                e1Var = dVar;
            }
            if (z2 && !oVar.O) {
                oVar.K(e1Var);
            }
            lcVar.b(oVar.f26384v ? 1 : 0);
            oVar.f26384v = z2;
            oVar.J = e1Var;
            oVar.R(f26397c, 202, 0, e1Var);
            eVar.invoke(oVar, Integer.valueOf((i4 >> 3) & 14));
            oVar.s(false);
            oVar.s(false);
            oVar.f26384v = lcVar.a() != 0;
            oVar.J = null;
            i1VarW = oVar.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new d0.i(h1Var, i4, 3, eVar);
            }
        }
        t0.d dVar3 = (t0.d) e1VarO;
        a8.g gVarU2 = dVar3.f30131a.u(g1Var, g1Var.hashCode(), 0, objB);
        e1 dVar4 = dVar3;
        if (gVarU2 != null) {
            dVar4 = new t0.d((q0.m) gVarU2.f296c, dVar3.f30132b + gVarU2.f295b);
        }
        oVar.I = true;
        e1Var2 = dVar4;
        z2 = false;
        e1Var = e1Var2;
        if (z2) {
            oVar.K(e1Var);
        }
        lcVar.b(oVar.f26384v ? 1 : 0);
        oVar.f26384v = z2;
        oVar.J = e1Var;
        oVar.R(f26397c, 202, 0, e1Var);
        eVar.invoke(oVar, Integer.valueOf((i4 >> 3) & 14));
        oVar.s(false);
        oVar.s(false);
        oVar.f26384v = lcVar.a() != 0;
        oVar.J = null;
        i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d0.i(h1Var, i4, 3, eVar);
        }
    }

    public static final void b(q5.j jVar, t0.a aVar, o oVar, int i4) throws Throwable {
        oVar.X(1853897736);
        if ((((oVar.g(jVar) ? 4 : 2) | i4) & 91) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            e1 e1Var = (e1) jVar.f30337b;
            ArrayList arrayList = new ArrayList(e1Var.size());
            for (Map.Entry entry : e1Var.entrySet()) {
                Object key = entry.getKey();
                kotlin.jvm.internal.m.d(key, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>");
                arrayList.add(((g1) key).a(((h2) entry.getValue()).getValue()));
            }
            h1[] h1VarArr = (h1[]) arrayList.toArray(new h1[0]);
            c((h1[]) Arrays.copyOf(h1VarArr, h1VarArr.length), aVar, oVar, 56);
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new f0.a0(jVar, aVar, i4, 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void c(h1[] h1VarArr, kg.e eVar, o oVar, int i4) {
        e1 e1VarH0;
        boolean z2;
        i1 i1VarW;
        oVar.X(-1390796515);
        lc lcVar = oVar.f26385w;
        e1 e1VarO = oVar.o();
        oVar.T(201, f26396b);
        if (oVar.O) {
            e1VarH0 = oVar.h0(e1VarO, Y(h1VarArr, e1VarO, t0.d.f32500d));
            oVar.I = true;
        } else {
            s1 s1Var = oVar.F;
            Object objG = s1Var.g(s1Var.f26417g, 0);
            kotlin.jvm.internal.m.d(objG, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            e1 e1Var = (e1) objG;
            s1 s1Var2 = oVar.F;
            Object objG2 = s1Var2.g(s1Var2.f26417g, 1);
            kotlin.jvm.internal.m.d(objG2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            e1 e1Var2 = (e1) objG2;
            t0.d dVarY = Y(h1VarArr, e1VarO, e1Var2);
            if (!oVar.E() || oVar.f26386x || !e1Var2.equals(dVarY)) {
                e1VarH0 = oVar.h0(e1VarO, dVarY);
                if (oVar.f26386x || !kotlin.jvm.internal.m.a(e1VarH0, e1Var)) {
                    z2 = true;
                }
                if (z2 && !oVar.O) {
                    oVar.K(e1VarH0);
                }
                lcVar.b(oVar.f26384v ? 1 : 0);
                oVar.f26384v = z2;
                oVar.J = e1VarH0;
                oVar.R(f26397c, 202, 0, e1VarH0);
                eVar.invoke(oVar, Integer.valueOf((i4 >> 3) & 14));
                oVar.s(false);
                oVar.s(false);
                oVar.f26384v = lcVar.a() != 0;
                oVar.J = null;
                i1VarW = oVar.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new d0.i(h1VarArr, i4, 2, eVar);
                }
            }
            oVar.f26374l = oVar.F.l() + oVar.f26374l;
            e1VarH0 = e1Var;
        }
        z2 = false;
        if (z2) {
            oVar.K(e1VarH0);
        }
        lcVar.b(oVar.f26384v ? 1 : 0);
        oVar.f26384v = z2;
        oVar.J = e1VarH0;
        oVar.R(f26397c, 202, 0, e1VarH0);
        eVar.invoke(oVar, Integer.valueOf((i4 >> 3) & 14));
        oVar.s(false);
        oVar.s(false);
        oVar.f26384v = lcVar.a() != 0;
        oVar.J = null;
        i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d0.i(h1VarArr, i4, 2, eVar);
        }
    }

    public static final void d(Object obj, Object obj2, kg.c cVar, o oVar) throws Throwable {
        oVar.W(1429097729);
        oVar.W(511388516);
        boolean zG = oVar.g(obj) | oVar.g(obj2);
        Object objM = oVar.M();
        if (zG || objM == k.f26310a) {
            oVar.i0(new b0(cVar));
        }
        oVar.s(false);
        oVar.s(false);
    }

    public static final void e(Object obj, kg.c cVar, o oVar) {
        oVar.W(-1371986847);
        oVar.W(1157296644);
        boolean zG = oVar.g(obj);
        Object objM = oVar.M();
        if (zG || objM == k.f26310a) {
            oVar.i0(new b0(cVar));
        }
        oVar.s(false);
        oVar.s(false);
    }

    public static final void f(Object obj, Object obj2, Object obj3, kg.e eVar, o oVar) throws Throwable {
        oVar.W(-54093371);
        ag.h hVarG = oVar.f26365b.g();
        oVar.W(1618982084);
        boolean zG = oVar.g(obj) | oVar.g(obj2) | oVar.g(obj3);
        Object objM = oVar.M();
        if (zG || objM == k.f26310a) {
            oVar.i0(new l0(hVarG, eVar));
        }
        oVar.s(false);
        oVar.s(false);
    }

    public static final void g(Object obj, Object obj2, kg.e eVar, o oVar) {
        oVar.W(590241125);
        ag.h hVarG = oVar.f26365b.g();
        oVar.W(511388516);
        boolean zG = oVar.g(obj) | oVar.g(obj2);
        Object objM = oVar.M();
        if (zG || objM == k.f26310a) {
            oVar.i0(new l0(hVarG, eVar));
        }
        oVar.s(false);
        oVar.s(false);
    }

    public static final void h(Object obj, kg.e eVar, o oVar) throws Throwable {
        oVar.W(1179185413);
        ag.h hVarG = oVar.f26365b.g();
        oVar.W(1157296644);
        boolean zG = oVar.g(obj);
        Object objM = oVar.M();
        if (zG || objM == k.f26310a) {
            oVar.i0(new l0(hVarG, eVar));
        }
        oVar.s(false);
        oVar.s(false);
    }

    public static final void i(Object[] objArr, kg.e eVar, o oVar) throws Throwable {
        oVar.W(-139560008);
        ag.h hVarG = oVar.f26365b.g();
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        oVar.W(-568225417);
        boolean zG = false;
        for (Object obj : objArrCopyOf) {
            zG |= oVar.g(obj);
        }
        Object objM = oVar.M();
        if (zG || objM == k.f26310a) {
            oVar.i0(new l0(hVarG, eVar));
        }
        oVar.s(false);
        oVar.s(false);
    }

    public static final void j(kg.a aVar, o oVar) {
        m0.a0 a0Var = (m0.a0) oVar.L.f28022b.f35910b;
        m0.t tVar = m0.t.f28062c;
        int i4 = tVar.f28069b;
        a0Var.h(tVar);
        a.a.l(a0Var, 0, aVar);
        int i10 = a0Var.f28038g;
        int i11 = tVar.f28068a;
        if (i10 == m0.a0.a(a0Var, i11) && a0Var.f28039h == m0.a0.a(a0Var, i4)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            if (((1 << i13) & a0Var.f28038g) != 0) {
                if (i12 > 0) {
                    sb2.append(", ");
                }
                sb2.append(tVar.b(i13));
                i12++;
            }
        }
        String string = sb2.toString();
        StringBuilder sbP = l.c.p(string, "StringBuilder().apply(builderAction).toString()");
        int i14 = 0;
        for (int i15 = 0; i15 < i4; i15++) {
            if (((1 << i15) & a0Var.f28039h) != 0) {
                if (i12 > 0) {
                    sbP.append(", ");
                }
                sbP.append(tVar.c(i15));
                i14++;
            }
        }
        String string2 = sbP.toString();
        kotlin.jvm.internal.m.e(string2, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(tVar);
        sb3.append(". Not all arguments were provided. Missing ");
        l.c.u(sb3, i12, " int arguments (", string, ") and ");
        throw new IllegalStateException(l.c.l(sb3, i14, " object arguments (", string2, ").").toString());
    }

    public static final boolean k(int[] iArr, int i4) {
        return (iArr[(i4 * 5) + 1] & 67108864) != 0;
    }

    public static final int l(int[] iArr, int i4) {
        return iArr[(i4 * 5) + 4];
    }

    public static final int m(int[] iArr, int i4) {
        return iArr[(i4 * 5) + 3];
    }

    public static final boolean n(int[] iArr, int i4) {
        return (iArr[(i4 * 5) + 1] & 268435456) != 0;
    }

    public static final boolean o(int[] iArr, int i4) {
        return (iArr[(i4 * 5) + 1] & 536870912) != 0;
    }

    public static final boolean p(int[] iArr, int i4) {
        return (iArr[(i4 * 5) + 1] & 1073741824) != 0;
    }

    public static final int q(ArrayList arrayList, int i4, int i10) {
        int iU = U(arrayList, i4, i10);
        return iU >= 0 ? iU : -(iU + 1);
    }

    public static final int r(int[] iArr, int i4) {
        return iArr[(i4 * 5) + 1] & 67108863;
    }

    public static final int s(int[] iArr, int i4) {
        return iArr[(i4 * 5) + 2];
    }

    public static final void t(ArrayList arrayList, int i4, int i10) {
        int iE = E(i4, arrayList);
        if (iE < 0) {
            iE = -(iE + 1);
        }
        while (iE < arrayList.size() && ((i0) arrayList.get(iE)).f26291b < i10) {
            arrayList.remove(iE);
        }
    }

    public static final int u(int[] iArr, int i4) {
        int i10 = i4 * 5;
        int i11 = iArr[i10 + 4];
        int i12 = 1;
        switch (iArr[i10 + 1] >> 28) {
            case 0:
                i12 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        return i12 + i11;
    }

    public static final void v(int i4, int i10, int[] iArr) {
        T(i10 >= 0);
        iArr[(i4 * 5) + 3] = i10;
    }

    public static final void w(int i4, int i10, int[] iArr) {
        T(i10 >= 0 && i10 < 67108863);
        int i11 = (i4 * 5) + 1;
        iArr[i11] = i10 | (iArr[i11] & (-67108864));
    }

    public static final t0 x(xg.g gVar, Object obj, ag.h hVar, o oVar, int i4) throws Throwable {
        oVar.W(-606625098);
        if ((i4 & 2) != 0) {
            hVar = ag.i.f965a;
        }
        ag.c cVar = null;
        gf.m1 m1Var = new gf.m1(hVar, gVar, cVar, 16);
        oVar.W(-1703169085);
        oVar.W(-492369756);
        Object objM = oVar.M();
        if (objM == k.f26310a) {
            objM = M(obj, o0.f26392e);
            oVar.i0(objM);
        }
        oVar.s(false);
        t0 t0Var = (t0) objM;
        g(gVar, hVar, new gf.m1(m1Var, t0Var, cVar, 15), oVar);
        oVar.s(false);
        oVar.s(false);
        return t0Var;
    }

    public static final t0 y(xg.f1 f1Var, o oVar) {
        oVar.W(-1439883919);
        t0 t0VarX = x(f1Var, f1Var.getValue(), ag.i.f965a, oVar, 0);
        oVar.s(false);
        return t0VarX;
    }

    public static final void z(String str) {
        throw new j(s.f0.o("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }
}
