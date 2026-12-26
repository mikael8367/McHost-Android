package mf;

import af.w2;
import android.content.Context;
import bf.z0;
import cf.n5;
import cf.sj;
import cf.zk;
import com.fatfrog.mchost.R;
import d1.u;
import ef.j1;
import j0.a7;
import j0.c7;
import j0.d7;
import j0.k1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kg.c;
import kotlin.jvm.internal.m;
import l0.e1;
import l0.i1;
import l0.k;
import l0.o0;
import l0.p;
import lf.x;
import lf.y;
import q1.h0;
import q1.v0;
import s1.h;
import s1.j;
import wf.z;
import x.a1;
import x.d;
import x.f0;
import x.i;
import x.s;
import x0.e;
import x0.f;
import x0.l;
import x0.o;
import y1.g;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0.a f28181a = new t0.a(482116488, new y(8), false);

    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, java.util.Map] */
    public static final void a(zk preset, o oVar, boolean z2, l0.o oVar2, int i4) {
        m.f(preset, "preset");
        oVar2.X(1050617533);
        int i10 = (oVar2.e(preset.ordinal()) ? 4 : 2) | i4 | (oVar2.g(oVar) ? 32 : 16) | (oVar2.h(z2) ? 256 : 128);
        if ((i10 & 147) == 146 && oVar2.E()) {
            oVar2.Q();
        } else {
            ?? r7 = b.f28183b;
            String str = (String) r7.get(preset.name());
            if (str == null) {
                str = (String) z.m0("NORMAL", r7);
            }
            oVar2.W(-1633490746);
            boolean zG = oVar2.g(str) | ((i10 & 896) == 256);
            Object objM = oVar2.M();
            if (zG || objM == k.f26310a) {
                objM = new w2(str, z2);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            sj.a(oVar, (c) objM, oVar2, (i10 >> 3) & 14);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new z0(preset, oVar, z2, i4, 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:176:0x0487  */
    /* JADX WARN: Code duplicated, block: B:194:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:57:0x0124  */
    public static final void b(zk zkVar, boolean z2, boolean z8, String str, c onSelect, kg.a onRetry, boolean z10, kg.a aVar, l0.o oVar, int i4) {
        String str2;
        l0.o oVar2;
        int i10;
        int i11;
        boolean z11;
        boolean z12;
        boolean z13;
        dg.b bVar;
        String str3;
        boolean z14;
        String str4;
        Object objI;
        Object objI2;
        int i12;
        zk zkVar2;
        long j;
        Object objI3;
        zk selected = zkVar;
        l lVar = l.f35300a;
        o0 o0Var = k.f26310a;
        f fVar = x0.b.E;
        e eVar = x0.b.H;
        m.f(selected, "selected");
        m.f(onSelect, "onSelect");
        m.f(onRetry, "onRetry");
        oVar.X(1530762690);
        int i13 = i4 | (oVar.e(selected.ordinal()) ? 4 : 2) | (oVar.h(z2) ? 32 : 16) | (oVar.h(z8) ? 256 : 128) | (oVar.g(str) ? 2048 : 1024) | (oVar.i(onSelect) ? 16384 : 8192) | (oVar.h(z10) ? 1048576 : 524288) | (oVar.i(aVar) ? 8388608 : 4194304);
        if ((i13 & 4793491) == 4793490 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            d dVar = i.f35174a;
            float f10 = 8;
            x.f fVar2 = new x.f(f10);
            oVar.W(-483455358);
            h0 h0VarA = s.a(fVar2, eVar, oVar);
            oVar.W(-1323940314);
            int i14 = oVar.P;
            e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = j.f31843b;
            t0.a aVarH = v0.h(lVar);
            oVar.Z();
            l lVar2 = lVar;
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            p.V(h0VarA, j.f31847f, oVar);
            p.V(e1VarO, j.f31846e, oVar);
            h hVar = j.f31848g;
            if (oVar.O || !m.a(oVar.M(), Integer.valueOf(i14))) {
                l.c.r(i14, oVar, i14, hVar);
            }
            int i15 = 2058660585;
            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI3 = context.getString(R.string.t_52e9c808f1);
                } catch (Throwable th2) {
                    objI3 = n5.i(th2);
                }
                if (objI3 instanceof vf.h) {
                    objI3 = null;
                }
                str2 = (String) objI3;
                if (str2 == null) {
                    str2 = "World preset";
                }
            } else {
                str2 = "World preset";
            }
            Integer num = 0;
            float f11 = f10;
            e eVar2 = eVar;
            a7.b(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24018m, oVar, 0, 0, 65534);
            oVar2 = oVar;
            oVar2.W(-1036497783);
            ArrayList arrayListD0 = wf.m.d0(zk.C, 2);
            int size = arrayListD0.size();
            int i16 = 0;
            while (i16 < size) {
                int i17 = i16 + 1;
                List list = (List) arrayListD0.get(i16);
                d dVar2 = i.f35174a;
                x.f fVar3 = new x.f(f11);
                oVar2.W(693286680);
                h0 h0VarA2 = a1.a(fVar3, fVar, oVar2);
                oVar2.W(-1323940314);
                int i18 = oVar2.P;
                e1 e1VarO2 = oVar2.o();
                s1.k.f31854y.getClass();
                s1.i iVar2 = j.f31843b;
                t0.a aVarH2 = v0.h(lVar2);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar2);
                } else {
                    oVar2.l0();
                }
                p.V(h0VarA2, j.f31847f, oVar2);
                p.V(e1VarO2, j.f31846e, oVar2);
                h hVar2 = j.f31848g;
                if (oVar2.O || !m.a(oVar2.M(), Integer.valueOf(i18))) {
                    l.c.r(i18, oVar2, i18, hVar2);
                }
                l.c.v(oVar2, aVarH2, oVar2, num, i15);
                f0 f0Var = f0.f35158c;
                oVar2.W(1506055594);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    zk zkVar3 = (zk) it.next();
                    boolean z15 = selected == zkVar3;
                    boolean z16 = z2 && (z10 || !zkVar3.f5466e);
                    boolean z17 = (!z2 || z16 || aVar == null) ? false : true;
                    o oVarB = f0Var.b(1.0f, true);
                    ArrayList arrayList = arrayListD0;
                    Iterator it2 = it;
                    e eVar3 = eVar2;
                    long j10 = z15 ? of.k.f28729f : of.k.f28727d;
                    zb.d dVar3 = d1.h0.f19312a;
                    Integer num2 = num;
                    o oVarB2 = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.j(androidx.compose.foundation.a.b(oVarB, j10, dVar3), z15 ? 3 : 2), u.f19344b, dVar3);
                    boolean z18 = z16 || z17;
                    g gVar = new g(3);
                    oVar2.W(-1224400529);
                    boolean zH = oVar2.h(z16) | ((i13 & 57344) == 16384) | oVar2.e(zkVar3.ordinal()) | ((i13 & 29360128) == 8388608);
                    Object objM = oVar2.M();
                    if (zH || objM == o0Var) {
                        i12 = -483455358;
                        zkVar2 = zkVar3;
                        lf.c7 c7Var = new lf.c7(1, onSelect, zkVar2, aVar, z16);
                        oVar2.i0(c7Var);
                        objM = c7Var;
                    } else {
                        i12 = -483455358;
                        zkVar2 = zkVar3;
                    }
                    oVar2.s(false);
                    o oVarF = androidx.compose.foundation.a.f(oVarB2, z18, null, gVar, (kg.a) objM, 2);
                    oVar2.W(5004770);
                    boolean zH2 = oVar2.h(z15);
                    Object objM2 = oVar2.M();
                    if (zH2 || objM2 == o0Var) {
                        objM2 = new j1(2, z15);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    float f12 = 6;
                    o oVarJ = androidx.compose.foundation.layout.a.j(y1.l.a(oVarF, false, (c) objM2), f12);
                    d dVar4 = i.f35174a;
                    x.f fVar4 = new x.f(f12);
                    oVar2.W(i12);
                    h0 h0VarA3 = s.a(fVar4, eVar3, oVar2);
                    oVar2.W(-1323940314);
                    int i19 = oVar2.P;
                    e1 e1VarO3 = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar3 = j.f31843b;
                    t0.a aVarH3 = v0.h(oVarJ);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar3);
                    } else {
                        oVar2.l0();
                    }
                    p.V(h0VarA3, j.f31847f, oVar2);
                    p.V(e1VarO3, j.f31846e, oVar2);
                    h hVar3 = j.f31848g;
                    if (oVar2.O || !m.a(oVar2.M(), Integer.valueOf(i19))) {
                        l.c.r(i19, oVar2, i19, hVar3);
                    }
                    l.c.v(oVar2, aVarH3, oVar2, num2, 2058660585);
                    a(zkVar2, androidx.compose.foundation.layout.a.c(androidx.compose.foundation.layout.c.f1153a, 1.7142857f), !z16, oVar2, 0);
                    String strConcat = x.N0(zkVar2.f5462a).concat(zkVar2.f5466e ? " ★" : "");
                    if (z15) {
                        j = of.k.f28729f;
                    } else {
                        j = zkVar2.f5466e ? of.k.A : of.k.f28742t;
                    }
                    l0.o oVar3 = oVar2;
                    num = num2;
                    a7.b(strConcat, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24015i, oVar3, 0, 0, 65530);
                    oVar2 = oVar3;
                    l.c.w(oVar2, false, true, false, false);
                    size = size;
                    fVar = fVar;
                    lVar2 = lVar2;
                    o0Var = o0Var;
                    eVar2 = eVar3;
                    f11 = f11;
                    it = it2;
                    arrayListD0 = arrayList;
                    selected = zkVar;
                }
                ArrayList arrayList2 = arrayListD0;
                float f13 = f11;
                o0 o0Var2 = o0Var;
                f fVar5 = fVar;
                int i20 = size;
                l lVar3 = lVar2;
                e eVar4 = eVar2;
                oVar2.s(false);
                if (list.size() == 1) {
                    oVar2.W(1506097260);
                    we.c.c(oVar2, f0Var.b(1.0f, true));
                } else {
                    oVar2.W(-555599247);
                }
                oVar2.s(false);
                l.c.w(oVar2, false, true, false, false);
                size = i20;
                fVar = fVar5;
                lVar2 = lVar3;
                o0Var = o0Var2;
                eVar2 = eVar4;
                f11 = f13;
                i16 = i17;
                arrayListD0 = arrayList2;
                i15 = 2058660585;
                selected = zkVar;
            }
            f fVar6 = fVar;
            l lVar4 = lVar2;
            oVar2.s(false);
            if (!z10 && ((bVar = zk.C) == null || !bVar.isEmpty())) {
                bVar.getClass();
                kotlin.jvm.internal.b bVar2 = new kotlin.jvm.internal.b(bVar, 3);
                while (true) {
                    if (!bVar2.hasNext()) {
                        num = num;
                        i10 = 693286680;
                        i11 = -1323940314;
                        oVar2.W(-2064640022);
                        oVar2.s(false);
                        break;
                    }
                    if (((zk) bVar2.next()).f5466e) {
                        oVar2.W(-2065053252);
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI2 = context2.getString(R.string.pst_modes_locked);
                            } catch (Throwable th3) {
                                objI2 = n5.i(th3);
                            }
                            if (objI2 instanceof vf.h) {
                                objI2 = null;
                            }
                            str3 = (String) objI2;
                            if (str3 == null) {
                                str3 = "★ Premium game modes";
                            }
                        } else {
                            str3 = "★ Premium game modes";
                        }
                        l0.o oVar4 = oVar2;
                        a7.b(str3, null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar4, 384, 0, 65530);
                        oVar2 = oVar4;
                        if (aVar != null) {
                            oVar2.W(-1036438733);
                            Context context3 = qf.c.f30553c;
                            if (context3 != null) {
                                try {
                                    objI = context3.getString(R.string.c109p_lock_modes);
                                } catch (Throwable th4) {
                                    objI = n5.i(th4);
                                }
                                str4 = (String) (objI instanceof vf.h ? null : objI);
                                if (str4 == null) {
                                    str4 = "Premium game modes like AcidIsland: survive on a small island in a sea of acid.";
                                }
                            } else {
                                str4 = "Premium game modes like AcidIsland: survive on a small island in a sea of acid.";
                            }
                            i10 = 693286680;
                            i11 = -1323940314;
                            x.n0(str4, aVar, null, oVar2, (i13 >> 18) & 112, 4);
                            z14 = false;
                            oVar2.s(false);
                        } else {
                            i10 = 693286680;
                            z14 = false;
                            i11 = -1323940314;
                            oVar2.W(-2064649942);
                            oVar2.s(false);
                        }
                        oVar2.s(z14);
                        break;
                    }
                }
            } else {
                num = num;
                i10 = 693286680;
                i11 = -1323940314;
                oVar2.W(-2064640022);
                oVar2.s(false);
                break;
            }
            if (z8) {
                oVar2.W(-1036431595);
                d dVar5 = i.f35174a;
                x.f fVar7 = new x.f(12);
                oVar2.W(i10);
                h0 h0VarA4 = a1.a(fVar7, fVar6, oVar2);
                oVar2.W(i11);
                int i21 = oVar2.P;
                e1 e1VarO4 = oVar2.o();
                s1.k.f31854y.getClass();
                s1.i iVar4 = j.f31843b;
                t0.a aVarH4 = v0.h(lVar4);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar4);
                } else {
                    oVar2.l0();
                }
                p.V(h0VarA4, j.f31847f, oVar2);
                p.V(e1VarO4, j.f31846e, oVar2);
                h hVar4 = j.f31848g;
                if (oVar2.O || !m.a(oVar2.M(), Integer.valueOf(i21))) {
                    l.c.r(i21, oVar2, i21, hVar4);
                }
                l.c.v(oVar2, aVarH4, oVar2, num, 2058660585);
                of.f0.d(androidx.compose.foundation.layout.c.l(lVar4, 20), 0L, 2, 0L, 0, oVar2, 390, 26);
                selected = zkVar;
                a7.b(qf.c.b(new Object[]{x.N0(selected.f5462a)}, R.string.t_439e60d4fc, "Preparing %1$s…"), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                oVar2 = oVar;
                z11 = true;
                z12 = false;
                l.c.w(oVar2, false, true, false, false);
                oVar2.s(false);
            } else {
                z11 = true;
                z12 = false;
                selected = zkVar;
                oVar2.W(-2064303734);
                oVar2.s(false);
            }
            if (str != null) {
                oVar2.W(-2064268580);
                z13 = z12;
                a7.b(str, null, ((j0.i1) oVar2.l(k1.f24278a)).f24222w, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar, (i13 >> 9) & 14, 0, 65530);
                oVar2 = oVar;
                of.f0.o(onRetry, null, false, null, null, null, null, f28181a, oVar2, 805306374, 510);
                oVar2.s(z13);
            } else {
                z13 = z12;
                oVar2.W(-2064039862);
                oVar2.s(z13);
            }
            l.c.w(oVar2, z13, z11, z13, z13);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new lf.a7(selected, z2, z8, str, onSelect, onRetry, z10, aVar, i4);
        }
    }
}
