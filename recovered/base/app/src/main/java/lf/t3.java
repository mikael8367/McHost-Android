package lf;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.rc;
import cf.wd;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f27547a = d1.h0.d(4284131824L);

    public static final void a(x0.o oVar, l0.o oVar2, int i4) {
        oVar2.X(377343319);
        if (((i4 | 6) & 3) == 2 && oVar2.E()) {
            oVar2.Q();
        } else {
            long jC = d1.u.c(0.08f, f27547a);
            d1.m0 m0VarA = of.h0.a(10);
            t0.a aVar = q.Z0;
            x0.l lVar = x0.l.f35300a;
            j0.k6.a(lVar, m0VarA, jC, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, aVar, oVar2, 12583302, 120);
            oVar = lVar;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new gf.z2(i4, 2, oVar);
        }
    }

    public static final void b(wd compatibility, x0.o oVar, String str, String str2, l0.o oVar2, int i4, int i10) {
        int i11;
        String str3;
        int i12;
        String str4;
        int i13;
        long jC;
        x0.o oVar3;
        String str5;
        kotlin.jvm.internal.m.f(compatibility, "compatibility");
        oVar2.X(2143082405);
        if ((i4 & 6) == 0) {
            i11 = i4 | (oVar2.e(compatibility.ordinal()) ? 4 : 2);
        } else {
            i11 = i4;
        }
        int i14 = i11 | 48;
        int i15 = i10 & 4;
        if (i15 != 0) {
            i12 = i11 | 432;
            str3 = str;
        } else {
            str3 = str;
            i12 = i14 | (oVar2.g(str3) ? 256 : 128);
        }
        int i16 = i10 & 8;
        if (i16 != 0) {
            i13 = i12 | 3072;
            str4 = str2;
        } else {
            str4 = str2;
            i13 = i12 | (oVar2.g(str4) ? 2048 : 1024);
        }
        if ((i13 & 1171) == 1170 && oVar2.E()) {
            oVar2.Q();
            oVar3 = oVar;
            str5 = str4;
        } else {
            if (i15 != 0) {
                str3 = null;
            }
            final String str6 = i16 != 0 ? null : str4;
            final boolean z2 = compatibility == wd.f5198a;
            final boolean z8 = z2 || compatibility == wd.f5199b;
            final String str7 = compatibility == wd.f5200c ? str3 : null;
            if (z8) {
                jC = of.k.f28729f;
            } else {
                jC = str7 != null ? d1.u.c(0.75f, of.k.f28729f) : of.k.f28743u;
            }
            final long j = jC;
            long jC2 = d1.u.c(0.08f, j);
            d1.m0 m0VarA = of.h0.a(10);
            String str8 = str6;
            t0.a aVarB = t0.f.b(oVar2, 912842368, new kg.e() { // from class: lf.r3
                /* JADX WARN: Code duplicated, block: B:33:0x00cc  */
                /* JADX WARN: Code duplicated, block: B:55:0x0241  */
                /* JADX WARN: Code duplicated, block: B:72:0x0274 A[PHI: r24
                  0x0274: PHI (r24v8 java.lang.String) = (r24v2 java.lang.String), (r24v5 java.lang.String), (r24v10 java.lang.String) binds: [B:106:0x02c9, B:89:0x0298, B:70:0x0271] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    String str9;
                    Object objI;
                    String str10;
                    Object objI2;
                    String str11;
                    Object objI3;
                    Object objI4;
                    String str12;
                    Object objI5;
                    boolean z10 = z8;
                    String str13 = str7;
                    long j10 = j;
                    boolean z11 = z2;
                    String strB = str6;
                    l0.o oVar4 = (l0.o) obj;
                    if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                        oVar4.Q();
                    } else {
                        x0.l lVar = x0.l.f35300a;
                        x0.o oVarK = androidx.compose.foundation.layout.a.k(lVar, 8, 5);
                        x0.f fVar = x0.b.F;
                        x.d dVar = x.i.f35174a;
                        x.f fVar2 = new x.f(6);
                        oVar4.W(693286680);
                        q1.h0 h0VarA = x.a1.a(fVar2, fVar, oVar4);
                        oVar4.W(-1323940314);
                        int i17 = oVar4.P;
                        l0.e1 e1VarO = oVar4.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar = s1.j.f31843b;
                        t0.a aVarH = q1.v0.h(oVarK);
                        oVar4.Z();
                        if (oVar4.O) {
                            oVar4.n(iVar);
                        } else {
                            oVar4.l0();
                        }
                        l0.p.V(h0VarA, s1.j.f31847f, oVar4);
                        l0.p.V(e1VarO, s1.j.f31846e, oVar4);
                        s1.h hVar = s1.j.f31848g;
                        if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i17))) {
                            l.c.r(i17, oVar4, i17, hVar);
                        }
                        l.c.s(0, aVarH, new l0.r1(oVar4), oVar4, 2058660585);
                        if (z10) {
                            oVar4.W(-1402210699);
                            g1.b bVarJ = a.a.j(R.drawable.mchost_logo, oVar4);
                            Context context = qf.c.f30553c;
                            if (context != null) {
                                try {
                                    objI5 = context.getString(R.string.t_cfcd53c0b3);
                                } catch (Throwable th2) {
                                    objI5 = cf.n5.i(th2);
                                }
                                if (objI5 instanceof vf.h) {
                                    objI5 = null;
                                }
                                str12 = (String) objI5;
                                if (str12 == null) {
                                    str12 = "McHost compatibility mark";
                                }
                            } else {
                                str12 = "McHost compatibility mark";
                            }
                            f9.f.b(bVarJ, str12, androidx.compose.foundation.layout.c.l(lVar, 18), null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar4, 384, 120);
                            oVar4.s(false);
                        } else if (str13 != null) {
                            oVar4.W(-518672738);
                            of.f0.g(rc.n(), null, androidx.compose.foundation.layout.c.l(lVar, 18), j10, oVar4, 432, 0);
                            oVar4.s(false);
                        } else {
                            oVar4.W(-518580172);
                            h1.f fVarB = cf.x5.f5244c;
                            if (fVarB == null) {
                                h1.e eVar = new h1.e("Filled.HelpOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i18 = h1.i0.f23008a;
                                d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                                h1.g gVar = new h1.g(0);
                                gVar.j(11.0f, 18.0f);
                                gVar.g(2.0f);
                                gVar.o(-2.0f);
                                gVar.g(-2.0f);
                                gVar.o(2.0f);
                                gVar.c();
                                gVar.j(12.0f, 2.0f);
                                gVar.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                gVar.l(4.48f, 10.0f, 10.0f, 10.0f);
                                gVar.l(10.0f, -4.48f, 10.0f, -10.0f);
                                gVar.k(17.52f, 2.0f, 12.0f, 2.0f);
                                gVar.c();
                                gVar.j(12.0f, 20.0f);
                                gVar.e(-4.41f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -8.0f, -3.59f, -8.0f, -8.0f);
                                gVar.l(3.59f, -8.0f, 8.0f, -8.0f);
                                gVar.l(8.0f, 3.59f, 8.0f, 8.0f);
                                gVar.l(-3.59f, 8.0f, -8.0f, 8.0f);
                                gVar.c();
                                gVar.j(12.0f, 6.0f);
                                gVar.e(-2.21f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -4.0f, 1.79f, -4.0f, 4.0f);
                                gVar.g(2.0f);
                                gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
                                gVar.l(2.0f, 0.9f, 2.0f, 2.0f);
                                gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -3.0f, 1.75f, -3.0f, 5.0f);
                                gVar.g(2.0f);
                                gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.25f, 3.0f, -2.5f, 3.0f, -5.0f);
                                gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
                                gVar.c();
                                h1.e.a(eVar, gVar.f22978a, o0Var);
                                fVarB = eVar.b();
                                cf.x5.f5244c = fVarB;
                            }
                            h1.f fVar3 = fVarB;
                            Context context2 = qf.c.f30553c;
                            if (context2 != null) {
                                try {
                                    objI = context2.getString(R.string.t_9e3a83876d);
                                } catch (Throwable th3) {
                                    objI = cf.n5.i(th3);
                                }
                                if (objI instanceof vf.h) {
                                    objI = null;
                                }
                                str9 = (String) objI;
                                if (str9 == null) {
                                    str9 = "Not tested yet";
                                }
                            } else {
                                str9 = "Not tested yet";
                            }
                            of.f0.g(fVar3, str9, androidx.compose.foundation.layout.c.l(lVar, 18), j10, oVar4, 384, 0);
                            oVar4.s(false);
                        }
                        if (z11) {
                            Context context3 = qf.c.f30553c;
                            if (context3 != null) {
                                try {
                                    objI4 = context3.getString(R.string.t_57dca81b62);
                                } catch (Throwable th4) {
                                    objI4 = cf.n5.i(th4);
                                }
                                str11 = (String) (objI4 instanceof vf.h ? null : objI4);
                                if (str11 != null) {
                                    strB = str11;
                                }
                            }
                            str10 = "McHost Supported";
                            strB = str10;
                        } else if (z10) {
                            Context context4 = qf.c.f30553c;
                            if (context4 != null) {
                                try {
                                    objI3 = context4.getString(R.string.t_73e120a392);
                                } catch (Throwable th5) {
                                    objI3 = cf.n5.i(th5);
                                }
                                str11 = (String) (objI3 instanceof vf.h ? null : objI3);
                                if (str11 != null) {
                                    strB = str11;
                                }
                            }
                            str10 = "McHost Compatible";
                            strB = str10;
                        } else if (str13 != null) {
                            strB = qf.c.b(new Object[]{str13}, R.string.plugin_worked_on, "Worked on %1$s · McHost is checking");
                        } else if (strB == null) {
                            Context context5 = qf.c.f30553c;
                            if (context5 != null) {
                                try {
                                    objI2 = context5.getString(R.string.t_69da630c39);
                                } catch (Throwable th6) {
                                    objI2 = cf.n5.i(th6);
                                }
                                str11 = (String) (objI2 instanceof vf.h ? null : objI2);
                                if (str11 != null) {
                                    strB = str11;
                                }
                            }
                            str10 = "Not tested by McHost yet";
                            strB = str10;
                        }
                        String str14 = strB;
                        a2.b0 b0Var = ((j0.c7) oVar4.l(j0.d7.f24060a)).f24020o;
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
                        }
                        j0.a7.b(str14, new LayoutWeightElement(1.0f, false), j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar4, 0, 0, 65528);
                        l.c.w(oVar4, false, true, false, false);
                    }
                    return vf.r.f34459a;
                }
            });
            oVar3 = x0.l.f35300a;
            j0.k6.a(oVar3, m0VarA, jC2, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, aVarB, oVar2, 12582918, 120);
            str5 = str8;
        }
        String str9 = str3;
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new s3(compatibility, oVar3, str9, str5, i4, i10);
        }
    }
}
