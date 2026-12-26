package t;

import cf.n5;
import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.CancellationException;
import lf.p3;
import t1.k1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f32345a = new j(Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f32346b = new k(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f32347c = new l(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f32348d = new m(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f32349e = new j(Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f32350f = new k(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l f32351g = new l(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m f32352h = new m(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static b a(float f10) {
        return new b(Float.valueOf(f10), d1.f32361a, Float.valueOf(0.01f), 8);
    }

    public static i b(int i4, float f10) {
        if ((i4 & 2) != 0) {
            f10 = 0.0f;
        }
        return new i(d1.f32361a, Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), new j(f10), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static final Object c(float f10, float f11, float f12, h hVar, kg.e eVar, cg.i iVar) {
        c1 c1Var = d1.f32361a;
        Float f13 = new Float(f10);
        Float f14 = new Float(f11);
        j jVar = new j(new Float(f12).floatValue());
        Object objD = d(new i(c1Var, f13, jVar, 56), new r0(hVar, c1Var, f13, f14, jVar), Long.MIN_VALUE, new b0.d(eVar), iVar);
        bg.a aVar = bg.a.f2840a;
        vf.r rVar = vf.r.f34459a;
        if (objD != aVar) {
            objD = rVar;
        }
        return objD == aVar ? objD : rVar;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0191  */
    /* JADX WARN: Code duplicated, block: B:77:0x019e  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public static final Object d(i iVar, e eVar, long j, kg.c cVar, cg.c cVar2) {
        l0 l0Var;
        kotlin.jvm.internal.c0 c0Var;
        i iVar2;
        i iVar3;
        kotlin.jvm.internal.c0 c0Var2;
        Object objX;
        kg.c cVar3;
        g gVar;
        g gVar2;
        Object objX2;
        e eVar2 = eVar;
        k1 k1Var = k1.f32597a;
        if (cVar2 instanceof l0) {
            l0Var = (l0) cVar2;
            int i4 = l0Var.f32417f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                l0Var.f32417f = i4 - Integer.MIN_VALUE;
            } else {
                l0Var = new l0(cVar2);
            }
        } else {
            l0Var = new l0(cVar2);
        }
        l0 l0Var2 = l0Var;
        Object obj = l0Var2.f32416e;
        bg.a aVar = bg.a.f2840a;
        int i10 = l0Var2.f32417f;
        if (i10 == 0) {
            n5.y(obj);
            Object objF = eVar2.f(0L);
            n nVarD = eVar2.d(0L);
            c0Var = new kotlin.jvm.internal.c0();
            if (j == Long.MIN_VALUE) {
                try {
                    iVar2 = iVar;
                    try {
                        n0 n0Var = new n0(c0Var, objF, eVar2, nVarD, iVar2, l(l0Var2.getContext()), cVar);
                        c0Var2 = c0Var;
                        try {
                            l0Var2.f32412a = iVar2;
                            l0Var2.f32413b = eVar2;
                            l0Var2.f32414c = cVar;
                            l0Var2.f32415d = c0Var2;
                            l0Var2.f32417f = 1;
                            if (!eVar2.a()) {
                                objX = l0.p.G(l0Var2.getContext()).X(new q0(n0Var, 0), l0Var2);
                            } else {
                                if (l0Var2.getContext().get(k1Var) != null) {
                                    throw new ClassCastException();
                                }
                                objX = l0.p.G(l0Var2.getContext()).X(n0Var, l0Var2);
                            }
                            if (objX != aVar) {
                                iVar3 = iVar2;
                                cVar3 = cVar;
                                c0Var = c0Var2;
                            }
                            return aVar;
                        } catch (CancellationException e10) {
                            e = e10;
                            iVar3 = iVar2;
                            c0Var = c0Var2;
                            gVar = (g) c0Var.f26126a;
                            if (gVar != null) {
                                gVar.f32382i.setValue(Boolean.FALSE);
                            }
                            gVar2 = (g) c0Var.f26126a;
                            if (gVar2 != null && gVar2.f32380g == iVar3.f32391d) {
                                iVar3.f32393f = false;
                            }
                            throw e;
                        }
                    } catch (CancellationException e11) {
                        e = e11;
                        iVar3 = iVar2;
                        gVar = (g) c0Var.f26126a;
                        if (gVar != null) {
                            gVar.f32382i.setValue(Boolean.FALSE);
                        }
                        gVar2 = (g) c0Var.f26126a;
                        if (gVar2 != null) {
                            iVar3.f32393f = false;
                        }
                        throw e;
                    }
                } catch (CancellationException e12) {
                    e = e12;
                    iVar2 = iVar;
                }
            } else {
                c0Var2 = c0Var;
                try {
                    g gVar3 = new g(objF, eVar2.c(), nVarD, j, eVar2.g(), j, new m0(1, iVar));
                    k(gVar3, j, l(l0Var2.getContext()), eVar2, iVar, cVar);
                    c0Var2.f26126a = gVar3;
                    iVar3 = iVar;
                    eVar2 = eVar;
                    cVar3 = cVar;
                    c0Var = c0Var2;
                } catch (CancellationException e13) {
                    e = e13;
                    iVar3 = iVar;
                    c0Var = c0Var2;
                    gVar = (g) c0Var.f26126a;
                    if (gVar != null) {
                        gVar.f32382i.setValue(Boolean.FALSE);
                    }
                    gVar2 = (g) c0Var.f26126a;
                    if (gVar2 != null) {
                        iVar3.f32393f = false;
                    }
                    throw e;
                }
            }
        } else {
            if (i10 != 1 && i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0Var = l0Var2.f32415d;
            cVar3 = l0Var2.f32414c;
            eVar2 = l0Var2.f32413b;
            iVar3 = l0Var2.f32412a;
            try {
                n5.y(obj);
            } catch (CancellationException e14) {
                e = e14;
                gVar = (g) c0Var.f26126a;
                if (gVar != null) {
                    gVar.f32382i.setValue(Boolean.FALSE);
                }
                gVar2 = (g) c0Var.f26126a;
                if (gVar2 != null) {
                    iVar3.f32393f = false;
                }
                throw e;
            }
        }
        do {
            Object obj2 = c0Var.f26126a;
            kotlin.jvm.internal.m.c(obj2);
            if (!((Boolean) ((g) obj2).f32382i.getValue()).booleanValue()) {
                return vf.r.f34459a;
            }
            kotlin.jvm.internal.c0 c0Var3 = c0Var;
            kg.c cVar4 = cVar3;
            e eVar3 = eVar2;
            i iVar4 = iVar3;
            try {
                o0 o0Var = new o0(c0Var3, l(l0Var2.getContext()), eVar3, iVar4, cVar4);
                c0Var = c0Var3;
                eVar2 = eVar3;
                iVar3 = iVar4;
                cVar3 = cVar4;
                l0Var2.f32412a = iVar3;
                l0Var2.f32413b = eVar2;
                l0Var2.f32414c = cVar3;
                l0Var2.f32415d = c0Var;
                l0Var2.f32417f = 2;
                if (!eVar2.a()) {
                    objX2 = l0.p.G(l0Var2.getContext()).X(new q0(o0Var, 0), l0Var2);
                } else {
                    if (l0Var2.getContext().get(k1Var) != null) {
                        throw new ClassCastException();
                    }
                    objX2 = l0.p.G(l0Var2.getContext()).X(o0Var, l0Var2);
                }
            } catch (CancellationException e15) {
                e = e15;
                c0Var = c0Var3;
                iVar3 = iVar4;
                gVar = (g) c0Var.f26126a;
                if (gVar != null) {
                    gVar.f32382i.setValue(Boolean.FALSE);
                }
                gVar2 = (g) c0Var.f26126a;
                if (gVar2 != null) {
                    iVar3.f32393f = false;
                }
                throw e;
            }
        } while (objX2 != aVar);
        return aVar;
    }

    public static final b0 e(d0 d0Var, float f10, a0 a0Var, String str, l0.o oVar) throws Throwable {
        oVar.W(-644770905);
        Float fValueOf = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Float fValueOf2 = Float.valueOf(f10);
        c1 c1Var = d1.f32361a;
        Object objC = f.c(-1062847727, -492369756, oVar);
        if (objC == l0.k.f26310a) {
            objC = new b0(d0Var, fValueOf, fValueOf2, a0Var);
            oVar.i0(objC);
        }
        oVar.s(false);
        b0 b0Var = (b0) objC;
        l0.p.j(new q2.b(fValueOf, b0Var, fValueOf2, a0Var, 1), oVar);
        l0.p.e(b0Var, new p3(17, d0Var, b0Var), oVar);
        oVar.s(false);
        oVar.s(false);
        return b0Var;
    }

    public static Object f(i iVar, Float f10, k0 k0Var, boolean z2, kg.c cVar, cg.i iVar2, int i4) {
        if ((i4 & 2) != 0) {
            k0Var = o(7, null);
        }
        k0 k0Var2 = k0Var;
        if ((i4 & 8) != 0) {
            cVar = p0.f32437b;
        }
        Object objD = d(iVar, new r0(k0Var2, iVar.f32388a, iVar.f32389b.getValue(), f10, iVar.f32390c), z2 ? iVar.f32391d : Long.MIN_VALUE, cVar, iVar2);
        return objD == bg.a.f2840a ? objD : vf.r.f34459a;
    }

    public static final n g(n nVar) {
        n nVarC = nVar.c();
        int iB = nVarC.b();
        for (int i4 = 0; i4 < iB; i4++) {
            nVarC.e(i4, nVar.a(i4));
        }
        return nVarC;
    }

    public static i h(i iVar, float f10) {
        float f11 = ((j) iVar.f32390c).f32396a;
        return new i(iVar.f32388a, Float.valueOf(f10), new j(f11), iVar.f32391d, iVar.f32392e, iVar.f32393f);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kg.c, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r2v2, types: [kg.c, kotlin.jvm.internal.n] */
    public static final t0 i(y0 y0Var, c1 c1Var, String str, l0.o oVar, int i4) {
        s0 s0Var;
        oVar.W(-1714122528);
        if ((i4 & 2) != 0) {
            str = "DeferredAnimation";
        }
        oVar.W(1157296644);
        boolean zG = oVar.g(y0Var);
        Object objM = oVar.M();
        if (zG || objM == l0.k.f26310a) {
            objM = new t0(y0Var, c1Var, str);
            oVar.i0(objM);
        }
        oVar.s(false);
        t0 t0Var = (t0) objM;
        l0.p.e(t0Var, new p3(19, y0Var, t0Var), oVar);
        if (y0Var.d() && (s0Var = (s0) t0Var.f32459b.getValue()) != null) {
            y0 y0Var2 = t0Var.f32460c;
            s0Var.f32454a.f(s0Var.f32456c.invoke(y0Var2.c().a()), s0Var.f32456c.invoke(y0Var2.c().c()), (w) s0Var.f32455b.invoke(y0Var2.c()));
        }
        oVar.s(false);
        return t0Var;
    }

    public static final w0 j(y0 y0Var, Object obj, Object obj2, w wVar, c1 c1Var, l0.o oVar) throws Throwable {
        oVar.W(-304821198);
        oVar.W(1157296644);
        boolean zG = oVar.g(y0Var);
        Object objM = oVar.M();
        Object obj3 = l0.k.f26310a;
        if (zG || objM == obj3) {
            n nVar = (n) c1Var.f32354a.invoke(obj2);
            nVar.d();
            objM = new w0(y0Var, obj, nVar, c1Var);
            oVar.i0(objM);
        }
        oVar.s(false);
        w0 w0Var = (w0) objM;
        if (y0Var.d()) {
            w0Var.f(obj, obj2, wVar);
        } else {
            w0Var.g(obj2, wVar);
        }
        oVar.W(1951134899);
        boolean zG2 = oVar.g(y0Var) | oVar.g(w0Var);
        Object objM2 = oVar.M();
        if (zG2 || objM2 == obj3) {
            objM2 = new p3(20, y0Var, w0Var);
            oVar.i0(objM2);
        }
        oVar.s(false);
        l0.p.e(w0Var, (kg.c) objM2, oVar);
        oVar.s(false);
        return w0Var;
    }

    public static final void k(g gVar, long j, float f10, e eVar, i iVar, kg.c cVar) {
        long jB = f10 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? eVar.b() : (long) ((j - gVar.f32376c) / f10);
        gVar.f32380g = j;
        gVar.f32378e.setValue(eVar.f(jB));
        gVar.f32379f = eVar.d(jB);
        if (eVar.e(jB)) {
            gVar.f32381h = gVar.f32380g;
            gVar.f32382i.setValue(Boolean.FALSE);
        }
        q(gVar, iVar);
        cVar.invoke(gVar);
    }

    public static final float l(ag.h hVar) {
        x0.p pVar = (x0.p) hVar.get(x0.b.K);
        float fK = pVar != null ? pVar.k() : 1.0f;
        if (fK >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return fK;
        }
        throw new IllegalStateException("negative scale factor");
    }

    public static a0 m(s sVar, int i4) {
        return new a0(sVar, 1, 0);
    }

    public static final d0 n(String str, l0.o oVar) throws Throwable {
        Object objC = f.c(1013651573, -492369756, oVar);
        if (objC == l0.k.f26310a) {
            objC = new d0();
            oVar.i0(objC);
        }
        oVar.s(false);
        d0 d0Var = (d0) objC;
        d0Var.a(8, oVar);
        oVar.s(false);
        return d0Var;
    }

    public static k0 o(int i4, Object obj) {
        float f10 = (i4 & 2) != 0 ? 1500.0f : 400.0f;
        if ((i4 & 4) != 0) {
            obj = null;
        }
        return new k0(1.0f, f10, obj);
    }

    public static b1 p(int i4, int i10, t tVar, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            tVar = v.f32461a;
        }
        return new b1(i4, i10, tVar);
    }

    public static final void q(g gVar, i iVar) {
        iVar.f32389b.setValue(gVar.f32378e.getValue());
        n nVar = iVar.f32390c;
        n nVar2 = gVar.f32379f;
        int iB = nVar.b();
        for (int i4 = 0; i4 < iB; i4++) {
            nVar.e(i4, nVar2.a(i4));
        }
        iVar.f32392e = gVar.f32381h;
        iVar.f32391d = gVar.f32380g;
        iVar.f32393f = ((Boolean) gVar.f32382i.getValue()).booleanValue();
    }

    public static final y0 r(Object obj, String str, l0.o oVar, int i4) throws Throwable {
        Object objC = f.c(2029166765, -492369756, oVar);
        Object obj2 = l0.k.f26310a;
        if (objC == obj2) {
            objC = new y0(new g0(obj), str, 0);
            oVar.i0(objC);
        }
        oVar.s(false);
        y0 y0Var = (y0) objC;
        y0Var.a(obj, oVar, (i4 & 8) | 48 | (i4 & 14));
        oVar.W(1951093734);
        boolean zG = oVar.g(y0Var);
        Object objM = oVar.M();
        if (zG || objM == obj2) {
            objM = new a1(y0Var, 1);
            oVar.i0(objM);
        }
        oVar.s(false);
        l0.p.e(y0Var, (kg.c) objM, oVar);
        oVar.s(false);
        return y0Var;
    }
}
