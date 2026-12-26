package kf;

import af.j2;
import af.z0;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.FillElement;
import cf.j3;
import cf.n5;
import cf.nh;
import cf.nj;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import gf.v2;
import j0.a7;
import j0.c7;
import j0.d7;
import java.text.DateFormat;
import java.util.Date;
import l0.e1;
import l0.i1;
import l0.t0;
import q1.v0;
import t1.c1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0.a f25972a = new t0.a(689687278, new gf.c(15), false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t0.a f25973b = new t0.a(-1278400191, new gf.b(12), false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t0.a f25974c = new t0.a(-1823272765, new gf.b(17), false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t0.a f25975d = new t0.a(-1781853239, new gf.c(19), false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t0.a f25976e = new t0.a(-1176600464, new gf.b(19), false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t0.a f25977f = new t0.a(1259582489, new gf.b(20), false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t0.a f25978g = new t0.a(1913665358, new gf.c(20), false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t0.a f25979h = new t0.a(1067244602, new gf.b(21), false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final t0.a f25980i = new t0.a(1873311596, new gf.b(22), false);
    public static final t0.a j = new t0.a(2961131, new gf.b(18), false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final t0.a f25981k = new t0.a(-278107706, new gf.c(21), false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final t0.a f25982l = new t0.a(47441378, new gf.b(23), false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final t0.a f25983m = new t0.a(523228669, new gf.c(22), false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final t0.a f25984n = new t0.a(968765980, new gf.c(23), false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final t0.a f25985o = new t0.a(-41499235, new gf.b(24), false);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final t0.a f25986p = new t0.a(2124396321, new gf.c(24), false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final t0.a f25987q = new t0.a(-1237318438, new gf.b(25), false);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final t0.a f25988r = new t0.a(-251570325, new gf.b(26), false);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final t0.a f25989s = new t0.a(1368511489, new gf.c(16), false);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final t0.a f25990t = new t0.a(-2024160064, new gf.b(13), false);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final t0.a f25991u = new t0.a(2142340751, new gf.b(14), false);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final t0.a f25992v = new t0.a(-219686381, new gf.c(17), false);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final t0.a f25993w = new t0.a(2035817428, new gf.c(18), false);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final t0.a f25994x = new t0.a(-1207344747, new gf.b(15), false);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final t0.a f25995y = new t0.a(-104836135, new gf.b(16), false);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final t0.a f25996z = new t0.a(1635926578, new gf.b(27), false);
    public static final t0.a A = new t0.a(-86076108, new gf.b(28), false);
    public static final t0.a B = new t0.a(-1833725639, new gf.c(25), false);
    public static final t0.a C = new t0.a(-1769642232, new gf.b(29), false);

    /* JADX WARN: Code duplicated, block: B:26:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:62:0x0140  */
    /* JADX WARN: Code duplicated, block: B:78:0x0165  */
    public static final void a(int i4, l0.o oVar) throws Throwable {
        String strB;
        Object objI;
        String str;
        Object objI2;
        Object objI3;
        Long lValueOf;
        l0.o oVar2 = oVar;
        l0.o0 o0Var = l0.o0.f26392e;
        oVar2.X(672399144);
        if (i4 == 0 && oVar2.E()) {
            oVar2.Q();
        } else {
            Context ctx = (Context) oVar2.l(t1.n0.f32617b);
            t1.r0 r0Var = (t1.r0) oVar2.l(c1.f32543o);
            oVar2.W(1849434622);
            Object objM = oVar2.M();
            l0.o0 o0Var2 = l0.k.f26310a;
            if (objM == o0Var2) {
                kotlin.jvm.internal.m.f(ctx, "ctx");
                SharedPreferences sharedPreferences = ctx.getApplicationContext().getSharedPreferences("mchost_eula", 0);
                kotlin.jvm.internal.m.e(sharedPreferences, "getSharedPreferences(...)");
                objM = l0.p.M(Boolean.valueOf(sharedPreferences.getBoolean("accepted", false) && kotlin.jvm.internal.m.a(sharedPreferences.getString("version", null), "2026-10")), o0Var);
                oVar2.i0(objM);
            }
            t0 t0Var = (t0) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH == o0Var2) {
                kotlin.jvm.internal.m.f(ctx, "ctx");
                SharedPreferences sharedPreferences2 = ctx.getApplicationContext().getSharedPreferences("mchost_eula", 0);
                kotlin.jvm.internal.m.e(sharedPreferences2, "getSharedPreferences(...)");
                if (sharedPreferences2.getBoolean("accepted", false) && kotlin.jvm.internal.m.a(sharedPreferences2.getString("version", null), "2026-10")) {
                    long j10 = sharedPreferences2.getLong("acceptedAt", 0L);
                    lValueOf = Long.valueOf(j10);
                    if (j10 <= 0) {
                        lValueOf = null;
                    }
                } else {
                    lValueOf = null;
                }
                objH = l0.p.M(lValueOf, o0Var);
                oVar2.i0(objH);
            }
            t0 t0Var2 = (t0) objH;
            Object objH2 = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH2 == o0Var2) {
                objH2 = l0.p.M(Boolean.FALSE, o0Var);
                oVar2.i0(objH2);
            }
            t0 t0Var3 = (t0) objH2;
            oVar2.s(false);
            if (!((Boolean) t0Var.getValue()).booleanValue()) {
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI3 = context.getString(R.string.eula_not_accepted);
                    } catch (Throwable th2) {
                        objI3 = n5.i(th2);
                    }
                    if (objI3 instanceof vf.h) {
                        objI3 = null;
                    }
                    strB = (String) objI3;
                    if (strB == null) {
                        strB = "Not accepted yet";
                    }
                } else {
                    strB = "Not accepted yet";
                }
            } else if (((Long) t0Var2.getValue()) != null) {
                DateFormat dateInstance = DateFormat.getDateInstance(2);
                Long l10 = (Long) t0Var2.getValue();
                kotlin.jvm.internal.m.c(l10);
                strB = qf.c.b(new Object[]{dateInstance.format(new Date(l10.longValue()))}, R.string.eula_accepted_on, "Accepted %1$s");
            } else {
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI = context2.getString(R.string.t_61a0572c48);
                    } catch (Throwable th3) {
                        objI = n5.i(th3);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    strB = (String) objI;
                    if (strB == null) {
                        strB = "Accepted";
                    }
                } else {
                    strB = "Accepted";
                }
            }
            String str2 = strB;
            h1.f fVarM = nj.m();
            Context context3 = qf.c.f30553c;
            if (context3 != null) {
                try {
                    objI2 = context3.getString(R.string.eula_settings_title);
                } catch (Throwable th4) {
                    objI2 = n5.i(th4);
                }
                str = (String) (objI2 instanceof vf.h ? null : objI2);
                if (str == null) {
                    str = "Minecraft EULA";
                }
            } else {
                str = "Minecraft EULA";
            }
            String str3 = str;
            oVar2.W(5004770);
            Object objM2 = oVar2.M();
            if (objM2 == o0Var2) {
                objM2 = new v2(t0Var3, 26);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            h0.r(3072, fVarM, str3, str2, (kg.a) objM2, oVar2);
            if (((Boolean) t0Var3.getValue()).booleanValue()) {
                oVar2.W(-283642521);
                d1.m0 m0VarA = of.h0.a(22.0f);
                long j11 = of.k.f28725b;
                oVar2.W(5004770);
                Object objM3 = oVar2.M();
                if (objM3 == o0Var2) {
                    objM3 = new v2(t0Var3, 27);
                    oVar2.i0(objM3);
                }
                oVar2.s(false);
                j0.w.a((kg.a) objM3, t0.f.b(oVar2, 1610279733, new af.d0(r0Var, 7)), null, t0.f.b(oVar2, -111722953, new j2(t0Var3, 12)), null, B, t0.f.b(oVar2, -547243334, new z0((Object) ctx, t0Var, t0Var2, t0Var3, 5)), m0VarA, j11, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar2, 102435894, 0, 15892);
                oVar2 = oVar2;
                oVar2.s(false);
            } else {
                oVar2 = oVar2;
                oVar2.W(-282178918);
                oVar2.s(false);
            }
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new gf.c(i4, 26);
        }
    }

    public static final void b(long j10, boolean z2, kg.a onExtend, kg.a onHide, l0.o oVar, int i4) {
        l0.o oVar2 = oVar;
        kotlin.jvm.internal.m.f(onExtend, "onExtend");
        kotlin.jvm.internal.m.f(onHide, "onHide");
        oVar2.X(794192649);
        int i10 = i4 | (oVar2.f(j10) ? 4 : 2) | (oVar2.h(z2) ? 32 : 16) | (oVar2.i(onExtend) ? 256 : 128) | (oVar2.i(onHide) ? 2048 : 1024);
        if ((i10 & 1171) == 1170 && oVar2.E()) {
            oVar2.Q();
        } else {
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            long j11 = of.k.f28724a;
            zb.d dVar = d1.h0.f19312a;
            float f10 = 16;
            float f11 = 8;
            x0.o oVarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.b(fillElement, j11, dVar), f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, f11, 2);
            oVar2.W(733328855);
            q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
            e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = v0.h(oVarN);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarC, hVar, oVar2);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar2);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar3);
            }
            l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
            x0.o oVarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(androidx.room.p0.d(fillElement, of.h0.a(14)), of.k.f28725b, dVar), 12, 10);
            x.d dVar2 = x.i.f35174a;
            q1.h0 h0VarA = x.s.a(x8.b.e(f11, oVar2, -483455358), x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i12 = oVar2.P;
            e1 e1VarO2 = oVar2.o();
            t0.a aVarH2 = v0.h(oVarK);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA, hVar, oVar2);
            l0.p.V(e1VarO2, hVar2, oVar2);
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar2, i12, hVar3);
            }
            l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
            a7.b(qf.c.b(new Object[]{j3.i(j10 >= 60 ? j10 : 60L)}, R.string.win_left, "Internet play: %1$s left"), null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24016k, oVar, 196992, 0, 65498);
            float f12 = 48;
            oVar2 = oVar;
            of.l.b(z2 ? qf.c.f(R.string.t_da25c8d0dc, "Preparing Ad…") : qf.c.f(R.string.win_bar_extend, "Extend to 2 h from now (ad)"), onExtend, t1.f0.A(fillElement, "window_extend"), of.a.Grass, nh.j(), false, f12, false, false, oVar2, ((i10 >> 3) & 112) | 1576320, 416);
            of.l.b(qf.c.f(R.string.premium_nudge_later, "Not now"), onHide, t1.f0.A(fillElement, "window_extend_hide"), of.a.Stone, null, false, f12, false, false, oVar2, ((i10 >> 6) & 112) | 1576320, 432);
            l.c.w(oVar2, false, true, false, false);
            l.c.w(oVar2, false, true, false, false);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new u(j10, z2, onExtend, onHide, i4);
        }
    }
}
