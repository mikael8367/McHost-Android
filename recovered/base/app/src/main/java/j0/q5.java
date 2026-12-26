package j0;

import androidx.compose.material3.MinimumInteractiveModifier;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import cf.nj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class q5 {
    static {
        cf.f0.b(k0.x.f25398b, k0.x.f25397a);
        float f10 = k0.x.f25400d;
        float f11 = k0.x.f25399c;
    }

    public static final void a(float f10, kg.c cVar, x0.o oVar, boolean z2, h5 h5Var, w.k kVar, t0.a aVar, t0.a aVar2, pg.d dVar, l0.o oVar2, int i4, int i10) {
        int i11;
        h5 h5Var2;
        t0.a aVar3;
        int i12;
        oVar2.X(1191170377);
        if ((i4 & 6) == 0) {
            i11 = (oVar2.d(f10) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar2.i(cVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i11 |= oVar2.g(oVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i11 |= oVar2.h(z2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i11 |= oVar2.i(null) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            h5Var2 = h5Var;
            i11 |= oVar2.g(h5Var2) ? 131072 : 65536;
        } else {
            h5Var2 = h5Var;
        }
        if ((1572864 & i4) == 0) {
            i11 |= oVar2.g(kVar) ? 1048576 : 524288;
        }
        if ((12582912 & i4) == 0) {
            i11 |= oVar2.e(0) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            aVar3 = aVar;
            i11 |= oVar2.i(aVar3) ? 67108864 : 33554432;
        } else {
            aVar3 = aVar;
        }
        if ((i4 & 805306368) == 0) {
            i11 |= oVar2.i(aVar2) ? 536870912 : 268435456;
        }
        if ((i10 & 6) == 0) {
            i12 = i10 | (oVar2.g(dVar) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i11 & 306783379) == 306783378 && (i12 & 3) == 2 && oVar2.E()) {
            oVar2.Q();
        } else {
            oVar2.S();
            if ((i4 & 1) != 0 && !oVar2.C()) {
                oVar2.Q();
            }
            oVar2.t();
            l0.t0 t0VarR = l0.p.R(null, oVar2);
            oVar2.W(-1537038451);
            boolean z8 = ((29360128 & i11) == 8388608) | ((((i12 & 14) ^ 6) > 4 && oVar2.g(dVar)) || (i12 & 6) == 4);
            Object objM = oVar2.M();
            if (z8 || objM == l0.k.f26310a) {
                objM = new r5(f10, new d0.o(t0VarR, 2), dVar);
                oVar2.i0(objM);
            }
            r5 r5Var = (r5) objM;
            oVar2.s(false);
            r5Var.f24529d = cVar;
            r5Var.b(f10);
            int i13 = ((i11 >> 3) & 1008) | ((i11 >> 6) & 57344);
            int i14 = i11 >> 9;
            b(r5Var, oVar, z2, null, kVar, aVar3, aVar2, oVar2, i13 | (458752 & i14) | (i14 & 3670016));
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new k5(f10, cVar, oVar, z2, h5Var2, kVar, aVar, aVar2, dVar, i4, i10);
        }
    }

    public static final void b(r5 r5Var, x0.o oVar, boolean z2, h5 h5Var, w.k kVar, t0.a aVar, t0.a aVar2, l0.o oVar2, int i4) {
        int i10;
        int i11;
        h5 h5VarB;
        h5 h5Var2;
        oVar2.X(-1303883986);
        if ((i4 & 6) == 0) {
            i10 = (oVar2.g(r5Var) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar2.g(oVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar2.h(z2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i10 |= 1024;
        }
        if ((i4 & 24576) == 0) {
            i10 |= oVar2.g(kVar) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i10 |= oVar2.i(aVar) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i10 |= oVar2.i(aVar2) ? 1048576 : 524288;
        }
        if ((599187 & i10) == 599186 && oVar2.E()) {
            oVar2.Q();
            h5Var2 = h5Var;
        } else {
            oVar2.S();
            if ((i4 & 1) == 0 || oVar2.C()) {
                i11 = i10 & (-7169);
                h5VarB = j5.b(oVar2);
            } else {
                oVar2.Q();
                i11 = i10 & (-7169);
                h5VarB = h5Var;
            }
            oVar2.t();
            int i12 = i11 >> 3;
            c(oVar, r5Var, z2, kVar, aVar, aVar2, oVar2, (i11 & 896) | (i12 & 14) | ((i11 << 3) & 112) | (i12 & 7168) | (57344 & i12) | (i12 & 458752));
            h5Var2 = h5VarB;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d0.z(r5Var, oVar, z2, h5Var2, kVar, aVar, aVar2, i4, 2);
        }
    }

    public static final void c(x0.o oVar, r5 r5Var, boolean z2, w.k kVar, t0.a aVar, t0.a aVar2, l0.o oVar2, int i4) throws Throwable {
        int i10;
        x0.o suspendPointerInputElement;
        r5 r5Var2 = r5Var;
        oVar2.X(1390990089);
        if ((i4 & 6) == 0) {
            i10 = (oVar2.g(oVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar2.g(r5Var2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar2.h(z2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i10 |= oVar2.g(kVar) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i10 |= oVar2.i(aVar) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i10 |= oVar2.i(aVar2) ? 131072 : 65536;
        }
        int i11 = i10;
        if ((i11 & 74899) == 74898 && oVar2.E()) {
            oVar2.Q();
        } else {
            r5Var2.C = oVar2.l(t1.c1.f32539k) == m2.l.f28119b;
            x0.l lVar = x0.l.f35300a;
            if (z2) {
                e5.a aVar3 = new e5.a(r5Var2, (ag.c) null, 20);
                n1.h hVar = n1.x.f28351a;
                suspendPointerInputElement = new SuspendPointerInputElement(r5Var2, kVar, aVar3, 4);
            } else {
                suspendPointerInputElement = lVar;
            }
            boolean z8 = r5Var2.C;
            boolean zBooleanValue = ((Boolean) r5Var2.E.getValue()).booleanValue();
            oVar2.W(1114013383);
            int i12 = i11 & 112;
            boolean z10 = i12 == 32;
            Object objM = oVar2.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (z10 || objM == o0Var) {
                objM = new n5(r5Var2, null);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            x0.o oVar3 = suspendPointerInputElement;
            x0.o oVarJ = v.i0.j(lVar, r5Var2, v.r0.f33812b, z2, kVar, zBooleanValue, (kg.f) objM, z8, 32);
            r5Var2 = r5Var2;
            l0.i2 i2Var = o2.f24429a;
            x0.o oVarA = y1.l.a(androidx.compose.foundation.layout.c.k(oVar.j(MinimumInteractiveModifier.f1177a), k0.x.f25398b, k0.x.f25397a), false, new d0.i0(z2, r5Var2));
            float fH = r5Var2.f24528c.h();
            pg.d dVar = r5Var2.f24527b;
            x0.o oVarJ2 = androidx.compose.foundation.b.a(y1.l.a(oVarA, true, new y3(fH, new pg.d(dVar.f29945a, dVar.f29946b), 3)), z2, kVar).j(oVar3).j(oVarJ);
            oVar2.W(1114014176);
            boolean z11 = i12 == 32;
            Object objM2 = oVar2.M();
            if (z11 || objM2 == o0Var) {
                objM2 = new d0.b2(r5Var2, 1);
                oVar2.i0(objM2);
            }
            q1.h0 h0Var = (q1.h0) objM2;
            oVar2.s(false);
            oVar2.W(-1323940314);
            int i13 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarJ2);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            s1.h hVar2 = s1.j.f31847f;
            l0.p.V(h0Var, hVar2, oVar2);
            s1.h hVar3 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar3, oVar2);
            s1.h hVar4 = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i13))) {
                l.c.r(i13, oVar2, i13, hVar4);
            }
            l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
            x0.o oVarC = androidx.compose.ui.layout.a.c(lVar, i5.f24235a);
            oVar2.W(733328855);
            x0.g gVar = x0.b.f35284a;
            q1.h0 h0VarC = x.n.c(gVar, false, oVar2);
            oVar2.W(-1323940314);
            int i14 = oVar2.P;
            l0.e1 e1VarO2 = oVar2.o();
            t0.a aVarH2 = q1.v0.h(oVarC);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarC, hVar2, oVar2);
            l0.p.V(e1VarO2, hVar3, oVar2);
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i14))) {
                l.c.r(i14, oVar2, i14, hVar4);
            }
            l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
            int i15 = (i11 >> 3) & 14;
            aVar.invoke(r5Var2, oVar2, Integer.valueOf(((i11 >> 9) & 112) | i15));
            oVar2.s(false);
            com.google.android.recaptcha.internal.a.t(oVar2, true, false, false);
            x0.o oVarC2 = androidx.compose.ui.layout.a.c(lVar, i5.f24236b);
            oVar2.W(733328855);
            q1.h0 h0VarC2 = x.n.c(gVar, false, oVar2);
            oVar2.W(-1323940314);
            int i16 = oVar2.P;
            l0.e1 e1VarO3 = oVar2.o();
            t0.a aVarH3 = q1.v0.h(oVarC2);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarC2, hVar2, oVar2);
            l0.p.V(e1VarO3, hVar3, oVar2);
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i16))) {
                l.c.r(i16, oVar2, i16, hVar4);
            }
            l.c.v(oVar2, aVarH3, oVar2, 0, 2058660585);
            aVar2.invoke(r5Var2, oVar2, Integer.valueOf(i15 | ((i11 >> 12) & 112)));
            oVar2.s(false);
            l.c.w(oVar2, true, false, false, false);
            oVar2.s(true);
            oVar2.s(false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new m5(oVar, r5Var2, z2, kVar, aVar, aVar2, i4);
        }
    }

    public static final float d(float f10, float f11, float f12, float[] fArr) {
        Float fValueOf;
        if (fArr.length == 0) {
            fValueOf = null;
        } else {
            float f13 = fArr[0];
            int length = fArr.length - 1;
            if (length == 0) {
                fValueOf = Float.valueOf(f13);
            } else {
                float fAbs = Math.abs(nj.p(f11, f12, f13) - f10);
                pg.f it = new pg.g(1, length, 1).iterator();
                while (it.f29952c) {
                    float f14 = fArr[it.nextInt()];
                    float fAbs2 = Math.abs(nj.p(f11, f12, f14) - f10);
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        f13 = f14;
                        fAbs = fAbs2;
                    }
                }
                fValueOf = Float.valueOf(f13);
            }
        }
        return fValueOf != null ? nj.p(f11, f12, fValueOf.floatValue()) : f10;
    }
}
