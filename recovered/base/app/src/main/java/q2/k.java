package q2;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import d0.j1;
import f0.a0;
import java.util.UUID;
import l0.e0;
import l0.e1;
import l0.i1;
import l0.r1;
import l0.t0;
import lf.p3;
import q1.v0;
import t1.c1;
import t1.n0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f30287a = new e0(d.f30266c);

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:51:0x0149  */
    /* JADX WARN: Code duplicated, block: B:52:0x014d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0160  */
    /* JADX WARN: Code duplicated, block: B:57:0x016e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0186  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    public static final void a(x xVar, kg.a aVar, y yVar, t0.a aVar2, l0.o oVar, int i4, int i10) {
        int i11;
        kg.a aVar3;
        kg.a aVar4;
        View view;
        m2.b bVar;
        String str;
        l0.m mVarQ;
        t0 t0VarR;
        UUID uuid;
        Object objM;
        kg.a aVar5;
        String str2;
        boolean z2;
        int i12;
        kg.a aVar6;
        s1.h hVar;
        kg.a aVar7;
        i1 i1VarW;
        int i13;
        int i14;
        x xVar2 = xVar;
        oVar.X(-830247068);
        if ((i4 & 14) == 0) {
            i11 = (oVar.g(xVar2) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        int i15 = i10 & 2;
        if (i15 == 0) {
            if ((i4 & 112) == 0) {
                aVar3 = aVar;
                i11 |= oVar.i(aVar3) ? 32 : 16;
            }
            if ((i4 & 896) == 0) {
                if (oVar.g(yVar)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i11 |= i14;
            }
            if ((i4 & 7168) == 0) {
                if (oVar.i(aVar2)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i11 |= i13;
            }
            if ((i11 & 5851) == 1170 || !oVar.E()) {
                ag.c cVar = null;
                if (i15 != 0) {
                    aVar4 = null;
                } else {
                    aVar4 = aVar3;
                }
                view = (View) oVar.l(n0.f32621f);
                bVar = (m2.b) oVar.l(c1.f32534e);
                str = (String) oVar.l(f30287a);
                m2.l lVar = (m2.l) oVar.l(c1.f32539k);
                mVarQ = l0.p.Q(oVar);
                t0VarR = l0.p.R(aVar2, oVar);
                uuid = (UUID) we.c.k(new Object[0], null, d.f30267d, oVar, 6);
                oVar.W(-492369756);
                objM = oVar.M();
                if (objM == l0.k.f26310a) {
                    kg.a aVar8 = aVar4;
                    z2 = false;
                    u uVar = new u(aVar8, yVar, str, view, bVar, xVar2, uuid);
                    aVar5 = aVar8;
                    str2 = str;
                    xVar2 = xVar2;
                    uVar.i(mVarQ, new t0.a(1302892335, new a0(9, uVar, t0VarR), true));
                    oVar.i0(uVar);
                    objM = uVar;
                } else {
                    aVar5 = aVar4;
                    str2 = str;
                    z2 = false;
                }
                oVar.s(z2);
                u uVar2 = (u) objM;
                kg.a aVar9 = aVar5;
                boolean z8 = z2;
                String str3 = str2;
                l0.p.e(uVar2, new j1(uVar2, aVar9, yVar, str3, lVar, 2), oVar);
                l0.p.j(new f(uVar2, aVar9, yVar, str3, lVar), oVar);
                l0.p.e(xVar2, new p3(10, uVar2, xVar2), oVar);
                l0.p.h(uVar2, new e5.a(uVar2, cVar, 28), oVar);
                x0.o oVarD = androidx.compose.ui.layout.a.d(x0.l.f35300a, new h(uVar2, 0));
                i iVar = new i(uVar2, lVar);
                oVar.W(-1323940314);
                i12 = oVar.P;
                e1 e1VarO = oVar.o();
                s1.k.f31854y.getClass();
                aVar6 = s1.j.f31843b;
                t0.a aVarH = v0.h(oVarD);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(aVar6);
                } else {
                    oVar.l0();
                }
                l0.p.V(iVar, s1.j.f31847f, oVar);
                l0.p.V(e1VarO, s1.j.f31846e, oVar);
                hVar = s1.j.f31848g;
                if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i12))) {
                    l.c.r(i12, oVar, i12, hVar);
                }
                l.c.s(z8 ? 1 : 0, aVarH, new r1(oVar), oVar, 2058660585);
                com.google.android.recaptcha.internal.a.t(oVar, z8, true, z8);
                aVar7 = aVar9;
            } else {
                oVar.Q();
                aVar7 = aVar3;
            }
            i1VarW = oVar.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new j(xVar2, aVar7, yVar, aVar2, i4, i10);
            }
        }
        i11 |= 48;
        aVar3 = aVar;
        if ((i4 & 896) == 0) {
            if (oVar.g(yVar)) {
                i14 = 256;
            } else {
                i14 = 128;
            }
            i11 |= i14;
        }
        if ((i4 & 7168) == 0) {
            if (oVar.i(aVar2)) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i11 |= i13;
        }
        if ((i11 & 5851) == 1170) {
            ag.c cVar2 = null;
            if (i15 != 0) {
                aVar4 = null;
            } else {
                aVar4 = aVar3;
            }
            view = (View) oVar.l(n0.f32621f);
            bVar = (m2.b) oVar.l(c1.f32534e);
            str = (String) oVar.l(f30287a);
            m2.l lVar2 = (m2.l) oVar.l(c1.f32539k);
            mVarQ = l0.p.Q(oVar);
            t0VarR = l0.p.R(aVar2, oVar);
            uuid = (UUID) we.c.k(new Object[0], null, d.f30267d, oVar, 6);
            oVar.W(-492369756);
            objM = oVar.M();
            if (objM == l0.k.f26310a) {
                kg.a aVar10 = aVar4;
                z2 = false;
                u uVar3 = new u(aVar10, yVar, str, view, bVar, xVar2, uuid);
                aVar5 = aVar10;
                str2 = str;
                xVar2 = xVar2;
                uVar3.i(mVarQ, new t0.a(1302892335, new a0(9, uVar3, t0VarR), true));
                oVar.i0(uVar3);
                objM = uVar3;
            } else {
                aVar5 = aVar4;
                str2 = str;
                z2 = false;
            }
            oVar.s(z2);
            u uVar4 = (u) objM;
            kg.a aVar11 = aVar5;
            boolean z10 = z2;
            String str4 = str2;
            l0.p.e(uVar4, new j1(uVar4, aVar11, yVar, str4, lVar2, 2), oVar);
            l0.p.j(new f(uVar4, aVar11, yVar, str4, lVar2), oVar);
            l0.p.e(xVar2, new p3(10, uVar4, xVar2), oVar);
            l0.p.h(uVar4, new e5.a(uVar4, cVar2, 28), oVar);
            x0.o oVarD2 = androidx.compose.ui.layout.a.d(x0.l.f35300a, new h(uVar4, 0));
            i iVar2 = new i(uVar4, lVar2);
            oVar.W(-1323940314);
            i12 = oVar.P;
            e1 e1VarO2 = oVar.o();
            s1.k.f31854y.getClass();
            aVar6 = s1.j.f31843b;
            t0.a aVarH2 = v0.h(oVarD2);
            oVar.Z();
            if (oVar.O) {
                oVar.n(aVar6);
            } else {
                oVar.l0();
            }
            l0.p.V(iVar2, s1.j.f31847f, oVar);
            l0.p.V(e1VarO2, s1.j.f31846e, oVar);
            hVar = s1.j.f31848g;
            if (oVar.O) {
                l.c.r(i12, oVar, i12, hVar);
            } else {
                l.c.r(i12, oVar, i12, hVar);
            }
            l.c.s(z10 ? 1 : 0, aVarH2, new r1(oVar), oVar, 2058660585);
            com.google.android.recaptcha.internal.a.t(oVar, z10, true, z10);
            aVar7 = aVar11;
        } else {
            ag.c cVar3 = null;
            if (i15 != 0) {
                aVar4 = null;
            } else {
                aVar4 = aVar3;
            }
            view = (View) oVar.l(n0.f32621f);
            bVar = (m2.b) oVar.l(c1.f32534e);
            str = (String) oVar.l(f30287a);
            m2.l lVar3 = (m2.l) oVar.l(c1.f32539k);
            mVarQ = l0.p.Q(oVar);
            t0VarR = l0.p.R(aVar2, oVar);
            uuid = (UUID) we.c.k(new Object[0], null, d.f30267d, oVar, 6);
            oVar.W(-492369756);
            objM = oVar.M();
            if (objM == l0.k.f26310a) {
                kg.a aVar12 = aVar4;
                z2 = false;
                u uVar5 = new u(aVar12, yVar, str, view, bVar, xVar2, uuid);
                aVar5 = aVar12;
                str2 = str;
                xVar2 = xVar2;
                uVar5.i(mVarQ, new t0.a(1302892335, new a0(9, uVar5, t0VarR), true));
                oVar.i0(uVar5);
                objM = uVar5;
            } else {
                aVar5 = aVar4;
                str2 = str;
                z2 = false;
            }
            oVar.s(z2);
            u uVar6 = (u) objM;
            kg.a aVar13 = aVar5;
            boolean z11 = z2;
            String str5 = str2;
            l0.p.e(uVar6, new j1(uVar6, aVar13, yVar, str5, lVar3, 2), oVar);
            l0.p.j(new f(uVar6, aVar13, yVar, str5, lVar3), oVar);
            l0.p.e(xVar2, new p3(10, uVar6, xVar2), oVar);
            l0.p.h(uVar6, new e5.a(uVar6, cVar3, 28), oVar);
            x0.o oVarD3 = androidx.compose.ui.layout.a.d(x0.l.f35300a, new h(uVar6, 0));
            i iVar3 = new i(uVar6, lVar3);
            oVar.W(-1323940314);
            i12 = oVar.P;
            e1 e1VarO3 = oVar.o();
            s1.k.f31854y.getClass();
            aVar6 = s1.j.f31843b;
            t0.a aVarH3 = v0.h(oVarD3);
            oVar.Z();
            if (oVar.O) {
                oVar.n(aVar6);
            } else {
                oVar.l0();
            }
            l0.p.V(iVar3, s1.j.f31847f, oVar);
            l0.p.V(e1VarO3, s1.j.f31846e, oVar);
            hVar = s1.j.f31848g;
            if (oVar.O) {
                l.c.r(i12, oVar, i12, hVar);
            } else {
                l.c.r(i12, oVar, i12, hVar);
            }
            l.c.s(z11 ? 1 : 0, aVarH3, new r1(oVar), oVar, 2058660585);
            com.google.android.recaptcha.internal.a.t(oVar, z11, true, z11);
            aVar7 = aVar13;
        }
        i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new j(xVar2, aVar7, yVar, aVar2, i4, i10);
        }
    }

    public static final boolean b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
