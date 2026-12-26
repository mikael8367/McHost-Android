package j0;

import com.unity3d.services.UnityAdsConstants;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class j2 {
    static {
        x0.g gVar;
        x0.g gVar2 = x0.b.f35287d;
        x0.g gVar3 = x0.b.f35288e;
        x0.e eVar = x0.b.J;
        x0.g gVar4 = x0.b.f35286c;
        t.q qVar = k0.r.f25356b;
        s.d0 d0VarC = s.x.c(t.c.p(100, 0, qVar, 2), 2);
        t.q qVar2 = k0.r.f25355a;
        t.b1 b1VarP = t.c.p(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, 0, qVar2, 2);
        x0.e eVar2 = x0.b.H;
        s.c cVar = s.c.E;
        if (kotlin.jvm.internal.m.a(eVar2, eVar2)) {
            gVar = gVar4;
        } else {
            gVar = kotlin.jvm.internal.m.a(eVar2, eVar) ? gVar3 : gVar2;
        }
        d0VarC.a(new s.d0(new s.n0((s.e0) null, (s.l0) null, new s.s(gVar, new l0.q0(cVar, 2), b1VarP), (af.x2) null, (LinkedHashMap) null, 59)));
        s.c0 c0VarB = s.x.b(new t.b1(200, 100, qVar), 2);
        t.b1 b1VarP2 = t.c.p(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, 0, qVar2, 2);
        s.c cVar2 = s.c.D;
        if (kotlin.jvm.internal.m.a(eVar2, eVar2)) {
            gVar2 = gVar4;
        } else if (kotlin.jvm.internal.m.a(eVar2, eVar)) {
            gVar2 = gVar3;
        }
        c0VarB.a(new s.c0(new s.n0((s.e0) null, (s.l0) null, new s.s(gVar2, new l0.q0(cVar2, 1), b1VarP2), (af.x2) null, (LinkedHashMap) null, 59)));
    }

    public static final void a(kg.a aVar, x0.o oVar, d1.m0 m0Var, long j, long j10, e2 e2Var, w.k kVar, t0.a aVar2, l0.o oVar2, int i4) {
        int i10;
        oVar2.X(-731723913);
        if ((i4 & 6) == 0) {
            i10 = (oVar2.i(aVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar2.g(oVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar2.g(m0Var) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i10 |= oVar2.f(j) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i10 |= oVar2.f(j10) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i10 |= oVar2.g(e2Var) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i10 |= oVar2.g(kVar) ? 1048576 : 524288;
        }
        if ((12582912 & i4) == 0) {
            i10 |= oVar2.i(aVar2) ? 8388608 : 4194304;
        }
        if ((4793491 & i10) == 4793490 && oVar2.E()) {
            oVar2.Q();
        } else {
            oVar2.S();
            if ((i4 & 1) != 0 && !oVar2.C()) {
                oVar2.Q();
            }
            oVar2.t();
            x0.o oVarA = y1.l.a(oVar, false, r0.f24504d);
            float f10 = e2Var.f24075a;
            int i11 = ((i10 >> 18) & 14) | ((i10 >> 12) & 112);
            oVar2.W(-424810125);
            oVar2.W(-1845106002);
            oVar2.W(1849274698);
            int i12 = (i11 & 14) ^ 6;
            boolean z2 = true;
            boolean z8 = (i12 > 4 && oVar2.g(kVar)) || (i11 & 6) == 4;
            Object objM = oVar2.M();
            boolean z10 = z8;
            Object obj = l0.k.f26310a;
            if (z10 || objM == obj) {
                objM = new h2(e2Var.f24075a, e2Var.f24076b, e2Var.f24078d, e2Var.f24077c);
                oVar2.i0(objM);
            }
            h2 h2Var = (h2) objM;
            oVar2.s(false);
            oVar2.W(1849275046);
            boolean zI = oVar2.i(h2Var) | ((((i11 & 112) ^ 48) > 32 && oVar2.g(e2Var)) || (i11 & 48) == 32);
            Object objM2 = oVar2.M();
            ag.c cVar = null;
            if (zI || objM2 == obj) {
                objM2 = new e5.a(h2Var, e2Var, (ag.c) null, 17);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            l0.p.h(e2Var, (kg.e) objM2, oVar2);
            oVar2.W(1849275366);
            if ((i12 <= 4 || !oVar2.g(kVar)) && (i11 & 6) != 4) {
                z2 = false;
            }
            boolean zI2 = z2 | oVar2.i(h2Var);
            Object objM3 = oVar2.M();
            if (zI2 || objM3 == obj) {
                objM3 = new gf.m1(kVar, h2Var, cVar, 13);
                oVar2.i0(objM3);
            }
            oVar2.s(false);
            l0.p.h(kVar, (kg.e) objM3, oVar2);
            t.i iVar = h2Var.f24180e.f32329c;
            oVar2.s(false);
            oVar2.s(false);
            int i13 = i10 << 3;
            k6.b(aVar, oVarA, false, m0Var, j, j10, f10, ((m2.e) iVar.f32389b.getValue()).f28101a, null, kVar, t0.f.b(oVar2, 1249316354, new d0.c(j10, aVar2)), oVar2, (i10 & 14) | (i13 & 7168) | (57344 & i13) | (i13 & 458752) | (1879048192 & (i10 << 9)), 260);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new i2(aVar, oVar, m0Var, j, j10, e2Var, kVar, aVar2, i4, 0);
        }
    }

    public static final void b(kg.a aVar, x0.o oVar, d1.m0 m0Var, long j, long j10, e2 e2Var, w.k kVar, t0.a aVar2, l0.o oVar2, int i4) {
        kg.a aVar3;
        int i10;
        oVar2.X(1444748300);
        if ((i4 & 6) == 0) {
            aVar3 = aVar;
            i10 = (oVar2.i(aVar3) ? 4 : 2) | i4;
        } else {
            aVar3 = aVar;
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar2.g(oVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar2.g(m0Var) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i10 |= oVar2.f(j) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i10 |= oVar2.f(j10) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i10 |= oVar2.g(e2Var) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i10 |= oVar2.g(kVar) ? 1048576 : 524288;
        }
        if ((12582912 & i4) == 0) {
            i10 |= oVar2.i(aVar2) ? 8388608 : 4194304;
        }
        if ((4793491 & i10) == 4793490 && oVar2.E()) {
            oVar2.Q();
        } else {
            oVar2.S();
            if ((i4 & 1) != 0 && !oVar2.C()) {
                oVar2.Q();
            }
            oVar2.t();
            a(aVar3, androidx.compose.foundation.layout.c.n(oVar, k0.i.f25292b, k0.i.f25291a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 12), m0Var, j, j10, e2Var, kVar, aVar2, oVar2, i10 & 33554318);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new i2(aVar, oVar, m0Var, j, j10, e2Var, kVar, aVar2, i4, 1);
        }
    }
}
