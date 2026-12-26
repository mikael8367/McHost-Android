package af;

import cf.jg;
import cf.th;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.i4;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f714a = th.F(new vf.g("home", qf.c.f(R.string.t_70f8bb9a8a, "Home")), new vf.g("cave", qf.c.f(R.string.t_8eeb80e2d7, "Cave")), new vf.g("mine", qf.c.f(R.string.t_d42af7968b, "Mine")), new vf.g("village", qf.c.f(R.string.t_1be3c78327, "Village")), new vf.g("danger", qf.c.f(R.string.t_58d17582a0, "Danger")), new vf.g("flag", qf.c.f(R.string.t_c32a0147f2, "Place")));

    public static final void a(final c3 c3Var, final boolean z2, final kg.a onDismiss, final kg.e onSave, final kg.c onDelete, l0.o oVar, int i4) throws Throwable {
        l0.o0 o0Var = l0.o0.f26392e;
        String str = c3Var.f484a;
        kotlin.jvm.internal.m.f(onDismiss, "onDismiss");
        kotlin.jvm.internal.m.f(onSave, "onSave");
        kotlin.jvm.internal.m.f(onDelete, "onDelete");
        oVar.X(-650957916);
        int i10 = i4 | (oVar.g(c3Var) ? 4 : 2) | (oVar.h(z2) ? 32 : 16) | (oVar.i(onDismiss) ? 256 : 128) | (oVar.i(onSave) ? 2048 : 1024) | (oVar.i(onDelete) ? 16384 : 8192);
        if ((i10 & 9363) == 9362 && oVar.E()) {
            oVar.Q();
        } else {
            Object[] objArr = {str};
            oVar.W(5004770);
            int i11 = i10 & 14;
            boolean z8 = i11 == 4;
            Object objM = oVar.M();
            l0.o0 o0Var2 = l0.k.f26310a;
            if (z8 || objM == o0Var2) {
                final int i12 = 0;
                objM = new kg.a() { // from class: af.i3
                    @Override // kg.a
                    public final Object invoke() {
                        switch (i12) {
                            case 0:
                                return l0.p.M(c3Var.f487d, l0.o0.f26392e);
                            default:
                                return l0.p.M(c3Var.f488e, l0.o0.f26392e);
                        }
                    }
                };
                oVar.i0(objM);
            }
            oVar.s(false);
            final l0.t0 t0Var = (l0.t0) we.c.k(objArr, null, (kg.a) objM, oVar, 6);
            Object[] objArr2 = {str};
            oVar.W(5004770);
            boolean z10 = i11 == 4;
            Object objM2 = oVar.M();
            if (z10 || objM2 == o0Var2) {
                final int i13 = 1;
                objM2 = new kg.a() { // from class: af.i3
                    @Override // kg.a
                    public final Object invoke() {
                        switch (i13) {
                            case 0:
                                return l0.p.M(c3Var.f487d, l0.o0.f26392e);
                            default:
                                return l0.p.M(c3Var.f488e, l0.o0.f26392e);
                        }
                    }
                };
                oVar.i0(objM2);
            }
            oVar.s(false);
            final l0.t0 t0Var2 = (l0.t0) we.c.k(objArr2, null, (kg.a) objM2, oVar, 6);
            oVar.W(1849434622);
            Object objM3 = oVar.M();
            if (objM3 == o0Var2) {
                objM3 = l0.p.M(Boolean.FALSE, o0Var);
                oVar.i0(objM3);
            }
            final l0.t0 t0Var3 = (l0.t0) objM3;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH == o0Var2) {
                objH = l0.p.M(null, o0Var);
                oVar.i0(objH);
            }
            final l0.t0 t0Var4 = (l0.t0) objH;
            oVar.s(false);
            oVar.W(773894976);
            oVar.W(-492369756);
            Object objM4 = oVar.M();
            if (objM4 == o0Var2) {
                objM4 = s.f0.s(l0.p.A(oVar), oVar);
            }
            oVar.s(false);
            final zg.d dVar = ((l0.w) objM4).f26446a;
            oVar.s(false);
            d1.m0 m0VarA = of.h0.a(22.0f);
            long j = of.k.f28725b;
            oVar.W(-1633490746);
            boolean z11 = (i10 & 896) == 256;
            Object objM5 = oVar.M();
            if (z11 || objM5 == o0Var2) {
                objM5 = new j3(onDismiss, t0Var3, 0);
                oVar.i0(objM5);
            }
            oVar.s(false);
            j0.w.a((kg.a) objM5, t0.f.b(oVar, 1375699436, new kg.e() { // from class: af.k3
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    l0.t0 t0Var5;
                    l0.o oVar2 = (l0.o) obj;
                    if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                        oVar2.Q();
                    } else {
                        oVar2.W(-1224400529);
                        zg.d dVar2 = dVar;
                        boolean zI = oVar2.i(dVar2);
                        kg.a aVar = onDismiss;
                        boolean zG = zI | oVar2.g(aVar);
                        kg.e eVar = onSave;
                        boolean zI2 = zG | oVar2.i(eVar);
                        c3 c3Var2 = c3Var;
                        boolean zG2 = zI2 | oVar2.g(c3Var2);
                        l0.t0 t0Var6 = t0Var;
                        boolean zG3 = zG2 | oVar2.g(t0Var6);
                        l0.t0 t0Var7 = t0Var2;
                        boolean zG4 = zG3 | oVar2.g(t0Var7);
                        Object objM6 = oVar2.M();
                        l0.t0 t0Var8 = t0Var3;
                        if (zG4 || objM6 == l0.k.f26310a) {
                            t0Var5 = t0Var8;
                            f0 f0Var = new f0(c3Var2, aVar, eVar, t0Var6, t0Var7, t0Var5, t0Var4, dVar2);
                            oVar2.i0(f0Var);
                            objM6 = f0Var;
                        } else {
                            t0Var5 = t0Var8;
                        }
                        kg.a aVar2 = (kg.a) objM6;
                        boolean z12 = false;
                        oVar2.s(false);
                        if (!((Boolean) t0Var5.getValue()).booleanValue() && !sg.k.s0((String) t0Var6.getValue())) {
                            z12 = true;
                        }
                        of.f0.o(aVar2, null, z12, null, null, null, null, c.f471y, oVar2, 805306368, 506);
                    }
                    return vf.r.f34459a;
                }
            }), null, t0.f.b(oVar, -29492242, new d3(onDismiss, t0Var3, 0)), null, t0.f.b(oVar, -1434683920, new e3(z2, 0, (byte) 0)), t0.f.b(oVar, -2137279759, new kg.e() { // from class: af.f3
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    l0.t0 t0Var5;
                    boolean z12;
                    boolean z13;
                    l0.o0 o0Var3;
                    l0.o oVar2 = (l0.o) obj;
                    if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                        oVar2.Q();
                    } else {
                        u.n1 n1VarL = kb.a2.l(oVar2);
                        x0.l lVar = x0.l.f35300a;
                        x0.o oVarO = kb.a2.o(lVar, n1VarL);
                        x.d dVar2 = x.i.f35174a;
                        float f10 = 8;
                        x.f fVar = new x.f(f10);
                        oVar2.W(-483455358);
                        q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar2);
                        oVar2.W(-1323940314);
                        int i14 = oVar2.P;
                        l0.e1 e1VarO = oVar2.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar = s1.j.f31843b;
                        t0.a aVarH = q1.v0.h(oVarO);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                        l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                        s1.h hVar = s1.j.f31848g;
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i14))) {
                            l.c.r(i14, oVar2, i14, hVar);
                        }
                        l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
                        l0.t0 t0Var6 = t0Var;
                        String str2 = (String) t0Var6.getValue();
                        l0.t0 t0Var7 = t0Var3;
                        boolean z14 = !((Boolean) t0Var7.getValue()).booleanValue();
                        oVar2.W(5004770);
                        boolean zG = oVar2.g(t0Var6);
                        Object objM6 = oVar2.M();
                        Integer num = 0;
                        l0.o0 o0Var4 = l0.k.f26310a;
                        if (zG || objM6 == o0Var4) {
                            objM6 = new z(t0Var6, 4);
                            oVar2.i0(objM6);
                        }
                        oVar2.s(false);
                        float f11 = f10;
                        l0.o0 o0Var5 = o0Var4;
                        i4.a(str2, (kg.c) objM6, null, z14, null, c.A, null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, null, oVar2, 1572864, 12582912, 8257460);
                        l0.o oVar3 = oVar2;
                        oVar3.W(1130726142);
                        ArrayList arrayListD0 = wf.m.d0(n3.f714a, 2);
                        int size = arrayListD0.size();
                        int i15 = 0;
                        while (i15 < size) {
                            int i16 = i15 + 1;
                            List<vf.g> list = (List) arrayListD0.get(i15);
                            x.d dVar3 = x.i.f35174a;
                            float f12 = f11;
                            q1.h0 h0VarA2 = x.a1.a(x8.b.e(f12, oVar3, 693286680), x0.b.E, oVar3);
                            byte b10 = -1323940314;
                            oVar3.W(-1323940314);
                            int i17 = oVar3.P;
                            l0.e1 e1VarO2 = oVar3.o();
                            s1.k.f31854y.getClass();
                            s1.i iVar2 = s1.j.f31843b;
                            t0.a aVarH2 = q1.v0.h(lVar);
                            oVar3.Z();
                            if (oVar3.O) {
                                oVar3.n(iVar2);
                            } else {
                                oVar3.l0();
                            }
                            l0.p.V(h0VarA2, s1.j.f31847f, oVar3);
                            l0.p.V(e1VarO2, s1.j.f31846e, oVar3);
                            s1.h hVar2 = s1.j.f31848g;
                            if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i17))) {
                                l.c.r(i17, oVar3, i17, hVar2);
                            }
                            Integer num2 = num;
                            char c10 = 43753;
                            l.c.v(oVar3, aVarH2, oVar3, num2, 2058660585);
                            oVar3.W(-705523924);
                            for (vf.g gVar : list) {
                                String str3 = (String) gVar.f34445a;
                                String str4 = (String) gVar.f34446b;
                                l0.t0 t0Var8 = t0Var2;
                                boolean zA = kotlin.jvm.internal.m.a((String) t0Var8.getValue(), str3);
                                boolean z15 = !((Boolean) t0Var7.getValue()).booleanValue();
                                oVar3.W(-1633490746);
                                boolean zG2 = oVar3.g(t0Var8) | oVar3.g(str3);
                                Object objM7 = oVar3.M();
                                if (zG2) {
                                    o0Var3 = o0Var5;
                                } else {
                                    o0Var3 = o0Var5;
                                    if (objM7 == o0Var3) {
                                    }
                                    oVar3.s(false);
                                    l0.o oVar4 = oVar3;
                                    of.f0.f(zA, (kg.a) objM7, t0.f.b(oVar3, -1423625574, new g0(str4, 3)), null, z15, t0.f.b(oVar3, -707026275, new g0(str3, 4)), null, null, null, null, oVar4, 196992, 4040);
                                    i16 = i16;
                                    size = size;
                                    oVar3 = oVar4;
                                    num2 = num2;
                                    arrayListD0 = arrayListD0;
                                    c10 = 43753;
                                    b10 = -1323940314;
                                    f12 = f12;
                                    o0Var5 = o0Var3;
                                }
                                objM7 = new u0(str3, t0Var8, 1);
                                oVar3.i0(objM7);
                                oVar3.s(false);
                                l0.o oVar5 = oVar3;
                                of.f0.f(zA, (kg.a) objM7, t0.f.b(oVar3, -1423625574, new g0(str4, 3)), null, z15, t0.f.b(oVar3, -707026275, new g0(str3, 4)), null, null, null, null, oVar5, 196992, 4040);
                                i16 = i16;
                                size = size;
                                oVar3 = oVar5;
                                num2 = num2;
                                arrayListD0 = arrayListD0;
                                c10 = 43753;
                                b10 = -1323940314;
                                f12 = f12;
                                o0Var5 = o0Var3;
                            }
                            Integer num3 = num2;
                            f11 = f12;
                            l.c.w(oVar3, false, false, true, false);
                            oVar3.s(false);
                            i15 = i16;
                            size = size;
                            num = num3;
                            arrayListD0 = arrayListD0;
                        }
                        l0.o0 o0Var6 = o0Var5;
                        oVar3.s(false);
                        StringBuilder sb2 = new StringBuilder("X ");
                        c3 c3Var2 = c3Var;
                        sb2.append((int) Math.floor(c3Var2.f489f));
                        sb2.append(" · Z ");
                        sb2.append((int) Math.floor(c3Var2.f490g));
                        l0.o oVar6 = oVar3;
                        a7.b(sb2.toString(), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar6, 384, 0, 131066);
                        l0.o oVar7 = oVar6;
                        l0.t0 t0Var9 = t0Var4;
                        String str5 = (String) t0Var9.getValue();
                        if (str5 == null) {
                            oVar7.W(693216606);
                            oVar7.s(false);
                            t0Var5 = t0Var9;
                        } else {
                            oVar7.W(693216607);
                            t0Var5 = t0Var9;
                            a7.b(str5, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 384, 0, 131066);
                            oVar7 = oVar7;
                            oVar7.s(false);
                        }
                        if (z2) {
                            oVar7.W(1130742299);
                            oVar7.W(-1224400529);
                            zg.d dVar4 = dVar;
                            boolean zI = oVar7.i(dVar4);
                            kg.a aVar = onDismiss;
                            boolean zG3 = zI | oVar7.g(aVar);
                            kg.c cVar = onDelete;
                            boolean zI2 = zG3 | oVar7.i(cVar);
                            Object objM8 = oVar7.M();
                            if (zI2 || objM8 == o0Var6) {
                                h3 h3Var = new h3(cVar, dVar4, t0Var7, aVar, t0Var5);
                                oVar7.i0(h3Var);
                                objM8 = h3Var;
                            }
                            oVar7.s(false);
                            z13 = true;
                            of.f0.o((kg.a) objM8, null, !((Boolean) t0Var7.getValue()).booleanValue(), null, null, null, null, c.B, oVar7, 805306368, 506);
                            z12 = false;
                        } else {
                            z12 = false;
                            z13 = true;
                            oVar7.W(693415131);
                        }
                        oVar7.s(z12);
                        l.c.w(oVar7, z12, z13, z12, z12);
                    }
                    return vf.r.f34459a;
                }
            }), m0VarA, j, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102435888, 0, 15892);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new g3(c3Var, z2, onDismiss, onSave, onDelete, i4);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final h1.f b(String kind) {
        kotlin.jvm.internal.m.f(kind, "kind");
        switch (kind.hashCode()) {
            case -1339091421:
                if (kind.equals("danger")) {
                    return d9.a.j();
                }
                break;
            case 3046285:
                if (kind.equals("cave")) {
                    h1.f fVar = jg.f4076d;
                    if (fVar != null) {
                        return fVar;
                    }
                    h1.e eVar = new h1.e("Filled.Terrain", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i4 = h1.i0.f23008a;
                    d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                    h1.g gVar = new h1.g(0);
                    gVar.j(14.0f, 6.0f);
                    gVar.i(-3.75f, 5.0f);
                    gVar.i(2.85f, 3.8f);
                    gVar.i(-1.6f, 1.2f);
                    gVar.d(9.81f, 13.75f, 7.0f, 10.0f, 7.0f, 10.0f);
                    gVar.i(-6.0f, 8.0f);
                    gVar.g(22.0f);
                    gVar.h(14.0f, 6.0f);
                    gVar.c();
                    h1.e.a(eVar, gVar.f22978a, o0Var);
                    h1.f fVarB = eVar.b();
                    jg.f4076d = fVarB;
                    return fVarB;
                }
                break;
            case 3208415:
                if (kind.equals("home")) {
                    h1.f fVar2 = jg.f4074b;
                    if (fVar2 != null) {
                        return fVar2;
                    }
                    h1.e eVar2 = new h1.e("Filled.Home", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i10 = h1.i0.f23008a;
                    d1.o0 o0Var2 = new d1.o0(d1.u.f19344b);
                    h1.g gVar2 = new h1.g(0);
                    gVar2.j(10.0f, 20.0f);
                    gVar2.o(-6.0f);
                    gVar2.g(4.0f);
                    gVar2.o(6.0f);
                    gVar2.g(5.0f);
                    gVar2.o(-8.0f);
                    gVar2.g(3.0f);
                    gVar2.h(12.0f, 3.0f);
                    gVar2.h(2.0f, 12.0f);
                    gVar2.g(3.0f);
                    gVar2.o(8.0f);
                    gVar2.c();
                    h1.e.a(eVar2, gVar2.f22978a, o0Var2);
                    h1.f fVarB2 = eVar2.b();
                    jg.f4074b = fVarB2;
                    return fVarB2;
                }
                break;
            case 3351635:
                if (kind.equals("mine")) {
                    h1.f fVar3 = f9.f.f21688d;
                    if (fVar3 != null) {
                        return fVar3;
                    }
                    h1.e eVar3 = new h1.e("Filled.Diamond", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i11 = h1.i0.f23008a;
                    long j = d1.u.f19344b;
                    d1.o0 o0Var3 = new d1.o0(j);
                    ArrayList arrayList = new ArrayList(32);
                    arrayList.add(new h1.o(12.16f, 3.0f));
                    arrayList.add(new h1.v(-0.32f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                    arrayList.add(new h1.v(-2.63f, 5.25f));
                    arrayList.add(new h1.v(5.58f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                    h1.k kVar = h1.k.f23016c;
                    arrayList.add(kVar);
                    h1.e.a(eVar3, arrayList, o0Var3);
                    d1.o0 o0Var4 = new d1.o0(j);
                    ArrayList arrayList2 = new ArrayList(32);
                    arrayList2.add(new h1.o(16.46f, 8.25f));
                    arrayList2.add(new h1.v(5.16f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                    arrayList2.add(new h1.v(-2.62f, -5.25f));
                    arrayList2.add(new h1.v(-5.16f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                    arrayList2.add(kVar);
                    h1.e.a(eVar3, arrayList2, o0Var4);
                    d1.o0 o0Var5 = new d1.o0(j);
                    ArrayList arrayList3 = new ArrayList(32);
                    arrayList3.add(new h1.o(21.38f, 9.75f));
                    arrayList3.add(new h1.v(-8.63f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                    arrayList3.add(new h1.v(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10.35f));
                    arrayList3.add(kVar);
                    h1.e.a(eVar3, arrayList3, o0Var5);
                    d1.o0 o0Var6 = new d1.o0(j);
                    ArrayList arrayList4 = new ArrayList(32);
                    arrayList4.add(new h1.o(11.25f, 20.1f));
                    arrayList4.add(new h1.v(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -10.35f));
                    arrayList4.add(new h1.v(-8.63f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                    arrayList4.add(kVar);
                    h1.e.a(eVar3, arrayList4, o0Var6);
                    d1.o0 o0Var7 = new d1.o0(j);
                    ArrayList arrayList5 = new ArrayList(32);
                    arrayList5.add(new h1.o(7.54f, 8.25f));
                    arrayList5.add(new h1.v(2.62f, -5.25f));
                    arrayList5.add(new h1.v(-5.16f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                    arrayList5.add(new h1.v(-2.62f, 5.25f));
                    h1.f fVarF = com.google.android.recaptcha.internal.a.f(arrayList5, kVar, eVar3, arrayList5, o0Var7);
                    f9.f.f21688d = fVarF;
                    return fVarF;
                }
                break;
            case 460367020:
                if (kind.equals("village")) {
                    h1.f fVar4 = x2.f934e;
                    if (fVar4 != null) {
                        return fVar4;
                    }
                    h1.e eVar4 = new h1.e("Filled.LocationCity", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i12 = h1.i0.f23008a;
                    d1.o0 o0Var8 = new d1.o0(d1.u.f19344b);
                    h1.g gVar3 = new h1.g(0);
                    gVar3.j(15.0f, 11.0f);
                    gVar3.h(15.0f, 5.0f);
                    gVar3.i(-3.0f, -3.0f);
                    gVar3.i(-3.0f, 3.0f);
                    gVar3.o(2.0f);
                    gVar3.h(3.0f, 7.0f);
                    gVar3.o(14.0f);
                    gVar3.g(18.0f);
                    gVar3.h(21.0f, 11.0f);
                    gVar3.g(-6.0f);
                    gVar3.c();
                    gVar3.j(7.0f, 19.0f);
                    gVar3.h(5.0f, 19.0f);
                    gVar3.o(-2.0f);
                    gVar3.g(2.0f);
                    gVar3.o(2.0f);
                    gVar3.c();
                    gVar3.j(7.0f, 15.0f);
                    gVar3.h(5.0f, 15.0f);
                    gVar3.o(-2.0f);
                    gVar3.g(2.0f);
                    gVar3.o(2.0f);
                    gVar3.c();
                    gVar3.j(7.0f, 11.0f);
                    gVar3.h(5.0f, 11.0f);
                    gVar3.h(5.0f, 9.0f);
                    gVar3.g(2.0f);
                    gVar3.o(2.0f);
                    gVar3.c();
                    gVar3.j(13.0f, 19.0f);
                    gVar3.g(-2.0f);
                    gVar3.o(-2.0f);
                    gVar3.g(2.0f);
                    gVar3.o(2.0f);
                    gVar3.c();
                    gVar3.j(13.0f, 15.0f);
                    gVar3.g(-2.0f);
                    gVar3.o(-2.0f);
                    gVar3.g(2.0f);
                    gVar3.o(2.0f);
                    gVar3.c();
                    gVar3.j(13.0f, 11.0f);
                    gVar3.g(-2.0f);
                    gVar3.h(11.0f, 9.0f);
                    gVar3.g(2.0f);
                    gVar3.o(2.0f);
                    gVar3.c();
                    gVar3.j(13.0f, 7.0f);
                    gVar3.g(-2.0f);
                    gVar3.h(11.0f, 5.0f);
                    gVar3.g(2.0f);
                    gVar3.o(2.0f);
                    gVar3.c();
                    gVar3.j(19.0f, 19.0f);
                    gVar3.g(-2.0f);
                    gVar3.o(-2.0f);
                    gVar3.g(2.0f);
                    gVar3.o(2.0f);
                    gVar3.c();
                    gVar3.j(19.0f, 15.0f);
                    gVar3.g(-2.0f);
                    gVar3.o(-2.0f);
                    gVar3.g(2.0f);
                    gVar3.o(2.0f);
                    gVar3.c();
                    h1.e.a(eVar4, gVar3.f22978a, o0Var8);
                    h1.f fVarB3 = eVar4.b();
                    x2.f934e = fVarB3;
                    return fVarB3;
                }
                break;
        }
        h1.f fVar5 = cf.c1.f3346b;
        if (fVar5 != null) {
            return fVar5;
        }
        h1.e eVar5 = new h1.e("Filled.Flag", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i13 = h1.i0.f23008a;
        d1.o0 o0Var9 = new d1.o0(d1.u.f19344b);
        h1.g gVar4 = new h1.g(0);
        gVar4.j(14.4f, 6.0f);
        gVar4.h(14.0f, 4.0f);
        gVar4.f(5.0f);
        gVar4.o(17.0f);
        gVar4.g(2.0f);
        gVar4.o(-7.0f);
        gVar4.g(5.6f);
        gVar4.i(0.4f, 2.0f);
        gVar4.g(7.0f);
        gVar4.n(6.0f);
        gVar4.c();
        h1.e.a(eVar5, gVar4.f22978a, o0Var9);
        h1.f fVarB4 = eVar5.b();
        cf.c1.f3346b = fVarB4;
        return fVarB4;
    }
}
