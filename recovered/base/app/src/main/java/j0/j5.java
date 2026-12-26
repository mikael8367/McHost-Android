package j0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j5 f24259a = new j5();

    public static h5 b(l0.o oVar) throws Throwable {
        oVar.W(1376295968);
        h5 h5VarC = c((i1) oVar.l(k1.f24278a));
        oVar.s(false);
        return h5VarC;
    }

    public static h5 c(i1 i1Var) {
        h5 h5Var = i1Var.W;
        if (h5Var != null) {
            return h5Var;
        }
        long jC = k1.c(i1Var, k0.x.f25402f);
        long jC2 = k1.c(i1Var, 26);
        long jC3 = d1.u.c(0.38f, k1.c(i1Var, k0.x.f25404h));
        long jC4 = k1.c(i1Var, k0.x.f25403g);
        long jC5 = d1.u.c(0.38f, k1.c(i1Var, k0.x.j));
        long jL = d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), i1Var.f24215p);
        long jC6 = d1.u.c(0.38f, k1.c(i1Var, 18));
        int i4 = k0.x.f25405i;
        h5 h5Var2 = new h5(jC, jC2, jC3, jC4, jC5, jL, jC6, d1.u.c(0.38f, k1.c(i1Var, i4)), d1.u.c(0.12f, k1.c(i1Var, k0.x.f25401e)), d1.u.c(0.38f, k1.c(i1Var, i4)));
        i1Var.W = h5Var2;
        return h5Var2;
    }

    public static x.u0 d() {
        float f10 = u6.f24628b;
        return new x.u0(f10, u6.f24630d, f10, 0);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0141  */
    /* JADX WARN: Code duplicated, block: B:74:0x016e  */
    public void a(n2 n2Var, long j, long j10, t6 t6Var, boolean z2, t0.a aVar, l0.o oVar, int i4) throws Throwable {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        s.c cVar = s.c.f31691d;
        oVar.X(-995111872);
        int i10 = i4 | (oVar.g(n2Var) ? 4 : 2) | (oVar.f(j) ? 32 : 16) | (oVar.f(j10) ? 256 : 128) | (oVar.i(t6Var) ? 2048 : 1024) | (oVar.h(z2) ? 16384 : 8192);
        if ((74899 & i10) == 74898 && oVar.E()) {
            oVar.Q();
        } else {
            t.y0 y0VarR = t.c.r(n2Var, "TextFieldInputState", oVar, (i10 & 14) | 48);
            l0.a1 a1Var = y0VarR.f32481c;
            oVar.W(-1338768149);
            t.c1 c1Var = t.d1.f32361a;
            oVar.W(-142660079);
            n2 n2Var2 = (n2) y0VarR.b();
            oVar.W(240378898);
            int iOrdinal = n2Var2.ordinal();
            float f15 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            if (iOrdinal == 0) {
                f10 = 1.0f;
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new bb.m(false);
                }
                f10 = 1.0f;
            } else {
                f10 = 0.0f;
            }
            oVar.s(false);
            Float fValueOf = Float.valueOf(f10);
            n2 n2Var3 = (n2) a1Var.getValue();
            oVar.W(240378898);
            int iOrdinal2 = n2Var3.ordinal();
            if (iOrdinal2 == 0) {
                f11 = 1.0f;
            } else if (iOrdinal2 != 1) {
                if (iOrdinal2 != 2) {
                    throw new bb.m(false);
                }
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            oVar.s(false);
            Float fValueOf2 = Float.valueOf(f11);
            y0VarR.c();
            oVar.W(-4765522);
            t.b1 b1VarP = t.c.p(150, 0, null, 6);
            oVar.s(false);
            t.w0 w0VarJ = t.c.j(y0VarR, fValueOf, fValueOf2, b1VarP, c1Var, oVar);
            oVar.s(false);
            oVar.s(false);
            m1 m1Var = m1.f24352e;
            oVar.W(-1338768149);
            oVar.W(-142660079);
            n2 n2Var4 = (n2) y0VarR.b();
            oVar.W(2067512179);
            int iOrdinal3 = n2Var4.ordinal();
            if (iOrdinal3 == 0) {
                f12 = 1.0f;
            } else {
                if (iOrdinal3 != 1) {
                    if (iOrdinal3 != 2) {
                        throw new bb.m(false);
                    }
                } else if (!z2) {
                    f12 = 1.0f;
                }
                f12 = 0.0f;
            }
            oVar.s(false);
            Float fValueOf3 = Float.valueOf(f12);
            n2 n2Var5 = (n2) a1Var.getValue();
            oVar.W(2067512179);
            int iOrdinal4 = n2Var5.ordinal();
            if (iOrdinal4 == 0) {
                f13 = 1.0f;
            } else {
                if (iOrdinal4 != 1) {
                    if (iOrdinal4 != 2) {
                        throw new bb.m(false);
                    }
                } else if (!z2) {
                    f13 = 1.0f;
                }
                f13 = 0.0f;
            }
            oVar.s(false);
            t.w0 w0VarJ2 = t.c.j(y0VarR, fValueOf3, Float.valueOf(f13), (t.w) m1Var.invoke(y0VarR.c(), oVar, 0), c1Var, oVar);
            oVar.s(false);
            oVar.s(false);
            oVar.W(-1338768149);
            oVar.W(-142660079);
            n2 n2Var6 = (n2) y0VarR.b();
            oVar.W(5829913);
            int iOrdinal5 = n2Var6.ordinal();
            if (iOrdinal5 == 0) {
                f14 = 1.0f;
            } else {
                if (iOrdinal5 != 1) {
                    if (iOrdinal5 != 2) {
                        throw new bb.m(false);
                    }
                } else if (z2) {
                    f14 = 0.0f;
                }
                f14 = 1.0f;
            }
            oVar.s(false);
            Float fValueOf4 = Float.valueOf(f14);
            n2 n2Var7 = (n2) a1Var.getValue();
            oVar.W(5829913);
            int iOrdinal6 = n2Var7.ordinal();
            if (iOrdinal6 == 0) {
                f15 = 1.0f;
            } else {
                if (iOrdinal6 != 1) {
                    if (iOrdinal6 != 2) {
                        throw new bb.m(false);
                    }
                } else if (!z2) {
                }
                f15 = 1.0f;
            }
            oVar.s(false);
            Float fValueOf5 = Float.valueOf(f15);
            y0VarR.c();
            oVar.W(1189967029);
            t.b1 b1VarP2 = t.c.p(150, 0, null, 6);
            oVar.s(false);
            t.w0 w0VarJ3 = t.c.j(y0VarR, fValueOf4, fValueOf5, b1VarP2, c1Var, oVar);
            oVar.s(false);
            oVar.s(false);
            oVar.W(-1939694975);
            n2 n2Var8 = (n2) a1Var.getValue();
            oVar.W(-1468066062);
            int[] iArr = w6.f24694a;
            long j11 = iArr[n2Var8.ordinal()] == 1 ? j : j10;
            oVar.s(false);
            e1.c cVarG = d1.u.g(j11);
            oVar.W(1157296644);
            boolean zG = oVar.g(cVarG);
            Object objM = oVar.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (zG || objM == o0Var) {
                t.c1 c1Var2 = new t.c1(cVar, new b0.d(cVarG, 21));
                oVar.i0(c1Var2);
                objM = c1Var2;
            }
            oVar.s(false);
            t.c1 c1Var3 = (t.c1) objM;
            oVar.W(-142660079);
            n2 n2Var9 = (n2) y0VarR.b();
            oVar.W(-1468066062);
            long j12 = iArr[n2Var9.ordinal()] == 1 ? j : j10;
            oVar.s(false);
            d1.u uVar = new d1.u(j12);
            n2 n2Var10 = (n2) a1Var.getValue();
            oVar.W(-1468066062);
            long j13 = iArr[n2Var10.ordinal()] == 1 ? j : j10;
            oVar.s(false);
            d1.u uVar2 = new d1.u(j13);
            y0VarR.c();
            oVar.W(2041936647);
            t.b1 b1VarP3 = t.c.p(150, 0, null, 6);
            oVar.s(false);
            t.w0 w0VarJ4 = t.c.j(y0VarR, uVar, uVar2, b1VarP3, c1Var3, oVar);
            oVar.s(false);
            oVar.s(false);
            int i11 = (i10 & 7168) | 384;
            oVar.W(-1939694975);
            e1.c cVarG2 = d1.u.g(((d1.u) t6Var.invoke(a1Var.getValue(), oVar, Integer.valueOf((i11 >> 6) & 112))).f19351a);
            oVar.W(1157296644);
            boolean zG2 = oVar.g(cVarG2);
            Object objM2 = oVar.M();
            if (zG2 || objM2 == o0Var) {
                objM2 = new t.c1(cVar, new b0.d(cVarG2, 21));
                oVar.i0(objM2);
            }
            oVar.s(false);
            t.c1 c1Var4 = (t.c1) objM2;
            oVar.W(-142660079);
            int i12 = ((((i11 << 3) & 57344) | 3136) >> 9) & 112;
            Object objInvoke = t6Var.invoke(y0VarR.b(), oVar, Integer.valueOf(i12));
            Object objInvoke2 = t6Var.invoke(a1Var.getValue(), oVar, Integer.valueOf(i12));
            y0VarR.c();
            oVar.W(766065458);
            t.b1 b1VarP4 = t.c.p(150, 0, null, 6);
            oVar.s(false);
            t.w0 w0VarJ5 = t.c.j(y0VarR, objInvoke, objInvoke2, b1VarP4, c1Var4, oVar);
            oVar.s(false);
            oVar.s(false);
            aVar.g(Float.valueOf(((Number) w0VarJ.D.getValue()).floatValue()), new d1.u(((d1.u) w0VarJ4.D.getValue()).f19351a), new d1.u(((d1.u) w0VarJ5.D.getValue()).f19351a), Float.valueOf(((Number) w0VarJ2.D.getValue()).floatValue()), Float.valueOf(((Number) w0VarJ3.D.getValue()).floatValue()), oVar, 196608);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new v6(this, n2Var, j, j10, t6Var, z2, aVar, i4);
        }
    }
}
