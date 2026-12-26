package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f24174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x.u0 f24175b;

    static {
        float f10 = 8;
        f24174a = f10;
        f24175b = androidx.compose.foundation.layout.a.a(2, f10);
    }

    public static final void a(boolean z2, kg.a aVar, t0.a aVar2, x0.o oVar, boolean z8, kg.e eVar, d1.m0 m0Var, x4 x4Var, y4 y4Var, u.n nVar, w.k kVar, l0.o oVar2, int i4, int i10) {
        int i11;
        kg.a aVar3;
        t0.a aVar4;
        x0.o oVar3;
        boolean z10;
        d1.m0 m0Var2;
        x4 x4Var2;
        int i12;
        oVar2.X(-1711985619);
        if ((i4 & 6) == 0) {
            i11 = (oVar2.h(z2) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            aVar3 = aVar;
            i11 |= oVar2.i(aVar3) ? 32 : 16;
        } else {
            aVar3 = aVar;
        }
        if ((i4 & 384) == 0) {
            aVar4 = aVar2;
            i11 |= oVar2.i(aVar4) ? 256 : 128;
        } else {
            aVar4 = aVar2;
        }
        if ((i4 & 3072) == 0) {
            oVar3 = oVar;
            i11 |= oVar2.g(oVar3) ? 2048 : 1024;
        } else {
            oVar3 = oVar;
        }
        if ((i4 & 24576) == 0) {
            z10 = z8;
            i11 |= oVar2.h(z10) ? 16384 : 8192;
        } else {
            z10 = z8;
        }
        if ((196608 & i4) == 0) {
            i11 |= oVar2.i(eVar) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i11 |= oVar2.i(null) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            m0Var2 = m0Var;
            i11 |= oVar2.g(m0Var2) ? 8388608 : 4194304;
        } else {
            m0Var2 = m0Var;
        }
        if ((100663296 & i4) == 0) {
            x4Var2 = x4Var;
            i11 |= oVar2.g(x4Var2) ? 67108864 : 33554432;
        } else {
            x4Var2 = x4Var;
        }
        if ((i4 & 805306368) == 0) {
            i11 |= oVar2.g(y4Var) ? 536870912 : 268435456;
        }
        if ((i10 & 6) == 0) {
            i12 = i10 | (oVar2.g(nVar) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= oVar2.g(kVar) ? 32 : 16;
        }
        if ((306783379 & i11) == 306783378 && (i12 & 19) == 18 && oVar2.E()) {
            oVar2.Q();
        } else {
            oVar2.S();
            if ((i4 & 1) != 0 && !oVar2.C()) {
                oVar2.Q();
            }
            oVar2.t();
            int i13 = i11 << 3;
            int i14 = i11 << 6;
            int i15 = (i13 & 3670016) | (i13 & 896) | (i11 & 14) | 12582912 | ((i11 >> 6) & 112) | ((i11 >> 3) & 7168) | (i14 & 57344) | (234881024 & i14) | (1879048192 & i14);
            int i16 = i11 >> 24;
            int i17 = (i16 & 112) | (i16 & 14) | 27648 | ((i12 << 6) & 896) | ((i12 << 12) & 458752);
            b(z2, oVar3, aVar3, z10, aVar4, d7.a((c7) oVar2.l(d7.f24060a), k0.n.f25317g), eVar, m0Var2, x4Var2, y4Var, nVar, c2.f23989a, f24175b, kVar, oVar2, i15, i17);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new e1(z2, aVar, aVar2, oVar, z8, eVar, m0Var, x4Var, y4Var, nVar, kVar, i4, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v35 */
    public static final void b(boolean z2, x0.o oVar, kg.a aVar, boolean z8, t0.a aVar2, a2.b0 b0Var, kg.e eVar, d1.m0 m0Var, x4 x4Var, y4 y4Var, u.n nVar, float f10, x.t0 t0Var, w.k kVar, l0.o oVar2, int i4, int i10) {
        int i11;
        int i12;
        int i13;
        long j;
        float f11;
        int i14;
        float f12;
        ?? r7;
        t.i iVar;
        oVar2.X(402951308);
        if ((i4 & 6) == 0) {
            i11 = (oVar2.h(z2) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar2.g(oVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i11 |= oVar2.i(aVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i11 |= oVar2.h(z8) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i11 |= oVar2.i(aVar2) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i11 |= oVar2.g(b0Var) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i11 |= oVar2.i(eVar) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i11 |= oVar2.i(null) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i11 |= oVar2.i(null) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i11 |= oVar2.g(m0Var) ? 536870912 : 268435456;
        }
        if ((i10 & 6) == 0) {
            i12 = i10 | (oVar2.g(x4Var) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= oVar2.g(y4Var) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= oVar2.g(nVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= oVar2.d(f10) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= oVar2.g(t0Var) ? 16384 : 8192;
        }
        if ((i10 & 196608) == 0) {
            i12 |= oVar2.g(kVar) ? 131072 : 65536;
        }
        int i15 = i11;
        if ((i15 & 306783379) == 306783378 && (i12 & 74899) == 74898 && oVar2.E()) {
            oVar2.Q();
        } else {
            x0.o oVarA = y1.l.a(oVar, false, r0.f24503c);
            int i16 = (i15 >> 9) & 14;
            x4Var.getClass();
            oVar2.W(-2126903408);
            if (z8) {
                i13 = i16;
                j = !z2 ? x4Var.f24717a : x4Var.f24725i;
            } else {
                i13 = i16;
                j = z2 ? x4Var.j : x4Var.f24721e;
            }
            l0.t0 t0VarR = l0.p.R(new d1.u(j), oVar2);
            oVar2.s(false);
            long j10 = ((d1.u) t0VarR.getValue()).f19351a;
            if (y4Var != null) {
                f11 = z8 ? y4Var.f24765a : y4Var.f24770f;
            } else {
                f11 = 0;
            }
            float f13 = f11;
            oVar2.W(1036687729);
            if (y4Var == null) {
                j10 = j10;
                r7 = 0;
                iVar = null;
                i14 = 48;
            } else {
                int i17 = i13 | ((i12 >> 12) & 112) | ((i12 << 3) & 896);
                oVar2.W(-1888175651);
                oVar2.W(664514136);
                oVar2.W(-699454716);
                Object objM = oVar2.M();
                i14 = 48;
                Object obj = l0.k.f26310a;
                if (objM == obj) {
                    objM = new v0.r();
                    oVar2.i0(objM);
                }
                v0.r rVar = (v0.r) objM;
                Object objH = com.google.android.recaptcha.internal.a.h(-699454638, oVar2, false);
                if (objH == obj) {
                    objH = l0.p.M(null, l0.o0.f26392e);
                    oVar2.i0(objH);
                }
                l0.t0 t0Var2 = (l0.t0) objH;
                oVar2.s(false);
                oVar2.W(-699454548);
                boolean z10 = true;
                boolean z11 = (((i17 & 112) ^ 48) > 32 && oVar2.g(kVar)) || (i17 & 48) == 32;
                Object objM2 = oVar2.M();
                if (z11 || objM2 == obj) {
                    objM2 = new p0(kVar, rVar, null, 2);
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                l0.p.h(kVar, (kg.e) objM2, oVar2);
                w.j jVar = (w.j) wf.m.u0(rVar);
                if (!z8) {
                    f12 = y4Var.f24770f;
                } else if (jVar instanceof w.m) {
                    f12 = y4Var.f24766b;
                } else if (jVar instanceof w.h) {
                    f12 = y4Var.f24768d;
                } else if (jVar instanceof w.d) {
                    f12 = y4Var.f24767c;
                } else {
                    f12 = jVar instanceof w.b ? y4Var.f24769e : y4Var.f24765a;
                }
                float f14 = f12;
                oVar2.W(-699452563);
                Object objM3 = oVar2.M();
                if (objM3 == obj) {
                    objM3 = new t.b(new m2.e(f14), t.d1.f32363c, null, 12);
                    oVar2.i0(objM3);
                }
                t.b bVar = (t.b) objM3;
                oVar2.s(false);
                m2.e eVar2 = new m2.e(f14);
                oVar2.W(-699452479);
                boolean zI = oVar2.i(bVar) | oVar2.d(f14);
                if ((((i17 & 14) ^ 6) <= 4 || !oVar2.h(z8)) && (i17 & 6) != 4) {
                    z10 = false;
                }
                boolean zI2 = zI | z10 | oVar2.i(jVar);
                Object objM4 = oVar2.M();
                if (zI2 || objM4 == obj) {
                    w0 w0Var = new w0(bVar, f14, z8, jVar, t0Var2, (ag.c) null);
                    oVar2.i0(w0Var);
                    objM4 = w0Var;
                }
                r7 = 0;
                oVar2.s(false);
                l0.p.h(eVar2, (kg.e) objM4, oVar2);
                iVar = bVar.f32329c;
                oVar2.s(false);
                oVar2.s(false);
            }
            oVar2.s(r7);
            float f15 = iVar != null ? ((m2.e) iVar.f32389b.getValue()).f28101a : (float) r7;
            long j11 = j10;
            t0.a aVarB = t0.f.b(oVar2, -577614814, new f1(x4Var, z8, z2, aVar2, b0Var, eVar, f10, t0Var));
            l0.e0 e0Var = k6.f24294a;
            oVar2.W(540296512);
            long jB = k1.b(j11, oVar2);
            l0.e0 e0Var2 = k6.f24294a;
            float f16 = ((m2.e) oVar2.l(e0Var2)).f28101a + f13;
            l0.p.c(new l0.h1[]{s1.f24544a.a(new d1.u(jB)), e0Var2.a(new m2.e(f16))}, t0.f.b(oVar2, -1164547968, new j6(oVarA, m0Var, j11, f16, nVar, z2, kVar, z8, aVar, f15, aVarB)), oVar2, i14);
            oVar2.s(false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new g1(z2, oVar, aVar, z8, aVar2, b0Var, eVar, m0Var, x4Var, y4Var, nVar, f10, t0Var, kVar, i4, i10);
        }
    }

    public static final void c(t0.a aVar, a2.b0 b0Var, long j, kg.e eVar, long j10, long j11, float f10, x.t0 t0Var, l0.o oVar, int i4) {
        t0.a aVar2;
        int i10;
        kg.e eVar2;
        long j12;
        long j13;
        x.t0 t0Var2;
        oVar.X(-782878228);
        if ((i4 & 6) == 0) {
            aVar2 = aVar;
            i10 = (oVar.i(aVar2) ? 4 : 2) | i4;
        } else {
            aVar2 = aVar;
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar.g(b0Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar.f(j) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            eVar2 = eVar;
            i10 |= oVar.i(eVar2) ? 2048 : 1024;
        } else {
            eVar2 = eVar;
        }
        if ((i4 & 24576) == 0) {
            i10 |= oVar.i(null) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i10 |= oVar.i(null) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            j12 = j10;
            i10 |= oVar.f(j12) ? 1048576 : 524288;
        } else {
            j12 = j10;
        }
        if ((12582912 & i4) == 0) {
            j13 = j11;
            i10 |= oVar.f(j13) ? 8388608 : 4194304;
        } else {
            j13 = j11;
        }
        if ((100663296 & i4) == 0) {
            i10 |= oVar.d(f10) ? 67108864 : 33554432;
        }
        if ((805306368 & i4) == 0) {
            t0Var2 = t0Var;
            i10 |= oVar.g(t0Var2) ? 536870912 : 268435456;
        } else {
            t0Var2 = t0Var;
        }
        if ((i10 & 306783379) == 306783378 && oVar.E()) {
            oVar.Q();
        } else {
            l0.p.c(new l0.h1[]{s1.f24544a.a(new d1.u(j)), a7.f23934a.a(b0Var)}, t0.f.b(oVar, 1748799148, new c1(f10, t0Var2, eVar2, j12, aVar2, j13)), oVar, 48);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d1(aVar, b0Var, j, eVar, j10, j11, f10, t0Var, i4);
        }
    }
}
