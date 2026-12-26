package lf;

import android.app.ActivityManager;
import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.th;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f26972a = th.F("Peaceful", "Easy", "Normal", "Hard");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f26973b = th.F("Survival", "Creative", "Adventure", "Spectator");

    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    public static final void a(String str, boolean z2, kg.c cVar, l0.o oVar, int i4) {
        String str2;
        String str3;
        Object objI;
        Object objI2;
        oVar.X(-102728255);
        int i10 = (oVar.i(cVar) ? 256 : 128) | (oVar.g(str) ? 4 : 2) | i4 | (oVar.h(z2) ? 32 : 16);
        if ((i10 & 147) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(1849434622);
            Object objM = oVar.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (objM == o0Var) {
                objM = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                oVar.i0(objM);
            }
            l0.t0 t0Var = (l0.t0) objM;
            oVar.s(false);
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI2 = context.getString(R.string.t_63c9d2eb55);
                } catch (Throwable th2) {
                    objI2 = cf.n5.i(th2);
                }
                if (objI2 instanceof vf.h) {
                    objI2 = null;
                }
                str2 = (String) objI2;
                if (str2 == null) {
                    str2 = "Automatic backup";
                }
            } else {
                str2 = "Automatic backup";
            }
            String str4 = str2;
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI = context2.getString(R.string.rd_backup_hint);
                } catch (Throwable th3) {
                    objI = cf.n5.i(th3);
                }
                str3 = (String) (objI instanceof vf.h ? null : objI);
                if (str3 == null) {
                    str3 = "Saved on this phone while the server runs";
                }
            } else {
                str3 = "Saved on this phone while the server runs";
            }
            oVar.W(-1633490746);
            boolean z8 = (i10 & 112) == 32;
            Object objM2 = oVar.M();
            if (z8 || objM2 == o0Var) {
                objM2 = new b5.d(2, t0Var, z2);
                oVar.i0(objM2);
            }
            oVar.s(false);
            of.l.i(str4, null, str3, (kg.a) objM2, false, t0.f.b(oVar, -1535037248, new bf.r2(12, (Object) str, (Object) cVar, t0Var)), oVar, 221184, 2);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new bf.z0(str, z2, cVar, i4, 9);
        }
    }

    public static final String b(String str) {
        Object objI;
        if (!kotlin.jvm.internal.m.a(str, "0")) {
            return qf.c.b(new Object[]{str}, R.string.rd_backup_every, "Every %1$s h");
        }
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.rd_backup_off);
            } catch (Throwable th2) {
                objI = cf.n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            String str2 = (String) objI;
            if (str2 != null) {
                return str2;
            }
        }
        return "Off";
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    public static final void c(final boolean z2, final kg.c onCheckedChange, boolean z8, x0.o oVar, l0.o oVar2, final int i4, final int i10) {
        int i11;
        boolean z10;
        int i12;
        x0.o oVar3;
        int i13;
        boolean z11;
        x0.o oVar4;
        final boolean z12;
        final x0.o oVar5;
        l0.i1 i1VarW;
        kotlin.jvm.internal.m.f(onCheckedChange, "onCheckedChange");
        oVar2.X(804612087);
        if ((i4 & 6) == 0) {
            i11 = (oVar2.h(z2) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar2.i(onCheckedChange) ? 32 : 16;
        }
        int i14 = i10 & 4;
        if (i14 == 0) {
            if ((i4 & 384) == 0) {
                z10 = z8;
                i11 |= oVar2.h(z10) ? 256 : 128;
            }
            i12 = i10 & 8;
            if (i12 != 0) {
                if ((i4 & 3072) == 0) {
                    oVar3 = oVar;
                    if (oVar2.g(oVar3)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i11 |= i13;
                }
                if ((i11 & 1171) == 1170 || !oVar2.E()) {
                    if (i14 != 0) {
                        z11 = true;
                    } else {
                        z11 = z10;
                    }
                    if (i12 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    int i15 = i11;
                    long j = of.k.f28731h;
                    long j10 = of.k.f28729f;
                    long j11 = of.k.f28744v;
                    long j12 = of.k.f28727d;
                    z12 = z11;
                    x0.o oVar6 = oVar4;
                    of.f0.n(z2, onCheckedChange, oVar6, z12, j0.t1.w(j, j10, j10, j11, j12, j12, oVar2, 65416), null, oVar2, (i15 & 126) | ((i15 >> 3) & 896) | (57344 & (i15 << 6)), 72);
                    oVar5 = oVar6;
                } else {
                    oVar2.Q();
                    z12 = z10;
                    oVar5 = oVar3;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new kg.e() { // from class: lf.a6
                        @Override // kg.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            g6.c(z2, onCheckedChange, z12, oVar5, (l0.o) obj, l0.p.X(i4 | 1), i10);
                            return vf.r.f34459a;
                        }
                    };
                }
            }
            i11 |= 3072;
            oVar3 = oVar;
            if ((i11 & 1171) == 1170) {
                if (i14 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i12 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                int i16 = i11;
                long j13 = of.k.f28731h;
                long j14 = of.k.f28729f;
                long j15 = of.k.f28744v;
                long j16 = of.k.f28727d;
                z12 = z11;
                x0.o oVar7 = oVar4;
                of.f0.n(z2, onCheckedChange, oVar7, z12, j0.t1.w(j13, j14, j14, j15, j16, j16, oVar2, 65416), null, oVar2, (i16 & 126) | ((i16 >> 3) & 896) | (57344 & (i16 << 6)), 72);
                oVar5 = oVar7;
            } else {
                if (i14 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i12 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                int i17 = i11;
                long j17 = of.k.f28731h;
                long j18 = of.k.f28729f;
                long j19 = of.k.f28744v;
                long j110 = of.k.f28727d;
                z12 = z11;
                x0.o oVar8 = oVar4;
                of.f0.n(z2, onCheckedChange, oVar8, z12, j0.t1.w(j17, j18, j18, j19, j110, j110, oVar2, 65416), null, oVar2, (i17 & 126) | ((i17 >> 3) & 896) | (57344 & (i17 << 6)), 72);
                oVar5 = oVar8;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: lf.a6
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        g6.c(z2, onCheckedChange, z12, oVar5, (l0.o) obj, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i11 |= 384;
        z10 = z8;
        i12 = i10 & 8;
        if (i12 != 0) {
            if ((i4 & 3072) == 0) {
                oVar3 = oVar;
                if (oVar2.g(oVar3)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i11 |= i13;
            }
            if ((i11 & 1171) == 1170) {
                if (i14 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i12 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                int i18 = i11;
                long j111 = of.k.f28731h;
                long j112 = of.k.f28729f;
                long j113 = of.k.f28744v;
                long j114 = of.k.f28727d;
                z12 = z11;
                x0.o oVar9 = oVar4;
                of.f0.n(z2, onCheckedChange, oVar9, z12, j0.t1.w(j111, j112, j112, j113, j114, j114, oVar2, 65416), null, oVar2, (i18 & 126) | ((i18 >> 3) & 896) | (57344 & (i18 << 6)), 72);
                oVar5 = oVar9;
            } else {
                if (i14 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i12 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                int i19 = i11;
                long j115 = of.k.f28731h;
                long j116 = of.k.f28729f;
                long j117 = of.k.f28744v;
                long j118 = of.k.f28727d;
                z12 = z11;
                x0.o oVar10 = oVar4;
                of.f0.n(z2, onCheckedChange, oVar10, z12, j0.t1.w(j115, j116, j116, j117, j118, j118, oVar2, 65416), null, oVar2, (i19 & 126) | ((i19 >> 3) & 896) | (57344 & (i19 << 6)), 72);
                oVar5 = oVar10;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: lf.a6
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        g6.c(z2, onCheckedChange, z12, oVar5, (l0.o) obj, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i11 |= 3072;
        oVar3 = oVar;
        if ((i11 & 1171) == 1170) {
            if (i14 != 0) {
                z11 = true;
            } else {
                z11 = z10;
            }
            if (i12 != 0) {
                oVar4 = x0.l.f35300a;
            } else {
                oVar4 = oVar3;
            }
            int i110 = i11;
            long j119 = of.k.f28731h;
            long j1110 = of.k.f28729f;
            long j1111 = of.k.f28744v;
            long j1112 = of.k.f28727d;
            z12 = z11;
            x0.o oVar11 = oVar4;
            of.f0.n(z2, onCheckedChange, oVar11, z12, j0.t1.w(j119, j1110, j1110, j1111, j1112, j1112, oVar2, 65416), null, oVar2, (i110 & 126) | ((i110 >> 3) & 896) | (57344 & (i110 << 6)), 72);
            oVar5 = oVar11;
        } else {
            if (i14 != 0) {
                z11 = true;
            } else {
                z11 = z10;
            }
            if (i12 != 0) {
                oVar4 = x0.l.f35300a;
            } else {
                oVar4 = oVar3;
            }
            int i111 = i11;
            long j1113 = of.k.f28731h;
            long j1114 = of.k.f28729f;
            long j1115 = of.k.f28744v;
            long j1116 = of.k.f28727d;
            z12 = z11;
            x0.o oVar12 = oVar4;
            of.f0.n(z2, onCheckedChange, oVar12, z12, j0.t1.w(j1113, j1114, j1114, j1115, j1116, j1116, oVar2, 65416), null, oVar2, (i111 & 126) | ((i111 >> 3) & 896) | (57344 & (i111 << 6)), 72);
            oVar5 = oVar12;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: lf.a6
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    g6.c(z2, onCheckedChange, z12, oVar5, (l0.o) obj, l0.p.X(i4 | 1), i10);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void d(int i4, String str, String str2, kg.c cVar, l0.o oVar, boolean z2) {
        oVar.X(-305675555);
        int i10 = i4 | (oVar.g(str) ? 4 : 2) | (oVar.i(cVar) ? 32 : 16) | (oVar.g(str2) ? 256 : 128) | (oVar.h(z2) ? 2048 : 1024);
        if ((i10 & 1171) == 1170 && oVar.E()) {
            oVar.Q();
        } else {
            d1.m0 m0VarA = of.h0.a(14);
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            j0.c4 c4Var = j0.c4.f23995a;
            long j = of.k.f28729f;
            long j10 = of.k.f28727d;
            long j11 = of.k.f28743u;
            long j12 = of.k.f28726c;
            j0.i4.a(str, cVar, fillElement, z2, null, t0.f.b(oVar, 739642743, new af.g0(str2, 29)), null, null, null, null, null, false, null, null, null, true, 0, 0, null, m0VarA, j0.c4.c(0L, 0L, 0L, j12, j12, j12, j, j10, j10, j, j11, oVar, 2122303375), oVar, (i10 & 14) | 1573248 | (i10 & 112) | (i10 & 7168), 12582912, 1966000);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new ff.j(str, cVar, str2, z2, i4);
        }
    }

    public static final void e(String str, boolean z2, kg.a aVar, l0.o oVar, int i4) {
        l0.o oVar2 = oVar;
        oVar2.X(1890793096);
        int i10 = i4 | (oVar2.g(str) ? 4 : 2) | (oVar2.h(z2) ? 32 : 16) | (oVar2.i(aVar) ? 256 : 128);
        if ((i10 & 147) == 146 && oVar2.E()) {
            oVar2.Q();
        } else {
            x0.o oVarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(androidx.compose.foundation.layout.c.f1153a, false, null, null, aVar, 7), 16, 14);
            x0.f fVar = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarK);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
            h1.f fVarK = z2 ? s5.r.k() : v6.a.h();
            long j = of.k.f28743u;
            of.f0.g(fVarK, null, null, j, oVar2, 3120, 4);
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(x0.l.f35300a, 10));
            a2.b0 b0Var = ((j0.c7) oVar2.l(j0.d7.f24060a)).f24019n;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            float f10 = 1.0f;
            if (1.0f > Float.MAX_VALUE) {
                f10 = Float.MAX_VALUE;
            }
            j0.a7.b(str, new LayoutWeightElement(f10, true), j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar, (i10 & 14) | 384, 0, 65528);
            oVar2 = oVar;
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new bf.z0(str, z2, aVar, i4, 8);
        }
    }

    public static final void f(String str, l0.o oVar, int i4) {
        l0.o oVar2 = oVar;
        oVar2.X(1311930816);
        int i10 = i4 | (oVar2.g(str) ? 4 : 2);
        if ((i10 & 3) == 2 && oVar2.E()) {
            oVar2.Q();
        } else {
            x0.f fVar = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            x0.l lVar = x0.l.f35300a;
            t0.a aVarH = q1.v0.h(lVar);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar);
            }
            aVarH.invoke(new l0.r1(oVar2), oVar2, 0);
            oVar2.W(2058660585);
            h1.f fVarL = f9.f.l();
            long j = of.k.A;
            of.f0.g(fVarL, null, androidx.compose.foundation.layout.c.l(lVar, 16), j, oVar2, 3504, 0);
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, 6));
            j0.a7.b(str, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar, (i10 & 14) | 384, 0, 65530);
            oVar2 = oVar;
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.g0(str, i4, 27);
        }
    }

    public static final void g(xe.g gVar, boolean z2, boolean z8, String str, kg.a aVar, kg.c onSave, kg.a onPlugins, t0.a aVar2, kg.e eVar, t0.a aVar3, t0.a aVar4, kg.a aVar5, l0.o oVar, int i4) throws Throwable {
        int i10;
        l0.o oVar2;
        kg.e eVar2;
        kg.a onDismiss = aVar;
        l0.o0 o0Var = l0.o0.f26392e;
        String str2 = gVar.f35954a;
        kotlin.jvm.internal.m.f(onDismiss, "onDismiss");
        kotlin.jvm.internal.m.f(onSave, "onSave");
        kotlin.jvm.internal.m.f(onPlugins, "onPlugins");
        oVar.X(-1852797955);
        int i11 = i4 | (oVar.g(gVar) ? 4 : 2) | (oVar.h(z2) ? 32 : 16) | (oVar.h(z8) ? 256 : 128) | (oVar.g(str) ? 2048 : 1024) | (oVar.i(onSave) ? 131072 : 65536) | (oVar.i(onPlugins) ? 1048576 : 524288) | 100663296;
        int i12 = (oVar.i(aVar5) ? ' ' : (char) 16) | 6;
        if ((i11 & 306783379) == 306783378 && (i12 & 19) == 18 && oVar.E()) {
            oVar.Q();
            eVar2 = eVar;
            oVar2 = oVar;
        } else {
            t0.a aVarB = t0.f.b(oVar, 896562813, new af.c1(gVar, 10));
            Context context = (Context) oVar.l(t1.n0.f32617b);
            xe.f fVar = xe.f.f35949a;
            int iD = xe.f.d(z2);
            oVar.W(1849434622);
            Object objM = oVar.M();
            l0.o0 o0Var2 = l0.k.f26310a;
            if (objM == o0Var2) {
                kotlin.jvm.internal.m.f(context, "context");
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                Object systemService = context.getSystemService("activity");
                kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                long j = memoryInfo.totalMem;
                boolean z10 = (1 <= j && j < 4026531840L) || Runtime.getRuntime().availableProcessors() < 6;
                qf.y yVarI = qf.t.i(context);
                objM = Boolean.valueOf(z10 || yVarI == qf.y.f31133b || yVarI == qf.y.f31132a);
                oVar.i0(objM);
            }
            boolean zBooleanValue = ((Boolean) objM).booleanValue();
            oVar.s(false);
            oVar.W(1849434622);
            Object objM2 = oVar.M();
            if (objM2 == o0Var2) {
                kotlin.jvm.internal.m.f(context, "context");
                i10 = 10;
                objM2 = Integer.valueOf(cf.l3.n(qf.t.k(context).f30783a, 2, 10));
                oVar.i0(objM2);
            } else {
                i10 = 10;
            }
            int iIntValue = ((Number) objM2).intValue();
            oVar.s(false);
            int i13 = z2 ? i10 : 5;
            int i14 = z2 ? 8 : 4;
            int iN = cf.l3.n(gVar.f35961h, 2, i13);
            int iN2 = cf.l3.n(gVar.f35962i, 2, Math.min(i14, iN));
            oVar.W(5004770);
            boolean zG = oVar.g(str2);
            Object objM3 = oVar.M();
            if (zG || objM3 == o0Var2) {
                objM3 = l0.p.M(gVar.f35955b, o0Var);
                oVar.i0(objM3);
            }
            l0.t0 t0Var = (l0.t0) objM3;
            oVar.s(false);
            oVar.W(5004770);
            boolean zG2 = oVar.g(str2);
            Object objM4 = oVar.M();
            if (zG2 || objM4 == o0Var2) {
                String value = gVar.f35965m;
                kotlin.jvm.internal.m.f(value, "value");
                objM4 = l0.p.M(sg.r.U(xe.f.e(value), (char) 167, '&'), o0Var);
                oVar.i0(objM4);
            }
            l0.t0 t0Var2 = (l0.t0) objM4;
            oVar.s(false);
            oVar.W(-1633490746);
            int i15 = i11 & 112;
            boolean zG3 = (i15 == 32) | oVar.g(str2);
            Object objM5 = oVar.M();
            if (zG3 || objM5 == o0Var2) {
                objM5 = l0.p.J(cf.l3.n(gVar.j, 1, iD));
                oVar.i0(objM5);
            }
            l0.w0 w0Var = (l0.w0) objM5;
            oVar.s(false);
            oVar.W(-1633490746);
            boolean zG4 = oVar.g(str2) | (i15 == 32);
            Object objM6 = oVar.M();
            if (zG4 || objM6 == o0Var2) {
                objM6 = l0.p.J(iN);
                oVar.i0(objM6);
            }
            l0.w0 w0Var2 = (l0.w0) objM6;
            oVar.s(false);
            oVar.W(-1633490746);
            boolean zG5 = oVar.g(str2) | (i15 == 32);
            Object objM7 = oVar.M();
            if (zG5 || objM7 == o0Var2) {
                objM7 = l0.p.J(iN2);
                oVar.i0(objM7);
            }
            l0.w0 w0Var3 = (l0.w0) objM7;
            oVar.s(false);
            oVar.W(5004770);
            boolean zG6 = oVar.g(str2);
            Object objM8 = oVar.M();
            if (zG6 || objM8 == o0Var2) {
                objM8 = l0.p.M(Boolean.valueOf(gVar.f35966n), o0Var);
                oVar.i0(objM8);
            }
            l0.t0 t0Var3 = (l0.t0) objM8;
            oVar.s(false);
            oVar.W(5004770);
            boolean zG7 = oVar.g(str2);
            Object objM9 = oVar.M();
            if (zG7 || objM9 == o0Var2) {
                String string = gVar.f35964l;
                if (string.length() > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    String strValueOf = String.valueOf(string.charAt(0));
                    kotlin.jvm.internal.m.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                    String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                    kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
                    sb2.append((Object) upperCase);
                    String strSubstring = string.substring(1);
                    kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
                    sb2.append(strSubstring);
                    string = sb2.toString();
                }
                objM9 = l0.p.M(string, o0Var);
                oVar.i0(objM9);
            } else {
                context = context;
            }
            l0.t0 t0Var4 = (l0.t0) objM9;
            oVar.s(false);
            oVar.W(5004770);
            boolean zG8 = oVar.g(str2);
            Object objM10 = oVar.M();
            if (zG8 || objM10 == o0Var2) {
                String string2 = gVar.f35963k;
                if (string2.length() > 0) {
                    StringBuilder sb3 = new StringBuilder();
                    String strValueOf2 = String.valueOf(string2.charAt(0));
                    kotlin.jvm.internal.m.d(strValueOf2, "null cannot be cast to non-null type java.lang.String");
                    String upperCase2 = strValueOf2.toUpperCase(Locale.ROOT);
                    kotlin.jvm.internal.m.e(upperCase2, "toUpperCase(...)");
                    sb3.append((Object) upperCase2);
                    String strSubstring2 = string2.substring(1);
                    kotlin.jvm.internal.m.e(strSubstring2, "substring(...)");
                    sb3.append(strSubstring2);
                    string2 = sb3.toString();
                }
                objM10 = l0.p.M(string2, o0Var);
                oVar.i0(objM10);
            }
            l0.t0 t0Var5 = (l0.t0) objM10;
            oVar.s(false);
            oVar.W(5004770);
            boolean zG9 = oVar.g(str2);
            Object objM11 = oVar.M();
            if (zG9 || objM11 == o0Var2) {
                objM11 = l0.p.M(Boolean.valueOf(gVar.f35969q), o0Var);
                oVar.i0(objM11);
            }
            l0.t0 t0Var6 = (l0.t0) objM11;
            oVar.s(false);
            oVar.W(5004770);
            boolean zG10 = oVar.g(str2);
            Object objM12 = oVar.M();
            if (zG10 || objM12 == o0Var2) {
                objM12 = l0.p.M(String.valueOf(gVar.f35970r), o0Var);
                oVar.i0(objM12);
            }
            l0.t0 t0Var7 = (l0.t0) objM12;
            oVar.s(false);
            oVar.W(5004770);
            boolean zG11 = oVar.g(str2);
            Object objM13 = oVar.M();
            if (zG11 || objM13 == o0Var2) {
                objM13 = l0.p.M(Boolean.FALSE, o0Var);
                oVar.i0(objM13);
            }
            l0.t0 t0Var8 = (l0.t0) objM13;
            oVar.s(false);
            oVar.W(5004770);
            boolean zG12 = oVar.g(str2);
            Object objM14 = oVar.M();
            if (zG12 || objM14 == o0Var2) {
                objM14 = l0.p.M(Boolean.FALSE, o0Var);
                oVar.i0(objM14);
            }
            l0.t0 t0Var9 = (l0.t0) objM14;
            oVar.s(false);
            Boolean boolValueOf = Boolean.valueOf(z2);
            Float fValueOf = Float.valueOf(w0Var2.h());
            oVar.W(-1746271574);
            boolean zG13 = oVar.g(w0Var3) | oVar.e(i14) | oVar.g(w0Var2);
            Object objM15 = oVar.M();
            if (zG13 || objM15 == o0Var2) {
                objM15 = new e5.a(i14, w0Var3, w0Var2, (ag.c) null);
                oVar.i0(objM15);
            }
            oVar.s(false);
            l0.p.g(boolValueOf, fValueOf, (kg.e) objM15, oVar);
            u5 u5Var = new u5(aVar, gVar, z8, aVar4, str, t0Var, t0Var2, z2, context, t0Var4, t0Var5, aVar5, t0Var6, zBooleanValue, iD, w0Var, aVarB, aVar3, t0Var8, iIntValue, w0Var2, w0Var3, t0Var7, onPlugins, aVar2, t0Var9, t0Var3, onSave, i13, i14, 0);
            onDismiss = aVar;
            oVar2 = oVar;
            qf.a1.b(onDismiss, t0.f.b(oVar2, -1212417259, u5Var), oVar2, 54);
            eVar2 = aVarB;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new ef.m1(gVar, z2, z8, str, onDismiss, onSave, onPlugins, aVar2, eVar2, aVar3, aVar4, aVar5, i4);
        }
    }

    public static final void h(t0.a aVar, l0.o oVar, int i4) {
        oVar.X(1413434331);
        if ((i4 & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            x0.o oVarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.f1153a, 16, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
            oVar.W(-483455358);
            q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar);
            oVar.W(-1323940314);
            int i10 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarL);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar);
            l0.p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                l.c.r(i10, oVar, i10, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
            aVar.invoke(x.t.f35249a, oVar, 54);
            oVar.s(false);
            com.google.android.recaptcha.internal.a.t(oVar, true, false, false);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new n4(aVar, i4, 1);
        }
    }

    public static final void i(String str, l0.o oVar, int i4) {
        oVar.X(1623747026);
        int i10 = i4 | (oVar.g(str) ? 4 : 2);
        if ((i10 & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            float f10 = 16;
            j0.a7.b(str, androidx.compose.foundation.layout.a.m(x0.l.f35300a, f10, 10, f10, 6), of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24017l, oVar, (i10 & 14) | 384, 0, 65528);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.g0(str, i4, 28);
        }
    }

    public static final void j(h1.f fVar, String str, boolean z2, kg.a aVar, l0.o oVar, int i4) {
        oVar.X(1257989019);
        int i10 = i4 | (oVar.g(fVar) ? 4 : 2) | (oVar.g(str) ? 32 : 16) | (oVar.h(z2) ? 256 : 128) | (oVar.i(aVar) ? 2048 : 1024);
        if ((i10 & 1171) == 1170 && oVar.E()) {
            oVar.Q();
        } else {
            x0.o oVarF = androidx.compose.foundation.a.f(androidx.compose.foundation.a.b(androidx.room.p0.d(androidx.compose.foundation.layout.c.l(x0.l.f35300a, 40), of.h0.a(10)), of.k.f28726c, d1.h0.f19312a), z2, null, null, aVar, 6);
            oVar.W(5004770);
            boolean z8 = (i10 & 112) == 32;
            Object objM = oVar.M();
            if (z8 || objM == l0.k.f26310a) {
                objM = new af.p2(str, 17);
                oVar.i0(objM);
            }
            oVar.s(false);
            x0.o oVarA = y1.l.a(oVarF, false, (kg.c) objM);
            x0.g gVar = x0.b.f35287d;
            oVar.W(733328855);
            q1.h0 h0VarC = x.n.c(gVar, false, oVar);
            oVar.W(-1323940314);
            int i11 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarA);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarC, s1.j.f31847f, oVar);
            l0.p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar, i11, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
            of.f0.g(fVar, null, null, z2 ? of.k.f28742t : of.k.f28744v, oVar, (i10 & 14) | 48, 4);
            l.c.w(oVar, false, true, false, false);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new q3(fVar, str, z2, aVar, i4, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a3  */
    public static final void k(int i4, int i10, boolean z2, kg.c cVar, l0.o oVar, int i11) {
        String str;
        String str2;
        Object objI;
        Object objI2;
        kg.c cVar2 = cVar;
        l0.o oVar2 = oVar;
        l0.o0 o0Var = l0.k.f26310a;
        oVar2.X(1703289829);
        int i12 = (oVar2.i(cVar2) ? 16384 : 8192) | i11 | (oVar2.e(i4) ? 4 : 2) | (oVar2.e(i10) ? 256 : 128) | (oVar2.h(z2) ? 2048 : 1024);
        if ((i12 & 9363) == 9362 && oVar2.E()) {
            oVar2.Q();
        } else {
            x0.f fVar = x0.b.F;
            oVar2.W(693286680);
            x0.l lVar = x0.l.f35300a;
            q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar2);
            oVar2.W(-1323940314);
            int i13 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(lVar);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i13))) {
                l.c.r(i13, oVar2, i13, hVar);
            }
            aVarH.invoke(new l0.r1(oVar2), oVar2, 0);
            oVar2.W(2058660585);
            h1.f fVarG = kb.a2.g();
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI2 = context.getString(R.string.rd_less);
                } catch (Throwable th2) {
                    objI2 = cf.n5.i(th2);
                }
                if (objI2 instanceof vf.h) {
                    objI2 = null;
                }
                str = (String) objI2;
                if (str == null) {
                    str = "Fewer";
                }
            } else {
                str = "Fewer";
            }
            boolean z8 = true;
            if (!z2 || i4 <= 1) {
                z8 = false;
            }
            oVar2.W(-1633490746);
            int i14 = i12 & 57344;
            int i15 = i12 & 14;
            boolean z10 = (i14 == 16384) | (i15 == 4 ? z8 : false);
            Object objM = oVar2.M();
            if (z10 || objM == o0Var) {
                objM = new n(cVar2, i4, 4);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            j(fVarG, str, z8, (kg.a) objM, oVar2, 0);
            j0.a7.b(String.valueOf(i4), androidx.compose.foundation.layout.c.o(lVar, 36), of.k.f28742t, 0L, null, null, 0L, new l2.i(3), 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24014h, oVar, 432, 0, 65016);
            oVar2 = oVar;
            h1.f fVarF = androidx.datastore.preferences.protobuf.l1.f();
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI = context2.getString(R.string.rd_more);
                } catch (Throwable th3) {
                    objI = cf.n5.i(th3);
                }
                str2 = (String) (objI instanceof vf.h ? null : objI);
                if (str2 == null) {
                    str2 = "More";
                }
            } else {
                str2 = "More";
            }
            String str3 = str2;
            boolean z11 = z2 && i4 < i10;
            oVar2.W(-1633490746);
            boolean z12 = (i15 == 4) | (i14 == 16384);
            Object objM2 = oVar2.M();
            if (z12 || objM2 == o0Var) {
                cVar2 = cVar;
                objM2 = new n(cVar2, i4, 5);
                oVar2.i0(objM2);
            } else {
                cVar2 = cVar;
            }
            oVar2.s(false);
            j(fVarF, str3, z11, (kg.a) objM2, oVar2, 0);
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new b6(i4, i10, z2, cVar2, i11);
        }
    }
}
