package lf;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.PowerManager;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.ge;
import cf.jk;
import cf.ke;
import cf.le;
import cf.nh;
import cf.nj;
import cf.pd;
import cf.pf;
import cf.pj;
import cf.rc;
import cf.sj;
import cf.wa;
import cf.xd;
import cf.yd;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x6 {
    /* JADX WARN: Code duplicated, block: B:41:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:75:0x017d  */
    public static final void A(String serverId, l0.o oVar, int i4) throws Throwable {
        String str;
        String str2;
        Object objI;
        Object objI2;
        l0.o0 o0Var = l0.o0.f26392e;
        Object obj = l0.k.f26310a;
        kotlin.jvm.internal.m.f(serverId, "serverId");
        oVar.X(-1373409155);
        int i10 = (oVar.g(serverId) ? 4 : 2) | i4;
        if ((i10 & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(5004770);
            int i11 = i10 & 14;
            boolean z2 = i11 == 4;
            Object objM = oVar.M();
            if (z2 || objM == obj) {
                objM = l0.p.M(Boolean.FALSE, o0Var);
                oVar.i0(objM);
            }
            l0.t0 t0Var = (l0.t0) objM;
            oVar.s(false);
            x.d dVar = x.i.f35174a;
            x.f fVarE = x8.b.e(8, oVar, -483455358);
            x0.l lVar = x0.l.f35300a;
            q1.h0 h0VarA = x.s.a(fVarE, x0.b.H, oVar);
            oVar.W(-1323940314);
            int i12 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            kg.a aVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(lVar);
            oVar.Z();
            if (oVar.O) {
                oVar.n(aVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar);
            l0.p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar, i12, hVar);
            }
            aVarH.invoke(new l0.r1(oVar), oVar, 0);
            oVar.W(2058660585);
            h1.f fVarJ = nj.j();
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI2 = context.getString(R.string.t_7000fef2b3);
                } catch (Throwable th2) {
                    objI2 = cf.n5.i(th2);
                }
                if (objI2 instanceof vf.h) {
                    objI2 = null;
                }
                str = (String) objI2;
                if (str == null) {
                    str = "Saved backups";
                }
            } else {
                str = "Saved backups";
            }
            oVar.W(5004770);
            boolean zG = oVar.g(t0Var);
            Object objM2 = oVar.M();
            if (zG || objM2 == obj) {
                objM2 = new z4(t0Var, 16);
                oVar.i0(objM2);
            }
            oVar.s(false);
            a(fVarJ, str, (kg.a) objM2, oVar, 0);
            if (((Boolean) t0Var.getValue()).booleanValue()) {
                oVar.W(-144657980);
                oVar.W(5004770);
                boolean zG2 = oVar.g(t0Var);
                Object objM3 = oVar.M();
                if (zG2 || objM3 == obj) {
                    objM3 = new z4(t0Var, 17);
                    oVar.i0(objM3);
                }
                oVar.s(false);
                z(serverId, (kg.a) objM3, oVar, i11);
            } else {
                oVar.W(-189382993);
            }
            oVar.s(false);
            oVar.W(5004770);
            boolean z8 = i11 == 4;
            Object objM4 = oVar.M();
            if (z8 || objM4 == obj) {
                objM4 = l0.p.M(Boolean.FALSE, o0Var);
                oVar.i0(objM4);
            }
            l0.t0 t0Var2 = (l0.t0) objM4;
            oVar.s(false);
            h1.f fVarN = rc.n();
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI = context2.getString(R.string.t_aaf26770fd);
                } catch (Throwable th3) {
                    objI = cf.n5.i(th3);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str2 = (String) objI;
                if (str2 == null) {
                    str2 = "Recovery checkpoints";
                }
            } else {
                str2 = "Recovery checkpoints";
            }
            oVar.W(5004770);
            boolean zG3 = oVar.g(t0Var2);
            Object objM5 = oVar.M();
            if (zG3 || objM5 == obj) {
                objM5 = new z4(t0Var2, 18);
                oVar.i0(objM5);
            }
            oVar.s(false);
            a(fVarN, str2, (kg.a) objM5, oVar, 0);
            if (((Boolean) t0Var2.getValue()).booleanValue()) {
                oVar.W(-144648950);
                oVar.W(5004770);
                boolean zG4 = oVar.g(t0Var2);
                Object objM6 = oVar.M();
                if (zG4 || objM6 == obj) {
                    objM6 = new z4(t0Var2, 19);
                    oVar.i0(objM6);
                }
                oVar.s(false);
                c(serverId, (kg.a) objM6, null, oVar, i11);
            } else {
                oVar.W(-189097297);
            }
            oVar.s(false);
            l.c.w(oVar, false, true, false, false);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new c6(serverId, i4, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object B(gf.z zVar, String str, l0.t0 t0Var, l0.t0 t0Var2, cg.c cVar) throws Throwable {
        t7 t7Var;
        l0.t0 t0Var3;
        l0.t0 t0Var4;
        if (cVar instanceof t7) {
            t7Var = (t7) cVar;
            int i4 = t7Var.f27566e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                t7Var.f27566e = i4 - Integer.MIN_VALUE;
            } else {
                t7Var = new t7(cVar);
            }
        } else {
            t7Var = new t7(cVar);
        }
        Object objP = t7Var.f27565d;
        bg.a aVar = bg.a.f2840a;
        int i10 = t7Var.f27566e;
        int i11 = 1;
        ag.c cVar2 = null;
        if (i10 != 0) {
            if (i10 == 1) {
                t0Var = t7Var.f27564c;
                t0Var2 = t7Var.f27563b;
                t0Var3 = t7Var.f27562a;
                cf.n5.y(objP);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                t0Var4 = t7Var.f27564c;
                cf.n5.y(objP);
            }
            t0Var4.setValue(Long.valueOf(((Number) objP).longValue()));
            return vf.r.f34459a;
        }
        cf.n5.y(objP);
        t7Var.f27562a = t0Var;
        t7Var.f27563b = t0Var2;
        t7Var.f27564c = t0Var;
        t7Var.f27566e = 1;
        wa waVar = zVar.f22871g;
        waVar.getClass();
        bh.e eVar = ug.p0.f33590a;
        objP = ug.e0.P(bh.d.f2868b, new af.w(waVar, str, cVar2, 5), t7Var);
        if (objP != aVar) {
            t0Var3 = t0Var;
        }
        return aVar;
        t0Var.setValue((List) objP);
        bh.e eVar2 = ug.p0.f33590a;
        bh.d dVar = bh.d.f2868b;
        kf.d0 d0Var = new kf.d0(t0Var3, cVar2, i11);
        t7Var.f27562a = null;
        t7Var.f27563b = null;
        t7Var.f27564c = t0Var2;
        t7Var.f27566e = 2;
        objP = ug.e0.P(dVar, d0Var, t7Var);
        if (objP != aVar) {
            t0Var4 = t0Var2;
            t0Var4.setValue(Long.valueOf(((Number) objP).longValue()));
            return vf.r.f34459a;
        }
        return aVar;
    }

    public static final String C(String text) {
        kotlin.jvm.internal.m.f(text, "text");
        return sg.k.X0(sg.k.Y0(sg.k.V0(text).toString(), '/', '\\', '|', '-', ',')).toString();
    }

    public static final boolean D(Context context) {
        Object objI;
        kotlin.jvm.internal.m.f(context, "context");
        try {
            Object systemService = context.getSystemService("power");
            kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            objI = Boolean.valueOf(!((PowerManager) systemService).isIgnoringBatteryOptimizations(context.getPackageName()));
        } catch (Throwable th2) {
            objI = cf.n5.i(th2);
        }
        Object obj = Boolean.FALSE;
        if (objI instanceof vf.h) {
            objI = obj;
        }
        return ((Boolean) objI).booleanValue();
    }

    public static final void E(Context context) {
        Object objI;
        kotlin.jvm.internal.m.f(context, "context");
        try {
            context.startActivity(new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS").addFlags(268435456));
            objI = vf.r.f34459a;
        } catch (Throwable th2) {
            objI = cf.n5.i(th2);
        }
        if (vf.i.b(objI) != null) {
            try {
                context.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
            } catch (Throwable th3) {
                cf.n5.i(th3);
            }
        }
    }

    public static final boolean F(l0.o oVar) throws Throwable {
        oVar.W(-1783620724);
        Context context = (Context) oVar.l(t1.n0.f32617b);
        Object lifecycle = ((androidx.lifecycle.v) oVar.l(t1.n0.f32619d)).getLifecycle();
        oVar.W(1849434622);
        Object objM = oVar.M();
        Object obj = l0.k.f26310a;
        if (objM == obj) {
            objM = l0.p.M(Boolean.valueOf(D(context)), l0.o0.f26392e);
            oVar.i0(objM);
        }
        l0.t0 t0Var = (l0.t0) objM;
        oVar.s(false);
        oVar.W(-1746271574);
        boolean zI = oVar.i(lifecycle) | oVar.i(context);
        Object objM2 = oVar.M();
        if (zI || objM2 == obj) {
            Object m1Var = new gf.m1(lifecycle, context, t0Var, null, 21);
            oVar.i0(m1Var);
            objM2 = m1Var;
        }
        oVar.s(false);
        l0.p.h(lifecycle, (kg.e) objM2, oVar);
        boolean zBooleanValue = ((Boolean) t0Var.getValue()).booleanValue();
        oVar.s(false);
        return zBooleanValue;
    }

    public static final void a(h1.f fVar, String str, kg.a aVar, l0.o oVar, int i4) throws Throwable {
        l0.o oVar2 = oVar;
        oVar2.X(1431981838);
        int i10 = i4 | (oVar2.g(fVar) ? 4 : 2) | (oVar2.g(str) ? 32 : 16) | (oVar2.i(aVar) ? 256 : 128);
        if ((i10 & 147) == 146 && oVar2.E()) {
            oVar2.Q();
        } else {
            float f10 = 14;
            x0.o oVarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(androidx.compose.foundation.a.b(androidx.room.p0.d(androidx.compose.foundation.layout.c.f1153a, of.h0.a(f10)), of.k.f28726c, d1.h0.f19312a), false, null, null, aVar, 7), f10, f10);
            x0.f fVar2 = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar2, oVar2);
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
            long j = of.k.f28743u;
            x0.l lVar = x0.l.f35300a;
            of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 22), j, oVar2, (i10 & 14) | 3504, 0);
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, 12));
            a2.b0 b0Var = ((j0.c7) oVar2.l(j0.d7.f24060a)).f24015i;
            long j10 = of.k.f28742t;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            float f11 = 1.0f;
            if (1.0f > Float.MAX_VALUE) {
                f11 = Float.MAX_VALUE;
            }
            j0.a7.b(str, new LayoutWeightElement(f11, true), j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar, ((i10 >> 3) & 14) | 384, 0, 65528);
            oVar2 = oVar;
            of.f0.g(cf.n5.l(), null, null, of.k.f28744v, oVar2, 3120, 4);
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.x0(fVar, str, aVar, i4, 28);
        }
    }

    public static final void b(kg.a onOpen, kg.a onClose, x0.o oVar, l0.o oVar2, int i4) throws Throwable {
        x0.o oVar3;
        kotlin.jvm.internal.m.f(onOpen, "onOpen");
        kotlin.jvm.internal.m.f(onClose, "onClose");
        oVar2.X(-1471308731);
        int i10 = i4 | (oVar2.i(onOpen) ? 4 : 2) | (oVar2.i(onClose) ? 32 : 16) | 384;
        if ((i10 & 147) == 146 && oVar2.E()) {
            oVar2.Q();
            oVar3 = oVar;
        } else {
            int i11 = i10 << 12;
            x0.l lVar = x0.l.f35300a;
            i(qf.c.f(R.string.battery_title, "Keep the server awake"), qf.c.f(R.string.battery_text, "Some phones stop apps in the background. Allow McHost to run without battery limits so the server keeps going with the screen off."), cf.c1.i(), qf.c.f(R.string.battery_open, "Open battery settings"), onOpen, onClose, "battery_hint", lVar, false, oVar2, (i11 & 458752) | (57344 & i11) | 1572864 | 12582912, 256);
            oVar3 = lVar;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.x0(onOpen, onClose, oVar3, i4, 25);
        }
    }

    public static final void c(String str, kg.a aVar, gf.z zVar, l0.o oVar, int i4) throws Throwable {
        l0.o oVar2;
        gf.z zVar2;
        int i10;
        l0.t0 t0Var;
        l0.t0 t0Var2;
        l0.t0 t0Var3;
        l0.o oVar3;
        l0.o0 o0Var;
        boolean z2;
        gf.z zVar3;
        l0.t0 t0Var4;
        gf.z zVar4;
        gf.z zVar5;
        String str2 = str;
        l0.o0 o0Var2 = l0.o0.f26392e;
        oVar.X(1196957434);
        int i11 = i4 | (oVar.g(str2) ? 4 : 2) | (oVar.i(aVar) ? 32 : 16) | 128;
        if ((i11 & 147) == 146 && oVar.E()) {
            oVar.Q();
            zVar5 = zVar;
            oVar3 = oVar;
        } else {
            oVar.S();
            if ((i4 & 1) == 0 || oVar.C()) {
                oVar.W(1890788296);
                androidx.lifecycle.h1 h1VarA = m4.b.a(oVar);
                if (h1VarA == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                androidx.lifecycle.c1 c1VarH = cf.e1.h(h1VarA, oVar);
                oVar.W(1729797275);
                androidx.lifecycle.z0 z0VarA = cf.a5.A(gf.z.class, h1VarA, null, c1VarH, h1VarA instanceof androidx.lifecycle.j ? ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras() : l4.a.f26537b, oVar);
                oVar2 = oVar;
                oVar2.s(false);
                oVar2.s(false);
                zVar2 = (gf.z) z0VarA;
                i10 = i11 & (-897);
            } else {
                oVar.Q();
                i10 = i11 & (-897);
                oVar2 = oVar;
                zVar2 = zVar;
            }
            oVar2.t();
            oVar2.W(773894976);
            oVar2.W(-492369756);
            Object objM = oVar2.M();
            l0.o0 o0Var3 = l0.k.f26310a;
            if (objM == o0Var3) {
                objM = s.f0.s(l0.p.A(oVar2), oVar2);
            }
            oVar2.s(false);
            zg.d dVar = ((l0.w) objM).f26446a;
            oVar2.s(false);
            Context context = (Context) oVar2.l(t1.n0.f32617b);
            oVar2.W(1849434622);
            Object objM2 = oVar2.M();
            if (objM2 == o0Var3) {
                objM2 = l0.p.M(wf.t.f35060a, o0Var2);
                oVar2.i0(objM2);
            }
            l0.t0 t0Var5 = (l0.t0) objM2;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH == o0Var3) {
                objH = l0.p.M(0L, o0Var2);
                oVar2.i0(objH);
            }
            l0.t0 t0Var6 = (l0.t0) objH;
            Object objH2 = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH2 == o0Var3) {
                objH2 = l0.p.M(Boolean.FALSE, o0Var2);
                oVar2.i0(objH2);
            }
            l0.t0 t0Var7 = (l0.t0) objH2;
            Object objH3 = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH3 == o0Var3) {
                objH3 = l0.p.M(null, o0Var2);
                oVar2.i0(objH3);
            }
            l0.t0 t0Var8 = (l0.t0) objH3;
            Object objH4 = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH4 == o0Var3) {
                objH4 = l0.p.M(null, o0Var2);
                oVar2.i0(objH4);
            }
            l0.t0 t0Var9 = (l0.t0) objH4;
            Object objH5 = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH5 == o0Var3) {
                objH5 = l0.p.M(null, o0Var2);
                oVar2.i0(objH5);
            }
            l0.t0 t0Var10 = (l0.t0) objH5;
            oVar2.s(false);
            oVar2.W(-1224400529);
            int i12 = i10 & 14;
            boolean zI = oVar2.i(dVar) | oVar2.i(zVar2) | (i12 == 4);
            Object objM3 = oVar2.M();
            if (zI || objM3 == o0Var3) {
                gf.z zVar6 = zVar2;
                objM3 = new l2(dVar, t0Var7, t0Var8, zVar6, str2, t0Var5, t0Var6, (ag.c) null);
                t0Var = t0Var7;
                zVar2 = zVar6;
                t0Var2 = t0Var5;
                t0Var3 = t0Var8;
                dVar = dVar;
                str2 = str2;
                t0Var6 = t0Var6;
                oVar2.i0(objM3);
            } else {
                t0Var = t0Var7;
                t0Var3 = t0Var8;
                t0Var2 = t0Var5;
            }
            oVar2.s(false);
            l0.p.h(str2, (kg.e) objM3, oVar2);
            long j = of.k.f28725b;
            d1.m0 m0VarA = of.h0.a(22);
            oVar2.W(-1633490746);
            int i13 = i10 & 112;
            boolean z8 = i13 == 32;
            Object objM4 = oVar2.M();
            if (z8 || objM4 == o0Var3) {
                objM4 = new af.j3(aVar, t0Var, 12);
                oVar2.i0(objM4);
            }
            kg.a aVar2 = (kg.a) objM4;
            oVar2.s(false);
            t0.a aVarB = t0.f.b(oVar2, 210581938, new af.d3(aVar, t0Var, 2));
            t0.a aVar3 = x.f27727o;
            t0.a aVar4 = x.f27728p;
            zg.d dVar2 = dVar;
            gf.z zVar7 = zVar2;
            l0.t0 t0Var11 = t0Var;
            d1 d1Var = new d1(context, dVar2, zVar7, str, t0Var6, t0Var3, t0Var11, t0Var2, t0Var9, t0Var10);
            l0.t0 t0Var12 = t0Var6;
            l0.t0 t0Var13 = t0Var10;
            l0.t0 t0Var14 = t0Var11;
            l0.t0 t0Var15 = t0Var2;
            j0.w.a(aVar2, aVarB, null, null, aVar3, aVar4, t0.f.b(oVar2, -249001395, d1Var), m0VarA, j, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102457392, 0, 15884);
            oVar3 = oVar;
            File file = (File) t0Var9.getValue();
            if (file == null) {
                oVar3.W(1743839801);
                oVar3.s(false);
                z2 = false;
                zVar3 = zVar7;
                t0Var14 = t0Var14;
                t0Var13 = t0Var13;
                t0Var4 = t0Var3;
                o0Var = o0Var3;
            } else {
                oVar3.W(1743839802);
                boolean zD = d(t0Var14);
                String str3 = (String) t0Var3.getValue();
                oVar3.W(-1633490746);
                Object objM5 = oVar3.M();
                o0Var = o0Var3;
                if (objM5 == o0Var) {
                    objM5 = new bf.t2(t0Var14, t0Var9, 6);
                    oVar3.i0(objM5);
                }
                kg.a aVar5 = (kg.a) objM5;
                oVar3.s(false);
                oVar3.W(-1224400529);
                boolean zI2 = (i12 == 4) | oVar3.i(zVar7) | oVar3.i(file) | (i13 == 32);
                Object objM6 = oVar3.M();
                if (zI2 || objM6 == o0Var) {
                    l0.t0 t0Var16 = t0Var3;
                    z2 = false;
                    af.v0 v0Var = new af.v0(zVar7, str, file, t0Var14, t0Var16, aVar, t0Var9);
                    zVar3 = zVar7;
                    t0Var4 = t0Var16;
                    oVar3.i0(v0Var);
                    objM6 = v0Var;
                } else {
                    t0Var4 = t0Var3;
                    z2 = false;
                    zVar3 = zVar7;
                }
                oVar3.s(z2);
                l(zD, str3, aVar5, true, (kg.c) objM6, oVar3, 3456, 0);
                oVar3.s(z2);
            }
            File file2 = (File) t0Var13.getValue();
            if (file2 == null) {
                oVar3.W(1744198192);
                oVar3.s(z2);
                zVar4 = zVar3;
            } else {
                oVar3.W(1744198193);
                d1.m0 m0VarA2 = of.h0.a(22.0f);
                oVar3.W(5004770);
                Object objM7 = oVar3.M();
                if (objM7 == o0Var) {
                    objM7 = new z4(t0Var13, 20);
                    oVar3.i0(objM7);
                }
                oVar3.s(z2);
                gf.z zVar8 = zVar3;
                l0.t0 t0Var17 = t0Var13;
                zVar4 = zVar8;
                j0.w.a((kg.a) objM7, t0.f.b(oVar3, -172576794, new kf.m(dVar2, zVar8, str, file2, t0Var17, t0Var14, t0Var4, t0Var15, t0Var12, 2)), null, t0.f.b(oVar3, 984955496, new af.j2(t0Var17, 27)), null, x.f27735w, x.f27736x, m0VarA2, j, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102435894, 0, 15892);
                oVar3 = oVar;
                oVar3.s(false);
            }
            zVar5 = zVar4;
        }
        l0.i1 i1VarW = oVar3.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.x0(str, aVar, zVar5, i4, 29);
        }
    }

    public static final boolean d(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static final void e(l0.t0 t0Var, boolean z2) {
        t0Var.setValue(Boolean.valueOf(z2));
    }

    public static final void f(zg.d dVar, l0.t0 t0Var, l0.t0 t0Var2, gf.z zVar, String str, l0.t0 t0Var3, l0.t0 t0Var4, kg.c cVar) {
        e(t0Var, true);
        t0Var2.setValue(null);
        ug.e0.D(dVar, null, null, new af.t1(cVar, zVar, str, t0Var3, t0Var4, t0Var2, t0Var, (ag.c) null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a7  */
    public static final void g(kg.a aVar, l0.o oVar, int i4) throws Throwable {
        String str;
        Object objI;
        kg.a onLink = aVar;
        l0.o oVar2 = oVar;
        kotlin.jvm.internal.m.f(onLink, "onLink");
        oVar2.X(1091932734);
        int i10 = i4 | (oVar2.i(onLink) ? 4 : 2);
        if ((i10 & 3) == 2 && oVar2.E()) {
            oVar2.Q();
        } else {
            oVar2.W(-483455358);
            x0.l lVar = x0.l.f35300a;
            q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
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
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.eula_scope);
                } catch (Throwable th2) {
                    objI = cf.n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Your consent applies to all servers in the app. You can withdraw it anytime in Profile › Safety & legal.";
                }
            } else {
                str = "Your consent applies to all servers in the app. You can withdraw it anytime in Profile › Safety & legal.";
            }
            j0.a7.b(str, androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar, 432, 0, 65528);
            float f10 = 0;
            oVar2 = oVar;
            onLink = aVar;
            of.f0.o(onLink, null, false, null, null, new x.u0(f10, f10, f10, f10), null, q.f27359d2, oVar2, (i10 & 14) | 817889280, 382);
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.y0(onLink, i4, 26);
        }
    }

    public static final void h(String str, Uri uri, gf.z zVar, kg.c cVar, l0.o oVar, int i4) throws Throwable {
        gf.z zVar2;
        int i10;
        oVar.X(-253446812);
        int i11 = i4 | (oVar.g(str) ? 4 : 2) | (oVar.i(uri) ? 32 : 16) | 128;
        if ((i11 & 1171) == 1170 && oVar.E()) {
            oVar.Q();
            zVar2 = zVar;
        } else {
            oVar.S();
            if ((i4 & 1) == 0 || oVar.C()) {
                oVar.W(1890788296);
                androidx.lifecycle.h1 h1VarA = m4.b.a(oVar);
                if (h1VarA == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                androidx.lifecycle.c1 c1VarH = cf.e1.h(h1VarA, oVar);
                oVar.W(1729797275);
                androidx.lifecycle.z0 z0VarA = cf.a5.A(gf.z.class, h1VarA, null, c1VarH, h1VarA instanceof androidx.lifecycle.j ? ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras() : l4.a.f26537b, oVar);
                oVar.s(false);
                oVar.s(false);
                zVar2 = (gf.z) z0VarA;
                i10 = i11 & (-897);
            } else {
                oVar.Q();
                i10 = i11 & (-897);
                zVar2 = zVar;
            }
            oVar.t();
            oVar.W(-1224400529);
            boolean zI = ((i10 & 14) == 4) | oVar.i(zVar2) | oVar.i(uri);
            Object objM = oVar.M();
            if (zI || objM == l0.k.f26310a) {
                gf.z zVar3 = zVar2;
                gf.h2 h2Var = new gf.h2(zVar3, str, uri, cVar, null, 7);
                zVar2 = zVar3;
                oVar.i0(h2Var);
                objM = h2Var;
            }
            oVar.s(false);
            l0.p.g(str, uri, (kg.e) objM, oVar);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.z0(str, uri, zVar2, cVar, i4, 14);
        }
    }

    public static final void i(String str, String str2, h1.f fVar, String str3, kg.a onAction, kg.a onClose, String str4, x0.o oVar, boolean z2, l0.o oVar2, int i4, int i10) throws Throwable {
        int i11;
        h1.f fVar2;
        boolean z8;
        int i12;
        boolean z10;
        l0.o oVar3 = oVar2;
        kotlin.jvm.internal.m.f(onAction, "onAction");
        kotlin.jvm.internal.m.f(onClose, "onClose");
        oVar3.X(-1247676545);
        if ((i4 & 6) == 0) {
            i11 = (oVar3.g(str) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar3.g(str2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            fVar2 = fVar;
            i11 |= oVar3.g(fVar2) ? 256 : 128;
        } else {
            fVar2 = fVar;
        }
        if ((i4 & 3072) == 0) {
            i11 |= oVar3.g(str3) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i11 |= oVar3.i(onAction) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i11 |= oVar3.i(onClose) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i11 |= oVar3.g(str4) ? 1048576 : 524288;
        }
        if ((12582912 & i4) == 0) {
            i11 |= oVar3.g(oVar) ? 8388608 : 4194304;
        }
        int i13 = i10 & 256;
        if (i13 != 0) {
            i11 |= 100663296;
            z8 = z2;
        } else {
            z8 = z2;
            if ((i4 & 100663296) == 0) {
                i11 |= oVar3.h(z8) ? 67108864 : 33554432;
            }
        }
        int i14 = i11;
        if ((i14 & 38347923) == 38347922 && oVar3.E()) {
            oVar3.Q();
        } else {
            boolean z11 = i13 != 0 ? false : z8;
            long j = z11 ? of.k.f28748z : of.k.f28735m;
            long j10 = z11 ? of.k.f28741s : of.k.f28736n;
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            float f10 = 12;
            x0.o oVarA = t1.f0.A(androidx.compose.foundation.a.b(androidx.room.p0.d(oVar.j(fillElement), of.h0.a(f10)), j10, d1.h0.f19312a), str4);
            oVar3.W(-483455358);
            x.b bVar = x.i.f35176c;
            q1.h0 h0VarA = x.s.a(bVar, x0.b.H, oVar3);
            oVar3.W(-1323940314);
            int i15 = oVar3.P;
            l0.e1 e1VarO = oVar3.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarA);
            oVar3.Z();
            if (oVar3.O) {
                oVar3.n(iVar);
            } else {
                oVar3.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarA, hVar, oVar3);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar3);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i15))) {
                l.c.r(i15, oVar3, i15, hVar3);
            }
            l.c.v(oVar3, aVarH, oVar3, 0, 2058660585);
            l0.i2 i2Var = j0.d7.f24060a;
            int i16 = i14 >> 3;
            of.l.f(str, fVar2, j, j10, null, ((j0.c7) oVar3.l(i2Var)).f24015i, oVar3, (i14 & 14) | (i16 & 112), 16);
            a2.b0 b0Var = ((j0.c7) oVar3.l(i2Var)).f24017l;
            long j11 = of.k.f28743u;
            x0.l lVar = x0.l.f35300a;
            j0.a7.b(str2, androidx.compose.foundation.layout.a.n(lVar, 42, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10), j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar2, (i16 & 14) | 432, 0, 65528);
            oVar3 = oVar2;
            x0.o oVarN = androidx.compose.foundation.layout.a.n(fillElement, 30, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4, 2, 2);
            oVar3.W(1098475987);
            x.e0 e0VarC = x.c0.c(x.i.f35174a, bVar, oVar3);
            oVar3.W(-1323940314);
            int i17 = oVar3.P;
            l0.e1 e1VarO2 = oVar3.o();
            t0.a aVarH2 = q1.v0.h(oVarN);
            oVar3.Z();
            if (oVar3.O) {
                oVar3.n(iVar);
            } else {
                oVar3.l0();
            }
            l0.p.V(e0VarC, hVar, oVar3);
            l0.p.V(e1VarO2, hVar2, oVar3);
            if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i17))) {
                l.c.r(i17, oVar3, i17, hVar3);
            }
            l.c.v(oVar3, aVarH2, oVar3, 0, 2058660585);
            if (str3 != null) {
                oVar3.W(-148493393);
                i12 = 2;
                of.f0.o(onAction, androidx.compose.foundation.layout.c.i(lVar, 48, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), false, null, null, null, null, t0.f.b(oVar3, -521189708, new ef.k0(str3, 16)), oVar3, ((i14 >> 12) & 14) | 805306416, 508);
                z10 = false;
            } else {
                i12 = 2;
                z10 = false;
                oVar3.W(-308217370);
            }
            oVar3.s(z10);
            boolean z12 = z10;
            of.f0.o(onClose, androidx.compose.foundation.layout.c.i(lVar, 48, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i12), false, null, null, null, null, q.f27377i2, oVar3, ((i14 >> 15) & 14) | 805306416, 508);
            l.c.w(oVar3, z12, true, z12, z12);
            l.c.w(oVar3, z12, true, z12, z12);
            z8 = z11;
        }
        l0.i1 i1VarW = oVar3.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new b7(str, str2, fVar, str3, onAction, onClose, str4, oVar, z8, i4, i10);
        }
    }

    public static final void j(final List servers, final kg.a onClose, l0.o oVar, final int i4) throws Throwable {
        final kg.a aVar;
        l0.o0 o0Var = l0.o0.f26392e;
        kotlin.jvm.internal.m.f(servers, "servers");
        kotlin.jvm.internal.m.f(onClose, "onClose");
        oVar.X(-124015373);
        int i10 = (oVar.i(servers) ? 4 : 2) | i4;
        if ((i4 & 48) == 0) {
            i10 |= oVar.i(onClose) ? 32 : 16;
        }
        int i11 = i10;
        if ((i11 & 19) == 18 && oVar.E()) {
            oVar.Q();
            aVar = onClose;
        } else {
            Context context = (Context) oVar.l(t1.n0.f32617b);
            oVar.W(1849434622);
            Object objM = oVar.M();
            l0.o0 o0Var2 = l0.k.f26310a;
            ag.c cVar = null;
            if (objM == o0Var2) {
                objM = l0.p.M(null, o0Var);
                oVar.i0(objM);
            }
            l0.t0 t0Var = (l0.t0) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH == o0Var2) {
                objH = l0.p.M(null, o0Var);
                oVar.i0(objH);
            }
            l0.t0 t0Var2 = (l0.t0) objH;
            oVar.s(false);
            ArrayList arrayList = new ArrayList(wf.n.T(servers, 10));
            Iterator it = servers.iterator();
            while (it.hasNext()) {
                arrayList.add(((xe.g) it.next()).f35954a);
            }
            oVar.W(-1746271574);
            boolean zI = oVar.i(context) | oVar.i(servers);
            Object objM2 = oVar.M();
            if (zI || objM2 == o0Var2) {
                gf.h2 h2Var = new gf.h2(servers, context, t0Var2, cVar, 8);
                oVar.i0(h2Var);
                objM2 = h2Var;
            }
            oVar.s(false);
            l0.p.h(arrayList, (kg.e) objM2, oVar);
            String str = (String) t0Var.getValue();
            if (str != null) {
                oVar.W(-869455263);
                oVar.W(-1633490746);
                boolean z2 = (i11 & 112) == 32;
                Object objM3 = oVar.M();
                if (z2 || objM3 == o0Var2) {
                    objM3 = new af.j3(onClose, t0Var, 9);
                    oVar.i0(objM3);
                }
                oVar.s(false);
                z(str, (kg.a) objM3, oVar, 0);
                oVar.s(false);
                l0.i1 i1VarW = oVar.w();
                if (i1VarW != null) {
                    final int i12 = 0;
                    i1VarW.f26296d = new kg.e() { // from class: lf.p7
                        @Override // kg.e
                        public final Object invoke(Object obj, Object obj2) throws Throwable {
                            int i13 = i12;
                            l0.o oVar2 = (l0.o) obj;
                            ((Integer) obj2).getClass();
                            switch (i13) {
                                case 0:
                                    x6.j(servers, onClose, oVar2, l0.p.X(i4 | 1));
                                    break;
                                default:
                                    x6.j(servers, onClose, oVar2, l0.p.X(i4 | 1));
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    };
                    return;
                }
                return;
            }
            oVar.W(-869380305);
            oVar.s(false);
            aVar = onClose;
            j0.w.a(aVar, t0.f.b(oVar, 873281451, new d7(onClose, 1, (byte) 0)), null, null, x.K, x.L, t0.f.b(oVar, -564453818, new af.x0(27, servers, t0Var2, t0Var)), of.h0.a(22), of.k.f28725b, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, ((i11 >> 3) & 14) | 102457392, 0, 15884);
        }
        l0.i1 i1VarW2 = oVar.w();
        if (i1VarW2 != null) {
            final int i13 = 1;
            i1VarW2.f26296d = new kg.e() { // from class: lf.p7
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    int i14 = i13;
                    l0.o oVar2 = (l0.o) obj;
                    ((Integer) obj2).getClass();
                    switch (i14) {
                        case 0:
                            x6.j(servers, aVar, oVar2, l0.p.X(i4 | 1));
                            break;
                        default:
                            x6.j(servers, aVar, oVar2, l0.p.X(i4 | 1));
                            break;
                    }
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void k(String str, String str2, kg.a aVar, kg.a aVar2, gf.z zVar, l0.o oVar, int i4) throws Throwable {
        gf.z zVar2;
        int i10;
        gf.z zVar3;
        gf.z zVar4;
        l0.o0 o0Var = l0.o0.f26392e;
        oVar.X(899664535);
        int i11 = i4 | (oVar.g(str) ? 4 : 2) | (oVar.g(str2) ? 32 : 16) | (oVar.i(aVar2) ? 2048 : 1024) | 8192;
        if ((i11 & 9363) == 9362 && oVar.E()) {
            oVar.Q();
            zVar4 = zVar;
        } else {
            oVar.S();
            if ((i4 & 1) == 0 || oVar.C()) {
                oVar.W(1890788296);
                androidx.lifecycle.h1 h1VarA = m4.b.a(oVar);
                if (h1VarA == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                androidx.lifecycle.c1 c1VarH = cf.e1.h(h1VarA, oVar);
                oVar.W(1729797275);
                androidx.lifecycle.z0 z0VarA = cf.a5.A(gf.z.class, h1VarA, null, c1VarH, h1VarA instanceof androidx.lifecycle.j ? ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras() : l4.a.f26537b, oVar);
                oVar.s(false);
                oVar.s(false);
                zVar2 = (gf.z) z0VarA;
                i10 = i11 & (-57345);
            } else {
                oVar.Q();
                i10 = i11 & (-57345);
                zVar2 = zVar;
            }
            oVar.t();
            oVar.W(1849434622);
            Object objM = oVar.M();
            l0.o0 o0Var2 = l0.k.f26310a;
            if (objM == o0Var2) {
                objM = l0.p.M(Boolean.FALSE, o0Var);
                oVar.i0(objM);
            }
            l0.t0 t0Var = (l0.t0) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH == o0Var2) {
                objH = l0.p.M(null, o0Var);
                oVar.i0(objH);
            }
            l0.t0 t0Var2 = (l0.t0) objH;
            oVar.s(false);
            boolean zBooleanValue = ((Boolean) t0Var.getValue()).booleanValue();
            String str3 = (String) t0Var2.getValue();
            oVar.W(-1224400529);
            boolean zI = ((i10 & 14) == 4) | oVar.i(zVar2) | ((i10 & 112) == 32) | ((i10 & 7168) == 2048);
            Object objM2 = oVar.M();
            if (zI || objM2 == o0Var2) {
                zVar3 = zVar2;
                objM2 = new r1(zVar3, str, str2, t0Var, t0Var2, aVar2);
                oVar.i0(objM2);
            } else {
                zVar3 = zVar2;
            }
            oVar.s(false);
            l(zBooleanValue, str3, aVar, false, (kg.c) objM2, oVar, 384, 8);
            zVar4 = zVar3;
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new u3(str, str2, aVar, aVar2, zVar4, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:65:0x0115  */
    /* JADX WARN: Code duplicated, block: B:66:0x0117  */
    /* JADX WARN: Code duplicated, block: B:69:0x011c  */
    /* JADX WARN: Code duplicated, block: B:70:0x011e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0127 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x0129  */
    /* JADX WARN: Code duplicated, block: B:78:0x018c  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    public static final void l(final boolean z2, final String str, final kg.a onDismiss, boolean z8, final kg.c onConfirm, l0.o oVar, final int i4, final int i10) throws Throwable {
        int i11;
        boolean z10;
        Context ctx;
        Object objM;
        l0.o0 o0Var;
        Boolean bool;
        Object objM2;
        boolean z11;
        boolean z12;
        boolean z13;
        Object objM3;
        final boolean z14;
        SharedPreferences sharedPreferences;
        boolean z15;
        l0.i1 i1VarW;
        int i12;
        kotlin.jvm.internal.m.f(onDismiss, "onDismiss");
        kotlin.jvm.internal.m.f(onConfirm, "onConfirm");
        oVar.X(405650681);
        if ((i4 & 6) == 0) {
            i11 = (oVar.h(z2) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar.g(str) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i11 |= oVar.i(onDismiss) ? 256 : 128;
        }
        int i13 = i10 & 8;
        if (i13 == 0) {
            if ((i4 & 3072) == 0) {
                z10 = z8;
                i11 |= oVar.h(z10) ? 2048 : 1024;
            }
            if ((i4 & 24576) == 0) {
                if (oVar.i(onConfirm)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i11 |= i12;
            }
            if ((i11 & 9363) == 9362 || !oVar.E()) {
                if (i13 != 0) {
                    z10 = false;
                }
                ctx = (Context) oVar.l(t1.n0.f32617b);
                oVar.W(1849434622);
                objM = oVar.M();
                o0Var = l0.k.f26310a;
                if (objM == o0Var) {
                    kotlin.jvm.internal.m.f(ctx, "ctx");
                    sharedPreferences = ctx.getApplicationContext().getSharedPreferences("mchost_eula", 0);
                    kotlin.jvm.internal.m.e(sharedPreferences, "getSharedPreferences(...)");
                    if (sharedPreferences.getBoolean("accepted", false) || !kotlin.jvm.internal.m.a(sharedPreferences.getString("version", null), "2026-10")) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    objM = Boolean.valueOf(z15);
                    oVar.i0(objM);
                }
                bool = (Boolean) objM;
                boolean zBooleanValue = bool.booleanValue();
                oVar.s(false);
                oVar.W(1849434622);
                objM2 = oVar.M();
                if (objM2 == o0Var) {
                    objM2 = l0.p.M(bool, l0.o0.f26392e);
                    oVar.i0(objM2);
                }
                l0.t0 t0Var = (l0.t0) objM2;
                oVar.s(false);
                t1.r0 r0Var = (t1.r0) oVar.l(t1.c1.f32543o);
                d1.m0 m0VarA = of.h0.a(22.0f);
                long j = of.k.f28725b;
                oVar.W(-1633490746);
                if ((i11 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((i11 & 896) == 256) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z11 | z12;
                objM3 = oVar.M();
                if (z13 || objM3 == o0Var) {
                    objM3 = new z5(1, onDismiss, z2);
                    oVar.i0(objM3);
                }
                oVar.s(false);
                boolean z16 = z10;
                j0.w.a((kg.a) objM3, t0.f.b(oVar, -2051038399, new bf.z0(10, onConfirm, t0Var, z2)), null, t0.f.b(oVar, -1981390525, new gf.t2(z2, onDismiss)), null, x.I, t0.f.b(oVar, -1876918714, new a3(z16, zBooleanValue, r0Var, str, z2, t0Var)), m0VarA, j, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102435888, 0, 15892);
                z14 = z16;
            } else {
                oVar.Q();
                z14 = z10;
            }
            i1VarW = oVar.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: lf.q7
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        ((Integer) obj2).getClass();
                        x6.l(z2, str, onDismiss, z14, onConfirm, (l0.o) obj, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i11 |= 3072;
        z10 = z8;
        if ((i4 & 24576) == 0) {
            if (oVar.i(onConfirm)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i11 |= i12;
        }
        if ((i11 & 9363) == 9362) {
            if (i13 != 0) {
                z10 = false;
            }
            ctx = (Context) oVar.l(t1.n0.f32617b);
            oVar.W(1849434622);
            objM = oVar.M();
            o0Var = l0.k.f26310a;
            if (objM == o0Var) {
                kotlin.jvm.internal.m.f(ctx, "ctx");
                sharedPreferences = ctx.getApplicationContext().getSharedPreferences("mchost_eula", 0);
                kotlin.jvm.internal.m.e(sharedPreferences, "getSharedPreferences(...)");
                if (sharedPreferences.getBoolean("accepted", false)) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                objM = Boolean.valueOf(z15);
                oVar.i0(objM);
            }
            bool = (Boolean) objM;
            boolean zBooleanValue2 = bool.booleanValue();
            oVar.s(false);
            oVar.W(1849434622);
            objM2 = oVar.M();
            if (objM2 == o0Var) {
                objM2 = l0.p.M(bool, l0.o0.f26392e);
                oVar.i0(objM2);
            }
            l0.t0 t0Var2 = (l0.t0) objM2;
            oVar.s(false);
            t1.r0 r0Var2 = (t1.r0) oVar.l(t1.c1.f32543o);
            d1.m0 m0VarA2 = of.h0.a(22.0f);
            long j10 = of.k.f28725b;
            oVar.W(-1633490746);
            if ((i11 & 14) == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((i11 & 896) == 256) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z11 | z12;
            objM3 = oVar.M();
            if (z13) {
                objM3 = new z5(1, onDismiss, z2);
                oVar.i0(objM3);
            } else {
                objM3 = new z5(1, onDismiss, z2);
                oVar.i0(objM3);
            }
            oVar.s(false);
            boolean z17 = z10;
            j0.w.a((kg.a) objM3, t0.f.b(oVar, -2051038399, new bf.z0(10, onConfirm, t0Var2, z2)), null, t0.f.b(oVar, -1981390525, new gf.t2(z2, onDismiss)), null, x.I, t0.f.b(oVar, -1876918714, new a3(z17, zBooleanValue2, r0Var2, str, z2, t0Var2)), m0VarA2, j10, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102435888, 0, 15892);
            z14 = z17;
        } else {
            if (i13 != 0) {
                z10 = false;
            }
            ctx = (Context) oVar.l(t1.n0.f32617b);
            oVar.W(1849434622);
            objM = oVar.M();
            o0Var = l0.k.f26310a;
            if (objM == o0Var) {
                kotlin.jvm.internal.m.f(ctx, "ctx");
                sharedPreferences = ctx.getApplicationContext().getSharedPreferences("mchost_eula", 0);
                kotlin.jvm.internal.m.e(sharedPreferences, "getSharedPreferences(...)");
                if (sharedPreferences.getBoolean("accepted", false)) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                objM = Boolean.valueOf(z15);
                oVar.i0(objM);
            }
            bool = (Boolean) objM;
            boolean zBooleanValue3 = bool.booleanValue();
            oVar.s(false);
            oVar.W(1849434622);
            objM2 = oVar.M();
            if (objM2 == o0Var) {
                objM2 = l0.p.M(bool, l0.o0.f26392e);
                oVar.i0(objM2);
            }
            l0.t0 t0Var3 = (l0.t0) objM2;
            oVar.s(false);
            t1.r0 r0Var3 = (t1.r0) oVar.l(t1.c1.f32543o);
            d1.m0 m0VarA3 = of.h0.a(22.0f);
            long j11 = of.k.f28725b;
            oVar.W(-1633490746);
            if ((i11 & 14) == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((i11 & 896) == 256) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z11 | z12;
            objM3 = oVar.M();
            if (z13) {
                objM3 = new z5(1, onDismiss, z2);
                oVar.i0(objM3);
            } else {
                objM3 = new z5(1, onDismiss, z2);
                oVar.i0(objM3);
            }
            oVar.s(false);
            boolean z18 = z10;
            j0.w.a((kg.a) objM3, t0.f.b(oVar, -2051038399, new bf.z0(10, onConfirm, t0Var3, z2)), null, t0.f.b(oVar, -1981390525, new gf.t2(z2, onDismiss)), null, x.I, t0.f.b(oVar, -1876918714, new a3(z18, zBooleanValue3, r0Var3, str, z2, t0Var3)), m0VarA3, j11, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102435888, 0, 15892);
            z14 = z18;
        }
        i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: lf.q7
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    x6.l(z2, str, onDismiss, z14, onConfirm, (l0.o) obj, l0.p.X(i4 | 1), i10);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void m(kg.a onLink, l0.o oVar, int i4) throws Throwable {
        kotlin.jvm.internal.m.f(onLink, "onLink");
        oVar.X(-1234786865);
        if ((((oVar.i(onLink) ? 4 : 2) | i4) & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            j0.k6.a(androidx.compose.foundation.layout.c.f1153a, of.h0.a(20), of.k.f28725b, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, of.k.f28727d), t0.f.b(oVar, -222303468, new af.y0(27, onLink)), oVar, 14156166, 56);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.y0(onLink, i4, 28);
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x017f  */
    public static final void n(final boolean z2, final boolean z8, final kg.c onSelect, final kg.a onBrowse, final t0.a aVar, final t0.a aVar2, final t0.a aVar3, final boolean z10, final boolean z11, final kg.a aVar4, final kg.a aVar5, final boolean z12, final kg.a aVar6, final kg.a aVar7, final boolean z13, final kg.a aVar8, l0.o oVar, final int i4) throws Throwable {
        String str;
        Object objI;
        kotlin.jvm.internal.m.f(onSelect, "onSelect");
        kotlin.jvm.internal.m.f(onBrowse, "onBrowse");
        oVar.X(-1639741688);
        int i10 = i4 | (oVar.h(z2) ? 4 : 2) | (oVar.h(z8) ? 32 : 16) | (oVar.i(onSelect) ? 256 : 128) | (oVar.i(onBrowse) ? 2048 : 1024) | (oVar.h(z10) ? 8388608 : 4194304) | (oVar.h(z11) ? 67108864 : 33554432) | (oVar.i(aVar4) ? 536870912 : 268435456);
        int i11 = (oVar.i(aVar5) ? (char) 4 : (char) 2) | (oVar.h(z12) ? ' ' : (char) 16) | (oVar.i(aVar6) ? 256 : 128) | (oVar.i(aVar7) ? (char) 2048 : (char) 1024) | (oVar.h(z13) ? 16384 : 8192) | (oVar.i(aVar8) ? 131072 : 65536);
        if ((i10 & 306783379) == 306783378 && (74899 & i11) == 74898 && oVar.E()) {
            oVar.Q();
        } else {
            jf.i iVar = (jf.i) oVar.l(jf.o.f25047a);
            final s.c0 c0VarA = s.x.b(t.c.p(iVar.a(220), 0, null, 6), 2).a(s.x.a(t.c.p(iVar.a(220), 0, null, 6), 14));
            final s.d0 d0VarA = s.x.c(t.c.p(iVar.a(140), 0, null, 6), 2).a(s.x.d(t.c.p(iVar.a(220), 0, null, 6), 14));
            oVar.W(1849434622);
            Object objM = oVar.M();
            if (objM == l0.k.f26310a) {
                objM = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                oVar.i0(objM);
            }
            final l0.t0 t0Var = (l0.t0) objM;
            oVar.s(false);
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.t_9ad052271e);
                } catch (Throwable th2) {
                    objI = cf.n5.i(th2);
                }
                str = (String) (objI instanceof vf.h ? null : objI);
                if (str == null) {
                    str = "Software";
                }
            } else {
                str = "Software";
            }
            q6.c(str, kb.a2.f(), null, false, false, t0.f.b(oVar, 721256799, new kg.f(z2, z13, aVar7, z8, aVar6, z12, z10, aVar4, z11, aVar5, c0VarA, d0VarA, onSelect, aVar, aVar8, onBrowse, aVar2, t0Var, aVar3) { // from class: lf.t6
                public final /* synthetic */ boolean C;
                public final /* synthetic */ kg.a D;
                public final /* synthetic */ boolean E;
                public final /* synthetic */ kg.a F;
                public final /* synthetic */ s.c0 G;
                public final /* synthetic */ s.d0 H;
                public final /* synthetic */ kg.c I;
                public final /* synthetic */ t0.a J;
                public final /* synthetic */ kg.a K;
                public final /* synthetic */ kg.a L;
                public final /* synthetic */ t0.a M;

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f27556a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f27557b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ kg.a f27558c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f27559d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ kg.a f27560e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f27561f;

                @Override // kg.f
                public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
                    boolean z14;
                    x.t ServerWizardSection = (x.t) obj;
                    l0.o oVar2 = (l0.o) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    kotlin.jvm.internal.m.f(ServerWizardSection, "$this$ServerWizardSection");
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= oVar2.g(ServerWizardSection) ? 4 : 2;
                    }
                    if ((iIntValue & 19) == 18 && oVar2.E()) {
                        oVar2.Q();
                    } else {
                        boolean z15 = this.f27556a;
                        final boolean z16 = this.f27557b;
                        boolean z17 = z15 && !z16;
                        final boolean z18 = this.f27559d;
                        kg.c cVar = this.I;
                        final s.c0 c0Var = this.G;
                        final s.d0 d0Var = this.H;
                        final t0.a aVar9 = this.J;
                        x6.w(z17, t0.f.b(oVar2, -521594076, new ef.q(z17, z18, cVar, c0Var, d0Var, aVar9)), oVar2, 48);
                        final kg.a aVar10 = this.K;
                        t0.a aVarB = t0.f.b(oVar2, -1942231467, new kg.e() { // from class: lf.v6
                            @Override // kg.e
                            public final Object invoke(Object obj4, Object obj5) throws Throwable {
                                l0.o oVar3 = (l0.o) obj4;
                                if ((((Integer) obj5).intValue() & 3) == 2 && oVar3.E()) {
                                    oVar3.Q();
                                } else {
                                    kg.a aVar11 = aVar10;
                                    if (aVar11 != null) {
                                        oVar3.W(1826335801);
                                        s.c0 c0Var2 = c0Var;
                                        s.d0 d0Var2 = d0Var;
                                        t0.a aVar12 = aVar9;
                                        boolean z19 = z16;
                                        x6.w(z19, t0.f.b(oVar3, 1476430155, new ef.q(aVar11, c0Var2, d0Var2, aVar12, z19, z18)), oVar3, 48);
                                        oVar3.s(false);
                                    } else {
                                        oVar3.W(782484621);
                                        oVar3.s(false);
                                    }
                                }
                                return vf.r.f34459a;
                            }
                        });
                        int i12 = iIntValue;
                        kg.a aVar11 = this.f27558c;
                        if (aVar11 != null) {
                            oVar2.W(-758129598);
                            aVarB.invoke(oVar2, 6);
                            z14 = false;
                            of.f0.o(aVar11, null, z18, null, null, null, null, q.f27363e2, oVar2, 805306368, 506);
                            oVar2 = oVar2;
                            oVar2.s(false);
                        } else {
                            oVar2.W(-757820218);
                            final kg.a aVar12 = this.f27560e;
                            final boolean z19 = this.f27561f;
                            if (aVar12 != null) {
                                oVar2.W(1638133785);
                                final int i13 = 0;
                                x6.w(z19, t0.f.b(oVar2, 1333484421, new kg.f() { // from class: lf.w6
                                    @Override // kg.f
                                    public final Object invoke(Object obj4, Object obj5, Object obj6) throws Throwable {
                                        switch (i13) {
                                            case 0:
                                                x.t WizardEngineCard = (x.t) obj4;
                                                l0.o oVar3 = (l0.o) obj5;
                                                int iIntValue2 = ((Integer) obj6).intValue();
                                                kotlin.jvm.internal.m.f(WizardEngineCard, "$this$WizardEngineCard");
                                                if ((iIntValue2 & 17) == 16 && oVar3.E()) {
                                                    oVar3.Q();
                                                } else {
                                                    x6.x(qf.c.f(R.string.uh_bedrock_title, "Bedrock server"), qf.c.f(R.string.bed109_server_desc, "Only for Minecraft Bedrock (phone, tablet, Windows). Java players cannot join and Paper plugins do not work. Friends must be on the same Wi-Fi."), rc.q(), z19, z18, true, false, qf.c.f(R.string.uh_tag_experimental, "Experimental"), "software_bedrock", Integer.valueOf(R.drawable.engine_bedrock), null, aVar12, oVar3, 100859904, 0, 1088);
                                                }
                                                break;
                                            case 1:
                                                x.t WizardEngineCard2 = (x.t) obj4;
                                                l0.o oVar4 = (l0.o) obj5;
                                                int iIntValue3 = ((Integer) obj6).intValue();
                                                kotlin.jvm.internal.m.f(WizardEngineCard2, "$this$WizardEngineCard");
                                                if ((iIntValue3 & 17) == 16 && oVar4.E()) {
                                                    oVar4.Q();
                                                } else {
                                                    x6.x(qf.c.f(R.string.t_a13f267a53, "Modpack"), qf.c.f(R.string.uh_modpack_desc, "A ready-made set of mods. Players need the same modpack in their game."), a.a.e(), z19, z18, true, true, qf.c.f(R.string.uh_tag_mods, "Mods"), null, Integer.valueOf(R.drawable.engine_modpack), null, aVar12, oVar4, 1769472, 0, 1280);
                                                }
                                                break;
                                            default:
                                                x.t WizardEngineCard3 = (x.t) obj4;
                                                l0.o oVar5 = (l0.o) obj5;
                                                int iIntValue4 = ((Integer) obj6).intValue();
                                                kotlin.jvm.internal.m.f(WizardEngineCard3, "$this$WizardEngineCard");
                                                if ((iIntValue4 & 17) == 16 && oVar5.E()) {
                                                    oVar5.Q();
                                                } else {
                                                    x6.x(qf.c.f(R.string.uh_light_title, "Light server"), qf.c.f(R.string.uh_light_desc, "For weaker phones: starts at once and needs a fraction of the memory. Most monsters and animals are still missing; no plugins."), cf.l3.D(), z19, z18, true, false, qf.c.f(R.string.uh_tag_experimental, "Experimental"), "software_light", Integer.valueOf(R.drawable.engine_pumpkin), "Pumpkin MC", aVar12, oVar5, 100859904, 6, 64);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar2, 48);
                                oVar2.s(false);
                            } else {
                                oVar2.W(-756850941);
                                oVar2.s(false);
                            }
                            final int i14 = 1;
                            final boolean z20 = this.C;
                            final kg.a aVar13 = this.L;
                            x6.w(z20, t0.f.b(oVar2, 1699727104, new kg.f() { // from class: lf.w6
                                @Override // kg.f
                                public final Object invoke(Object obj4, Object obj5, Object obj6) throws Throwable {
                                    switch (i14) {
                                        case 0:
                                            x.t WizardEngineCard = (x.t) obj4;
                                            l0.o oVar3 = (l0.o) obj5;
                                            int iIntValue2 = ((Integer) obj6).intValue();
                                            kotlin.jvm.internal.m.f(WizardEngineCard, "$this$WizardEngineCard");
                                            if ((iIntValue2 & 17) == 16 && oVar3.E()) {
                                                oVar3.Q();
                                            } else {
                                                x6.x(qf.c.f(R.string.uh_bedrock_title, "Bedrock server"), qf.c.f(R.string.bed109_server_desc, "Only for Minecraft Bedrock (phone, tablet, Windows). Java players cannot join and Paper plugins do not work. Friends must be on the same Wi-Fi."), rc.q(), z20, z18, true, false, qf.c.f(R.string.uh_tag_experimental, "Experimental"), "software_bedrock", Integer.valueOf(R.drawable.engine_bedrock), null, aVar13, oVar3, 100859904, 0, 1088);
                                            }
                                            break;
                                        case 1:
                                            x.t WizardEngineCard2 = (x.t) obj4;
                                            l0.o oVar4 = (l0.o) obj5;
                                            int iIntValue3 = ((Integer) obj6).intValue();
                                            kotlin.jvm.internal.m.f(WizardEngineCard2, "$this$WizardEngineCard");
                                            if ((iIntValue3 & 17) == 16 && oVar4.E()) {
                                                oVar4.Q();
                                            } else {
                                                x6.x(qf.c.f(R.string.t_a13f267a53, "Modpack"), qf.c.f(R.string.uh_modpack_desc, "A ready-made set of mods. Players need the same modpack in their game."), a.a.e(), z20, z18, true, true, qf.c.f(R.string.uh_tag_mods, "Mods"), null, Integer.valueOf(R.drawable.engine_modpack), null, aVar13, oVar4, 1769472, 0, 1280);
                                            }
                                            break;
                                        default:
                                            x.t WizardEngineCard3 = (x.t) obj4;
                                            l0.o oVar5 = (l0.o) obj5;
                                            int iIntValue4 = ((Integer) obj6).intValue();
                                            kotlin.jvm.internal.m.f(WizardEngineCard3, "$this$WizardEngineCard");
                                            if ((iIntValue4 & 17) == 16 && oVar5.E()) {
                                                oVar5.Q();
                                            } else {
                                                x6.x(qf.c.f(R.string.uh_light_title, "Light server"), qf.c.f(R.string.uh_light_desc, "For weaker phones: starts at once and needs a fraction of the memory. Most monsters and animals are still missing; no plugins."), cf.l3.D(), z20, z18, true, false, qf.c.f(R.string.uh_tag_experimental, "Experimental"), "software_light", Integer.valueOf(R.drawable.engine_pumpkin), "Pumpkin MC", aVar13, oVar5, 100859904, 6, 64);
                                            }
                                            break;
                                    }
                                    return vf.r.f34459a;
                                }
                            }), oVar2, 48);
                            aVarB.invoke(oVar2, 6);
                            final kg.a aVar14 = this.D;
                            final boolean z21 = this.E;
                            if (aVar14 != null) {
                                oVar2.W(1638172810);
                                final int i15 = 2;
                                x6.w(z21, t0.f.b(oVar2, 596215406, new kg.f() { // from class: lf.w6
                                    @Override // kg.f
                                    public final Object invoke(Object obj4, Object obj5, Object obj6) throws Throwable {
                                        switch (i15) {
                                            case 0:
                                                x.t WizardEngineCard = (x.t) obj4;
                                                l0.o oVar3 = (l0.o) obj5;
                                                int iIntValue2 = ((Integer) obj6).intValue();
                                                kotlin.jvm.internal.m.f(WizardEngineCard, "$this$WizardEngineCard");
                                                if ((iIntValue2 & 17) == 16 && oVar3.E()) {
                                                    oVar3.Q();
                                                } else {
                                                    x6.x(qf.c.f(R.string.uh_bedrock_title, "Bedrock server"), qf.c.f(R.string.bed109_server_desc, "Only for Minecraft Bedrock (phone, tablet, Windows). Java players cannot join and Paper plugins do not work. Friends must be on the same Wi-Fi."), rc.q(), z21, z18, true, false, qf.c.f(R.string.uh_tag_experimental, "Experimental"), "software_bedrock", Integer.valueOf(R.drawable.engine_bedrock), null, aVar14, oVar3, 100859904, 0, 1088);
                                                }
                                                break;
                                            case 1:
                                                x.t WizardEngineCard2 = (x.t) obj4;
                                                l0.o oVar4 = (l0.o) obj5;
                                                int iIntValue3 = ((Integer) obj6).intValue();
                                                kotlin.jvm.internal.m.f(WizardEngineCard2, "$this$WizardEngineCard");
                                                if ((iIntValue3 & 17) == 16 && oVar4.E()) {
                                                    oVar4.Q();
                                                } else {
                                                    x6.x(qf.c.f(R.string.t_a13f267a53, "Modpack"), qf.c.f(R.string.uh_modpack_desc, "A ready-made set of mods. Players need the same modpack in their game."), a.a.e(), z21, z18, true, true, qf.c.f(R.string.uh_tag_mods, "Mods"), null, Integer.valueOf(R.drawable.engine_modpack), null, aVar14, oVar4, 1769472, 0, 1280);
                                                }
                                                break;
                                            default:
                                                x.t WizardEngineCard3 = (x.t) obj4;
                                                l0.o oVar5 = (l0.o) obj5;
                                                int iIntValue4 = ((Integer) obj6).intValue();
                                                kotlin.jvm.internal.m.f(WizardEngineCard3, "$this$WizardEngineCard");
                                                if ((iIntValue4 & 17) == 16 && oVar5.E()) {
                                                    oVar5.Q();
                                                } else {
                                                    x6.x(qf.c.f(R.string.uh_light_title, "Light server"), qf.c.f(R.string.uh_light_desc, "For weaker phones: starts at once and needs a fraction of the memory. Most monsters and animals are still missing; no plugins."), cf.l3.D(), z21, z18, true, false, qf.c.f(R.string.uh_tag_experimental, "Experimental"), "software_light", Integer.valueOf(R.drawable.engine_pumpkin), "Pumpkin MC", aVar14, oVar5, 100859904, 6, 64);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar2, 48);
                                oVar2.s(false);
                            } else {
                                oVar2.W(-755655581);
                                oVar2.s(false);
                            }
                            kg.a aVar15 = this.F;
                            if (aVar15 != null) {
                                oVar2.W(1638193588);
                                x6.w(false, t0.f.b(oVar2, 2017005709, new ef.m0(1, aVar15, z18)), oVar2, 54);
                                oVar2.s(false);
                            } else {
                                oVar2.W(-755186365);
                                oVar2.s(false);
                            }
                            boolean z22 = (z15 || z20 || z21 || z19) ? false : true;
                            x6.w(z22, t0.f.b(oVar2, 368115497, new v5(z22, z18, cVar)), oVar2, 48);
                            androidx.compose.animation.a.b(ServerWizardSection, (z15 || z21 || z19) ? false : true, null, c0Var, d0Var, null, t0.f.b(oVar2, -1110601117, new kf.o(this.M, 4)), oVar2, (i12 & 14) | 1572864, 18);
                            z14 = false;
                            oVar2.s(false);
                        }
                        oVar2.W(-754015805);
                        oVar2.s(z14);
                    }
                    return vf.r.f34459a;
                }
            }), oVar, 196608, 28);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e(z2, z8, onSelect, onBrowse, aVar, aVar2, aVar3, z10, z11, aVar4, aVar5, z12, aVar6, aVar7, z13, aVar8, i4) { // from class: lf.u6
                public final /* synthetic */ t0.a C;
                public final /* synthetic */ boolean D;
                public final /* synthetic */ boolean E;
                public final /* synthetic */ kg.a F;
                public final /* synthetic */ kg.a G;
                public final /* synthetic */ boolean H;
                public final /* synthetic */ kg.a I;
                public final /* synthetic */ kg.a J;
                public final /* synthetic */ boolean K;
                public final /* synthetic */ kg.a L;

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f27624a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f27625b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ kg.c f27626c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ kg.a f27627d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ t0.a f27628e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ t0.a f27629f;

                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    int iX = l0.p.X(1794049);
                    x6.n(this.f27624a, this.f27625b, this.f27626c, this.f27627d, this.f27628e, this.f27629f, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, (l0.o) obj, iX);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void o(final boolean z2, final long j, final boolean z8, final kg.a onAd, final kg.a onWelcome, final kg.a onSaved, final kg.a onPremium, final kg.a onHome, final kg.a onDismiss, final long j10, final kg.a aVar, l0.o oVar, final int i4) throws Throwable {
        kotlin.jvm.internal.m.f(onAd, "onAd");
        kotlin.jvm.internal.m.f(onWelcome, "onWelcome");
        kotlin.jvm.internal.m.f(onSaved, "onSaved");
        kotlin.jvm.internal.m.f(onPremium, "onPremium");
        kotlin.jvm.internal.m.f(onHome, "onHome");
        kotlin.jvm.internal.m.f(onDismiss, "onDismiss");
        oVar.X(234326520);
        int i10 = i4 | (oVar.h(z2) ? 4 : 2) | (oVar.f(j) ? 32 : 16) | (oVar.h(z8) ? 256 : 128) | (oVar.i(onAd) ? 2048 : 1024) | (oVar.i(onWelcome) ? 16384 : 8192) | (oVar.i(onSaved) ? 131072 : 65536) | (oVar.i(onPremium) ? 1048576 : 524288) | (oVar.i(onHome) ? 8388608 : 4194304) | (oVar.i(onDismiss) ? 67108864 : 33554432) | (oVar.f(j10) ? 536870912 : 268435456);
        char c10 = oVar.i(aVar) ? (char) 4 : (char) 2;
        if ((i10 & 306783379) == 306783378 && (c10 & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            final String strI = cf.j3.i(j10 >= 60 ? j10 : 60L);
            final boolean z10 = j10 >= 300;
            j0.w.a(onDismiss, q.f27367f2, null, t0.f.b(oVar, -90696466, new af.y0(29, onDismiss)), null, q.f27373h2, t0.f.b(oVar, 1946410315, new kg.e() { // from class: lf.y6
                /* JADX WARN: Code duplicated, block: B:100:0x0282  */
                /* JADX WARN: Code duplicated, block: B:109:0x029d  */
                /* JADX WARN: Code duplicated, block: B:113:0x02a3  */
                /* JADX WARN: Code duplicated, block: B:114:0x02a6  */
                /* JADX WARN: Code duplicated, block: B:140:0x03db  */
                /* JADX WARN: Code duplicated, block: B:155:0x040d  */
                /* JADX WARN: Code duplicated, block: B:161:0x028f A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:33:0x00e1  */
                /* JADX WARN: Code duplicated, block: B:46:0x012e  */
                /* JADX WARN: Code duplicated, block: B:83:0x0207  */
                /* JADX WARN: Code duplicated, block: B:96:0x0224  */
                /* JADX WARN: Code duplicated, block: B:99:0x024d  */
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    boolean z11;
                    kg.a aVar2;
                    kg.a aVar3;
                    kg.a aVar4;
                    long j11;
                    l0.o oVar2;
                    String str;
                    Object objI;
                    Object objI2;
                    FillElement fillElement;
                    Context context;
                    Object objI3;
                    String str2;
                    String str3;
                    Object objI4;
                    String str4;
                    String str5;
                    Object objI5;
                    Object objI6;
                    String str6;
                    String str7;
                    Object objI7;
                    Object objI8;
                    boolean z12 = z2;
                    kg.a aVar5 = onWelcome;
                    long j12 = j10;
                    boolean z13 = z10;
                    String str8 = strI;
                    boolean z14 = z8;
                    kg.a aVar6 = onAd;
                    kg.a aVar7 = aVar;
                    long j13 = j;
                    kg.a aVar8 = onSaved;
                    kg.a aVar9 = onPremium;
                    kg.a aVar10 = onHome;
                    l0.o oVar3 = (l0.o) obj;
                    if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                        oVar3.Q();
                    } else {
                        x0.o oVarA = t1.f0.A(kb.a2.o(x0.l.f35300a, kb.a2.l(oVar3)), "start_online_dialog");
                        x.d dVar = x.i.f35174a;
                        x.f fVar = new x.f(12);
                        oVar3.W(-483455358);
                        q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar3);
                        oVar3.W(-1323940314);
                        int i11 = oVar3.P;
                        l0.e1 e1VarO = oVar3.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar = s1.j.f31843b;
                        t0.a aVarH = q1.v0.h(oVarA);
                        oVar3.Z();
                        if (oVar3.O) {
                            oVar3.n(iVar);
                        } else {
                            oVar3.l0();
                        }
                        l0.p.V(h0VarA, s1.j.f31847f, oVar3);
                        l0.p.V(e1VarO, s1.j.f31846e, oVar3);
                        s1.h hVar = s1.j.f31848g;
                        if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i11))) {
                            l.c.r(i11, oVar3, i11, hVar);
                        }
                        l.c.s(0, aVarH, new l0.r1(oVar3), oVar3, 2058660585);
                        if (z12) {
                            oVar3.W(-1498249064);
                            Context context2 = qf.c.f30553c;
                            if (context2 != null) {
                                try {
                                    objI8 = context2.getString(R.string.win_welcome_info);
                                } catch (Throwable th2) {
                                    objI8 = cf.n5.i(th2);
                                }
                                if (objI8 instanceof vf.h) {
                                    objI8 = null;
                                }
                                str6 = (String) objI8;
                                if (str6 == null) {
                                    str6 = "Your first 2 hours over the internet are free. After that, watch one ad to play 2 more hours.";
                                }
                            } else {
                                str6 = "Your first 2 hours over the internet are free. After that, watch one ad to play 2 more hours.";
                            }
                            j0.a7.b(str6, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar3.l(j0.d7.f24060a)).f24016k, oVar3, 384, 0, 65530);
                            Context context3 = qf.c.f30553c;
                            if (context3 != null) {
                                try {
                                    objI7 = context3.getString(R.string.win_welcome_button);
                                } catch (Throwable th3) {
                                    objI7 = cf.n5.i(th3);
                                }
                                if (objI7 instanceof vf.h) {
                                    objI7 = null;
                                }
                                str7 = (String) objI7;
                                if (str7 == null) {
                                    str7 = "Start: first 2 hours free";
                                }
                            } else {
                                str7 = "Start: first 2 hours free";
                            }
                            aVar2 = aVar8;
                            z11 = false;
                            aVar3 = aVar9;
                            aVar4 = aVar10;
                            oVar2 = oVar3;
                            of.l.b(str7, aVar5, t1.f0.A(androidx.compose.foundation.layout.c.f1153a, "start_welcome"), null, cf.j3.l(), false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 384, 488);
                            oVar2.s(false);
                            j11 = j13;
                        } else {
                            z11 = false;
                            aVar2 = aVar8;
                            aVar3 = aVar9;
                            aVar4 = aVar10;
                            String str9 = "Preparing Ad…";
                            if (j12 > 0) {
                                oVar3.W(-1497689793);
                                String strB = z13 ? qf.c.b(new Object[]{str8}, R.string.win_end_info, "Internet play ends in %1$s. One ad sets it to 2 hours from now.") : qf.c.b(new Object[]{str8}, R.string.win_end_short_info, "Internet play ends in %1$s, too soon to start the server. One ad gives you 2 hours from now.");
                                long j14 = of.k.f28743u;
                                j0.a7.b(strB, null, j14, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar3.l(j0.d7.f24060a)).f24016k, oVar3, 384, 0, 65530);
                                if (z14) {
                                    Context context4 = qf.c.f30553c;
                                    if (context4 != null) {
                                        try {
                                            objI4 = context4.getString(R.string.t_da25c8d0dc);
                                        } catch (Throwable th4) {
                                            objI4 = cf.n5.i(th4);
                                        }
                                        if (objI4 instanceof vf.h) {
                                            objI4 = null;
                                        }
                                        str = (String) objI4;
                                        if (str != null) {
                                        }
                                    }
                                    fillElement = androidx.compose.foundation.layout.c.f1153a;
                                    j11 = j13;
                                    of.l.b(str9, aVar6, t1.f0.A(fillElement, "start_ad"), null, nh.j(), false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar3, 384, 488);
                                    oVar2 = oVar3;
                                    if (z13) {
                                        oVar2.W(1060097339);
                                        of.l.b(qf.c.b(new Object[]{str8}, R.string.win_end_rest, "Start for the remaining %1$s"), aVar7, t1.f0.A(fillElement, "start_rest"), null, nh.k(), false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 384, 488);
                                        oVar2 = oVar2;
                                        oVar2.s(false);
                                    } else {
                                        oVar2.W(-1496530579);
                                        oVar2.s(false);
                                    }
                                    context = qf.c.f30553c;
                                    if (context != null) {
                                        try {
                                            objI3 = context.getString(R.string.win_full_ad_note);
                                        } catch (Throwable th5) {
                                            objI3 = cf.n5.i(th5);
                                        }
                                        if (objI3 instanceof vf.h) {
                                            objI3 = null;
                                        }
                                        str2 = (String) objI3;
                                        if (str2 == null) {
                                            str3 = "A full ad = 2 h of play. Without ads: bought hours or Premium.";
                                        } else {
                                            str3 = str2;
                                        }
                                    } else {
                                        str3 = "A full ad = 2 h of play. Without ads: bought hours or Premium.";
                                    }
                                    j0.a7.b(str3, null, j14, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                    oVar2.s(false);
                                } else if (z13) {
                                    Context context5 = qf.c.f30553c;
                                    if (context5 != null) {
                                        try {
                                            objI2 = context5.getString(R.string.win_end_extend);
                                        } catch (Throwable th6) {
                                            objI2 = cf.n5.i(th6);
                                        }
                                        if (objI2 instanceof vf.h) {
                                            objI2 = null;
                                        }
                                        str = (String) objI2;
                                        if (str == null) {
                                            str = "Start for 2 h from now (ad)";
                                        }
                                    } else {
                                        str = "Start for 2 h from now (ad)";
                                    }
                                } else {
                                    Context context6 = qf.c.f30553c;
                                    if (context6 != null) {
                                        try {
                                            objI = context6.getString(R.string.win_extend_button);
                                        } catch (Throwable th7) {
                                            objI = cf.n5.i(th7);
                                        }
                                        if (objI instanceof vf.h) {
                                            objI = null;
                                        }
                                        str = (String) objI;
                                        if (str == null) {
                                            str = "Watch an ad and play 2 hours again";
                                        }
                                    } else {
                                        str = "Watch an ad and play 2 hours again";
                                    }
                                }
                                str9 = str;
                                fillElement = androidx.compose.foundation.layout.c.f1153a;
                                j11 = j13;
                                of.l.b(str9, aVar6, t1.f0.A(fillElement, "start_ad"), null, nh.j(), false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar3, 384, 488);
                                oVar2 = oVar3;
                                if (z13) {
                                    oVar2.W(1060097339);
                                    of.l.b(qf.c.b(new Object[]{str8}, R.string.win_end_rest, "Start for the remaining %1$s"), aVar7, t1.f0.A(fillElement, "start_rest"), null, nh.k(), false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 384, 488);
                                    oVar2 = oVar2;
                                    oVar2.s(false);
                                } else {
                                    oVar2.W(-1496530579);
                                    oVar2.s(false);
                                }
                                context = qf.c.f30553c;
                                if (context != null) {
                                    objI3 = context.getString(R.string.win_full_ad_note);
                                    if (objI3 instanceof vf.h) {
                                        objI3 = null;
                                    }
                                    str2 = (String) objI3;
                                    if (str2 == null) {
                                        str3 = "A full ad = 2 h of play. Without ads: bought hours or Premium.";
                                    } else {
                                        str3 = str2;
                                    }
                                } else {
                                    str3 = "A full ad = 2 h of play. Without ads: bought hours or Premium.";
                                }
                                j0.a7.b(str3, null, j14, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                oVar2.s(false);
                            } else {
                                j11 = j13;
                                oVar3.W(-1496259887);
                                String strF = qf.c.f(R.string.win_start_info, "The 2 hours keep counting down even when the server is off. During them you can stop and restart the server without another ad.");
                                long j15 = of.k.f28743u;
                                l0.i2 i2Var = j0.d7.f24060a;
                                j0.a7.b(strF, null, j15, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar3.l(i2Var)).f24016k, oVar3, 384, 0, 65530);
                                of.l.b(z14 ? qf.c.f(R.string.t_da25c8d0dc, "Preparing Ad…") : qf.c.f(R.string.win_ad_button, "Watch an ad and play 2 hours over the internet"), aVar6, t1.f0.A(androidx.compose.foundation.layout.c.f1153a, "start_ad"), null, nh.j(), false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar3, 384, 488);
                                oVar2 = oVar3;
                                j0.a7.b(qf.c.f(R.string.win_full_ad_note, "A full ad = 2 h of play. Without ads: bought hours or Premium."), null, j15, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar2, 384, 0, 65530);
                                oVar2.s(false);
                            }
                        }
                        if (j11 > 0) {
                            oVar2.W(1060140308);
                            x6.p(384, v6.a.k(), qf.c.b(new Object[]{cf.j3.i(j11)}, R.string.win_use_saved, "Use bought time (%1$s)"), "start_saved", aVar2, oVar2);
                            oVar2.s(z11);
                        } else {
                            oVar2.W(-1495205267);
                            oVar2.s(z11);
                        }
                        h1.f fVarR = cf.j5.r();
                        Context context7 = qf.c.f30553c;
                        if (context7 != null) {
                            try {
                                objI6 = context7.getString(R.string.win_premium);
                            } catch (Throwable th8) {
                                objI6 = cf.n5.i(th8);
                            }
                            if (objI6 instanceof vf.h) {
                                objI6 = null;
                            }
                            str4 = (String) objI6;
                            if (str4 == null) {
                                str4 = "Premium without ads";
                            }
                        } else {
                            str4 = "Premium without ads";
                        }
                        l0.o oVar4 = oVar2;
                        x6.p(384, fVarR, str4, "start_premium", aVar3, oVar4);
                        h1.f fVarJ = ea.z.j();
                        Context context8 = qf.c.f30553c;
                        if (context8 != null) {
                            try {
                                objI5 = context8.getString(R.string.win_home);
                            } catch (Throwable th9) {
                                objI5 = cf.n5.i(th9);
                            }
                            if (objI5 instanceof vf.h) {
                                objI5 = null;
                            }
                            str5 = (String) objI5;
                            if (str5 == null) {
                                str5 = "Play at home over Wi-Fi for free";
                            }
                        } else {
                            str5 = "Play at home over Wi-Fi for free";
                        }
                        x6.p(384, fVarJ, str5, "start_home", aVar4, oVar4);
                        l.c.w(oVar4, z11, true, z11, z11);
                    }
                    return vf.r.f34459a;
                }
            }), of.h0.a(22), of.k.f28725b, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, ((i10 >> 24) & 14) | 102435888, 0, 15892);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e(z2, j, z8, onAd, onWelcome, onSaved, onPremium, onHome, onDismiss, j10, aVar, i4) { // from class: lf.z6
                public final /* synthetic */ kg.a C;
                public final /* synthetic */ kg.a D;
                public final /* synthetic */ kg.a E;
                public final /* synthetic */ long F;
                public final /* synthetic */ kg.a G;

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f27827a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f27828b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f27829c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ kg.a f27830d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ kg.a f27831e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ kg.a f27832f;

                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    int iX = l0.p.X(1);
                    x6.o(this.f27827a, this.f27828b, this.f27829c, this.f27830d, this.f27831e, this.f27832f, this.C, this.D, this.E, this.F, this.G, (l0.o) obj, iX);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void p(int i4, h1.f fVar, String str, String str2, kg.a aVar, l0.o oVar) throws Throwable {
        String str3;
        oVar.X(-799578548);
        int i10 = i4 | (oVar.g(fVar) ? 4 : 2) | (oVar.g(str) ? 32 : 16) | (oVar.i(aVar) ? 2048 : 1024);
        if ((i10 & 1171) == 1170 && oVar.E()) {
            oVar.Q();
            str3 = str2;
        } else {
            str3 = str2;
            x0.o oVarA = t1.f0.A(androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.c.f1153a, 50, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), str3);
            long j = of.k.f28729f;
            of.f0.j(aVar, oVarA, false, of.h0.a(16), j0.n0.e(0L, j, oVar, 13), pj.b(1, d1.u.c(0.35f, j)), null, null, t0.f.b(oVar, -1721052994, new af.t0(14, fVar, str)), oVar, ((i10 >> 9) & 14) | 806879232, 420);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new t1(fVar, str, str3, aVar, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0276  */
    /* JADX WARN: Code duplicated, block: B:167:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:168:0x0301  */
    /* JADX WARN: Code duplicated, block: B:171:0x0309  */
    /* JADX WARN: Code duplicated, block: B:172:0x030b  */
    /* JADX WARN: Code duplicated, block: B:175:0x0313  */
    /* JADX WARN: Code duplicated, block: B:176:0x0315  */
    /* JADX WARN: Code duplicated, block: B:182:0x0323  */
    /* JADX WARN: Code duplicated, block: B:185:0x0348  */
    /* JADX WARN: Code duplicated, block: B:186:0x034a  */
    /* JADX WARN: Code duplicated, block: B:190:0x0354  */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x029e, code lost:
    
        if (r4 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02bf, code lost:
    
        if (r4 == null) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02de, code lost:
    
        if (r4 == null) goto L163;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void q(ze.k0 r29, xe.i r30, kg.a r31, kg.a r32, x0.o r33, boolean r34, boolean r35, boolean r36, l0.o r37, int r38) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 946
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf.x6.q(ze.k0, xe.i, kg.a, kg.a, x0.o, boolean, boolean, boolean, l0.o, int):void");
    }

    public static final void r(gf.l2 model, kg.a onClose, l0.o oVar, int i4) throws Throwable {
        boolean z2;
        kg.a aVar;
        kotlin.jvm.internal.m.f(model, "model");
        kotlin.jvm.internal.m.f(onClose, "onClose");
        oVar.X(-121557619);
        if (((i4 | (oVar.i(model) ? 4 : 2)) & 19) == 18 && oVar.E()) {
            oVar.Q();
            aVar = onClose;
        } else {
            l0.t0 t0VarY = l0.p.y(model.O1, oVar);
            Context context = (Context) oVar.l(t1.n0.f32617b);
            t1.y0 y0Var = (t1.y0) oVar.l(t1.c1.f32533d);
            oVar.W(1890788296);
            androidx.lifecycle.h1 h1VarA = m4.b.a(oVar);
            if (h1VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            androidx.lifecycle.c1 c1VarH = cf.e1.h(h1VarA, oVar);
            oVar.W(1729797275);
            androidx.lifecycle.z0 z0VarA = cf.a5.A(bf.p3.class, h1VarA, null, c1VarH, h1VarA instanceof androidx.lifecycle.j ? ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras() : l4.a.f26537b, oVar);
            oVar.s(false);
            oVar.s(false);
            bf.p3 p3Var = (bf.p3) z0VarA;
            Object objY = l0.p.y(p3Var.f2649b, oVar);
            Object objY2 = l0.p.y(p3Var.f2650c, oVar);
            l0.t0 t0VarY2 = l0.p.y(p3Var.f2656i, oVar);
            p3Var.f2648a.f2367b.getClass();
            boolean z8 = bf.q0.d() != null;
            oVar.W(-1224400529);
            boolean zH = oVar.h(z8) | oVar.i(p3Var) | oVar.g(objY) | oVar.g(objY2);
            Object objM = oVar.M();
            if (zH || objM == l0.k.f26310a) {
                z2 = z8;
                Object c7Var = new c7(0, p3Var, objY, objY2, z2);
                oVar.i0(c7Var);
                objM = c7Var;
            } else {
                z2 = z8;
            }
            oVar.s(false);
            long j = of.k.f28725b;
            aVar = onClose;
            j0.w.a(aVar, t0.f.b(oVar, -1233216443, new d7(onClose, 0, (byte) 0)), null, null, q.f27384k2, q.f27388l2, t0.f.b(oVar, 603045216, new gf.u2(z2, (kg.a) objM, context, y0Var, model, t0VarY2, t0VarY)), of.h0.a(22), j, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102457398, 0, 15884);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kf.w(model, aVar, i4, 1);
        }
    }

    public static final void s(xe.g config, kg.a onDismiss, boolean z2, gf.h3 h3Var, l0.o oVar, int i4, int i10) throws Throwable {
        int i11;
        boolean z8;
        gf.h3 h3Var2;
        l0.o oVar2;
        boolean z10;
        boolean z11;
        gf.h3 h3Var3;
        l0.o0 o0Var = l0.o0.f26392e;
        kotlin.jvm.internal.m.f(config, "config");
        kotlin.jvm.internal.m.f(onDismiss, "onDismiss");
        oVar.X(810634431);
        if ((i4 & 6) == 0) {
            i11 = (oVar.g(config) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar.i(onDismiss) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            if ((i10 & 4) == 0) {
                z8 = z2;
                int i12 = oVar.h(z8) ? 256 : 128;
                i11 |= i12;
            } else {
                z8 = z2;
            }
            i11 |= i12;
        } else {
            z8 = z2;
        }
        if ((i4 & 3072) == 0) {
            if ((i10 & 8) == 0) {
                h3Var2 = h3Var;
                int i13 = oVar.i(h3Var2) ? 2048 : 1024;
                i11 |= i13;
            } else {
                h3Var2 = h3Var;
            }
            i11 |= i13;
        } else {
            h3Var2 = h3Var;
        }
        if ((i11 & 1171) == 1170 && oVar.E()) {
            oVar.Q();
            z11 = z8;
            h3Var3 = h3Var2;
        } else {
            oVar.S();
            if ((i4 & 1) == 0 || oVar.C()) {
                if ((i10 & 4) != 0) {
                    z8 = config.f35967o;
                    i11 &= -897;
                }
                int i14 = i11;
                boolean z12 = z8;
                if ((i10 & 8) != 0) {
                    oVar.W(1890788296);
                    androidx.lifecycle.h1 h1VarA = m4.b.a(oVar);
                    if (h1VarA == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    androidx.lifecycle.c1 c1VarH = cf.e1.h(h1VarA, oVar);
                    oVar.W(1729797275);
                    androidx.lifecycle.z0 z0VarA = cf.a5.A(gf.h3.class, h1VarA, null, c1VarH, h1VarA instanceof androidx.lifecycle.j ? ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras() : l4.a.f26537b, oVar);
                    oVar2 = oVar;
                    oVar2.s(false);
                    oVar2.s(false);
                    h3Var2 = (gf.h3) z0VarA;
                    i11 = i14 & (-7169);
                    z10 = z12;
                } else {
                    oVar2 = oVar;
                    z10 = z12;
                    i11 = i14;
                }
            } else {
                oVar.Q();
                if ((i10 & 4) != 0) {
                    i11 &= -897;
                }
                if ((i10 & 8) != 0) {
                    i11 &= -7169;
                }
                z10 = z8;
                oVar2 = oVar;
            }
            oVar2.t();
            oVar2.W(1849434622);
            Object objM = oVar2.M();
            l0.o0 o0Var2 = l0.k.f26310a;
            if (objM == o0Var2) {
                objM = l0.p.M(Boolean.valueOf(z10), o0Var);
                oVar2.i0(objM);
            }
            l0.t0 t0Var = (l0.t0) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH == o0Var2) {
                List listK = cf.j5.k(config.f35968p);
                ArrayList arrayList = new ArrayList(wf.n.T(listK, 10));
                Iterator it = listK.iterator();
                while (it.hasNext()) {
                    arrayList.add(((jk) it.next()).f4087a);
                }
                objH = l0.p.M(arrayList, o0Var);
                oVar2.i0(objH);
            }
            l0.t0 t0Var2 = (l0.t0) objH;
            Object objH2 = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH2 == o0Var2) {
                objH2 = l0.p.M("", o0Var);
                oVar2.i0(objH2);
            }
            l0.t0 t0Var3 = (l0.t0) objH2;
            Object objH3 = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH3 == o0Var2) {
                objH3 = l0.p.M(Boolean.FALSE, o0Var);
                oVar2.i0(objH3);
            }
            l0.t0 t0Var4 = (l0.t0) objH3;
            Object objH4 = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH4 == o0Var2) {
                objH4 = l0.p.M(null, o0Var);
                oVar2.i0(objH4);
            }
            l0.t0 t0Var5 = (l0.t0) objH4;
            oVar2.s(false);
            oVar2.W(773894976);
            oVar2.W(-492369756);
            Object objM2 = oVar2.M();
            if (objM2 == o0Var2) {
                objM2 = s.f0.s(l0.p.A(oVar2), oVar2);
            }
            oVar2.s(false);
            zg.d dVar = ((l0.w) objM2).f26446a;
            oVar2.s(false);
            d1.m0 m0VarA = of.h0.a(22.0f);
            long j = of.k.f28725b;
            oVar2.W(-1633490746);
            boolean z13 = (i11 & 112) == 32;
            Object objM3 = oVar2.M();
            if (z13 || objM3 == o0Var2) {
                objM3 = new af.j3(onDismiss, t0Var4, 8);
                oVar2.i0(objM3);
            }
            oVar2.s(false);
            gf.h3 h3Var4 = h3Var2;
            j0.w.a((kg.a) objM3, t0.f.b(oVar2, 323306871, new kf.m(dVar, h3Var4, config, onDismiss, t0Var4, t0Var, t0Var3, t0Var5, t0Var2, 1)), null, t0.f.b(oVar2, 661594421, new af.d3(onDismiss, t0Var4, 1)), null, x.f27721h, t0.f.b(oVar2, 1169025746, new af.o0(config, t0Var, t0Var2, t0Var3, t0Var4, t0Var5, 5)), m0VarA, j, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102435888, 0, 15892);
            z11 = z10;
            h3Var3 = h3Var4;
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new ef.r0(config, onDismiss, z11, h3Var3, i4, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:102:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:106:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:109:0x0200  */
    /* JADX WARN: Code duplicated, block: B:113:0x023d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0250 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x0252  */
    /* JADX WARN: Code duplicated, block: B:118:0x028d  */
    /* JADX WARN: Code duplicated, block: B:120:0x029c  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:76:0x010b  */
    /* JADX WARN: Code duplicated, block: B:78:0x010e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0111  */
    /* JADX WARN: Code duplicated, block: B:81:0x0115  */
    /* JADX WARN: Code duplicated, block: B:82:0x0118  */
    /* JADX WARN: Code duplicated, block: B:85:0x011d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0120  */
    /* JADX WARN: Code duplicated, block: B:89:0x0132  */
    /* JADX WARN: Code duplicated, block: B:92:0x017d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0185  */
    /* JADX WARN: Code duplicated, block: B:95:0x018f  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a4  */
    public static final void t(final boolean z2, final kg.c onEnabledChange, final List names, final kg.c onNamesChange, final String draft, final kg.c onDraftChange, final boolean z8, boolean z10, boolean z11, boolean z12, l0.o oVar, final int i4, final int i10) throws Throwable {
        boolean z13;
        int i11;
        boolean z14;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z15;
        boolean z16;
        boolean z17;
        Object objM;
        l0.o0 o0Var;
        l0.t0 t0Var;
        int i16;
        boolean z18;
        boolean z19;
        final boolean z20;
        final boolean z21;
        final boolean z22;
        boolean zG;
        Object objM2;
        l0.o0 o0Var2;
        boolean z23;
        boolean zG2;
        Object objM3;
        String strF;
        long j;
        l0.i1 i1VarW;
        l0.o oVar2 = oVar;
        kotlin.jvm.internal.m.f(onEnabledChange, "onEnabledChange");
        kotlin.jvm.internal.m.f(names, "names");
        kotlin.jvm.internal.m.f(onNamesChange, "onNamesChange");
        kotlin.jvm.internal.m.f(draft, "draft");
        kotlin.jvm.internal.m.f(onDraftChange, "onDraftChange");
        oVar2.X(1542680896);
        int i17 = (oVar2.h(z2) ? 4 : 2) | i4;
        if ((i4 & 48) == 0) {
            i17 |= oVar2.i(onEnabledChange) ? 32 : 16;
        }
        int i18 = i17 | (oVar2.i(names) ? 256 : 128);
        if ((i4 & 3072) == 0) {
            i18 |= oVar2.i(onNamesChange) ? 2048 : 1024;
        }
        int i19 = i18 | (oVar2.g(draft) ? 16384 : 8192);
        if ((196608 & i4) == 0) {
            i19 |= oVar2.i(onDraftChange) ? 131072 : 65536;
        }
        int i20 = i19 | (oVar2.h(z8) ? 1048576 : 524288);
        int i21 = i10 & 128;
        if (i21 != 0) {
            i11 = i20 | 12582912;
            z13 = z10;
        } else {
            z13 = z10;
            i11 = i20 | (oVar2.h(z13) ? 8388608 : 4194304);
        }
        int i22 = i10 & 256;
        if (i22 == 0) {
            if ((100663296 & i4) == 0) {
                z14 = z11;
                i11 |= oVar2.h(z14) ? 67108864 : 33554432;
            }
            i12 = i10 & 512;
            if (i12 != 0) {
                i14 = i11 | 805306368;
            } else {
                if ((i4 & 805306368) == 0) {
                    int i23 = i11;
                    if (oVar2.h(z12)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i13 = i23 | i15;
                } else {
                    i13 = i11;
                }
                i14 = i13;
            }
            if ((i14 & 306783379) == 306783378 || !oVar2.E()) {
                if (i21 != 0) {
                    z15 = true;
                } else {
                    z15 = z13;
                }
                if (i22 != 0) {
                    z16 = true;
                } else {
                    z16 = z14;
                }
                if (i12 != 0) {
                    z17 = false;
                } else {
                    z17 = z12;
                }
                Object[] objArr = new Object[0];
                oVar2.W(1849434622);
                objM = oVar2.M();
                o0Var = l0.k.f26310a;
                if (objM == o0Var) {
                    objM = new y1(23);
                    oVar2.i0(objM);
                }
                oVar2.s(false);
                t0Var = (l0.t0) we.c.k(objArr, null, (kg.a) objM, oVar2, 6);
                i16 = (i14 >> 6) & 458752;
                z18 = z15;
                u2.V(qf.c.f(R.string.t_53c2ad308e, "Whitelist"), qf.c.f(R.string.t_271442cfbc, "Allow only listed players to join"), z2, onEnabledChange, cf.e1.v(), z18, oVar2, ((i14 << 6) & 8064) | i16, 0);
                if (z16) {
                    oVar2.W(1857183198);
                    if (z8) {
                        strF = qf.c.f(R.string.t_56ff812328, "Names are verified as Minecraft accounts when saved. Server operators can bypass Minecraft's whitelist.");
                    } else {
                        strF = qf.c.f(R.string.t_a3f9af767d, "Offline mode does not verify account ownership. Names are case-sensitive and can be impersonated. Server operators can bypass the whitelist.");
                    }
                    a2.b0 b0Var = ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l;
                    if (z8) {
                        j = of.k.f28743u;
                    } else {
                        j = of.k.A;
                    }
                    j0.a7.b(strF, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar2, 0, 0, 65530);
                    z19 = false;
                    oVar2.s(false);
                } else {
                    z19 = false;
                    oVar2.W(1857679074);
                    oVar2.s(false);
                }
                if (z17) {
                    oVar2.W(1857744887);
                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                    oVar2.W(5004770);
                    zG = oVar2.g(t0Var);
                    objM2 = oVar2.M();
                    if (zG) {
                        o0Var2 = o0Var;
                    } else {
                        o0Var2 = o0Var;
                        if (objM2 == o0Var2) {
                        }
                        oVar2.s(z19);
                        of.f0.j((kg.a) objM2, fillElement, z18, null, null, null, null, null, x.f27714a, oVar2, ((i14 >> 15) & 896) | 805306416, 504);
                        if (((Boolean) t0Var.getValue()).booleanValue()) {
                            oVar2.W(752670698);
                            oVar2.W(5004770);
                            zG2 = oVar2.g(t0Var);
                            objM3 = oVar2.M();
                            if (zG2 || objM3 == o0Var2) {
                                objM3 = new z4(t0Var, 8);
                                oVar2.i0(objM3);
                            }
                            oVar2.s(z19);
                            q2.p pVar = new q2.p(7);
                            z23 = z19;
                            h7 h7Var = new h7(t0Var, z2, names, onNamesChange, draft, onDraftChange, z18, 1);
                            z18 = z18;
                            cf.j5.a((kg.a) objM3, pVar, t0.f.b(oVar2, 1227074884, h7Var), oVar2, 432);
                            oVar2.s(z23);
                        } else {
                            z23 = z19;
                            oVar2.W(1859010338);
                            oVar2.s(z23);
                        }
                        oVar2.s(z23);
                        oVar2 = oVar2;
                    }
                    objM2 = new z4(t0Var, 7);
                    oVar2.i0(objM2);
                    oVar2.s(z19);
                    of.f0.j((kg.a) objM2, fillElement, z18, null, null, null, null, null, x.f27714a, oVar2, ((i14 >> 15) & 896) | 805306416, 504);
                    if (((Boolean) t0Var.getValue()).booleanValue()) {
                        oVar2.W(752670698);
                        oVar2.W(5004770);
                        zG2 = oVar2.g(t0Var);
                        objM3 = oVar2.M();
                        if (zG2) {
                            objM3 = new z4(t0Var, 8);
                            oVar2.i0(objM3);
                        } else {
                            objM3 = new z4(t0Var, 8);
                            oVar2.i0(objM3);
                        }
                        oVar2.s(z19);
                        q2.p pVar2 = new q2.p(7);
                        z23 = z19;
                        h7 h7Var2 = new h7(t0Var, z2, names, onNamesChange, draft, onDraftChange, z18, 1);
                        z18 = z18;
                        cf.j5.a((kg.a) objM3, pVar2, t0.f.b(oVar2, 1227074884, h7Var2), oVar2, 432);
                        oVar2.s(z23);
                    } else {
                        z23 = z19;
                        oVar2.W(1859010338);
                        oVar2.s(z23);
                    }
                    oVar2.s(z23);
                    oVar2 = oVar2;
                } else {
                    oVar2.W(1859025280);
                    int i24 = i14 >> 3;
                    u(z2, names, onNamesChange, draft, onDraftChange, z18, oVar2, (i14 & 14) | (i24 & 112) | (i24 & 896) | (i24 & 7168) | (i24 & 57344) | i16);
                    oVar2.s(z19);
                }
                z20 = z18;
                z21 = z16;
                z22 = z17;
            } else {
                oVar2.Q();
                z22 = z12;
                z20 = z13;
                z21 = z14;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: lf.i7
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        ((Integer) obj2).getClass();
                        x6.t(z2, onEnabledChange, names, onNamesChange, draft, onDraftChange, z8, z20, z21, z22, (l0.o) obj, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i11 |= 100663296;
        z14 = z11;
        i12 = i10 & 512;
        if (i12 != 0) {
            i14 = i11 | 805306368;
        } else {
            if ((i4 & 805306368) == 0) {
                int i25 = i11;
                if (oVar2.h(z12)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i13 = i25 | i15;
            } else {
                i13 = i11;
            }
            i14 = i13;
        }
        if ((i14 & 306783379) == 306783378) {
            if (i21 != 0) {
                z15 = true;
            } else {
                z15 = z13;
            }
            if (i22 != 0) {
                z16 = true;
            } else {
                z16 = z14;
            }
            if (i12 != 0) {
                z17 = false;
            } else {
                z17 = z12;
            }
            Object[] objArr2 = new Object[0];
            oVar2.W(1849434622);
            objM = oVar2.M();
            o0Var = l0.k.f26310a;
            if (objM == o0Var) {
                objM = new y1(23);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            t0Var = (l0.t0) we.c.k(objArr2, null, (kg.a) objM, oVar2, 6);
            i16 = (i14 >> 6) & 458752;
            z18 = z15;
            u2.V(qf.c.f(R.string.t_53c2ad308e, "Whitelist"), qf.c.f(R.string.t_271442cfbc, "Allow only listed players to join"), z2, onEnabledChange, cf.e1.v(), z18, oVar2, ((i14 << 6) & 8064) | i16, 0);
            if (z16) {
                oVar2.W(1857183198);
                if (z8) {
                    strF = qf.c.f(R.string.t_56ff812328, "Names are verified as Minecraft accounts when saved. Server operators can bypass Minecraft's whitelist.");
                } else {
                    strF = qf.c.f(R.string.t_a3f9af767d, "Offline mode does not verify account ownership. Names are case-sensitive and can be impersonated. Server operators can bypass the whitelist.");
                }
                a2.b0 b0Var2 = ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l;
                if (z8) {
                    j = of.k.f28743u;
                } else {
                    j = of.k.A;
                }
                j0.a7.b(strF, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var2, oVar2, 0, 0, 65530);
                z19 = false;
                oVar2.s(false);
            } else {
                z19 = false;
                oVar2.W(1857679074);
                oVar2.s(false);
            }
            if (z17) {
                oVar2.W(1857744887);
                FillElement fillElement2 = androidx.compose.foundation.layout.c.f1153a;
                oVar2.W(5004770);
                zG = oVar2.g(t0Var);
                objM2 = oVar2.M();
                if (zG) {
                    o0Var2 = o0Var;
                    if (objM2 == o0Var2) {
                    }
                    oVar2.s(z19);
                    of.f0.j((kg.a) objM2, fillElement2, z18, null, null, null, null, null, x.f27714a, oVar2, ((i14 >> 15) & 896) | 805306416, 504);
                    if (((Boolean) t0Var.getValue()).booleanValue()) {
                        oVar2.W(752670698);
                        oVar2.W(5004770);
                        zG2 = oVar2.g(t0Var);
                        objM3 = oVar2.M();
                        if (zG2) {
                            objM3 = new z4(t0Var, 8);
                            oVar2.i0(objM3);
                        } else {
                            objM3 = new z4(t0Var, 8);
                            oVar2.i0(objM3);
                        }
                        oVar2.s(z19);
                        q2.p pVar3 = new q2.p(7);
                        z23 = z19;
                        h7 h7Var3 = new h7(t0Var, z2, names, onNamesChange, draft, onDraftChange, z18, 1);
                        z18 = z18;
                        cf.j5.a((kg.a) objM3, pVar3, t0.f.b(oVar2, 1227074884, h7Var3), oVar2, 432);
                        oVar2.s(z23);
                    } else {
                        z23 = z19;
                        oVar2.W(1859010338);
                        oVar2.s(z23);
                    }
                    oVar2.s(z23);
                    oVar2 = oVar2;
                } else {
                    o0Var2 = o0Var;
                }
                objM2 = new z4(t0Var, 7);
                oVar2.i0(objM2);
                oVar2.s(z19);
                of.f0.j((kg.a) objM2, fillElement2, z18, null, null, null, null, null, x.f27714a, oVar2, ((i14 >> 15) & 896) | 805306416, 504);
                if (((Boolean) t0Var.getValue()).booleanValue()) {
                    oVar2.W(752670698);
                    oVar2.W(5004770);
                    zG2 = oVar2.g(t0Var);
                    objM3 = oVar2.M();
                    if (zG2) {
                        objM3 = new z4(t0Var, 8);
                        oVar2.i0(objM3);
                    } else {
                        objM3 = new z4(t0Var, 8);
                        oVar2.i0(objM3);
                    }
                    oVar2.s(z19);
                    q2.p pVar4 = new q2.p(7);
                    z23 = z19;
                    h7 h7Var4 = new h7(t0Var, z2, names, onNamesChange, draft, onDraftChange, z18, 1);
                    z18 = z18;
                    cf.j5.a((kg.a) objM3, pVar4, t0.f.b(oVar2, 1227074884, h7Var4), oVar2, 432);
                    oVar2.s(z23);
                } else {
                    z23 = z19;
                    oVar2.W(1859010338);
                    oVar2.s(z23);
                }
                oVar2.s(z23);
                oVar2 = oVar2;
            } else {
                oVar2.W(1859025280);
                int i26 = i14 >> 3;
                u(z2, names, onNamesChange, draft, onDraftChange, z18, oVar2, (i14 & 14) | (i26 & 112) | (i26 & 896) | (i26 & 7168) | (i26 & 57344) | i16);
                oVar2.s(z19);
            }
            z20 = z18;
            z21 = z16;
            z22 = z17;
        } else {
            if (i21 != 0) {
                z15 = true;
            } else {
                z15 = z13;
            }
            if (i22 != 0) {
                z16 = true;
            } else {
                z16 = z14;
            }
            if (i12 != 0) {
                z17 = false;
            } else {
                z17 = z12;
            }
            Object[] objArr3 = new Object[0];
            oVar2.W(1849434622);
            objM = oVar2.M();
            o0Var = l0.k.f26310a;
            if (objM == o0Var) {
                objM = new y1(23);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            t0Var = (l0.t0) we.c.k(objArr3, null, (kg.a) objM, oVar2, 6);
            i16 = (i14 >> 6) & 458752;
            z18 = z15;
            u2.V(qf.c.f(R.string.t_53c2ad308e, "Whitelist"), qf.c.f(R.string.t_271442cfbc, "Allow only listed players to join"), z2, onEnabledChange, cf.e1.v(), z18, oVar2, ((i14 << 6) & 8064) | i16, 0);
            if (z16) {
                oVar2.W(1857183198);
                if (z8) {
                    strF = qf.c.f(R.string.t_56ff812328, "Names are verified as Minecraft accounts when saved. Server operators can bypass Minecraft's whitelist.");
                } else {
                    strF = qf.c.f(R.string.t_a3f9af767d, "Offline mode does not verify account ownership. Names are case-sensitive and can be impersonated. Server operators can bypass the whitelist.");
                }
                a2.b0 b0Var3 = ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l;
                if (z8) {
                    j = of.k.f28743u;
                } else {
                    j = of.k.A;
                }
                j0.a7.b(strF, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var3, oVar2, 0, 0, 65530);
                z19 = false;
                oVar2.s(false);
            } else {
                z19 = false;
                oVar2.W(1857679074);
                oVar2.s(false);
            }
            if (z17) {
                oVar2.W(1857744887);
                FillElement fillElement3 = androidx.compose.foundation.layout.c.f1153a;
                oVar2.W(5004770);
                zG = oVar2.g(t0Var);
                objM2 = oVar2.M();
                if (zG) {
                    o0Var2 = o0Var;
                    if (objM2 == o0Var2) {
                    }
                    oVar2.s(z19);
                    of.f0.j((kg.a) objM2, fillElement3, z18, null, null, null, null, null, x.f27714a, oVar2, ((i14 >> 15) & 896) | 805306416, 504);
                    if (((Boolean) t0Var.getValue()).booleanValue()) {
                        oVar2.W(752670698);
                        oVar2.W(5004770);
                        zG2 = oVar2.g(t0Var);
                        objM3 = oVar2.M();
                        if (zG2) {
                            objM3 = new z4(t0Var, 8);
                            oVar2.i0(objM3);
                        } else {
                            objM3 = new z4(t0Var, 8);
                            oVar2.i0(objM3);
                        }
                        oVar2.s(z19);
                        q2.p pVar5 = new q2.p(7);
                        z23 = z19;
                        h7 h7Var5 = new h7(t0Var, z2, names, onNamesChange, draft, onDraftChange, z18, 1);
                        z18 = z18;
                        cf.j5.a((kg.a) objM3, pVar5, t0.f.b(oVar2, 1227074884, h7Var5), oVar2, 432);
                        oVar2.s(z23);
                    } else {
                        z23 = z19;
                        oVar2.W(1859010338);
                        oVar2.s(z23);
                    }
                    oVar2.s(z23);
                    oVar2 = oVar2;
                } else {
                    o0Var2 = o0Var;
                }
                objM2 = new z4(t0Var, 7);
                oVar2.i0(objM2);
                oVar2.s(z19);
                of.f0.j((kg.a) objM2, fillElement3, z18, null, null, null, null, null, x.f27714a, oVar2, ((i14 >> 15) & 896) | 805306416, 504);
                if (((Boolean) t0Var.getValue()).booleanValue()) {
                    oVar2.W(752670698);
                    oVar2.W(5004770);
                    zG2 = oVar2.g(t0Var);
                    objM3 = oVar2.M();
                    if (zG2) {
                        objM3 = new z4(t0Var, 8);
                        oVar2.i0(objM3);
                    } else {
                        objM3 = new z4(t0Var, 8);
                        oVar2.i0(objM3);
                    }
                    oVar2.s(z19);
                    q2.p pVar6 = new q2.p(7);
                    z23 = z19;
                    h7 h7Var6 = new h7(t0Var, z2, names, onNamesChange, draft, onDraftChange, z18, 1);
                    z18 = z18;
                    cf.j5.a((kg.a) objM3, pVar6, t0.f.b(oVar2, 1227074884, h7Var6), oVar2, 432);
                    oVar2.s(z23);
                } else {
                    z23 = z19;
                    oVar2.W(1859010338);
                    oVar2.s(z23);
                }
                oVar2.s(z23);
                oVar2 = oVar2;
            } else {
                oVar2.W(1859025280);
                int i27 = i14 >> 3;
                u(z2, names, onNamesChange, draft, onDraftChange, z18, oVar2, (i14 & 14) | (i27 & 112) | (i27 & 896) | (i27 & 7168) | (i27 & 57344) | i16);
                oVar2.s(z19);
            }
            z20 = z18;
            z21 = z16;
            z22 = z17;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: lf.i7
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    x6.t(z2, onEnabledChange, names, onNamesChange, draft, onDraftChange, z8, z20, z21, z22, (l0.o) obj, l0.p.X(i4 | 1), i10);
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0223  */
    public static final void u(boolean z2, List list, kg.c cVar, String str, kg.c cVar2, boolean z8, l0.o oVar, int i4) throws Throwable {
        int i10;
        Object h3Var;
        int i11;
        boolean z10;
        List list2;
        boolean z11;
        String str2;
        Object objI;
        l0.o oVar2 = oVar;
        l0.o0 o0Var = l0.k.f26310a;
        oVar2.X(1921200721);
        if ((i4 & 6) == 0) {
            i10 = (oVar2.h(z2) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar2.i(list) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar2.i(cVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i10 |= oVar2.g(str) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i10 |= oVar2.i(cVar2) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i10 |= oVar2.h(z8) ? 131072 : 65536;
        }
        if ((74899 & i10) == 74898 && oVar2.E()) {
            oVar2.Q();
            list2 = list;
        } else {
            oVar2.W(1849434622);
            Object objM = oVar2.M();
            if (objM == o0Var) {
                objM = l0.p.M(null, l0.o0.f26392e);
                oVar2.i0(objM);
            }
            l0.t0 t0Var = (l0.t0) objM;
            oVar2.s(false);
            boolean z12 = ((String) t0Var.getValue()) != null;
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            j0.c4 c4Var = j0.c4.f23995a;
            long j = d1.u.f19345c;
            j0.m6 m6VarC = j0.c4.c(j, j, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, oVar, 2147483644);
            oVar.W(-1633490746);
            int i12 = 57344 & i10;
            boolean z13 = i12 == 16384;
            Object objM2 = oVar.M();
            if (z13 || objM2 == o0Var) {
                objM2 = new k6(1, cVar2, t0Var);
                oVar.i0(objM2);
            }
            oVar.s(false);
            int i13 = i10 >> 9;
            l0.o0 o0Var2 = o0Var;
            j0.i4.a(str, (kg.c) objM2, fillElement, z8, null, x.f27716c, null, null, null, null, t0.f.b(oVar, -88896712, new af.j2(t0Var, 25)), z12, null, null, null, true, 0, 0, null, null, m6VarC, oVar, (i13 & 14) | 1573248 | ((i10 >> 6) & 7168), 12583296, 4050864);
            oVar2 = oVar;
            oVar2.W(-1224400529);
            int i14 = i10 & 896;
            boolean zI = oVar2.i(list) | ((i10 & 7168) == 2048) | (i14 == 256) | (i12 == 16384);
            Object objM3 = oVar2.M();
            if (zI || objM3 == o0Var2) {
                h3Var = new af.h3(list, str, cVar, cVar2, t0Var);
                oVar2.i0(h3Var);
            } else {
                h3Var = objM3;
            }
            kg.a aVar = (kg.a) h3Var;
            oVar2.s(false);
            of.f0.o(aVar, null, z8 && !sg.k.s0(str), null, null, null, null, x.f27717d, oVar2, 805306368, 506);
            if (z2 && list.isEmpty()) {
                oVar2.W(-562003683);
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_5cca16701b);
                    } catch (Throwable th2) {
                        objI = cf.n5.i(th2);
                    }
                    Object obj = objI;
                    if (obj instanceof vf.h) {
                        obj = null;
                    }
                    str2 = (String) obj;
                    if (str2 == null) {
                        str2 = "The list is empty. Regular players cannot join while the whitelist is on.";
                    }
                } else {
                    str2 = "The list is empty. Regular players cannot join while the whitelist is on.";
                }
                i11 = i14;
                j0.a7.b(str2, null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                oVar2 = oVar;
                z10 = false;
            } else {
                i11 = i14;
                z10 = false;
                oVar2.W(-242048943);
            }
            oVar2.s(z10);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                FillElement fillElement2 = androidx.compose.foundation.layout.c.f1153a;
                x.c cVar3 = x.i.f35179f;
                oVar2.W(693286680);
                q1.h0 h0VarA = x.a1.a(cVar3, x0.b.E, oVar2);
                oVar2.W(-1323940314);
                int i15 = oVar2.P;
                l0.e1 e1VarO = oVar2.o();
                s1.k.f31854y.getClass();
                s1.i iVar = s1.j.f31843b;
                t0.a aVarH = q1.v0.h(fillElement2);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                s1.h hVar = s1.j.f31848g;
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i15))) {
                    l.c.r(i15, oVar2, i15, hVar);
                }
                l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
                long j10 = d1.u.f19345c;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                j0.a7.b(str3, androidx.compose.foundation.layout.a.n(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131064);
                oVar2 = oVar;
                oVar2.W(-1746271574);
                boolean zI2 = oVar2.i(list) | (i11 == 256) | oVar2.g(str3);
                Object objM4 = oVar2.M();
                l0.o0 o0Var3 = o0Var2;
                if (zI2 || objM4 == o0Var3) {
                    z11 = false;
                    objM4 = new f7(cVar, list, str3, 0);
                    oVar2.i0(objM4);
                } else {
                    z11 = false;
                }
                oVar2.s(z11);
                of.f0.o((kg.a) objM4, null, z8, null, null, null, null, x.f27718e, oVar2, (i13 & 896) | 805306368, 506);
                l.c.w(oVar2, false, true, false, false);
                o0Var2 = o0Var3;
            }
            list2 = list;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new g7(z2, list2, cVar, str, cVar2, z8, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00da  */
    public static final void v(final xe.g gVar, gf.h3 h3Var, l0.o oVar, final int i4) throws Throwable {
        gf.h3 h3Var2;
        Object next;
        final int i10;
        final xe.g gVar2;
        final gf.h3 h3Var3;
        int i11;
        String str;
        String str2;
        l0.i1 i1VarW;
        kg.e eVar;
        Object objI;
        l0.o oVar2 = oVar;
        oVar2.X(287167810);
        if (((i4 | (oVar2.g(gVar) ? 4 : 2) | 16) & 19) != 18 || !oVar2.E()) {
            oVar2.S();
            if ((i4 & 1) == 0 || oVar2.C()) {
                oVar2.W(1890788296);
                androidx.lifecycle.h1 h1VarA = m4.b.a(oVar2);
                if (h1VarA == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                androidx.lifecycle.c1 c1VarH = cf.e1.h(h1VarA, oVar2);
                oVar2.W(1729797275);
                androidx.lifecycle.z0 z0VarA = cf.a5.A(gf.h3.class, h1VarA, null, c1VarH, h1VarA instanceof androidx.lifecycle.j ? ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras() : l4.a.f26537b, oVar2);
                oVar2.s(false);
                oVar2.s(false);
                h3Var2 = (gf.h3) z0VarA;
            } else {
                oVar2.Q();
                h3Var2 = h3Var;
            }
            oVar2.t();
            Iterator it = ((List) l0.p.x(h3Var2.f22457b, wf.t.f35060a, null, oVar2, 2).getValue()).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.m.a(((xe.g) next).f35954a, gVar.f35954a));
            xe.g gVar3 = (xe.g) next;
            xe.g gVar4 = gVar3 == null ? gVar : gVar3;
            if (sg.k.s0(gVar4.f35968p)) {
                oVar2.W(-558339356);
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_1fad56e602);
                    } catch (Throwable th2) {
                        objI = cf.n5.i(th2);
                    }
                    str2 = (String) (objI instanceof vf.h ? null : objI);
                    if (str2 == null) {
                        str2 = "Reading the existing whitelist. If this message remains, check whitelist.json in Files before changing access.";
                    }
                } else {
                    str2 = "Reading the existing whitelist. If this message remains, check whitelist.json in Files before changing access.";
                }
                final gf.h3 h3Var4 = h3Var2;
                j0.a7.b(str2, null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                oVar.s(false);
                i1VarW = oVar.w();
                if (i1VarW == null) {
                    return;
                }
                final int i12 = 0;
                eVar = new kg.e(gVar, h3Var4, i4, i12) { // from class: lf.e7

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f26894a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ xe.g f26895b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ gf.h3 f26896c;

                    {
                        this.f26894a = i12;
                    }

                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        int i13 = this.f26894a;
                        l0.o oVar3 = (l0.o) obj;
                        ((Integer) obj2).getClass();
                        switch (i13) {
                            case 0:
                                x6.v(this.f26895b, this.f26896c, oVar3, l0.p.X(1));
                                break;
                            default:
                                x6.v(this.f26895b, this.f26896c, oVar3, l0.p.X(1));
                                break;
                        }
                        return vf.r.f34459a;
                    }
                };
            } else {
                i10 = i4;
                gVar2 = gVar;
                h3Var3 = h3Var2;
                oVar2.W(-558066432);
                oVar2.s(false);
                oVar2.W(1849434622);
                Object objM = oVar2.M();
                l0.o0 o0Var = l0.k.f26310a;
                if (objM == o0Var) {
                    objM = l0.p.M(null, l0.o0.f26392e);
                    oVar2.i0(objM);
                }
                l0.t0 t0Var = (l0.t0) objM;
                oVar2.s(false);
                String strF = qf.c.f(R.string.t_53c2ad308e, "Whitelist");
                if (gVar4.f35967o) {
                    i11 = R.string.t_0691ed1af4;
                    str = "Only listed players may join";
                } else {
                    i11 = R.string.t_3ea18d4e88;
                    str = "Whitelist is off";
                }
                String strF2 = qf.c.f(i11, str);
                boolean z2 = gVar4.f35967o;
                oVar2.W(5004770);
                Object objM2 = oVar2.M();
                if (objM2 == o0Var) {
                    objM2 = new g2(t0Var, 15);
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                u2.V(strF, strF2, z2, (kg.c) objM2, cf.e1.v(), false, oVar2, 3072, 32);
                String strF3 = qf.c.f(R.string.t_0ea9b54e62, "Manage whitelist");
                x0.o oVarN = androidx.compose.foundation.layout.a.n(x0.l.f35300a, 38, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14);
                oVar2.W(-1633490746);
                boolean zG = oVar2.g(gVar4);
                Object objM3 = oVar2.M();
                if (zG || objM3 == o0Var) {
                    objM3 = new af.c0(24, gVar4, t0Var);
                    oVar2.i0(objM3);
                }
                oVar2.s(false);
                of.l.i(strF3, oVarN, null, (kg.a) objM3, false, x.f27719f, oVar2, 221232, 4);
                Boolean bool = (Boolean) t0Var.getValue();
                if (bool == null) {
                    oVar2.W(-557267749);
                    oVar2.s(false);
                } else {
                    oVar2.W(-557267748);
                    boolean zBooleanValue = bool.booleanValue();
                    oVar2.W(5004770);
                    Object objM4 = oVar2.M();
                    if (objM4 == o0Var) {
                        objM4 = new z4(t0Var, 6);
                        oVar2.i0(objM4);
                    }
                    oVar2.s(false);
                    s(gVar4, (kg.a) objM4, zBooleanValue, h3Var3, oVar, 48, 0);
                    oVar2 = oVar;
                    oVar2.s(false);
                }
            }
            i1VarW.f26296d = eVar;
        }
        oVar2.Q();
        h3Var3 = h3Var;
        i10 = i4;
        gVar2 = gVar;
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            final int i13 = 1;
            eVar = new kg.e(gVar2, h3Var3, i10, i13) { // from class: lf.e7

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f26894a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ xe.g f26895b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ gf.h3 f26896c;

                {
                    this.f26894a = i13;
                }

                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    int i14 = this.f26894a;
                    l0.o oVar3 = (l0.o) obj;
                    ((Integer) obj2).getClass();
                    switch (i14) {
                        case 0:
                            x6.v(this.f26895b, this.f26896c, oVar3, l0.p.X(1));
                            break;
                        default:
                            x6.v(this.f26895b, this.f26896c, oVar3, l0.p.X(1));
                            break;
                    }
                    return vf.r.f34459a;
                }
            };
            i1VarW.f26296d = eVar;
        }
    }

    public static final void w(boolean z2, t0.a aVar, l0.o oVar, int i4) throws Throwable {
        int i10;
        oVar.X(1053009981);
        if ((i4 & 6) == 0) {
            i10 = (oVar.h(z2) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i10 & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            j0.k6.a(androidx.compose.foundation.layout.c.f1153a, of.h0.a(16), of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, z2 ? q6.f27456a : of.k.f28727d), t0.f.b(oVar, -953954110, new n4(aVar, 2)), oVar, 12583302, 56);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new ef.k1(z2, aVar, i4);
        }
    }

    public static final void x(final String str, final String str2, final h1.f fVar, final boolean z2, final boolean z8, final boolean z10, boolean z11, String str3, String str4, Integer num, String str5, final kg.a onClick, l0.o oVar, final int i4, final int i10, final int i11) throws Throwable {
        boolean z12;
        String str6;
        int i12;
        String str7;
        int i13;
        int i14;
        u.n nVarB;
        final String str8;
        final boolean z13;
        final String str9;
        final Integer num2;
        final String str10;
        kotlin.jvm.internal.m.f(onClick, "onClick");
        oVar.X(1298747251);
        int i15 = (oVar.g(str) ? 4 : 2) | i4 | (oVar.g(str2) ? 32 : 16) | (oVar.g(fVar) ? 256 : 128);
        if ((i4 & 3072) == 0) {
            i15 |= oVar.h(z2) ? 2048 : 1024;
        }
        int i16 = i15 | (oVar.h(z8) ? 16384 : 8192);
        int i17 = i11 & 64;
        if (i17 != 0) {
            i16 |= 1572864;
            z12 = z11;
        } else {
            z12 = z11;
            if ((i4 & 1572864) == 0) {
                i16 |= oVar.h(z12) ? 1048576 : 524288;
            }
        }
        int i18 = i11 & 128;
        if (i18 != 0) {
            i12 = i16 | 12582912;
            str6 = str3;
        } else {
            str6 = str3;
            i12 = i16 | (oVar.g(str6) ? 8388608 : 4194304);
        }
        int i19 = i11 & 256;
        if (i19 != 0) {
            i12 |= 100663296;
            str7 = str4;
        } else {
            str7 = str4;
            if ((i4 & 100663296) == 0) {
                i12 |= oVar.g(str7) ? 67108864 : 33554432;
            }
        }
        int i20 = i12;
        int i21 = i11 & 512;
        if (i21 != 0) {
            i13 = i20 | 805306368;
        } else {
            i13 = i20 | (oVar.g(num) ? 536870912 : 268435456);
        }
        int i22 = i13;
        int i23 = i11 & 1024;
        if (i23 != 0) {
            i14 = 6;
        } else if ((i10 & 6) == 0) {
            i14 = i10 | (oVar.g(str5) ? 4 : 2);
        } else {
            i14 = i10;
        }
        int i24 = i14 | (oVar.i(onClick) ? 32 : 16);
        if ((i22 & 306783379) == 306783378 && (i24 & 19) == 18 && oVar.E()) {
            oVar.Q();
            num2 = num;
            str10 = str5;
            str9 = str6;
            str8 = str7;
            z13 = z12;
        } else {
            if (i17 != 0) {
                z12 = false;
            }
            if (i18 != 0) {
                str6 = "";
            }
            if (i19 != 0) {
                str7 = "";
            }
            Integer num3 = i21 != 0 ? null : num;
            String str11 = i23 == 0 ? str5 : "";
            d1.m0 m0VarA = of.h0.a(14);
            long jC = z2 ? d1.u.c(0.07f, q6.f27456a) : of.k.f28724a;
            if (z10) {
                nVarB = null;
            } else {
                nVarB = pj.b(1, z2 ? q6.f27456a : of.k.f28727d);
            }
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            oVar.W(-1633490746);
            boolean z14 = ((234881024 & i22) == 67108864) | ((i22 & 7168) == 2048);
            Object objM = oVar.M();
            if (z14 || objM == l0.k.f26310a) {
                objM = new af.w2(str7, z2, 2);
                oVar.i0(objM);
            }
            oVar.s(false);
            x0.o oVarA = y1.l.a(fillElement, false, (kg.c) objM);
            final String str12 = str11;
            final boolean z15 = z12;
            final Integer num4 = num3;
            final String str13 = str6;
            j0.k6.b(onClick, oVarA, z8, m0VarA, jC, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, nVarB, null, t0.f.b(oVar, 481305672, new kg.e() { // from class: lf.r6
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    s1.h hVar;
                    s1.h hVar2;
                    s1.i iVar;
                    s1.h hVar3;
                    boolean z16;
                    Integer num5;
                    boolean z17;
                    r6 r6Var;
                    s1.i iVar2;
                    s1.h hVar4;
                    boolean z18;
                    boolean z19;
                    boolean z20;
                    boolean z21;
                    h1.f fVarB;
                    h1.f fVarL;
                    boolean z22;
                    l0.o oVar2 = (l0.o) obj;
                    if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                        oVar2.Q();
                    } else {
                        x0.l lVar = x0.l.f35300a;
                        x0.o oVarJ = androidx.compose.foundation.layout.a.j(lVar, 10);
                        x0.f fVar2 = x0.b.F;
                        x.d dVar = x.i.f35174a;
                        x.f fVar3 = new x.f(12);
                        oVar2.W(693286680);
                        q1.h0 h0VarA = x.a1.a(fVar3, fVar2, oVar2);
                        oVar2.W(-1323940314);
                        int i25 = oVar2.P;
                        l0.e1 e1VarO = oVar2.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar3 = s1.j.f31843b;
                        t0.a aVarH = q1.v0.h(oVarJ);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar3);
                        } else {
                            oVar2.l0();
                        }
                        s1.h hVar5 = s1.j.f31847f;
                        l0.p.V(h0VarA, hVar5, oVar2);
                        s1.h hVar6 = s1.j.f31846e;
                        l0.p.V(e1VarO, hVar6, oVar2);
                        s1.h hVar7 = s1.j.f31848g;
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i25))) {
                            l.c.r(i25, oVar2, i25, hVar7);
                        }
                        l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
                        Integer num6 = num4;
                        boolean z23 = z2;
                        if (num6 != null) {
                            oVar2.W(-1803487838);
                            x0.e eVar = x0.b.I;
                            oVar2.W(-483455358);
                            q1.h0 h0VarA2 = x.s.a(x.i.f35176c, eVar, oVar2);
                            oVar2.W(-1323940314);
                            int i26 = oVar2.P;
                            l0.e1 e1VarO2 = oVar2.o();
                            t0.a aVarH2 = q1.v0.h(lVar);
                            oVar2.Z();
                            if (oVar2.O) {
                                oVar2.n(iVar3);
                            } else {
                                oVar2.l0();
                            }
                            l0.p.V(h0VarA2, hVar5, oVar2);
                            l0.p.V(e1VarO2, hVar6, oVar2);
                            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i26))) {
                                l.c.r(i26, oVar2, i26, hVar7);
                            }
                            l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                            z16 = z23;
                            f9.f.b(a.a.j(num6.intValue(), oVar2), null, androidx.compose.foundation.layout.c.l(lVar, 44), null, q1.i.f30187b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar2, 25008, 104);
                            oVar2 = oVar2;
                            String str14 = str12;
                            if (sg.k.s0(str14)) {
                                iVar = iVar3;
                                num5 = 0;
                                hVar = hVar6;
                                hVar2 = hVar7;
                                hVar3 = hVar5;
                                z22 = false;
                                oVar2.W(1926932687);
                                oVar2.s(false);
                            } else {
                                oVar2.W(1926700125);
                                iVar = iVar3;
                                num5 = 0;
                                hVar = hVar6;
                                hVar2 = hVar7;
                                hVar3 = hVar5;
                                z22 = false;
                                j0.a7.b(str14, androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), d1.h0.d(4294085662L), 0L, null, null, 0L, null, 0L, 0, false, 1, 0, a2.b0.a(((j0.c7) oVar2.l(j0.d7.f24060a)).f24012f, 0L, cf.g1.j(11), null, null, 0L, cf.g1.j(13), null, 16646141), oVar2, 432, 3456, 53240);
                                oVar2 = oVar2;
                                oVar2.s(false);
                            }
                            z17 = true;
                            l.c.w(oVar2, z22, true, z22, z22);
                            oVar2.s(z22);
                            r6Var = this;
                        } else {
                            hVar = hVar6;
                            hVar2 = hVar7;
                            iVar = iVar3;
                            hVar3 = hVar5;
                            z16 = z23;
                            num5 = 0;
                            lVar = lVar;
                            z17 = true;
                            oVar2.W(-1803465468);
                            r6Var = this;
                            q6.d(fVar, !z16, oVar2, 0, 0);
                            oVar2.s(false);
                        }
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                        }
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, z17);
                        oVar2.W(-483455358);
                        x.b bVar = x.i.f35176c;
                        q1.h0 h0VarA3 = x.s.a(bVar, x0.b.H, oVar2);
                        oVar2.W(-1323940314);
                        int i27 = oVar2.P;
                        l0.e1 e1VarO3 = oVar2.o();
                        t0.a aVarH3 = q1.v0.h(layoutWeightElement);
                        oVar2.Z();
                        if (oVar2.O) {
                            iVar2 = iVar;
                            oVar2.n(iVar2);
                        } else {
                            iVar2 = iVar;
                            oVar2.l0();
                        }
                        s1.h hVar8 = hVar3;
                        l0.p.V(h0VarA3, hVar8, oVar2);
                        s1.h hVar9 = hVar;
                        l0.p.V(e1VarO3, hVar9, oVar2);
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i27))) {
                            hVar4 = hVar2;
                            l.c.r(i27, oVar2, i27, hVar4);
                        } else {
                            hVar4 = hVar2;
                        }
                        Integer num7 = num5;
                        l.c.v(oVar2, aVarH3, oVar2, num7, 2058660585);
                        x.f fVar4 = new x.f(8);
                        oVar2.W(1098475987);
                        x.e0 e0VarC = x.c0.c(fVar4, bVar, oVar2);
                        oVar2.W(-1323940314);
                        int i28 = oVar2.P;
                        l0.e1 e1VarO4 = oVar2.o();
                        t0.a aVarH4 = q1.v0.h(lVar);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar2);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(e0VarC, hVar8, oVar2);
                        l0.p.V(e1VarO4, hVar9, oVar2);
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i28))) {
                            l.c.r(i28, oVar2, i28, hVar4);
                        }
                        l.c.v(oVar2, aVarH4, oVar2, num7, 2058660585);
                        l0.i2 i2Var = j0.d7.f24060a;
                        l0.o oVar3 = oVar2;
                        j0.a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24015i, oVar3, 0, 0, 65534);
                        l0.o oVar4 = oVar3;
                        String str15 = str13;
                        if (sg.k.s0(str15)) {
                            z18 = false;
                            z19 = true;
                            oVar4.W(1006129019);
                            oVar4.s(false);
                        } else {
                            oVar4.W(309540674);
                            d1.m0 m0VarA2 = of.h0.a(6);
                            long j = q6.f27456a;
                            z19 = true;
                            j0.k6.a(null, m0VarA2, d1.u.c(0.12f, j), 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, d1.u.c(0.45f, j)), t0.f.b(oVar4, 139209009, new c6(str15, 1 == true ? 1 : 0)), oVar4, 14156160, 57);
                            oVar4 = oVar4;
                            z18 = false;
                            oVar4.s(false);
                        }
                        l.c.w(oVar4, z18, z19, z18, z18);
                        String str16 = str2;
                        if (sg.k.s0(str16)) {
                            z20 = z19;
                            z21 = false;
                            oVar4.W(1827415508);
                        } else {
                            oVar4.W(1827325174);
                            l0.o oVar5 = oVar4;
                            z20 = z19;
                            j0.a7.b(str16, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar4.l(i2Var)).f24017l, oVar5, 384, 0, 65530);
                            oVar4 = oVar5;
                            z21 = false;
                        }
                        oVar4.s(z21);
                        l.c.w(oVar4, z21, z20, z21, z21);
                        if (z15) {
                            fVarL = cf.n5.l();
                        } else {
                            if (z16) {
                                h1.f fVar5 = sj.f4868c;
                                if (fVar5 != null) {
                                    fVarL = fVar5;
                                } else {
                                    h1.e eVar2 = new h1.e("Filled.RadioButtonChecked", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    int i29 = h1.i0.f23008a;
                                    d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                                    h1.g gVarG = com.google.android.recaptcha.internal.a.g(12.0f, 7.0f);
                                    gVarG.e(-2.76f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -5.0f, 2.24f, -5.0f, 5.0f);
                                    gVarG.l(2.24f, 5.0f, 5.0f, 5.0f);
                                    gVarG.l(5.0f, -2.24f, 5.0f, -5.0f);
                                    gVarG.l(-2.24f, -5.0f, -5.0f, -5.0f);
                                    gVarG.c();
                                    gVarG.j(12.0f, 2.0f);
                                    gVarG.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                    gVarG.l(4.48f, 10.0f, 10.0f, 10.0f);
                                    gVarG.l(10.0f, -4.48f, 10.0f, -10.0f);
                                    gVarG.k(17.52f, 2.0f, 12.0f, 2.0f);
                                    gVarG.c();
                                    gVarG.j(12.0f, 20.0f);
                                    gVarG.e(-4.42f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -8.0f, -3.58f, -8.0f, -8.0f);
                                    gVarG.l(3.58f, -8.0f, 8.0f, -8.0f);
                                    gVarG.l(8.0f, 3.58f, 8.0f, 8.0f);
                                    gVarG.l(-3.58f, 8.0f, -8.0f, 8.0f);
                                    gVarG.c();
                                    h1.e.a(eVar2, gVarG.f22978a, o0Var);
                                    fVarB = eVar2.b();
                                    sj.f4868c = fVarB;
                                }
                            } else {
                                fVarB = d9.a.f19486e;
                                if (fVarB == null) {
                                    h1.e eVar3 = new h1.e("Filled.RadioButtonUnchecked", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    int i30 = h1.i0.f23008a;
                                    d1.o0 o0Var2 = new d1.o0(d1.u.f19344b);
                                    h1.g gVarG2 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                    gVarG2.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                    gVarG2.l(4.48f, 10.0f, 10.0f, 10.0f);
                                    gVarG2.l(10.0f, -4.48f, 10.0f, -10.0f);
                                    gVarG2.k(17.52f, 2.0f, 12.0f, 2.0f);
                                    gVarG2.c();
                                    gVarG2.j(12.0f, 20.0f);
                                    gVarG2.e(-4.42f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -8.0f, -3.58f, -8.0f, -8.0f);
                                    gVarG2.l(3.58f, -8.0f, 8.0f, -8.0f);
                                    gVarG2.l(8.0f, 3.58f, 8.0f, 8.0f);
                                    gVarG2.l(-3.58f, 8.0f, -8.0f, 8.0f);
                                    gVarG2.c();
                                    h1.e.a(eVar3, gVarG2.f22978a, o0Var2);
                                    fVarB = eVar3.b();
                                    d9.a.f19486e = fVarB;
                                }
                            }
                            fVarL = fVarB;
                        }
                        of.f0.g(fVarL, null, androidx.compose.foundation.layout.c.l(lVar, 20), z16 ? q6.f27456a : of.k.f28743u, oVar4, 432, 0);
                        l.c.w(oVar4, false, true, false, false);
                    }
                    return vf.r.f34459a;
                }
            }), oVar, ((i24 >> 3) & 14) | ((i22 >> 6) & 896), 736);
            str8 = str7;
            z13 = z15;
            str9 = str13;
            num2 = num4;
            str10 = str12;
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: lf.s6
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    int iX = l0.p.X(i4 | 1);
                    int iX2 = l0.p.X(i10);
                    x6.x(str, str2, fVar, z2, z8, z10, z13, str9, str8, num2, str10, onClick, (l0.o) obj, iX, iX2, i11);
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0402  */
    /* JADX WARN: Code duplicated, block: B:150:0x0413  */
    /* JADX WARN: Code duplicated, block: B:155:0x041d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0483  */
    /* JADX WARN: Code duplicated, block: B:160:0x0491  */
    /* JADX WARN: Code duplicated, block: B:164:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:170:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:174:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:176:0x0512  */
    /* JADX WARN: Code duplicated, block: B:179:0x052d  */
    /* JADX WARN: Code duplicated, block: B:182:0x054a  */
    /* JADX WARN: Code duplicated, block: B:184:0x059f  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x01db  */
    /* JADX WARN: Code duplicated, block: B:87:0x0216  */
    /* JADX WARN: Failed to calculate best type for var: r0v45 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v45 ??, new type: kg.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v45 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v45 ??, new type: kg.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v45 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v45 ??, new type: kg.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v45 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v45 ??, new type: kg.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v46 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v46 ??, new type: kg.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v46 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v46 ??, new type: kg.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v46 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v46 ??, new type: kg.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v46 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v46 ??, new type: kg.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v47 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v47 ??, new type: kg.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v47 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v47 ??, new type: kg.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v47 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v47 ??, new type: kg.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v47 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v47 ??, new type: kg.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v62 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v62 ??, new type: kg.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v62 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v62 ??, new type: kg.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: TypeSearchVarInfo not found in map for var: r34v2 ??
    	at jadx.core.dex.visitors.typeinference.TypeSearchState.getVarInfo(TypeSearchState.java:34)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.lambda$resolveIndependentVariables$1(TypeSearch.java:173)
    	at java.base/java.util.stream.MatchOps$1MatchSink.accept(MatchOps.java:90)
    	at java.base/java.util.ArrayList$ArrayListSpliterator.tryAdvance(ArrayList.java:1685)
    	at java.base/java.util.stream.ReferencePipeline$7$1.accept(ReferencePipeline.java:280)
    	at java.base/java.util.ArrayList$ArrayListSpliterator.tryAdvance(ArrayList.java:1685)
    	at java.base/java.util.stream.ReferencePipeline.forEachWithCancel(ReferencePipeline.java:129)
    	at java.base/java.util.stream.AbstractPipeline.copyIntoWithCancel(AbstractPipeline.java:527)
    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:513)
    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:499)
    	at java.base/java.util.stream.MatchOps$MatchOp.evaluateSequential(MatchOps.java:230)
    	at java.base/java.util.stream.MatchOps$MatchOp.evaluateSequential(MatchOps.java:196)
    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.base/java.util.stream.ReferencePipeline.allMatch(ReferencePipeline.java:637)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.resolveIndependentVariables(TypeSearch.java:173)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:63)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Type inference failed for: r0v46, types: [kg.a] */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v11, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r48v0, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r6v40, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r6v43, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r6v56, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r6v58 */
    /* JADX WARN: Type inference failed for: r6v59 */
    /* JADX WARN: Type inference failed for: r6v60 */
    public static final void y(final String mc2, final List selected, final kg.c onSelection, final gf.z zVar, final kg.c onChecking, final Map labels, final kg.c onLabelsChange, l0.o oVar, int i4) throws Throwable {
        boolean z2;
        ?? r11;
        Object obj;
        Object obj2;
        boolean z8;
        ?? r14;
        Object[] objArr;
        final l0.t0 t0Var;
        final l0.t0 t0Var2;
        final l0.x0 x0Var;
        final l0.t0 t0Var3;
        l0.t0 t0Var4;
        Context context;
        String str;
        l0.t0 t0Var5;
        final l0.t0 t0Var6;
        Object obj3;
        final boolean z10;
        l0.t0 t0Var7;
        l0.t0 t0Var8;
        Object obj4;
        int i10;
        boolean z11;
        boolean zG;
        Object objM;
        Object objC;
        boolean zG2;
        Object h3Var;
        l0.t0 t0Var9;
        l0.t0 t0Var10;
        ?? r7;
        Object objI;
        ?? r10;
        l0.o0 o0Var = l0.o0.f26392e;
        kotlin.jvm.internal.m.f(mc2, "mc");
        kotlin.jvm.internal.m.f(selected, "selected");
        kotlin.jvm.internal.m.f(onSelection, "onSelection");
        kotlin.jvm.internal.m.f(onChecking, "onChecking");
        kotlin.jvm.internal.m.f(labels, "labels");
        kotlin.jvm.internal.m.f(onLabelsChange, "onLabelsChange");
        oVar.X(1022455983);
        int i11 = i4 | (oVar.g(mc2) ? 4 : 2) | (oVar.i(selected) ? 32 : 16) | (oVar.i(onSelection) ? 256 : 128) | (oVar.i(zVar) ? 2048 : 1024) | (oVar.i(labels) ? 131072 : 65536) | (oVar.i(onLabelsChange) ? 1048576 : 524288);
        if ((599187 & i11) == 599186 && oVar.E()) {
            oVar.Q();
            r10 = oVar;
        } else {
            Object[] objArr2 = new Object[0];
            oVar.W(1849434622);
            Object objM2 = oVar.M();
            Object obj5 = l0.k.f26310a;
            if (objM2 == obj5) {
                objM2 = new y1(24);
                oVar.i0(objM2);
            }
            oVar.s(false);
            final l0.t0 t0Var11 = (l0.t0) we.c.k(objArr2, null, (kg.a) objM2, oVar, 6);
            Object[] objArr3 = {mc2};
            oVar.W(1849434622);
            Object objM3 = oVar.M();
            if (objM3 == obj5) {
                objM3 = new y1(25);
                oVar.i0(objM3);
            }
            oVar.s(false);
            l0.t0 t0Var12 = (l0.t0) we.c.k(objArr3, null, (kg.a) objM3, oVar, 6);
            Set set = ((pd) l0.p.y(zVar.C, oVar).getValue()).f4606f;
            Object[] objArr4 = {mc2};
            oVar.W(-1633490746);
            int i12 = i11 & 14;
            boolean zI = (i12 == 4) | oVar.i(set);
            Object objM4 = oVar.M();
            if (zI || objM4 == obj5) {
                objM4 = new af.c0(25, set, mc2);
                oVar.i0(objM4);
            }
            oVar.s(false);
            l0.t0 t0Var13 = (l0.t0) we.c.k(objArr4, null, (kg.a) objM4, oVar, 6);
            Object[] objArr5 = new Object[0];
            oVar.W(1849434622);
            Object objM5 = oVar.M();
            if (objM5 == obj5) {
                objM5 = new y1(26);
                oVar.i0(objM5);
            }
            oVar.s(false);
            l0.t0 t0Var14 = (l0.t0) we.c.k(objArr5, null, (kg.a) objM5, oVar, 6);
            Object[] objArr6 = new Object[0];
            oVar.W(1849434622);
            Object objM6 = oVar.M();
            if (objM6 == obj5) {
                objM6 = new y1(27);
                oVar.i0(objM6);
            }
            oVar.s(false);
            l0.t0 t0Var15 = (l0.t0) we.c.k(objArr6, null, (kg.a) objM6, oVar, 6);
            oVar.W(1849434622);
            Object objM7 = oVar.M();
            if (objM7 == obj5) {
                objM7 = l0.p.M(Boolean.FALSE, o0Var);
                oVar.i0(objM7);
            }
            final l0.t0 t0Var16 = (l0.t0) objM7;
            oVar.s(false);
            le leVar = ((Boolean) t0Var13.getValue()).booleanValue() ? le.f4258a : le.f4259b;
            String query = (String) t0Var12.getValue();
            ke keVar = (ke) t0Var14.getValue();
            kotlin.jvm.internal.m.f(query, "query");
            if (keVar != null) {
                if (!v6.a.r(leVar, query).contains(keVar)) {
                    keVar = null;
                }
                if (keVar == null) {
                    if (leVar != le.f4260c) {
                        keVar = ke.f4158b;
                    } else {
                        keVar = ke.f4158b;
                    }
                }
            } else if (leVar != le.f4260c || sg.k.s0(query)) {
                keVar = ke.f4158b;
            } else {
                keVar = ke.f4157a;
            }
            final ke keVar2 = keVar;
            if (((Boolean) t0Var13.getValue()).booleanValue() == set.contains(mc2)) {
                String query2 = (String) t0Var12.getValue();
                kotlin.jvm.internal.m.f(query2, "query");
                if (keVar2 == ((leVar == le.f4260c || sg.k.s0(query2)) ? ke.f4158b : ke.f4157a) && ((xd) t0Var15.getValue()) == xd.f5285c) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                z2 = true;
            }
            oVar.W(5004770);
            boolean z12 = i12 == 4;
            Object objM8 = oVar.M();
            if (z12 || objM8 == obj5) {
                objM8 = l0.p.M(wf.t.f35060a, o0Var);
                oVar.i0(objM8);
            }
            l0.t0 t0Var17 = (l0.t0) objM8;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH == obj5) {
                objH = l0.p.M(Boolean.FALSE, o0Var);
                oVar.i0(objH);
            }
            l0.t0 t0Var18 = (l0.t0) objH;
            Object objH2 = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH2 == obj5) {
                objH2 = l0.p.M(null, o0Var);
                oVar.i0(objH2);
            }
            l0.t0 t0Var19 = (l0.t0) objH2;
            Object objH3 = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH3 == obj5) {
                objH3 = l0.p.K(0);
                oVar.i0(objH3);
            }
            final l0.x0 x0Var2 = (l0.x0) objH3;
            Object objH4 = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH4 == obj5) {
                objH4 = l0.p.M(null, o0Var);
                oVar.i0(objH4);
            }
            final l0.t0 t0Var20 = (l0.t0) objH4;
            oVar.s(false);
            String str2 = (String) t0Var12.getValue();
            boolean zBooleanValue = ((Boolean) t0Var13.getValue()).booleanValue();
            ke keVar3 = (ke) t0Var14.getValue();
            xd xdVar = (xd) t0Var15.getValue();
            oVar.W(-1224400529);
            boolean zG3 = oVar.g(str2) | (i12 == 4) | oVar.h(zBooleanValue) | oVar.e(keVar3 == null ? -1 : keVar3.ordinal()) | oVar.e(xdVar.ordinal());
            Object objM9 = oVar.M();
            if (zG3 || objM9 == obj5) {
                r11 = 0;
                objM9 = l0.p.K(0);
                oVar.i0(objM9);
            } else {
                r11 = 0;
            }
            l0.x0 x0Var3 = (l0.x0) objM9;
            Object objH5 = com.google.android.recaptcha.internal.a.h(1849434622, oVar, r11);
            if (objH5 == obj5) {
                objH5 = l0.p.K(r11);
                oVar.i0(objH5);
            }
            final l0.x0 x0Var4 = (l0.x0) objH5;
            oVar.s(r11);
            oVar.W(773894976);
            oVar.W(-492369756);
            Object objM10 = oVar.M();
            if (objM10 == obj5) {
                objM10 = s.f0.s(l0.p.A(oVar), oVar);
            }
            oVar.s(r11);
            final zg.d dVar = ((l0.w) objM10).f26446a;
            oVar.s(r11);
            String str3 = (String) t0Var12.getValue();
            Integer numValueOf = Integer.valueOf(x0Var3.h());
            Integer numValueOf2 = Integer.valueOf(x0Var2.h());
            Boolean bool = (Boolean) t0Var13.getValue();
            bool.getClass();
            ke keVar4 = (ke) t0Var14.getValue();
            xd xdVar2 = (xd) t0Var15.getValue();
            l0.t0 t0Var21 = t0Var12;
            final le leVar2 = leVar;
            l0.t0 t0Var22 = t0Var17;
            Object[] objArr7 = {mc2, str3, numValueOf, numValueOf2, bool, keVar4, xdVar2};
            oVar.W(-1224400529);
            l0.t0 t0Var23 = t0Var14;
            boolean zG4 = oVar.g(t0Var22) | oVar.i(zVar) | (i12 == 4) | oVar.g(t0Var21) | oVar.g(x0Var3) | oVar.g(t0Var13) | oVar.g(t0Var23) | oVar.g(t0Var15);
            Object objM11 = oVar.M();
            if (zG4) {
                obj = obj5;
            } else {
                obj = obj5;
                if (objM11 != obj) {
                    objArr = objArr7;
                    obj2 = obj;
                    x0Var = x0Var3;
                    t0Var3 = t0Var13;
                    t0Var = t0Var18;
                    t0Var4 = t0Var19;
                    z8 = false;
                    r14 = oVar;
                    t0Var2 = t0Var15;
                }
                r14.s(z8);
                l0.p.i(objArr, (kg.e) objM11, r14);
                context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_ab2e26dd8b);
                    } catch (Throwable th2) {
                        objI = cf.n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str = (String) objI;
                    if (str == null) {
                        str = "Plugins";
                    }
                } else {
                    str = "Plugins";
                }
                String str4 = str;
                h1.f fVarE = a.a.e();
                final l0.t0 t0Var24 = t0Var4;
                t0Var5 = t0Var23;
                final l0.t0 t0Var25 = t0Var22;
                t0Var6 = t0Var21;
                obj3 = obj2;
                z10 = z2;
                kg.f fVar = new kg.f() { // from class: lf.l7
                    /* JADX WARN: Code duplicated, block: B:85:0x0410  */
                    @Override // kg.f
                    public final Object invoke(Object obj6, Object obj7, Object obj8) throws Throwable {
                        l0.o oVar2;
                        String str5;
                        Object objI2;
                        final List list = selected;
                        l0.t0 t0Var26 = t0Var11;
                        l0.t0 t0Var27 = t0Var6;
                        le leVar3 = leVar2;
                        ke keVar5 = keVar2;
                        boolean z13 = z10;
                        l0.t0 t0Var28 = t0Var3;
                        l0.x0 x0Var5 = x0Var;
                        l0.t0 t0Var29 = t0Var20;
                        l0.t0 t0Var30 = t0Var2;
                        l0.t0 t0Var31 = t0Var16;
                        l0.t0 t0Var32 = t0Var;
                        l0.t0 t0Var33 = t0Var24;
                        l0.x0 x0Var6 = x0Var2;
                        l0.t0 t0Var34 = t0Var25;
                        kg.c cVar = onSelection;
                        zg.d dVar2 = dVar;
                        kg.c cVar2 = onChecking;
                        gf.z zVar2 = zVar;
                        String str6 = mc2;
                        kg.c cVar3 = onLabelsChange;
                        final Map map = labels;
                        l0.x0 x0Var7 = x0Var4;
                        x.t ServerWizardSection = (x.t) obj6;
                        l0.o oVar3 = (l0.o) obj7;
                        int iIntValue = ((Integer) obj8).intValue();
                        l0.o0 o0Var2 = l0.k.f26310a;
                        kotlin.jvm.internal.m.f(ServerWizardSection, "$this$ServerWizardSection");
                        if ((iIntValue & 17) == 16 && oVar3.E()) {
                            oVar3.Q();
                        } else {
                            if (list.isEmpty()) {
                                oVar2 = oVar3;
                                oVar2.W(162392508);
                                oVar2.s(false);
                            } else {
                                oVar3.W(-2072977621);
                                oVar3.W(5004770);
                                boolean zG5 = oVar3.g(t0Var26);
                                Object objM12 = oVar3.M();
                                if (zG5 || objM12 == o0Var2) {
                                    objM12 = new z4(t0Var26, 10);
                                    oVar3.i0(objM12);
                                }
                                kg.a aVar = (kg.a) objM12;
                                oVar3.s(false);
                                of.f0.o(aVar, null, ((String) t0Var29.getValue()) == null, null, null, null, null, t0.f.b(oVar3, -188729106, new af.d1(3, list)), oVar3, 805306368, 506);
                                oVar2 = oVar3;
                                oVar2.s(false);
                            }
                            String str7 = (String) t0Var27.getValue();
                            oVar2.W(5004770);
                            boolean zG6 = oVar2.g(t0Var27);
                            Object objM13 = oVar2.M();
                            if (zG6 || objM13 == o0Var2) {
                                objM13 = new g2(t0Var27, 19);
                                oVar2.i0(objM13);
                            }
                            kg.c cVar4 = (kg.c) objM13;
                            oVar2.s(false);
                            String strF = qf.c.f(R.string.t_5393de62e5, "Search plugins");
                            String strS = v6.a.s(leVar3, keVar5, (xd) t0Var30.getValue());
                            oVar2.W(5004770);
                            Object objM14 = oVar2.M();
                            if (objM14 == o0Var2) {
                                objM14 = new z4(t0Var31, 11);
                                oVar2.i0(objM14);
                            }
                            oVar2.s(false);
                            l0.o oVar4 = oVar2;
                            boolean z14 = false;
                            l0.t0 t0Var35 = t0Var33;
                            l0.t0 t0Var36 = t0Var29;
                            kg.c cVar5 = cVar3;
                            String str8 = str6;
                            gf.z zVar3 = zVar2;
                            kg.c cVar6 = cVar2;
                            zg.d dVar3 = dVar2;
                            kg.c cVar7 = cVar;
                            x.h(str7, cVar4, strF, strS, z13, (kg.a) objM14, null, oVar4, 196608);
                            if (((Boolean) t0Var32.getValue()).booleanValue()) {
                                oVar4.W(-2072963470);
                                jf.a.b(null, null, oVar4, 0, 3);
                            } else {
                                oVar4.W(162653404);
                            }
                            oVar4.s(false);
                            String str9 = (String) t0Var35.getValue();
                            if (str9 == null) {
                                oVar4.W(162673739);
                            } else {
                                oVar4.W(162673740);
                                j0.a7.b(str9, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
                                oVar4.W(5004770);
                                Object objM15 = oVar4.M();
                                if (objM15 == o0Var2) {
                                    objM15 = new s1(x0Var6, 1);
                                    oVar4.i0(objM15);
                                }
                                oVar4.s(false);
                                of.f0.o((kg.a) objM15, null, false, null, null, null, null, x.f27722i, oVar4, 805306374, 510);
                            }
                            oVar4.s(false);
                            if (!((Boolean) t0Var32.getValue()).booleanValue() && ((List) t0Var34.getValue()).isEmpty() && ((String) t0Var35.getValue()) == null) {
                                oVar4.W(162892786);
                                if (!sg.k.s0((String) t0Var27.getValue()) || ((xd) t0Var30.getValue()) != xd.f5285c) {
                                    oVar4.W(-2072953653);
                                    j0.a7.b(qf.c.f(R.string.rz_empty_plugins, "Nothing matches this search or category. Try other words or the category All."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
                                    oVar4.s(false);
                                } else if (((Boolean) t0Var28.getValue()).booleanValue()) {
                                    oVar4.W(-2072947339);
                                    j0.a7.b(qf.c.f(R.string.t_170b53aa7b, "No tested plugins found. McHost may not have tested plugins for this Minecraft version yet."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
                                    oVar4.s(false);
                                } else {
                                    oVar4.W(-2072941220);
                                    j0.a7.b(qf.c.f(R.string.t_12ce7bf8ea, "No plugins found for this version."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
                                    oVar4.s(false);
                                }
                                if (((Boolean) t0Var28.getValue()).booleanValue()) {
                                    oVar4.W(-2072936569);
                                    oVar4.W(5004770);
                                    boolean zG7 = oVar4.g(t0Var28);
                                    Object objM16 = oVar4.M();
                                    if (zG7 || objM16 == o0Var2) {
                                        objM16 = new z4(t0Var28, 12);
                                        oVar4.i0(objM16);
                                    }
                                    oVar4.s(false);
                                    of.f0.o((kg.a) objM16, null, false, null, null, null, null, x.j, oVar4, 805306368, 510);
                                } else {
                                    oVar4.W(163599772);
                                }
                                oVar4.s(false);
                                oVar4.s(false);
                            } else {
                                oVar4.W(163609692);
                                oVar4.s(false);
                            }
                            oVar4.W(-2072929793);
                            for (final ge geVar : (List) t0Var34.getValue()) {
                                final l0.t0 t0Var37 = t0Var36;
                                final l0.t0 t0Var38 = t0Var35;
                                final kg.c cVar8 = cVar7;
                                final zg.d dVar4 = dVar3;
                                final kg.c cVar9 = cVar6;
                                final gf.z zVar4 = zVar3;
                                final String str10 = str8;
                                final kg.c cVar10 = cVar5;
                                j0.k6.a(androidx.compose.foundation.layout.c.f1153a, ((j0.a5) oVar4.l(j0.b5.f23960a)).f23925c, of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar4, -1322995998, new kg.e() { // from class: lf.j7
                                    /* JADX WARN: Code duplicated, block: B:21:0x00b9  */
                                    /* JADX WARN: Code duplicated, block: B:22:0x00dd  */
                                    /* JADX WARN: Code duplicated, block: B:25:0x010b  */
                                    /* JADX WARN: Code duplicated, block: B:27:0x0114  */
                                    /* JADX WARN: Code duplicated, block: B:30:0x0141  */
                                    /* JADX WARN: Code duplicated, block: B:31:0x0145  */
                                    /* JADX WARN: Code duplicated, block: B:38:0x0165  */
                                    /* JADX WARN: Code duplicated, block: B:41:0x01af  */
                                    /* JADX WARN: Code duplicated, block: B:43:0x01be  */
                                    /* JADX WARN: Code duplicated, block: B:46:0x020e  */
                                    /* JADX WARN: Code duplicated, block: B:47:0x0211  */
                                    /* JADX WARN: Code duplicated, block: B:52:0x0259  */
                                    /* JADX WARN: Code duplicated, block: B:58:0x028d  */
                                    @Override // kg.e
                                    public final Object invoke(Object obj9, Object obj10) throws Throwable {
                                        gf.z zVar5;
                                        String str11;
                                        String str12;
                                        l0.o oVar5;
                                        int i13;
                                        l0.o oVar6;
                                        boolean z15;
                                        boolean z16;
                                        final gf.z zVar6;
                                        boolean zG8;
                                        Object objM17;
                                        boolean z17;
                                        final ge geVar2 = geVar;
                                        final List list2 = list;
                                        final kg.c cVar11 = cVar8;
                                        final zg.d dVar5 = dVar4;
                                        final kg.c cVar12 = cVar9;
                                        gf.z zVar7 = zVar4;
                                        final String str13 = str10;
                                        final kg.c cVar13 = cVar10;
                                        final Map map2 = map;
                                        final l0.t0 t0Var39 = t0Var37;
                                        final l0.t0 t0Var40 = t0Var38;
                                        l0.o oVar7 = (l0.o) obj9;
                                        if ((((Integer) obj10).intValue() & 3) == 2 && oVar7.E()) {
                                            oVar7.Q();
                                        } else {
                                            x0.l lVar = x0.l.f35300a;
                                            float f10 = 12;
                                            x0.o oVarJ = androidx.compose.foundation.layout.a.j(lVar, f10);
                                            x0.f fVar2 = x0.b.F;
                                            x.d dVar6 = x.i.f35174a;
                                            x.f fVar3 = new x.f(f10);
                                            oVar7.W(693286680);
                                            q1.h0 h0VarA = x.a1.a(fVar3, fVar2, oVar7);
                                            oVar7.W(-1323940314);
                                            int i14 = oVar7.P;
                                            l0.e1 e1VarO = oVar7.o();
                                            s1.k.f31854y.getClass();
                                            s1.i iVar = s1.j.f31843b;
                                            t0.a aVarH = q1.v0.h(oVarJ);
                                            oVar7.Z();
                                            if (oVar7.O) {
                                                oVar7.n(iVar);
                                            } else {
                                                oVar7.l0();
                                            }
                                            s1.h hVar = s1.j.f31847f;
                                            l0.p.V(h0VarA, hVar, oVar7);
                                            s1.h hVar2 = s1.j.f31846e;
                                            l0.p.V(e1VarO, hVar2, oVar7);
                                            s1.h hVar3 = s1.j.f31848g;
                                            if (oVar7.O) {
                                                zVar5 = zVar7;
                                            } else {
                                                zVar5 = zVar7;
                                                if (!kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(i14))) {
                                                }
                                                l.c.v(oVar7, aVarH, oVar7, 0, 2058660585);
                                                str11 = geVar2.f3804f;
                                                str12 = geVar2.f3799a;
                                                if (str11 != null) {
                                                    oVar7.W(-2121833066);
                                                    f6.n.b(geVar2.f3804f, null, androidx.compose.foundation.layout.c.l(lVar, 48), oVar7, 432, 4088);
                                                    oVar5 = oVar7;
                                                    oVar5.s(false);
                                                } else {
                                                    oVar7.W(-1352210235);
                                                    of.f0.g(a.a.e(), null, androidx.compose.foundation.layout.c.l(lVar, 48), of.k.f28729f, oVar7, 3504, 0);
                                                    oVar5 = oVar7;
                                                    oVar5.s(false);
                                                }
                                                if (1.0f > 0.0d) {
                                                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                                                }
                                                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                                                q1.h0 h0VarA2 = x.s.a(x8.b.e(5, oVar5, -483455358), x0.b.H, oVar5);
                                                oVar5.W(-1323940314);
                                                i13 = oVar5.P;
                                                l0.e1 e1VarO2 = oVar5.o();
                                                t0.a aVarH2 = q1.v0.h(layoutWeightElement);
                                                oVar5.Z();
                                                if (oVar5.O) {
                                                    oVar5.n(iVar);
                                                } else {
                                                    oVar5.l0();
                                                }
                                                l0.p.V(h0VarA2, hVar, oVar5);
                                                l0.p.V(e1VarO2, hVar2, oVar5);
                                                if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i13))) {
                                                    l.c.r(i13, oVar5, i13, hVar3);
                                                }
                                                l.c.v(oVar5, aVarH2, oVar5, 0, 2058660585);
                                                oVar6 = oVar5;
                                                j0.a7.b(geVar2.f3801c, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar6, 384, 0, 131066);
                                                t3.b(geVar2.f3807i, null, geVar2.j, null, oVar6, 0, 10);
                                                Map map3 = yd.f5360a;
                                                if (yd.a(str12, geVar2.f3806h)) {
                                                    oVar6.W(1423559185);
                                                    z15 = false;
                                                    t3.a(null, oVar6, 0);
                                                } else {
                                                    z15 = false;
                                                    oVar6.W(1180681958);
                                                }
                                                oVar6.s(z15);
                                                j0.a7.b(x6.C(geVar2.f3802d), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, ((j0.c7) oVar6.l(j0.d7.f24060a)).f24017l, oVar6, 384, 3120, 55290);
                                                l.c.w(oVar6, false, true, false, false);
                                                boolean zContains = list2.contains(str12);
                                                if (((String) t0Var39.getValue()) == null) {
                                                    z16 = true;
                                                } else {
                                                    z16 = false;
                                                }
                                                oVar6.W(-1224400529);
                                                zVar6 = zVar5;
                                                zG8 = oVar6.g(cVar11) | oVar6.i(list2) | oVar6.g(geVar2) | oVar6.i(dVar5) | oVar6.g(cVar12) | oVar6.i(zVar6) | oVar6.g(str13) | oVar6.g(cVar13) | oVar6.i(map2);
                                                objM17 = oVar6.M();
                                                if (!zG8 || objM17 == l0.k.f26310a) {
                                                    z17 = false;
                                                    kg.c cVar14 = new kg.c() { // from class: lf.k7
                                                        @Override // kg.c
                                                        public final Object invoke(Object obj11) {
                                                            boolean zBooleanValue2 = ((Boolean) obj11).booleanValue();
                                                            kg.c cVar15 = cVar11;
                                                            List list3 = list2;
                                                            ge geVar3 = geVar2;
                                                            if (zBooleanValue2) {
                                                                ug.e0.D(dVar5, null, null, new n2(geVar3, cVar12, zVar6, str13, cVar13, map2, cVar15, list3, t0Var39, t0Var40, null), 3);
                                                            } else {
                                                                cVar15.invoke(wf.m.z0(list3, geVar3.f3799a));
                                                            }
                                                            return vf.r.f34459a;
                                                        }
                                                    };
                                                    oVar6.i0(cVar14);
                                                    objM17 = cVar14;
                                                } else {
                                                    z17 = false;
                                                }
                                                oVar6.s(z17);
                                                boolean z18 = z17;
                                                of.f0.b(zContains, (kg.c) objM17, null, z16, null, null, oVar6, 0, 52);
                                                l.c.w(oVar6, z18, true, z18, z18);
                                            }
                                            l.c.r(i14, oVar7, i14, hVar3);
                                            l.c.v(oVar7, aVarH, oVar7, 0, 2058660585);
                                            str11 = geVar2.f3804f;
                                            str12 = geVar2.f3799a;
                                            if (str11 != null) {
                                                oVar7.W(-2121833066);
                                                f6.n.b(geVar2.f3804f, null, androidx.compose.foundation.layout.c.l(lVar, 48), oVar7, 432, 4088);
                                                oVar5 = oVar7;
                                                oVar5.s(false);
                                            } else {
                                                oVar7.W(-1352210235);
                                                of.f0.g(a.a.e(), null, androidx.compose.foundation.layout.c.l(lVar, 48), of.k.f28729f, oVar7, 3504, 0);
                                                oVar5 = oVar7;
                                                oVar5.s(false);
                                            }
                                            if (1.0f > 0.0d) {
                                                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                                            }
                                            LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                                            q1.h0 h0VarA3 = x.s.a(x8.b.e(5, oVar5, -483455358), x0.b.H, oVar5);
                                            oVar5.W(-1323940314);
                                            i13 = oVar5.P;
                                            l0.e1 e1VarO3 = oVar5.o();
                                            t0.a aVarH3 = q1.v0.h(layoutWeightElement2);
                                            oVar5.Z();
                                            if (oVar5.O) {
                                                oVar5.n(iVar);
                                            } else {
                                                oVar5.l0();
                                            }
                                            l0.p.V(h0VarA3, hVar, oVar5);
                                            l0.p.V(e1VarO3, hVar2, oVar5);
                                            if (oVar5.O) {
                                                l.c.r(i13, oVar5, i13, hVar3);
                                            } else {
                                                l.c.r(i13, oVar5, i13, hVar3);
                                            }
                                            l.c.v(oVar5, aVarH3, oVar5, 0, 2058660585);
                                            oVar6 = oVar5;
                                            j0.a7.b(geVar2.f3801c, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar6, 384, 0, 131066);
                                            t3.b(geVar2.f3807i, null, geVar2.j, null, oVar6, 0, 10);
                                            Map map4 = yd.f5360a;
                                            if (yd.a(str12, geVar2.f3806h)) {
                                                oVar6.W(1423559185);
                                                z15 = false;
                                                t3.a(null, oVar6, 0);
                                            } else {
                                                z15 = false;
                                                oVar6.W(1180681958);
                                            }
                                            oVar6.s(z15);
                                            j0.a7.b(x6.C(geVar2.f3802d), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, ((j0.c7) oVar6.l(j0.d7.f24060a)).f24017l, oVar6, 384, 3120, 55290);
                                            l.c.w(oVar6, false, true, false, false);
                                            boolean zContains2 = list2.contains(str12);
                                            if (((String) t0Var39.getValue()) == null) {
                                                z16 = true;
                                            } else {
                                                z16 = false;
                                            }
                                            oVar6.W(-1224400529);
                                            zVar6 = zVar5;
                                            zG8 = oVar6.g(cVar11) | oVar6.i(list2) | oVar6.g(geVar2) | oVar6.i(dVar5) | oVar6.g(cVar12) | oVar6.i(zVar6) | oVar6.g(str13) | oVar6.g(cVar13) | oVar6.i(map2);
                                            objM17 = oVar6.M();
                                            if (zG8) {
                                                z17 = false;
                                                kg.c cVar15 = new kg.c() { // from class: lf.k7
                                                    @Override // kg.c
                                                    public final Object invoke(Object obj11) {
                                                        boolean zBooleanValue2 = ((Boolean) obj11).booleanValue();
                                                        kg.c cVar16 = cVar11;
                                                        List list3 = list2;
                                                        ge geVar3 = geVar2;
                                                        if (zBooleanValue2) {
                                                            ug.e0.D(dVar5, null, null, new n2(geVar3, cVar12, zVar6, str13, cVar13, map2, cVar16, list3, t0Var39, t0Var40, null), 3);
                                                        } else {
                                                            cVar16.invoke(wf.m.z0(list3, geVar3.f3799a));
                                                        }
                                                        return vf.r.f34459a;
                                                    }
                                                };
                                                oVar6.i0(cVar15);
                                                objM17 = cVar15;
                                            } else {
                                                z17 = false;
                                                kg.c cVar16 = new kg.c() { // from class: lf.k7
                                                    @Override // kg.c
                                                    public final Object invoke(Object obj11) {
                                                        boolean zBooleanValue2 = ((Boolean) obj11).booleanValue();
                                                        kg.c cVar17 = cVar11;
                                                        List list3 = list2;
                                                        ge geVar3 = geVar2;
                                                        if (zBooleanValue2) {
                                                            ug.e0.D(dVar5, null, null, new n2(geVar3, cVar12, zVar6, str13, cVar13, map2, cVar17, list3, t0Var39, t0Var40, null), 3);
                                                        } else {
                                                            cVar17.invoke(wf.m.z0(list3, geVar3.f3799a));
                                                        }
                                                        return vf.r.f34459a;
                                                    }
                                                };
                                                oVar6.i0(cVar16);
                                                objM17 = cVar16;
                                            }
                                            oVar6.s(z17);
                                            boolean z19 = z17;
                                            of.f0.b(zContains2, (kg.c) objM17, null, z16, null, null, oVar6, 0, 52);
                                            l.c.w(oVar6, z19, true, z19, z19);
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar4, 12583302, 120);
                                t0Var35 = t0Var38;
                                z14 = z14;
                                cVar7 = cVar8;
                                cVar5 = cVar10;
                                t0Var36 = t0Var37;
                                str8 = str10;
                                zVar3 = zVar4;
                                cVar6 = cVar9;
                                dVar3 = dVar4;
                            }
                            boolean z15 = z14;
                            oVar4.s(z15);
                            int iH = x0Var7.h();
                            int iH2 = x0Var5.h();
                            boolean zBooleanValue2 = ((Boolean) t0Var32.getValue()).booleanValue();
                            Context context2 = qf.c.f30553c;
                            if (context2 != null) {
                                try {
                                    objI2 = context2.getString(R.string.t_ab2e26dd8b);
                                } catch (Throwable th3) {
                                    objI2 = cf.n5.i(th3);
                                }
                                if (objI2 instanceof vf.h) {
                                    objI2 = null;
                                }
                                str5 = (String) objI2;
                                if (str5 == null) {
                                    str5 = "Plugins";
                                }
                            } else {
                                str5 = "Plugins";
                            }
                            String str11 = str5;
                            oVar4.W(5004770);
                            boolean zG8 = oVar4.g(x0Var5);
                            Object objM17 = oVar4.M();
                            if (zG8 || objM17 == o0Var2) {
                                objM17 = new kf.y(x0Var5, 8);
                                oVar4.i0(objM17);
                            }
                            oVar4.s(z15);
                            x.g(iH, iH2, 0, zBooleanValue2, str11, (kg.c) objM17, oVar4, 0, 4);
                        }
                        return vf.r.f34459a;
                    }
                };
                t0Var7 = t0Var3;
                t0Var8 = t0Var2;
                q6.c(str4, fVarE, null, false, false, t0.f.b(oVar, 1950913350, fVar), oVar, 196608, 28);
                if (((Boolean) t0Var16.getValue()).booleanValue()) {
                    i10 = 5004770;
                    objC = t.f.c(-967118712, 5004770, oVar);
                    obj4 = obj3;
                    if (objC == obj4) {
                        objC = new z4(t0Var16, 14);
                        oVar.i0(objC);
                    }
                    kg.a aVar = (kg.a) objC;
                    z11 = false;
                    oVar.s(false);
                    oVar.W(-1224400529);
                    zG2 = oVar.g(t0Var7) | oVar.i(set) | (i12 == 4) | oVar.g(t0Var5) | oVar.g(t0Var8);
                    Object objM12 = oVar.M();
                    if (!zG2 || objM12 == obj4) {
                        t0Var9 = t0Var8;
                        h3Var = new af.h3(set, mc2, t0Var7, t0Var5, t0Var9, 4);
                        t0Var10 = t0Var7;
                        oVar.i0(h3Var);
                    } else {
                        h3Var = objM12;
                        t0Var9 = t0Var8;
                        t0Var10 = t0Var7;
                    }
                    oVar.s(z11);
                    r7 = (kg.a) h3Var;
                    if (!z10) {
                        r7 = r34;
                    }
                    x.f(aVar, r7, t0.f.b(oVar, -1750394345, new f0(leVar2, keVar2, t0Var5, t0Var10, t0Var9, t0Var6)), oVar, 390);
                    oVar.s(z11);
                } else {
                    obj4 = obj3;
                    i10 = 5004770;
                    z11 = false;
                    oVar.W(85006835);
                    oVar.s(false);
                }
                if (((Boolean) t0Var11.getValue()).booleanValue()) {
                    oVar.W(85065115);
                    d1.m0 m0VarA = of.h0.a(22.0f);
                    long j = of.k.f28725b;
                    oVar.W(i10);
                    zG = oVar.g(t0Var11);
                    objM = oVar.M();
                    if (zG || objM == obj4) {
                        objM = new z4(t0Var11, 9);
                        oVar.i0(objM);
                    }
                    oVar.s(z11);
                    j0.w.a((kg.a) objM, t0.f.b(oVar, 183250489, new af.j2(t0Var11, 26)), null, null, null, x.f27724l, t0.f.b(oVar, -302310252, new af.x0(26, selected, labels, onSelection)), m0VarA, j, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102432816, 0, 15900);
                    ?? r12 = oVar;
                    r12.s(false);
                    r10 = r12;
                } else {
                    ?? r13 = oVar;
                    r13.W(86287507);
                    r13.s(z11);
                    r10 = r13;
                }
            }
            obj2 = obj;
            objArr = objArr7;
            z8 = false;
            ?? r15 = oVar;
            t0Var2 = t0Var15;
            cf.k5 k5Var = new cf.k5(zVar, mc2, t0Var18, t0Var19, t0Var22, t0Var21, x0Var3, t0Var13, t0Var23, t0Var2, x0Var4, null);
            x0Var = x0Var3;
            t0Var3 = t0Var13;
            t0Var = t0Var18;
            t0Var4 = t0Var19;
            t0Var23 = t0Var23;
            t0Var22 = t0Var22;
            t0Var21 = t0Var21;
            r15.i0(k5Var);
            objM11 = k5Var;
            r14 = r15;
            r14.s(z8);
            l0.p.i(objArr, (kg.e) objM11, r14);
            context = qf.c.f30553c;
            if (context != null) {
                objI = context.getString(R.string.t_ab2e26dd8b);
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Plugins";
                }
            } else {
                str = "Plugins";
            }
            String str5 = str;
            h1.f fVarE2 = a.a.e();
            final l0.t0 t0Var26 = t0Var4;
            t0Var5 = t0Var23;
            final l0.t0 t0Var27 = t0Var22;
            t0Var6 = t0Var21;
            obj3 = obj2;
            z10 = z2;
            kg.f fVar2 = new kg.f() { // from class: lf.l7
                /* JADX WARN: Code duplicated, block: B:85:0x0410  */
                @Override // kg.f
                public final Object invoke(Object obj6, Object obj7, Object obj8) throws Throwable {
                    l0.o oVar2;
                    String str6;
                    Object objI2;
                    final List list = selected;
                    l0.t0 t0Var28 = t0Var11;
                    l0.t0 t0Var29 = t0Var6;
                    le leVar3 = leVar2;
                    ke keVar5 = keVar2;
                    boolean z13 = z10;
                    l0.t0 t0Var210 = t0Var3;
                    l0.x0 x0Var5 = x0Var;
                    l0.t0 t0Var211 = t0Var20;
                    l0.t0 t0Var30 = t0Var2;
                    l0.t0 t0Var31 = t0Var16;
                    l0.t0 t0Var32 = t0Var;
                    l0.t0 t0Var33 = t0Var26;
                    l0.x0 x0Var6 = x0Var2;
                    l0.t0 t0Var34 = t0Var27;
                    kg.c cVar = onSelection;
                    zg.d dVar2 = dVar;
                    kg.c cVar2 = onChecking;
                    gf.z zVar2 = zVar;
                    String str7 = mc2;
                    kg.c cVar3 = onLabelsChange;
                    final Map map = labels;
                    l0.x0 x0Var7 = x0Var4;
                    x.t ServerWizardSection = (x.t) obj6;
                    l0.o oVar3 = (l0.o) obj7;
                    int iIntValue = ((Integer) obj8).intValue();
                    l0.o0 o0Var2 = l0.k.f26310a;
                    kotlin.jvm.internal.m.f(ServerWizardSection, "$this$ServerWizardSection");
                    if ((iIntValue & 17) == 16 && oVar3.E()) {
                        oVar3.Q();
                    } else {
                        if (list.isEmpty()) {
                            oVar2 = oVar3;
                            oVar2.W(162392508);
                            oVar2.s(false);
                        } else {
                            oVar3.W(-2072977621);
                            oVar3.W(5004770);
                            boolean zG5 = oVar3.g(t0Var28);
                            Object objM13 = oVar3.M();
                            if (zG5 || objM13 == o0Var2) {
                                objM13 = new z4(t0Var28, 10);
                                oVar3.i0(objM13);
                            }
                            kg.a aVar2 = (kg.a) objM13;
                            oVar3.s(false);
                            of.f0.o(aVar2, null, ((String) t0Var211.getValue()) == null, null, null, null, null, t0.f.b(oVar3, -188729106, new af.d1(3, list)), oVar3, 805306368, 506);
                            oVar2 = oVar3;
                            oVar2.s(false);
                        }
                        String str8 = (String) t0Var29.getValue();
                        oVar2.W(5004770);
                        boolean zG6 = oVar2.g(t0Var29);
                        Object objM14 = oVar2.M();
                        if (zG6 || objM14 == o0Var2) {
                            objM14 = new g2(t0Var29, 19);
                            oVar2.i0(objM14);
                        }
                        kg.c cVar4 = (kg.c) objM14;
                        oVar2.s(false);
                        String strF = qf.c.f(R.string.t_5393de62e5, "Search plugins");
                        String strS = v6.a.s(leVar3, keVar5, (xd) t0Var30.getValue());
                        oVar2.W(5004770);
                        Object objM15 = oVar2.M();
                        if (objM15 == o0Var2) {
                            objM15 = new z4(t0Var31, 11);
                            oVar2.i0(objM15);
                        }
                        oVar2.s(false);
                        l0.o oVar4 = oVar2;
                        boolean z14 = false;
                        l0.t0 t0Var35 = t0Var33;
                        l0.t0 t0Var36 = t0Var211;
                        kg.c cVar5 = cVar3;
                        String str9 = str7;
                        gf.z zVar3 = zVar2;
                        kg.c cVar6 = cVar2;
                        zg.d dVar3 = dVar2;
                        kg.c cVar7 = cVar;
                        x.h(str8, cVar4, strF, strS, z13, (kg.a) objM15, null, oVar4, 196608);
                        if (((Boolean) t0Var32.getValue()).booleanValue()) {
                            oVar4.W(-2072963470);
                            jf.a.b(null, null, oVar4, 0, 3);
                        } else {
                            oVar4.W(162653404);
                        }
                        oVar4.s(false);
                        String str10 = (String) t0Var35.getValue();
                        if (str10 == null) {
                            oVar4.W(162673739);
                        } else {
                            oVar4.W(162673740);
                            j0.a7.b(str10, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
                            oVar4.W(5004770);
                            Object objM16 = oVar4.M();
                            if (objM16 == o0Var2) {
                                objM16 = new s1(x0Var6, 1);
                                oVar4.i0(objM16);
                            }
                            oVar4.s(false);
                            of.f0.o((kg.a) objM16, null, false, null, null, null, null, x.f27722i, oVar4, 805306374, 510);
                        }
                        oVar4.s(false);
                        if (!((Boolean) t0Var32.getValue()).booleanValue() && ((List) t0Var34.getValue()).isEmpty() && ((String) t0Var35.getValue()) == null) {
                            oVar4.W(162892786);
                            if (!sg.k.s0((String) t0Var29.getValue()) || ((xd) t0Var30.getValue()) != xd.f5285c) {
                                oVar4.W(-2072953653);
                                j0.a7.b(qf.c.f(R.string.rz_empty_plugins, "Nothing matches this search or category. Try other words or the category All."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
                                oVar4.s(false);
                            } else if (((Boolean) t0Var210.getValue()).booleanValue()) {
                                oVar4.W(-2072947339);
                                j0.a7.b(qf.c.f(R.string.t_170b53aa7b, "No tested plugins found. McHost may not have tested plugins for this Minecraft version yet."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
                                oVar4.s(false);
                            } else {
                                oVar4.W(-2072941220);
                                j0.a7.b(qf.c.f(R.string.t_12ce7bf8ea, "No plugins found for this version."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
                                oVar4.s(false);
                            }
                            if (((Boolean) t0Var210.getValue()).booleanValue()) {
                                oVar4.W(-2072936569);
                                oVar4.W(5004770);
                                boolean zG7 = oVar4.g(t0Var210);
                                Object objM17 = oVar4.M();
                                if (zG7 || objM17 == o0Var2) {
                                    objM17 = new z4(t0Var210, 12);
                                    oVar4.i0(objM17);
                                }
                                oVar4.s(false);
                                of.f0.o((kg.a) objM17, null, false, null, null, null, null, x.j, oVar4, 805306368, 510);
                            } else {
                                oVar4.W(163599772);
                            }
                            oVar4.s(false);
                            oVar4.s(false);
                        } else {
                            oVar4.W(163609692);
                            oVar4.s(false);
                        }
                        oVar4.W(-2072929793);
                        for (final ge geVar : (List) t0Var34.getValue()) {
                            final l0.t0 t0Var37 = t0Var36;
                            final l0.t0 t0Var38 = t0Var35;
                            final kg.c cVar8 = cVar7;
                            final zg.d dVar4 = dVar3;
                            final kg.c cVar9 = cVar6;
                            final gf.z zVar4 = zVar3;
                            final String str11 = str9;
                            final kg.c cVar10 = cVar5;
                            j0.k6.a(androidx.compose.foundation.layout.c.f1153a, ((j0.a5) oVar4.l(j0.b5.f23960a)).f23925c, of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar4, -1322995998, new kg.e() { // from class: lf.j7
                                /* JADX WARN: Code duplicated, block: B:21:0x00b9  */
                                /* JADX WARN: Code duplicated, block: B:22:0x00dd  */
                                /* JADX WARN: Code duplicated, block: B:25:0x010b  */
                                /* JADX WARN: Code duplicated, block: B:27:0x0114  */
                                /* JADX WARN: Code duplicated, block: B:30:0x0141  */
                                /* JADX WARN: Code duplicated, block: B:31:0x0145  */
                                /* JADX WARN: Code duplicated, block: B:38:0x0165  */
                                /* JADX WARN: Code duplicated, block: B:41:0x01af  */
                                /* JADX WARN: Code duplicated, block: B:43:0x01be  */
                                /* JADX WARN: Code duplicated, block: B:46:0x020e  */
                                /* JADX WARN: Code duplicated, block: B:47:0x0211  */
                                /* JADX WARN: Code duplicated, block: B:52:0x0259  */
                                /* JADX WARN: Code duplicated, block: B:58:0x028d  */
                                @Override // kg.e
                                public final Object invoke(Object obj9, Object obj10) throws Throwable {
                                    gf.z zVar5;
                                    String str12;
                                    String str13;
                                    l0.o oVar5;
                                    int i13;
                                    l0.o oVar6;
                                    boolean z15;
                                    boolean z16;
                                    final gf.z zVar6;
                                    boolean zG8;
                                    Object objM18;
                                    boolean z17;
                                    final ge geVar2 = geVar;
                                    final List list2 = list;
                                    final kg.c cVar11 = cVar8;
                                    final zg.d dVar5 = dVar4;
                                    final kg.c cVar12 = cVar9;
                                    gf.z zVar7 = zVar4;
                                    final String str14 = str11;
                                    final kg.c cVar13 = cVar10;
                                    final Map map2 = map;
                                    final l0.t0 t0Var39 = t0Var37;
                                    final l0.t0 t0Var40 = t0Var38;
                                    l0.o oVar7 = (l0.o) obj9;
                                    if ((((Integer) obj10).intValue() & 3) == 2 && oVar7.E()) {
                                        oVar7.Q();
                                    } else {
                                        x0.l lVar = x0.l.f35300a;
                                        float f10 = 12;
                                        x0.o oVarJ = androidx.compose.foundation.layout.a.j(lVar, f10);
                                        x0.f fVar3 = x0.b.F;
                                        x.d dVar6 = x.i.f35174a;
                                        x.f fVar4 = new x.f(f10);
                                        oVar7.W(693286680);
                                        q1.h0 h0VarA = x.a1.a(fVar4, fVar3, oVar7);
                                        oVar7.W(-1323940314);
                                        int i14 = oVar7.P;
                                        l0.e1 e1VarO = oVar7.o();
                                        s1.k.f31854y.getClass();
                                        s1.i iVar = s1.j.f31843b;
                                        t0.a aVarH = q1.v0.h(oVarJ);
                                        oVar7.Z();
                                        if (oVar7.O) {
                                            oVar7.n(iVar);
                                        } else {
                                            oVar7.l0();
                                        }
                                        s1.h hVar = s1.j.f31847f;
                                        l0.p.V(h0VarA, hVar, oVar7);
                                        s1.h hVar2 = s1.j.f31846e;
                                        l0.p.V(e1VarO, hVar2, oVar7);
                                        s1.h hVar3 = s1.j.f31848g;
                                        if (oVar7.O) {
                                            zVar5 = zVar7;
                                        } else {
                                            zVar5 = zVar7;
                                            if (!kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(i14))) {
                                            }
                                            l.c.v(oVar7, aVarH, oVar7, 0, 2058660585);
                                            str12 = geVar2.f3804f;
                                            str13 = geVar2.f3799a;
                                            if (str12 != null) {
                                                oVar7.W(-2121833066);
                                                f6.n.b(geVar2.f3804f, null, androidx.compose.foundation.layout.c.l(lVar, 48), oVar7, 432, 4088);
                                                oVar5 = oVar7;
                                                oVar5.s(false);
                                            } else {
                                                oVar7.W(-1352210235);
                                                of.f0.g(a.a.e(), null, androidx.compose.foundation.layout.c.l(lVar, 48), of.k.f28729f, oVar7, 3504, 0);
                                                oVar5 = oVar7;
                                                oVar5.s(false);
                                            }
                                            if (1.0f > 0.0d) {
                                                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                                            }
                                            LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                                            q1.h0 h0VarA3 = x.s.a(x8.b.e(5, oVar5, -483455358), x0.b.H, oVar5);
                                            oVar5.W(-1323940314);
                                            i13 = oVar5.P;
                                            l0.e1 e1VarO3 = oVar5.o();
                                            t0.a aVarH3 = q1.v0.h(layoutWeightElement2);
                                            oVar5.Z();
                                            if (oVar5.O) {
                                                oVar5.n(iVar);
                                            } else {
                                                oVar5.l0();
                                            }
                                            l0.p.V(h0VarA3, hVar, oVar5);
                                            l0.p.V(e1VarO3, hVar2, oVar5);
                                            if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i13))) {
                                                l.c.r(i13, oVar5, i13, hVar3);
                                            }
                                            l.c.v(oVar5, aVarH3, oVar5, 0, 2058660585);
                                            oVar6 = oVar5;
                                            j0.a7.b(geVar2.f3801c, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar6, 384, 0, 131066);
                                            t3.b(geVar2.f3807i, null, geVar2.j, null, oVar6, 0, 10);
                                            Map map4 = yd.f5360a;
                                            if (yd.a(str13, geVar2.f3806h)) {
                                                oVar6.W(1423559185);
                                                z15 = false;
                                                t3.a(null, oVar6, 0);
                                            } else {
                                                z15 = false;
                                                oVar6.W(1180681958);
                                            }
                                            oVar6.s(z15);
                                            j0.a7.b(x6.C(geVar2.f3802d), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, ((j0.c7) oVar6.l(j0.d7.f24060a)).f24017l, oVar6, 384, 3120, 55290);
                                            l.c.w(oVar6, false, true, false, false);
                                            boolean zContains2 = list2.contains(str13);
                                            if (((String) t0Var39.getValue()) == null) {
                                                z16 = true;
                                            } else {
                                                z16 = false;
                                            }
                                            oVar6.W(-1224400529);
                                            zVar6 = zVar5;
                                            zG8 = oVar6.g(cVar11) | oVar6.i(list2) | oVar6.g(geVar2) | oVar6.i(dVar5) | oVar6.g(cVar12) | oVar6.i(zVar6) | oVar6.g(str14) | oVar6.g(cVar13) | oVar6.i(map2);
                                            objM18 = oVar6.M();
                                            if (!zG8 || objM18 == l0.k.f26310a) {
                                                z17 = false;
                                                kg.c cVar16 = new kg.c() { // from class: lf.k7
                                                    @Override // kg.c
                                                    public final Object invoke(Object obj11) {
                                                        boolean zBooleanValue2 = ((Boolean) obj11).booleanValue();
                                                        kg.c cVar17 = cVar11;
                                                        List list3 = list2;
                                                        ge geVar3 = geVar2;
                                                        if (zBooleanValue2) {
                                                            ug.e0.D(dVar5, null, null, new n2(geVar3, cVar12, zVar6, str14, cVar13, map2, cVar17, list3, t0Var39, t0Var40, null), 3);
                                                        } else {
                                                            cVar17.invoke(wf.m.z0(list3, geVar3.f3799a));
                                                        }
                                                        return vf.r.f34459a;
                                                    }
                                                };
                                                oVar6.i0(cVar16);
                                                objM18 = cVar16;
                                            } else {
                                                z17 = false;
                                            }
                                            oVar6.s(z17);
                                            boolean z19 = z17;
                                            of.f0.b(zContains2, (kg.c) objM18, null, z16, null, null, oVar6, 0, 52);
                                            l.c.w(oVar6, z19, true, z19, z19);
                                        }
                                        l.c.r(i14, oVar7, i14, hVar3);
                                        l.c.v(oVar7, aVarH, oVar7, 0, 2058660585);
                                        str12 = geVar2.f3804f;
                                        str13 = geVar2.f3799a;
                                        if (str12 != null) {
                                            oVar7.W(-2121833066);
                                            f6.n.b(geVar2.f3804f, null, androidx.compose.foundation.layout.c.l(lVar, 48), oVar7, 432, 4088);
                                            oVar5 = oVar7;
                                            oVar5.s(false);
                                        } else {
                                            oVar7.W(-1352210235);
                                            of.f0.g(a.a.e(), null, androidx.compose.foundation.layout.c.l(lVar, 48), of.k.f28729f, oVar7, 3504, 0);
                                            oVar5 = oVar7;
                                            oVar5.s(false);
                                        }
                                        if (1.0f > 0.0d) {
                                            throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                                        }
                                        LayoutWeightElement layoutWeightElement3 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                                        q1.h0 h0VarA4 = x.s.a(x8.b.e(5, oVar5, -483455358), x0.b.H, oVar5);
                                        oVar5.W(-1323940314);
                                        i13 = oVar5.P;
                                        l0.e1 e1VarO4 = oVar5.o();
                                        t0.a aVarH4 = q1.v0.h(layoutWeightElement3);
                                        oVar5.Z();
                                        if (oVar5.O) {
                                            oVar5.n(iVar);
                                        } else {
                                            oVar5.l0();
                                        }
                                        l0.p.V(h0VarA4, hVar, oVar5);
                                        l0.p.V(e1VarO4, hVar2, oVar5);
                                        if (oVar5.O) {
                                            l.c.r(i13, oVar5, i13, hVar3);
                                        } else {
                                            l.c.r(i13, oVar5, i13, hVar3);
                                        }
                                        l.c.v(oVar5, aVarH4, oVar5, 0, 2058660585);
                                        oVar6 = oVar5;
                                        j0.a7.b(geVar2.f3801c, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar6, 384, 0, 131066);
                                        t3.b(geVar2.f3807i, null, geVar2.j, null, oVar6, 0, 10);
                                        Map map5 = yd.f5360a;
                                        if (yd.a(str13, geVar2.f3806h)) {
                                            oVar6.W(1423559185);
                                            z15 = false;
                                            t3.a(null, oVar6, 0);
                                        } else {
                                            z15 = false;
                                            oVar6.W(1180681958);
                                        }
                                        oVar6.s(z15);
                                        j0.a7.b(x6.C(geVar2.f3802d), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, ((j0.c7) oVar6.l(j0.d7.f24060a)).f24017l, oVar6, 384, 3120, 55290);
                                        l.c.w(oVar6, false, true, false, false);
                                        boolean zContains3 = list2.contains(str13);
                                        if (((String) t0Var39.getValue()) == null) {
                                            z16 = true;
                                        } else {
                                            z16 = false;
                                        }
                                        oVar6.W(-1224400529);
                                        zVar6 = zVar5;
                                        zG8 = oVar6.g(cVar11) | oVar6.i(list2) | oVar6.g(geVar2) | oVar6.i(dVar5) | oVar6.g(cVar12) | oVar6.i(zVar6) | oVar6.g(str14) | oVar6.g(cVar13) | oVar6.i(map2);
                                        objM18 = oVar6.M();
                                        if (zG8) {
                                            z17 = false;
                                            kg.c cVar17 = new kg.c() { // from class: lf.k7
                                                @Override // kg.c
                                                public final Object invoke(Object obj11) {
                                                    boolean zBooleanValue2 = ((Boolean) obj11).booleanValue();
                                                    kg.c cVar18 = cVar11;
                                                    List list3 = list2;
                                                    ge geVar3 = geVar2;
                                                    if (zBooleanValue2) {
                                                        ug.e0.D(dVar5, null, null, new n2(geVar3, cVar12, zVar6, str14, cVar13, map2, cVar18, list3, t0Var39, t0Var40, null), 3);
                                                    } else {
                                                        cVar18.invoke(wf.m.z0(list3, geVar3.f3799a));
                                                    }
                                                    return vf.r.f34459a;
                                                }
                                            };
                                            oVar6.i0(cVar17);
                                            objM18 = cVar17;
                                        } else {
                                            z17 = false;
                                            kg.c cVar18 = new kg.c() { // from class: lf.k7
                                                @Override // kg.c
                                                public final Object invoke(Object obj11) {
                                                    boolean zBooleanValue2 = ((Boolean) obj11).booleanValue();
                                                    kg.c cVar19 = cVar11;
                                                    List list3 = list2;
                                                    ge geVar3 = geVar2;
                                                    if (zBooleanValue2) {
                                                        ug.e0.D(dVar5, null, null, new n2(geVar3, cVar12, zVar6, str14, cVar13, map2, cVar19, list3, t0Var39, t0Var40, null), 3);
                                                    } else {
                                                        cVar19.invoke(wf.m.z0(list3, geVar3.f3799a));
                                                    }
                                                    return vf.r.f34459a;
                                                }
                                            };
                                            oVar6.i0(cVar18);
                                            objM18 = cVar18;
                                        }
                                        oVar6.s(z17);
                                        boolean z110 = z17;
                                        of.f0.b(zContains3, (kg.c) objM18, null, z16, null, null, oVar6, 0, 52);
                                        l.c.w(oVar6, z110, true, z110, z110);
                                    }
                                    return vf.r.f34459a;
                                }
                            }), oVar4, 12583302, 120);
                            t0Var35 = t0Var38;
                            z14 = z14;
                            cVar7 = cVar8;
                            cVar5 = cVar10;
                            t0Var36 = t0Var37;
                            str9 = str11;
                            zVar3 = zVar4;
                            cVar6 = cVar9;
                            dVar3 = dVar4;
                        }
                        boolean z15 = z14;
                        oVar4.s(z15);
                        int iH = x0Var7.h();
                        int iH2 = x0Var5.h();
                        boolean zBooleanValue2 = ((Boolean) t0Var32.getValue()).booleanValue();
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI2 = context2.getString(R.string.t_ab2e26dd8b);
                            } catch (Throwable th3) {
                                objI2 = cf.n5.i(th3);
                            }
                            if (objI2 instanceof vf.h) {
                                objI2 = null;
                            }
                            str6 = (String) objI2;
                            if (str6 == null) {
                                str6 = "Plugins";
                            }
                        } else {
                            str6 = "Plugins";
                        }
                        String str12 = str6;
                        oVar4.W(5004770);
                        boolean zG8 = oVar4.g(x0Var5);
                        Object objM18 = oVar4.M();
                        if (zG8 || objM18 == o0Var2) {
                            objM18 = new kf.y(x0Var5, 8);
                            oVar4.i0(objM18);
                        }
                        oVar4.s(z15);
                        x.g(iH, iH2, 0, zBooleanValue2, str12, (kg.c) objM18, oVar4, 0, 4);
                    }
                    return vf.r.f34459a;
                }
            };
            t0Var7 = t0Var3;
            t0Var8 = t0Var2;
            q6.c(str5, fVarE2, null, false, false, t0.f.b(oVar, 1950913350, fVar2), oVar, 196608, 28);
            if (((Boolean) t0Var16.getValue()).booleanValue()) {
                i10 = 5004770;
                objC = t.f.c(-967118712, 5004770, oVar);
                obj4 = obj3;
                if (objC == obj4) {
                    objC = new z4(t0Var16, 14);
                    oVar.i0(objC);
                }
                kg.a aVar2 = (kg.a) objC;
                z11 = false;
                oVar.s(false);
                oVar.W(-1224400529);
                zG2 = oVar.g(t0Var7) | oVar.i(set) | (i12 == 4) | oVar.g(t0Var5) | oVar.g(t0Var8);
                Object objM13 = oVar.M();
                if (zG2) {
                    t0Var9 = t0Var8;
                    h3Var = new af.h3(set, mc2, t0Var7, t0Var5, t0Var9, 4);
                    t0Var10 = t0Var7;
                    oVar.i0(h3Var);
                } else {
                    t0Var9 = t0Var8;
                    h3Var = new af.h3(set, mc2, t0Var7, t0Var5, t0Var9, 4);
                    t0Var10 = t0Var7;
                    oVar.i0(h3Var);
                }
                oVar.s(z11);
                r7 = (kg.a) h3Var;
                if (!z10) {
                    r7 = r34;
                }
                x.f(aVar2, r7, t0.f.b(oVar, -1750394345, new f0(leVar2, keVar2, t0Var5, t0Var10, t0Var9, t0Var6)), oVar, 390);
                oVar.s(z11);
            } else {
                obj4 = obj3;
                i10 = 5004770;
                z11 = false;
                oVar.W(85006835);
                oVar.s(false);
            }
            if (((Boolean) t0Var11.getValue()).booleanValue()) {
                oVar.W(85065115);
                d1.m0 m0VarA2 = of.h0.a(22.0f);
                long j10 = of.k.f28725b;
                oVar.W(i10);
                zG = oVar.g(t0Var11);
                objM = oVar.M();
                if (zG) {
                    objM = new z4(t0Var11, 9);
                    oVar.i0(objM);
                } else {
                    objM = new z4(t0Var11, 9);
                    oVar.i0(objM);
                }
                oVar.s(z11);
                j0.w.a((kg.a) objM, t0.f.b(oVar, 183250489, new af.j2(t0Var11, 26)), null, null, null, x.f27724l, t0.f.b(oVar, -302310252, new af.x0(26, selected, labels, onSelection)), m0VarA2, j10, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102432816, 0, 15900);
                ?? r16 = oVar;
                r16.s(false);
                r10 = r16;
            } else {
                ?? r17 = oVar;
                r17.W(86287507);
                r17.s(z11);
                r10 = r17;
            }
        }
        l0.i1 i1VarW = r10.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d0(mc2, selected, onSelection, zVar, onChecking, labels, onLabelsChange, i4);
        }
    }

    public static final void z(String str, kg.a aVar, l0.o oVar, int i4) throws Throwable {
        final l0.t0 t0Var;
        l0.t0 t0Var2;
        Context context;
        l0.t0 t0Var3;
        v0.u uVar;
        l0.t0 t0Var4;
        l0.o oVar2;
        Object f1Var;
        Context context2;
        l0.t0 t0Var5;
        l0.t0 t0Var6;
        String str2;
        l0.o oVar3;
        int i10;
        String str3 = str;
        kg.a aVar2 = aVar;
        l0.o oVar4 = oVar;
        l0.o0 o0Var = l0.o0.f26392e;
        oVar4.X(-468650751);
        int i11 = i4 | (oVar4.g(str3) ? 4 : 2) | (oVar4.i(aVar2) ? 32 : 16);
        if ((i11 & 19) == 18 && oVar4.E()) {
            oVar4.Q();
            i10 = i4;
        } else {
            Context context3 = (Context) oVar4.l(t1.n0.f32617b);
            Object objC = t.f.c(773894976, -492369756, oVar4);
            Object obj = l0.k.f26310a;
            if (objC == obj) {
                objC = s.f0.s(l0.p.A(oVar4), oVar4);
            }
            oVar4.s(false);
            final zg.d dVar = ((l0.w) objC).f26446a;
            oVar4.s(false);
            oVar4.W(5004770);
            int i12 = i11 & 14;
            boolean z2 = i12 == 4;
            Object objM = oVar4.M();
            if (z2 || objM == obj) {
                objM = l0.p.M(wf.t.f35060a, o0Var);
                oVar4.i0(objM);
            }
            l0.t0 t0Var7 = (l0.t0) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar4, false);
            if (objH == obj) {
                objH = l0.p.M(Boolean.TRUE, o0Var);
                oVar4.i0(objH);
            }
            l0.t0 t0Var8 = (l0.t0) objH;
            Object objH2 = com.google.android.recaptcha.internal.a.h(1849434622, oVar4, false);
            if (objH2 == obj) {
                objH2 = l0.p.M(null, o0Var);
                oVar4.i0(objH2);
            }
            l0.t0 t0Var9 = (l0.t0) objH2;
            Object objH3 = com.google.android.recaptcha.internal.a.h(1849434622, oVar4, false);
            if (objH3 == obj) {
                objH3 = l0.p.M(null, o0Var);
                oVar4.i0(objH3);
            }
            l0.t0 t0Var10 = (l0.t0) objH3;
            oVar4.s(false);
            oVar4.W(5004770);
            boolean z8 = i12 == 4;
            Object objM2 = oVar4.M();
            if (z8 || objM2 == obj) {
                objM2 = new v0.u();
                oVar4.i0(objM2);
            }
            v0.u uVar2 = (v0.u) objM2;
            oVar4.s(false);
            oVar4.W(5004770);
            boolean z10 = i12 == 4;
            Object objM3 = oVar4.M();
            if (z10 || objM3 == obj) {
                objM3 = new v0.u();
                oVar4.i0(objM3);
            }
            final v0.u uVar3 = (v0.u) objM3;
            Object objH4 = com.google.android.recaptcha.internal.a.h(1849434622, oVar4, false);
            if (objH4 == obj) {
                objH4 = l0.p.M(null, o0Var);
                oVar4.i0(objH4);
            }
            final l0.t0 t0Var11 = (l0.t0) objH4;
            Object objH5 = com.google.android.recaptcha.internal.a.h(1849434622, oVar4, false);
            if (objH5 == obj) {
                objH5 = l0.p.K(0);
                oVar4.i0(objH5);
            }
            l0.x0 x0Var = (l0.x0) objH5;
            Object objH6 = com.google.android.recaptcha.internal.a.h(1849434622, oVar4, false);
            if (objH6 == obj) {
                objH6 = l0.p.M(null, o0Var);
                oVar4.i0(objH6);
            }
            l0.t0 t0Var12 = (l0.t0) objH6;
            Object objH7 = com.google.android.recaptcha.internal.a.h(1849434622, oVar4, false);
            if (objH7 == obj) {
                objH7 = l0.p.M(null, o0Var);
                oVar4.i0(objH7);
            }
            l0.t0 t0Var13 = (l0.t0) objH7;
            oVar4.s(false);
            h.b bVar = new h.b("application/zip");
            oVar4.W(-1224400529);
            boolean zI = oVar4.i(dVar) | oVar4.i(context3) | oVar4.g(uVar2);
            Object objM4 = oVar4.M();
            if (zI || objM4 == obj) {
                objM4 = new r1(dVar, t0Var12, t0Var10, uVar2, context3, t0Var9);
                t0Var = t0Var12;
                t0Var2 = t0Var10;
                context = context3;
                t0Var3 = t0Var9;
                uVar = uVar2;
                oVar4.i0(objM4);
            } else {
                uVar = uVar2;
                t0Var2 = t0Var10;
                t0Var = t0Var12;
                context = context3;
                t0Var3 = t0Var9;
            }
            oVar4.s(false);
            final e.h hVarH = cf.l3.H(bVar, (kg.c) objM4, oVar4, 0);
            g4.x xVar = new g4.x(2);
            oVar4.W(-1746271574);
            Object objM5 = oVar4.M();
            if (objM5 == obj) {
                objM5 = new af.a0(t0Var2, t0Var3, t0Var13, 1);
                oVar4.i0(objM5);
            }
            oVar4.s(false);
            final e.h hVarH2 = cf.l3.H(xVar, (kg.c) objM5, oVar4, 48);
            Uri uri = (Uri) t0Var13.getValue();
            if (uri == null) {
                oVar4.W(1366183129);
                oVar4.s(false);
                t0Var4 = t0Var3;
                oVar2 = oVar4;
            } else {
                Object objC2 = t.f.c(1366183130, -1224400529, oVar4);
                if (objC2 == obj) {
                    t0Var4 = t0Var3;
                    objC2 = new pf(t0Var4, t0Var2, t0Var13, x0Var, 9);
                    oVar4.i0(objC2);
                } else {
                    t0Var4 = t0Var3;
                }
                oVar4.s(false);
                h(str, uri, null, (kg.c) objC2, oVar4, i12 | 3072);
                oVar2 = oVar4;
                oVar2.s(false);
            }
            Integer numValueOf = Integer.valueOf(x0Var.h());
            oVar2.W(-1224400529);
            boolean zG = oVar2.g(t0Var7) | (i12 == 4) | oVar2.i(context);
            Object objM6 = oVar2.M();
            if (zG || objM6 == obj) {
                context2 = context;
                t0Var5 = t0Var7;
                t0Var6 = t0Var8;
                str2 = str;
                oVar3 = oVar;
                f1Var = new af.f1(str2, context2, t0Var5, t0Var4, t0Var6, (ag.c) null);
                oVar3.i0(f1Var);
            } else {
                str2 = str;
                t0Var5 = t0Var7;
                t0Var6 = t0Var8;
                oVar3 = oVar2;
                f1Var = objM6;
                context2 = context;
            }
            oVar3.s(false);
            l0.p.g(str2, numValueOf, (kg.e) f1Var, oVar3);
            long j = of.k.f28725b;
            d1.m0 m0VarA = of.h0.a(22);
            oVar3.W(-1633490746);
            int i13 = i11 & 112;
            boolean z11 = i13 == 32;
            Object objM7 = oVar3.M();
            if (z11 || objM7 == obj) {
                objM7 = new af.j3(aVar2, t0Var2, 13);
                oVar3.i0(objM7);
            }
            oVar3.s(false);
            t0.a aVarB = t0.f.b(oVar3, -957209271, new af.d3(aVar2, t0Var2, 3));
            final l0.t0 t0Var14 = t0Var2;
            t0.a aVar3 = x.f27738z;
            t0.a aVar4 = x.A;
            final String str4 = str2;
            final Context context4 = context2;
            l0.o oVar5 = oVar3;
            final l0.t0 t0Var15 = t0Var4;
            final v0.u uVar4 = uVar;
            final l0.t0 t0Var16 = t0Var6;
            final l0.t0 t0Var17 = t0Var5;
            t0.a aVarB2 = t0.f.b(oVar5, -780649330, new kg.e() { // from class: lf.n7
                @Override // kg.e
                public final Object invoke(Object obj2, Object obj3) throws Throwable {
                    l0.o oVar6 = (l0.o) obj2;
                    if ((((Integer) obj3).intValue() & 3) == 2 && oVar6.E()) {
                        oVar6.Q();
                    } else {
                        x0.o oVarI = androidx.compose.foundation.layout.c.i(x0.l.f35300a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 440, 1);
                        x.d dVar2 = x.i.f35174a;
                        x.f fVar = new x.f(12);
                        oVar6.W(-1224400529);
                        final e.h hVar = hVarH2;
                        boolean zI2 = oVar6.i(hVar);
                        final l0.t0 t0Var18 = t0Var17;
                        boolean zG2 = zI2 | oVar6.g(t0Var18);
                        final v0.u uVar5 = uVar4;
                        boolean zG3 = zG2 | oVar6.g(uVar5);
                        final zg.d dVar3 = dVar;
                        boolean zI3 = zG3 | oVar6.i(dVar3);
                        final Context context5 = context4;
                        boolean zI4 = zI3 | oVar6.i(context5);
                        final v0.u uVar6 = uVar3;
                        boolean zG4 = zI4 | oVar6.g(uVar6);
                        final String str5 = str4;
                        boolean zG5 = zG4 | oVar6.g(str5);
                        final e.h hVar2 = hVarH;
                        boolean zI5 = zG5 | oVar6.i(hVar2);
                        Object objM8 = oVar6.M();
                        if (zI5 || objM8 == l0.k.f26310a) {
                            final l0.t0 t0Var19 = t0Var14;
                            final l0.t0 t0Var20 = t0Var16;
                            final l0.t0 t0Var21 = t0Var15;
                            final l0.t0 t0Var22 = t0Var11;
                            final l0.t0 t0Var23 = t0Var;
                            kg.c cVar = new kg.c() { // from class: lf.o7
                                @Override // kg.c
                                public final Object invoke(Object obj4) {
                                    y.f LazyColumn = (y.f) obj4;
                                    kotlin.jvm.internal.m.f(LazyColumn, "$this$LazyColumn");
                                    y.f.a(LazyColumn, null, x.B, 3);
                                    e.h hVar3 = hVar;
                                    l0.t0 t0Var24 = t0Var19;
                                    y.f.a(LazyColumn, null, new t0.a(-850572071, new d3(hVar3, t0Var24, 1), true), 3);
                                    l0.t0 t0Var25 = t0Var20;
                                    if (((Boolean) t0Var25.getValue()).booleanValue()) {
                                        y.f.a(LazyColumn, null, x.D, 3);
                                    }
                                    l0.t0 t0Var26 = t0Var21;
                                    String str6 = (String) t0Var26.getValue();
                                    if (str6 != null) {
                                        y.f.a(LazyColumn, null, new t0.a(740073474, new ef.k0(str6, 17), true), 3);
                                    }
                                    boolean zBooleanValue = ((Boolean) t0Var25.getValue()).booleanValue();
                                    l0.t0 t0Var27 = t0Var18;
                                    if (!zBooleanValue && ((List) t0Var27.getValue()).isEmpty() && ((String) t0Var26.getValue()) == null) {
                                        y.f.a(LazyColumn, null, x.E, 3);
                                    }
                                    List list = (List) t0Var27.getValue();
                                    LazyColumn.b(list.size(), new p3(7, new e4(11), list), new af.a2(25, list), new t0.a(-632812321, new x7(list, uVar5, dVar3, context5, uVar6, str5, hVar2, t0Var24, t0Var22, t0Var23), true));
                                    return vf.r.f34459a;
                                }
                            };
                            oVar6.i0(cVar);
                            objM8 = cVar;
                        }
                        oVar6.s(false);
                        cf.n5.a(oVarI, null, null, false, fVar, null, null, false, (kg.c) objM8, oVar6, 24582, 238);
                    }
                    return vf.r.f34459a;
                }
            });
            i10 = i4;
            j0.w.a((kg.a) objM7, aVarB, null, null, aVar3, aVar4, aVarB2, m0VarA, j, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar5, 102457392, 0, 15884);
            oVar4 = oVar5;
            File file = (File) t0Var11.getValue();
            if (file == null) {
                oVar4.W(1371917571);
                oVar4.s(false);
                str3 = str;
                aVar2 = aVar;
            } else {
                oVar4.W(1371917572);
                String name = file.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                oVar4.W(5004770);
                Object objM8 = oVar4.M();
                if (objM8 == obj) {
                    objM8 = new z4(t0Var11, 15);
                    oVar4.i0(objM8);
                }
                kg.a aVar5 = (kg.a) objM8;
                oVar4.s(false);
                oVar4.W(-1633490746);
                boolean z12 = i13 == 32;
                Object objM9 = oVar4.M();
                if (z12 || objM9 == obj) {
                    aVar2 = aVar;
                    objM9 = new af.j3(aVar2, t0Var11, 10);
                    oVar4.i0(objM9);
                } else {
                    aVar2 = aVar;
                }
                oVar4.s(false);
                str3 = str;
                k(str3, name, aVar5, (kg.a) objM9, null, oVar, i12 | 384);
                oVar4 = oVar;
                oVar4.s(false);
            }
        }
        l0.i1 i1VarW = oVar4.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new bf.y0(str3, aVar2, i10, 3);
        }
    }
}
