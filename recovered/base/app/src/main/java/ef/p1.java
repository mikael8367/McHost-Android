package ef;

import af.a2;
import af.j2;
import af.x2;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import bf.f3;
import bf.o2;
import bf.r2;
import cf.a5;
import cf.ii;
import cf.j5;
import cf.n5;
import cf.nh;
import cf.pc;
import cf.pj;
import cf.t5;
import cf.th;
import com.fatfrog.mchost.R;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import gf.l2;
import j0.a7;
import j0.c7;
import j0.d7;
import j0.k6;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import l0.i2;
import qf.b3;
import qf.c3;
import qf.d3;
import qf.o3;
import qf.q2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f21074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f21075b;

    static {
        vf.g gVar = new vf.g(Integer.valueOf(R.string.shop_row_home), "Play at home on Wi‑Fi");
        Integer numValueOf = Integer.valueOf(R.string.shop_val_unlimited);
        f21074a = th.F(new vf.l(gVar, new vf.g(numValueOf, "Unlimited"), new vf.g(numValueOf, "Unlimited")), new vf.l(new vf.g(Integer.valueOf(R.string.shop_row_internet), "Play over the internet"), new vf.g(Integer.valueOf(R.string.shop_val_for_ads), "Time for ads"), new vf.g(numValueOf, "Unlimited")), new vf.l(new vf.g(Integer.valueOf(R.string.shop_row_ads), "Ads"), new vf.g(Integer.valueOf(R.string.shop_val_yes), "Yes"), new vf.g(Integer.valueOf(R.string.shop_val_none), "None")), new vf.l(new vf.g(Integer.valueOf(R.string.shop_row_players), "Players"), new vf.g(0, "10"), new vf.g(-1, "up to 20")), new vf.l(new vf.g(Integer.valueOf(R.string.shop_row_view), "View distance"), new vf.g(0, "5"), new vf.g(0, "10")), new vf.l(new vf.g(Integer.valueOf(R.string.shop_row_servers), "Saved servers"), new vf.g(0, CommonGetHeaderBiddingToken.HB_TOKEN_VERSION), new vf.g(numValueOf, "Unlimited")), new vf.l(new vf.g(Integer.valueOf(R.string.shop_row_address), "Own server address"), new vf.g(0, "–"), new vf.g(0, "✓")), new vf.l(new vf.g(Integer.valueOf(R.string.shop_row_motd), "Colored server text and badge"), new vf.g(0, "–"), new vf.g(0, "✓")), new vf.l(new vf.g(Integer.valueOf(R.string.shop_row_hardcore), "Hardcore worlds"), new vf.g(0, "–"), new vf.g(0, "✓")), new vf.l(new vf.g(Integer.valueOf(R.string.pst_row_drive), "Google Drive backups"), new vf.g(0, "3"), new vf.g(0, "10")), new vf.l(new vf.g(Integer.valueOf(R.string.pst_row_tools), "Schedule, Discord, statistics"), new vf.g(0, "–"), new vf.g(0, "✓")), new vf.l(new vf.g(Integer.valueOf(R.string.pst_row_modes), "Extra game modes"), new vf.g(0, "–"), new vf.g(0, "✓")), new vf.l(new vf.g(Integer.valueOf(R.string.pst_row_support), "Priority support"), new vf.g(0, "–"), new vf.g(0, "✓")));
        f21075b = wf.l.W(new c3[]{c3.f30565c, c3.f30566d, c3.C});
    }

    public static final void A(l2 server, z1 z1Var, l0.o oVar, int i4) throws Throwable {
        z1 z1Var2;
        Object o1Var;
        Boolean bool;
        ag.c cVar;
        Object obj;
        z1 z1Var3;
        kotlin.jvm.internal.m.f(server, "server");
        oVar.X(79312314);
        if ((((oVar.i(server) ? 4 : 2) | i4 | 16) & 19) == 18 && oVar.E()) {
            oVar.Q();
            z1Var3 = z1Var;
        } else {
            oVar.S();
            int i10 = 0;
            if ((i4 & 1) == 0 || oVar.C()) {
                oVar.W(1890788296);
                androidx.lifecycle.h1 h1VarA = m4.b.a(oVar);
                if (h1VarA == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                androidx.lifecycle.c1 c1VarH = cf.e1.h(h1VarA, oVar);
                oVar.W(1729797275);
                androidx.lifecycle.z0 z0VarA = a5.A(z1.class, h1VarA, null, c1VarH, h1VarA instanceof androidx.lifecycle.j ? ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras() : l4.a.f26537b, oVar);
                oVar.s(false);
                oVar.s(false);
                z1Var2 = (z1) z0VarA;
            } else {
                oVar.Q();
                z1Var2 = z1Var;
            }
            oVar.t();
            l0.t0 t0VarY = l0.p.y(z1Var2.f21226f, oVar);
            l0.t0 t0VarY2 = l0.p.y(server.f22569e0, oVar);
            l0.t0 t0VarY3 = l0.p.y(server.g0, oVar);
            l0.t0 t0VarY4 = l0.p.y(qf.z.f31158d, oVar);
            l0.t0 t0VarY5 = l0.p.y(qf.z.f31159e, oVar);
            Context context = (Context) oVar.l(t1.n0.f32617b);
            Boolean bool2 = (Boolean) t0VarY2.getValue();
            bool2.booleanValue();
            Long lValueOf = Long.valueOf(((q1) t0VarY.getValue()).f21105s);
            oVar.W(-1633490746);
            boolean zG = oVar.g(t0VarY2) | oVar.i(server);
            Object objM = oVar.M();
            Object obj2 = l0.k.f26310a;
            ag.c cVar2 = null;
            if (zG || objM == obj2) {
                objM = new n1(server, t0VarY2, cVar2, i10);
                oVar.i0(objM);
            }
            oVar.s(false);
            l0.p.g(bool2, lValueOf, (kg.e) objM, oVar);
            oVar.W(-1633490746);
            boolean zG2 = oVar.g(t0VarY2) | oVar.i(server);
            Object objM2 = oVar.M();
            int i11 = 1;
            if (zG2 || objM2 == obj2) {
                objM2 = new n1(server, t0VarY2, cVar2, i11);
                oVar.i0(objM2);
            }
            oVar.s(false);
            l0.p.h(vf.r.f34459a, (kg.e) objM2, oVar);
            q1 q1Var = (q1) t0VarY.getValue();
            q1Var.getClass();
            Set set = k.f21006a;
            Boolean boolValueOf = Boolean.valueOf(k.a(q1Var.f21102p));
            oVar.W(-1746271574);
            boolean zG3 = oVar.g(t0VarY2) | oVar.g(t0VarY) | oVar.i(server);
            Object objM3 = oVar.M();
            if (zG3 || objM3 == obj2) {
                bool = boolValueOf;
                cVar = null;
                obj = obj2;
                o1Var = new o1(server, t0VarY2, t0VarY, cVar, 0);
                oVar.i0(o1Var);
            } else {
                bool = boolValueOf;
                o1Var = objM3;
                cVar = null;
                obj = obj2;
            }
            oVar.s(false);
            l0.p.h(bool, (kg.e) o1Var, oVar);
            oVar.W(5004770);
            boolean zG4 = oVar.g(context);
            Object objM4 = oVar.M();
            if (zG4 || objM4 == obj) {
                Object baseContext = context;
                while ((baseContext instanceof ContextWrapper) && !(baseContext instanceof Activity)) {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    kotlin.jvm.internal.m.e(baseContext, "getBaseContext(...)");
                }
                objM4 = baseContext instanceof Activity ? (Activity) baseContext : cVar;
                oVar.i0(objM4);
            }
            Activity activity = (Activity) objM4;
            oVar.s(false);
            Object lifecycle = ((androidx.lifecycle.v) oVar.l(t1.n0.f32619d)).getLifecycle();
            oVar.W(-1633490746);
            boolean zI = oVar.i(lifecycle) | oVar.i(z1Var2);
            Object objM5 = oVar.M();
            if (zI || objM5 == obj) {
                objM5 = new e5.a(lifecycle, z1Var2, cVar, 3);
                oVar.i0(objM5);
            }
            boolean z2 = false;
            oVar.s(false);
            l0.p.h(lifecycle, (kg.e) objM5, oVar);
            h hVar = ((q1) t0VarY.getValue()).f21101o;
            if (hVar == null) {
                oVar.W(562674709);
            } else {
                oVar.W(562674710);
                oVar.W(5004770);
                boolean zI2 = oVar.i(z1Var2);
                Object objM6 = oVar.M();
                if (zI2 || objM6 == obj) {
                    objM6 = new e0(z1Var2, 1);
                    oVar.i0(objM6);
                }
                z2 = false;
                oVar.s(false);
                a.c(hVar, (kg.a) objM6, oVar, 0);
            }
            oVar.s(z2);
            l0.t0 t0VarY6 = l0.p.y(server.P0, oVar);
            l0.t0 t0VarY7 = l0.p.y(server.S0, oVar);
            boolean zBooleanValue = ((Boolean) t0VarY2.getValue()).booleanValue();
            oVar.W(5004770);
            boolean zH = oVar.h(zBooleanValue);
            Object objM7 = oVar.M();
            if (zH || objM7 == obj) {
                xg.h1 h1Var = b3.f30540a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                kotlin.jvm.internal.m.f(context, "context");
                long j = context.getSharedPreferences("premium_nudge", 0).getLong("timed_premium_end", 0L);
                objM7 = Boolean.valueOf(1 <= j && j <= jCurrentTimeMillis && jCurrentTimeMillis - j < 1209600000);
                oVar.i0(objM7);
            }
            boolean zBooleanValue2 = ((Boolean) objM7).booleanValue();
            oVar.s(false);
            q1 q1VarA = ((Boolean) t0VarY6.getValue()).booleanValue() ? q1.a((q1) t0VarY.getValue(), false, true, null, null, null, false, false, 0, null, null, null, 0, null, null, null, false, null, 0L, 524285) : (q1) t0VarY.getValue();
            boolean zBooleanValue3 = ((Boolean) t0VarY2.getValue()).booleanValue();
            Long l10 = (Long) t0VarY3.getValue();
            oVar.W(-1633490746);
            boolean zI3 = oVar.i(server) | oVar.i(activity);
            Object objM8 = oVar.M();
            if (zI3 || objM8 == obj) {
                objM8 = new c0(server, activity, 1);
                oVar.i0(objM8);
            }
            kg.c cVar3 = (kg.c) objM8;
            oVar.s(false);
            oVar.W(-1633490746);
            boolean zI4 = oVar.i(z1Var2) | oVar.i(activity);
            q1 q1Var2 = q1VarA;
            Object objM9 = oVar.M();
            if (zI4 || objM9 == obj) {
                objM9 = new d0(z1Var2, activity, 1);
                oVar.i0(objM9);
            }
            kg.c cVar4 = (kg.c) objM9;
            oVar.s(false);
            oVar.W(5004770);
            boolean zI5 = oVar.i(z1Var2);
            Object objM10 = oVar.M();
            if (zI5 || objM10 == obj) {
                objM10 = new af.i(z1Var2, 23);
                oVar.i0(objM10);
            }
            kg.c cVar5 = (kg.c) objM10;
            oVar.s(false);
            oVar.W(5004770);
            boolean zI6 = oVar.i(z1Var2);
            Object objM11 = oVar.M();
            if (zI6 || objM11 == obj) {
                objM11 = new e0(z1Var2, 2);
                oVar.i0(objM11);
            }
            kg.a aVar = (kg.a) objM11;
            oVar.s(false);
            o3 o3Var = (o3) t0VarY7.getValue();
            oVar.W(-1746271574);
            boolean zI7 = oVar.i(server) | oVar.i(activity) | oVar.i(context);
            Object objM12 = oVar.M();
            if (zI7 || objM12 == obj) {
                objM12 = new p(server, activity, context, 1);
                oVar.i0(objM12);
            }
            oVar.s(false);
            y(q1Var2, zBooleanValue3, l10, cVar3, cVar4, cVar5, aVar, o3Var, (kg.a) objM12, zBooleanValue2, (Long) t0VarY4.getValue(), (Long) t0VarY5.getValue(), oVar, 0);
            z1Var3 = z1Var2;
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.a1(server, i4, 10, z1Var3);
        }
    }

    public static final void B(q1 s3, boolean z2, kg.a onBuy, l0.o oVar, int i4) throws Throwable {
        l0.o oVar2;
        kotlin.jvm.internal.m.f(s3, "s");
        kotlin.jvm.internal.m.f(onBuy, "onBuy");
        oVar.X(943401550);
        if ((((oVar.i(s3) ? 4 : 2) | i4 | (oVar.h(z2) ? 32 : 16) | (oVar.i(onBuy) ? 256 : 128)) & 147) == 146 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            oVar2 = oVar;
            x(0L, t0.f.b(oVar, 1039185874, new z0(s3, z2, onBuy)), oVar2, 48, 1);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new a1(s3, z2, onBuy, i4, 1);
        }
    }

    public static final void C(long j, long j10, h1.f fVar, String str, t0.a aVar, l0.o oVar, int i4) throws Throwable {
        oVar.X(-860060772);
        if (((i4 | (oVar.g(fVar) ? 256 : 128) | (oVar.g(str) ? 2048 : 1024)) & 9363) == 9362 && oVar.E()) {
            oVar.Q();
        } else {
            k6.a(androidx.compose.foundation.layout.c.f1153a, of.h0.a(20), of.k.f28725b, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, d1.u.c(0.5f, j)), t0.f.b(oVar, -442037919, new q0(j, aVar, fVar, j10, str)), oVar, 12583302, 56);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new q0(j, j10, fVar, str, aVar, i4);
        }
    }

    public static final void D(q1 s3, String id2, kg.a onBuy, l0.o oVar, int i4) throws Throwable {
        l0.o oVar2;
        kotlin.jvm.internal.m.f(s3, "s");
        kotlin.jvm.internal.m.f(id2, "id");
        kotlin.jvm.internal.m.f(onBuy, "onBuy");
        oVar.X(372205299);
        if ((((oVar.i(s3) ? 4 : 2) | i4 | (oVar.g(id2) ? 32 : 16) | (oVar.i(onBuy) ? 256 : 128)) & 147) == 146 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            oVar2 = oVar;
            x(0L, t0.f.b(oVar, 2024717039, new r2(2, s3, id2, onBuy)), oVar2, 48, 1);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.x0(s3, id2, onBuy, i4, 5);
        }
    }

    public static final void E(q1 s3, boolean z2, kg.a onBuy, l0.o oVar, int i4) throws Throwable {
        l0.o oVar2;
        kotlin.jvm.internal.m.f(s3, "s");
        kotlin.jvm.internal.m.f(onBuy, "onBuy");
        oVar.X(-1109078905);
        if ((((oVar.i(s3) ? 4 : 2) | i4 | (oVar.h(z2) ? 32 : 16) | (oVar.i(onBuy) ? 256 : 128)) & 147) == 146 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            oVar2 = oVar;
            x(of.k.A, t0.f.b(oVar, -1420822517, new z0(z2, s3, onBuy, 2)), oVar2, 54, 0);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new a1(s3, z2, onBuy, i4, 2);
        }
    }

    public static final String F(n nVar, Integer num) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(nVar.f21040a);
        if (num != null && num.intValue() > 0) {
            int iIntValue = num.intValue();
            Locale locale = Locale.getDefault(Locale.Category.FORMAT);
            kotlin.jvm.internal.m.e(locale, "getDefault(...)");
            sb2.append(" · ".concat(r1.e(iIntValue, locale)));
        }
        return sb2.toString();
    }

    public static final d3 G(o3 sub, List plans) {
        String str;
        kotlin.jvm.internal.m.f(sub, "sub");
        kotlin.jvm.internal.m.f(plans, "plans");
        Object obj = null;
        if (sub.f30871a != c3.f30564b || sub.f30872b == null || kotlin.jvm.internal.m.a(sub.f30873c, Boolean.FALSE) || (str = sub.f30877g) == null) {
            return null;
        }
        for (Object obj2 : plans) {
            d3 d3Var = (d3) obj2;
            String str2 = d3Var.f30583a;
            String str3 = d3Var.f30583a;
            if (!kotlin.jvm.internal.m.a(str2, str) && (kotlin.jvm.internal.m.a(str3, "P1M") || kotlin.jvm.internal.m.a(str3, "P1Y"))) {
                obj = obj2;
                break;
            }
        }
        return (d3) obj;
    }

    public static final n H(d3 plan, LocalDate localDate, boolean z2) {
        String strB;
        String strB2;
        kotlin.jvm.internal.m.f(plan, "plan");
        int i4 = plan.f30586d;
        String str = plan.f30584b;
        String strC = r1.c(plan.b() ? qf.c.b(new Object[]{str}, R.string.t_740e9e7c3f, "%1$s / year") : qf.c.b(new Object[]{str}, R.string.t_eda8a02479, "%1$s / month"));
        if (i4 <= 0) {
            return new n(strC, plan.b() ? qf.c.b(new Object[]{str}, R.string.trial_terms_plain_year, "Renews automatically every year at %1$s until you cancel. Cancel any time in Google Play › Payments & subscriptions › Subscriptions.") : qf.c.b(new Object[]{str}, R.string.trial_terms_plain_month, "Renews automatically every month at %1$s until you cancel. Cancel any time in Google Play › Payments & subscriptions › Subscriptions."));
        }
        LocalDate localDatePlusDays = localDate.plusDays(i4);
        LocalDate localDateMinusDays = localDatePlusDays.minusDays(1L);
        if (z2) {
            String strB3 = qf.c.b(new Object[]{Integer.valueOf(i4), strC}, R.string.trial_headline, "%1$s days free, then %2$s");
            if (plan.b()) {
                String strA = r1.a(localDatePlusDays);
                kotlin.jvm.internal.m.c(localDateMinusDays);
                strB2 = qf.c.b(new Object[]{strA, str, r1.a(localDateMinusDays)}, R.string.p109b_terms_trial_year, "Free trial ends on %1$s, then %2$s every year. Renews automatically; cancel by %3$s in Google Play › Subscriptions so you are not charged.");
            } else {
                String strA2 = r1.a(localDatePlusDays);
                kotlin.jvm.internal.m.c(localDateMinusDays);
                strB2 = qf.c.b(new Object[]{strA2, str, r1.a(localDateMinusDays)}, R.string.p109b_terms_trial_month, "Free trial ends on %1$s, then %2$s every month. Renews automatically; cancel by %3$s in Google Play › Subscriptions so you are not charged.");
            }
            return new n(strB3, strB2);
        }
        String strB4 = qf.c.b(new Object[]{Integer.valueOf(i4), strC}, R.string.trial_headline, "%1$s days free, then %2$s");
        if (plan.b()) {
            String strA3 = r1.a(localDatePlusDays);
            kotlin.jvm.internal.m.c(localDateMinusDays);
            strB = qf.c.b(new Object[]{strA3, str, r1.a(localDateMinusDays)}, R.string.trial_terms_year, "Free trial ends on %1$s. From then you pay %2$s every year; the subscription renews automatically. To avoid being charged, cancel by %3$s in Google Play › Payments & subscriptions › Subscriptions.");
        } else {
            String strA4 = r1.a(localDatePlusDays);
            kotlin.jvm.internal.m.c(localDateMinusDays);
            strB = qf.c.b(new Object[]{strA4, str, r1.a(localDateMinusDays)}, R.string.trial_terms_month, "Free trial ends on %1$s. From then you pay %2$s every month; the subscription renews automatically. To avoid being charged, cancel by %3$s in Google Play › Payments & subscriptions › Subscriptions.");
        }
        return new n(strB4, strB);
    }

    public static final boolean I(o3 sub, boolean z2) {
        kotlin.jvm.internal.m.f(sub, "sub");
        c3 c3Var = sub.f30871a;
        if (f21075b.contains(c3Var) || c3Var == c3.f30568f || c3Var == c3.f30567e || kotlin.jvm.internal.m.a(sub.f30874d, Boolean.TRUE)) {
            return true;
        }
        return z2 && sub.f30872b != null;
    }

    public static final String J() {
        return qf.c.b(new Object[]{20}, R.string.players_benefit_20, "Up to %1$s players (depending on phone performance)");
    }

    public static final String K(int i4) {
        Object objI;
        if (i4 > 0) {
            return qf.c.b(new Object[]{Integer.valueOf(i4)}, R.string.p109b_try_trial, "Try Premium: %1$d days free");
        }
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.win_premium);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            String str = (String) objI;
            if (str != null) {
                return str;
            }
        }
        return "Premium without ads";
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005d  */
    public static final int L(l0.o oVar) throws Throwable {
        Object obj;
        oVar.W(1374600034);
        oVar.W(1890788296);
        androidx.lifecycle.h1 h1VarA = m4.b.a(oVar);
        if (h1VarA == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        androidx.lifecycle.c1 c1VarH = cf.e1.h(h1VarA, oVar);
        oVar.W(1729797275);
        androidx.lifecycle.z0 z0VarA = a5.A(z1.class, h1VarA, null, c1VarH, h1VarA instanceof androidx.lifecycle.j ? ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras() : l4.a.f26537b, oVar);
        oVar.s(false);
        oVar.s(false);
        z1 z1Var = (z1) z0VarA;
        l0.t0 t0VarY = l0.p.y(z1Var.f21226f, oVar);
        oVar.W(-1633490746);
        boolean zG = oVar.g(t0VarY) | oVar.i(z1Var);
        Object objM = oVar.M();
        Integer num = null;
        boolean z2 = false;
        if (zG) {
            Object wVar = new af.w((Object) z1Var, (Object) t0VarY, (ag.c) (z2 ? 1 : 0), 12);
            oVar.i0(wVar);
            obj = wVar;
        } else {
            obj = objM;
            if (objM == l0.k.f26310a) {
                Object wVar2 = new af.w((Object) z1Var, (Object) t0VarY, (ag.c) (z2 ? 1 : 0), 12);
                oVar.i0(wVar2);
                obj = wVar2;
            }
        }
        oVar.s(false);
        l0.p.h(vf.r.f34459a, (kg.e) obj, oVar);
        Iterator it = ((q1) t0VarY.getValue()).f21092e.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((d3) it.next()).f30586d);
            loop0: while (true) {
                num = numValueOf;
                do {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    numValueOf = Integer.valueOf(((d3) it.next()).f30586d);
                } while (num.compareTo(numValueOf) >= 0);
            }
        }
        int iIntValue = num != null ? num.intValue() : 0;
        oVar.s(false);
        return iIntValue;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    public static final long M(String message) {
        String str;
        Object objI;
        kotlin.jvm.internal.m.f(message, "message");
        if (message.equals(qf.c.f(R.string.t_b9030deed3, "Purchase added to your account.")) || message.equals(qf.c.f(R.string.gift_ready_message, "Gift ready. Send the code to your friend.")) || message.equals(qf.c.f(R.string.shop_address_saved, "Address saved. It will be used the next time you play over the internet.")) || message.equals(qf.c.f(R.string.shop_address_removed, "Custom address removed."))) {
            return of.k.f28729f;
        }
        Set set = k.f21006a;
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.c109s_pass_starts);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            str = (String) objI;
            if (str == null) {
                str = "Purchase added. Your Premium days start on %1$s.";
            }
        } else {
            str = "Purchase added. Your Premium days start on %1$s.";
        }
        boolean zEquals = false;
        int iQ0 = sg.k.q0(str, "%1$s", 0, false, 6);
        if (iQ0 < 0) {
            zEquals = message.equals(str);
        } else {
            String strSubstring = str.substring(0, iQ0);
            kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
            String strSubstring2 = str.substring(iQ0 + 4);
            kotlin.jvm.internal.m.e(strSubstring2, "substring(...)");
            if (strSubstring.length() > 0 || strSubstring2.length() > 0) {
                if (message.length() >= strSubstring2.length() + strSubstring.length() && sg.r.Y(message, strSubstring, false) && sg.r.P(message, strSubstring2, false)) {
                    zEquals = true;
                }
            }
        }
        if (zEquals) {
            return of.k.f28729f;
        }
        if (message.equals(qf.c.f(R.string.pay_cancelled, "Purchase cancelled")) || message.equals(qf.c.f(R.string.t_322db4bc7d, "Sign in in Profile to shop."))) {
            return of.k.f28743u;
        }
        return (message.equals(qf.c.f(R.string.pay_pending, "Payment pending. Your purchase will be added after confirmation.")) || message.equals(q2.d()) || message.equals(qf.c.f(R.string.t_b9b20dd9a8, "Purchase verification pending. Tap Refresh to retry safely."))) ? of.k.f28737o : of.k.f28748z;
    }

    public static final void a(q1 q1Var, kg.c cVar, l0.o oVar, int i4) throws Throwable {
        l0.o oVar2;
        oVar.X(1509017391);
        if ((((oVar.i(q1Var) ? 4 : 2) | i4 | (oVar.i(cVar) ? 32 : 16)) & 19) == 18 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            Object[] objArr = {q1Var.j};
            oVar.W(5004770);
            boolean zI = oVar.i(q1Var);
            Object objM = oVar.M();
            if (zI || objM == l0.k.f26310a) {
                objM = new af.y(q1Var, 24);
                oVar.i0(objM);
            }
            oVar.s(false);
            oVar2 = oVar;
            x(of.k.A, t0.f.b(oVar, -141371605, new r2(1, (Object) q1Var, (Object) cVar, (l0.t0) we.c.k(objArr, null, (kg.a) objM, oVar, 6))), oVar2, 54, 0);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new c(q1Var, cVar, i4, 1);
        }
    }

    public static final void b(d3 d3Var, Integer num, boolean z2, kg.a aVar, l0.o oVar, int i4) throws Throwable {
        boolean z8;
        boolean z10;
        l0.o oVar2 = oVar;
        oVar2.X(1871574216);
        int i10 = i4 | (oVar2.g(d3Var) ? 4 : 2) | (oVar2.g(num) ? 32 : 16) | (oVar2.h(z2) ? 256 : 128) | (oVar2.i(aVar) ? 2048 : 1024);
        if ((i10 & 1171) == 1170 && oVar2.E()) {
            oVar2.Q();
        } else {
            Object[] objArr = {d3Var.f30583a};
            oVar2.W(1849434622);
            Object objM = oVar2.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (objM == o0Var) {
                objM = new com.unity3d.services.core.di.k(8);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            l0.t0 t0Var = (l0.t0) we.c.k(objArr, null, (kg.a) objM, oVar2, 6);
            LocalDate localDateNow = LocalDate.now();
            kotlin.jvm.internal.m.e(localDateNow, "now(...)");
            n nVarH = H(d3Var, localDateNow, true);
            x.d dVar = x.i.f35174a;
            q1.h0 h0VarA = x.s.a(x8.b.e(4, oVar2, -483455358), x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(x0.l.f35300a);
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
            x.u0 u0VarA = androidx.compose.foundation.layout.a.a(2, 6);
            x0.o oVarI = androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.c.f1153a, 48, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
            oVar2.W(5004770);
            boolean zG = oVar2.g(t0Var);
            Object objM2 = oVar2.M();
            if (zG || objM2 == o0Var) {
                objM2 = new af.i0(t0Var, 22);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            of.f0.o((kg.a) objM2, oVarI, false, null, null, u0VarA, null, t0.f.b(oVar2, 991515637, new r2(3, (Object) nVarH, (Object) num, (Object) t0Var)), oVar2, 817889328, 380);
            if (((Boolean) t0Var.getValue()).booleanValue()) {
                oVar2.W(-1683588384);
                oVar2 = oVar2;
                g(d3Var, false, z2, true, aVar, oVar2, ((i10 << 3) & 57344) | (i10 & 14) | 3120 | (i10 & 896));
                z8 = true;
                a7.b(nVarH.f21041b, null, d1.u.c(0.82f, d1.u.f19345c), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                z10 = false;
                oVar2.s(false);
            } else {
                z8 = true;
                oVar2 = oVar2;
                z10 = false;
                oVar2.W(-1683419248);
                oVar2.s(false);
            }
            l.c.w(oVar2, z10, z8, z10, z10);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new o2(d3Var, num, z2, aVar, i4);
        }
    }

    public static final void c(final kg.a aVar, final long j, l0.o oVar, final int i4) throws Throwable {
        int i10;
        oVar.X(-154896012);
        if ((i4 & 6) == 0) {
            i10 = (oVar.i(aVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar.f(j) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            of.f0.o(aVar, androidx.compose.foundation.layout.c.i(x0.l.f35300a, 48, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), false, null, null, androidx.compose.foundation.layout.a.a(2, 6), null, t0.f.b(oVar, 872803185, new kg.f() { // from class: ef.v0
                /* JADX WARN: Code duplicated, block: B:20:0x0044  */
                @Override // kg.f
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    String str;
                    Object objI;
                    long j10 = j;
                    x.b1 TextButton = (x.b1) obj;
                    l0.o oVar2 = (l0.o) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
                    if ((iIntValue & 17) == 16 && oVar2.E()) {
                        oVar2.Q();
                    } else {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI = context.getString(R.string.b109_manage);
                            } catch (Throwable th2) {
                                objI = n5.i(th2);
                            }
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            str = (String) objI;
                            if (str == null) {
                                str = "Manage or cancel subscription";
                            }
                        } else {
                            str = "Manage or cancel subscription";
                        }
                        a7.b(str.concat(" ›"), null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24018m, oVar2, 0, 0, 65530);
                    }
                    return vf.r.f34459a;
                }
            }), oVar, (i10 & 14) | 817889328, 380);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: ef.w0
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).intValue();
                    int iX = l0.p.X(i4 | 1);
                    p1.c(aVar, j, (l0.o) obj, iX);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void d(q1 s3, boolean z2, kg.a onBuy, l0.o oVar, int i4) throws Throwable {
        l0.o oVar2;
        kotlin.jvm.internal.m.f(s3, "s");
        kotlin.jvm.internal.m.f(onBuy, "onBuy");
        oVar.X(-1392373353);
        if ((((oVar.i(s3) ? 4 : 2) | i4 | (oVar.h(z2) ? 32 : 16) | (oVar.i(onBuy) ? 256 : 128)) & 147) == 146 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            oVar2 = oVar;
            x(of.k.A, t0.f.b(oVar, 1828476563, new z0(z2, s3, onBuy, 0)), oVar2, 54, 0);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new a1(s3, z2, onBuy, i4, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:120:0x023b  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ca A[EDGE_INSN: B:128:0x01ca->B:101:0x01ca BREAK  A[LOOP:0: B:46:0x00e3->B:100:0x01a9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x006d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:35:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:50:0x0101  */
    /* JADX WARN: Code duplicated, block: B:52:0x0105  */
    /* JADX WARN: Code duplicated, block: B:60:0x0117  */
    /* JADX WARN: Code duplicated, block: B:63:0x011c  */
    /* JADX WARN: Code duplicated, block: B:64:0x011f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0123  */
    /* JADX WARN: Code duplicated, block: B:74:0x0135  */
    /* JADX WARN: Code duplicated, block: B:77:0x013a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0147  */
    /* JADX WARN: Code duplicated, block: B:83:0x0167  */
    /* JADX WARN: Code duplicated, block: B:84:0x0169  */
    /* JADX WARN: Code duplicated, block: B:87:0x0175  */
    /* JADX WARN: Code duplicated, block: B:89:0x0179  */
    /* JADX WARN: Code duplicated, block: B:92:0x019a  */
    /* JADX WARN: Code duplicated, block: B:95:0x019f  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a6  */
    public static final void e(q1 q1Var, List list, kg.c onBuy, boolean z2, l0.o oVar, int i4, int i10) throws Throwable {
        boolean z8;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        s1.i iVar;
        s1.h hVar;
        Iterator it;
        Context context;
        String str;
        boolean z12;
        Object objI;
        String id2;
        Context context2;
        String str2;
        Object objI2;
        String str3;
        boolean z13;
        boolean zG;
        Object objM;
        int i13;
        Context context3;
        Object objI3;
        l0.i1 i1VarW;
        q1 s3 = q1Var;
        l0.o oVar2 = oVar;
        kotlin.jvm.internal.m.f(s3, "s");
        kotlin.jvm.internal.m.f(onBuy, "onBuy");
        oVar2.X(-457157131);
        int i14 = 256;
        int i15 = (oVar2.i(s3) ? 4 : 2) | i4 | (oVar2.i(list) ? 32 : 16) | (oVar2.i(onBuy) ? 256 : 128);
        int i16 = i10 & 8;
        if (i16 == 0) {
            if ((i4 & 3072) == 0) {
                z8 = z2;
                i15 |= oVar2.h(z8) ? 2048 : 1024;
            }
            i11 = i15;
            if ((i11 & 1171) == 1170 || !oVar2.E()) {
                z10 = false;
                if (i16 != 0) {
                    z11 = false;
                } else {
                    z11 = z8;
                }
                x.d dVar = x.i.f35174a;
                x.f fVarE = x8.b.e(6, oVar2, -483455358);
                x0.l lVar = x0.l.f35300a;
                q1.h0 h0VarA = x.s.a(fVarE, x0.b.H, oVar2);
                oVar2.W(-1323940314);
                i12 = oVar2.P;
                l0.e1 e1VarO = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH = q1.v0.h(lVar);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                    l.c.r(i12, oVar2, i12, hVar);
                }
                l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
                oVar2.W(1717026997);
                it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    id2 = (String) it.next();
                    Set set = k.f21006a;
                    kotlin.jvm.internal.m.f(id2, "id");
                    if (id2.equals("premium_month")) {
                        context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI3 = context3.getString(R.string.c109s_days30);
                            } catch (Throwable th2) {
                                objI3 = n5.i(th2);
                            }
                            str2 = (String) (objI3 instanceof vf.h ? null : objI3);
                            if (str2 == null) {
                                str2 = "30 days";
                            }
                        } else {
                            str2 = "30 days";
                        }
                    } else {
                        context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI2 = context2.getString(R.string.c109s_days7);
                            } catch (Throwable th3) {
                                objI2 = n5.i(th3);
                            }
                            str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                            if (str2 == null) {
                                str2 = "7 days";
                            }
                        } else {
                            str2 = "7 days";
                        }
                    }
                    str3 = (String) s3.f21090c.get(id2);
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = str2 + " · " + str3;
                    oVar2.W(-1633490746);
                    if ((i11 & 896) == i14) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    zG = z13 | oVar2.g(id2);
                    objM = oVar2.M();
                    if (zG || objM == l0.k.f26310a) {
                        objM = new d(onBuy, id2, 1);
                        oVar2.i0(objM);
                    }
                    kg.a aVar = (kg.a) objM;
                    oVar2.s(z10);
                    x0.o oVarA = t1.f0.A(androidx.compose.foundation.layout.c.f1153a, "pass_first_".concat(id2));
                    int i17 = i14;
                    of.a aVar2 = of.a.Gold;
                    boolean z14 = (s3.f21093f || s3.f21089b) ? z10 : true;
                    if (z11) {
                        i13 = 48;
                    } else {
                        i13 = 56;
                    }
                    of.l.b(str4, aVar, oVarA, aVar2, null, z14, i13, false, false, oVar2, 3072, CommonGatewayClient.CODE_400);
                    z10 = z10;
                    i11 = i11;
                    i14 = i17;
                    s3 = q1Var;
                }
                boolean z15 = z10;
                oVar2.s(z15);
                context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.c109s_pay_once);
                    } catch (Throwable th4) {
                        objI = n5.i(th4);
                    }
                    str = (String) (objI instanceof vf.h ? null : objI);
                    if (str == null) {
                        str = "Pay once. Does not renew.";
                    }
                } else {
                    str = "Pay once. Does not renew.";
                }
                a7.b(str, null, of.k.A, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24015i, oVar, 196992, 0, 65498);
                oVar2 = oVar;
                l.c.w(oVar2, z15, true, z15, z15);
                z12 = z11;
            } else {
                oVar2.Q();
                z12 = z8;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new r0(q1Var, list, onBuy, z12, i4, i10);
            }
        }
        i15 |= 3072;
        z8 = z2;
        i11 = i15;
        if ((i11 & 1171) == 1170) {
            z10 = false;
            if (i16 != 0) {
                z11 = false;
            } else {
                z11 = z8;
            }
            x.d dVar2 = x.i.f35174a;
            x.f fVarE2 = x8.b.e(6, oVar2, -483455358);
            x0.l lVar2 = x0.l.f35300a;
            q1.h0 h0VarA2 = x.s.a(fVarE2, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            i12 = oVar2.P;
            l0.e1 e1VarO2 = oVar2.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH2 = q1.v0.h(lVar2);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA2, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO2, s1.j.f31846e, oVar2);
            hVar = s1.j.f31848g;
            if (oVar2.O) {
                l.c.r(i12, oVar2, i12, hVar);
            } else {
                l.c.r(i12, oVar2, i12, hVar);
            }
            l.c.s(0, aVarH2, new l0.r1(oVar2), oVar2, 2058660585);
            oVar2.W(1717026997);
            it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                    break;
                }
                id2 = (String) it.next();
                Set set2 = k.f21006a;
                kotlin.jvm.internal.m.f(id2, "id");
                if (id2.equals("premium_month")) {
                    context3 = qf.c.f30553c;
                    if (context3 != null) {
                        objI3 = context3.getString(R.string.c109s_days30);
                        str2 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str2 == null) {
                            str2 = "30 days";
                        }
                    } else {
                        str2 = "30 days";
                    }
                } else {
                    context2 = qf.c.f30553c;
                    if (context2 != null) {
                        objI2 = context2.getString(R.string.c109s_days7);
                        str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str2 == null) {
                            str2 = "7 days";
                        }
                    } else {
                        str2 = "7 days";
                    }
                }
                str3 = (String) s3.f21090c.get(id2);
                if (str3 == null) {
                    str3 = "";
                }
                String str5 = str2 + " · " + str3;
                oVar2.W(-1633490746);
                if ((i11 & 896) == i14) {
                    z13 = true;
                } else {
                    z13 = z10;
                }
                zG = z13 | oVar2.g(id2);
                objM = oVar2.M();
                if (zG) {
                    objM = new d(onBuy, id2, 1);
                    oVar2.i0(objM);
                } else {
                    objM = new d(onBuy, id2, 1);
                    oVar2.i0(objM);
                }
                kg.a aVar3 = (kg.a) objM;
                oVar2.s(z10);
                x0.o oVarA2 = t1.f0.A(androidx.compose.foundation.layout.c.f1153a, "pass_first_".concat(id2));
                int i18 = i14;
                of.a aVar4 = of.a.Gold;
                if (s3.f21093f) {
                }
                if (z11) {
                    i13 = 48;
                } else {
                    i13 = 56;
                }
                of.l.b(str5, aVar3, oVarA2, aVar4, null, z14, i13, false, false, oVar2, 3072, CommonGatewayClient.CODE_400);
                z10 = z10;
                i11 = i11;
                i14 = i18;
                s3 = q1Var;
            }
            boolean z16 = z10;
            oVar2.s(z16);
            context = qf.c.f30553c;
            if (context != null) {
                objI = context.getString(R.string.c109s_pay_once);
                str = (String) (objI instanceof vf.h ? null : objI);
                if (str == null) {
                    str = "Pay once. Does not renew.";
                }
            } else {
                str = "Pay once. Does not renew.";
            }
            a7.b(str, null, of.k.A, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24015i, oVar, 196992, 0, 65498);
            oVar2 = oVar;
            l.c.w(oVar2, z16, true, z16, z16);
            z12 = z11;
        } else {
            z10 = false;
            if (i16 != 0) {
                z11 = false;
            } else {
                z11 = z8;
            }
            x.d dVar3 = x.i.f35174a;
            x.f fVarE3 = x8.b.e(6, oVar2, -483455358);
            x0.l lVar3 = x0.l.f35300a;
            q1.h0 h0VarA3 = x.s.a(fVarE3, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            i12 = oVar2.P;
            l0.e1 e1VarO3 = oVar2.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH3 = q1.v0.h(lVar3);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA3, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO3, s1.j.f31846e, oVar2);
            hVar = s1.j.f31848g;
            if (oVar2.O) {
                l.c.r(i12, oVar2, i12, hVar);
            } else {
                l.c.r(i12, oVar2, i12, hVar);
            }
            l.c.s(0, aVarH3, new l0.r1(oVar2), oVar2, 2058660585);
            oVar2.W(1717026997);
            it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                    break;
                }
                id2 = (String) it.next();
                Set set3 = k.f21006a;
                kotlin.jvm.internal.m.f(id2, "id");
                if (id2.equals("premium_month")) {
                    context3 = qf.c.f30553c;
                    if (context3 != null) {
                        objI3 = context3.getString(R.string.c109s_days30);
                        str2 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str2 == null) {
                            str2 = "30 days";
                        }
                    } else {
                        str2 = "30 days";
                    }
                } else {
                    context2 = qf.c.f30553c;
                    if (context2 != null) {
                        objI2 = context2.getString(R.string.c109s_days7);
                        str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str2 == null) {
                            str2 = "7 days";
                        }
                    } else {
                        str2 = "7 days";
                    }
                }
                str3 = (String) s3.f21090c.get(id2);
                if (str3 == null) {
                    str3 = "";
                }
                String str6 = str2 + " · " + str3;
                oVar2.W(-1633490746);
                if ((i11 & 896) == i14) {
                    z13 = true;
                } else {
                    z13 = z10;
                }
                zG = z13 | oVar2.g(id2);
                objM = oVar2.M();
                if (zG) {
                    objM = new d(onBuy, id2, 1);
                    oVar2.i0(objM);
                } else {
                    objM = new d(onBuy, id2, 1);
                    oVar2.i0(objM);
                }
                kg.a aVar5 = (kg.a) objM;
                oVar2.s(z10);
                x0.o oVarA3 = t1.f0.A(androidx.compose.foundation.layout.c.f1153a, "pass_first_".concat(id2));
                int i19 = i14;
                of.a aVar6 = of.a.Gold;
                if (s3.f21093f) {
                }
                if (z11) {
                    i13 = 48;
                } else {
                    i13 = 56;
                }
                of.l.b(str6, aVar5, oVarA3, aVar6, null, z14, i13, false, false, oVar2, 3072, CommonGatewayClient.CODE_400);
                z10 = z10;
                i11 = i11;
                i14 = i19;
                s3 = q1Var;
            }
            boolean z17 = z10;
            oVar2.s(z17);
            context = qf.c.f30553c;
            if (context != null) {
                objI = context.getString(R.string.c109s_pay_once);
                str = (String) (objI instanceof vf.h ? null : objI);
                if (str == null) {
                    str = "Pay once. Does not renew.";
                }
            } else {
                str = "Pay once. Does not renew.";
            }
            a7.b(str, null, of.k.A, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24015i, oVar, 196992, 0, 65498);
            oVar2 = oVar;
            l.c.w(oVar2, z17, true, z17, z17);
            z12 = z11;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new r0(q1Var, list, onBuy, z12, i4, i10);
        }
    }

    public static final void f(String str, l0.o oVar, int i4) throws Throwable {
        oVar.X(-1860551112);
        if ((((oVar.g(str) ? 4 : 2) | i4) & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            d1.m0 m0VarA = of.h0.a(6);
            long j = of.k.A;
            k6.a(null, m0VarA, d1.u.c(0.16f, j), 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, d1.u.c(0.5f, j)), t0.f.b(oVar, -822613933, new af.g0(str, 8)), oVar, 14156160, 57);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.g0(str, i4, 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    public static final void g(final d3 d3Var, final boolean z2, final boolean z8, final boolean z10, final kg.a aVar, l0.o oVar, final int i4) throws Throwable {
        int i10;
        kg.a aVar2;
        String strB;
        Object objI;
        oVar.X(-124145780);
        if ((i4 & 6) == 0) {
            i10 = (oVar.g(d3Var) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar.h(z2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar.h(z8) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i10 |= oVar.h(z10) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            aVar2 = aVar;
            i10 |= oVar.i(aVar2) ? 16384 : 8192;
        } else {
            aVar2 = aVar;
        }
        int i11 = i10;
        if ((i11 & 9363) == 9362 && oVar.E()) {
            oVar.Q();
        } else {
            int i12 = d3Var.f30586d;
            if (i12 > 0) {
                strB = qf.c.b(new Object[]{Integer.valueOf(i12)}, R.string.trial_button, "Start %1$s-day free trial");
            } else {
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.trial_subscribe);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    strB = (String) objI;
                    if (strB == null) {
                        strB = "Subscribe";
                    }
                } else {
                    strB = "Subscribe";
                }
            }
            if (z2) {
                oVar.W(955001504);
                of.l.b(strB, aVar2, androidx.compose.foundation.layout.c.f1153a, of.a.Gold, null, z8, z10 ? 48 : 56, false, false, oVar, ((i11 >> 9) & 112) | 3456 | ((i11 << 9) & 458752), CommonGatewayClient.CODE_400);
                oVar.s(false);
            } else {
                oVar.W(-459593502);
                x0.o oVarI = androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.c.f1153a, 48, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                long j = of.k.A;
                of.f0.j(aVar, oVarI, z8, of.h0.a(14), j0.n0.e(0L, j, oVar, 13), pj.b(1, d1.u.c(0.6f, j)), null, null, t0.f.b(oVar, 1234469814, new k0(strB, 1)), oVar, (14 & (i11 >> 12)) | 806879280 | (i11 & 896), 416);
                oVar.s(false);
            }
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: ef.h1
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    p1.g(d3Var, z2, z8, z10, aVar, (l0.o) obj, l0.p.X(i4 | 1));
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void h(final o3 o3Var, final List list, final boolean z2, final kg.c cVar, l0.o oVar, final int i4) throws Throwable {
        int i10;
        String str;
        int i11;
        String str2;
        kg.c cVar2;
        l0.i1 i1VarW;
        kg.e eVar;
        oVar.X(1235372283);
        int i12 = i4 | (oVar.g(o3Var) ? 4 : 2) | (oVar.i(list) ? 32 : 16) | (oVar.h(z2) ? 256 : 128) | (oVar.i(cVar) ? 2048 : 1024);
        if ((i12 & 1171) != 1170 || !oVar.E()) {
            d3 d3VarG = G(o3Var, list);
            if (d3VarG == null) {
                i1VarW = oVar.w();
                if (i1VarW == null) {
                    return;
                }
                final int i13 = 0;
                eVar = new kg.e(o3Var, list, z2, cVar, i4, i13) { // from class: ef.u0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f21148a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ o3 f21149b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ List f21150c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ boolean f21151d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ kg.c f21152e;

                    {
                        this.f21148a = i13;
                    }

                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        switch (this.f21148a) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iX = l0.p.X(1);
                                p1.h(this.f21149b, this.f21150c, this.f21151d, this.f21152e, (l0.o) obj, iX);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iX2 = l0.p.X(1);
                                p1.h(this.f21149b, this.f21150c, this.f21151d, this.f21152e, (l0.o) obj, iX2);
                                break;
                        }
                        return vf.r.f34459a;
                    }
                };
            } else {
                if (kotlin.jvm.internal.m.a(o3Var.f30877g, "P1Y")) {
                    i10 = R.string.shop2_yearly;
                    str = "Yearly";
                } else {
                    i10 = R.string.shop2_monthly;
                    str = "Monthly";
                }
                String strB = qf.c.b(new Object[]{qf.c.f(i10, str)}, R.string.p112_plan_current, "Your plan: %1$s");
                long j = of.k.f28742t;
                l0.g1 g1Var = d7.f24060a;
                a7.b(strB, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(g1Var)).f24015i, oVar, 384, 0, 65530);
                a7.b(qf.c.b(new Object[]{d3VarG.f30584b}, R.string.p112_switch_note, "Your current plan, including any free days, keeps running until its next billing date. From then on the new plan is charged (%1$s). It replaces your plan, so you never pay twice."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(g1Var)).f24017l, oVar, 384, 0, 65530);
                if (d3VarG.b()) {
                    i11 = R.string.p112_switch_yearly;
                    str2 = "Switch to yearly";
                } else {
                    i11 = R.string.p112_switch_monthly;
                    str2 = "Switch to monthly";
                }
                String strF = qf.c.f(i11, str2);
                oVar.W(-1633490746);
                boolean zG = ((i12 & 7168) == 2048) | oVar.g(d3VarG);
                Object objM = oVar.M();
                if (zG || objM == l0.k.f26310a) {
                    cVar2 = cVar;
                    objM = new p0(cVar2, d3VarG, 2);
                    oVar.i0(objM);
                } else {
                    cVar2 = cVar;
                }
                oVar.s(false);
                of.l.b(strF, (kg.a) objM, t1.f0.A(androidx.compose.foundation.layout.c.f1153a, "plan_switch"), of.a.Stone, null, !z2, 48, false, false, oVar, 1576320, CommonGatewayClient.CODE_400);
            }
            i1VarW.f26296d = eVar;
        }
        oVar.Q();
        cVar2 = cVar;
        i1VarW = oVar.w();
        if (i1VarW != null) {
            final int i14 = 1;
            final kg.c cVar3 = cVar2;
            eVar = new kg.e(o3Var, list, z2, cVar3, i4, i14) { // from class: ef.u0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f21148a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ o3 f21149b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ List f21150c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f21151d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ kg.c f21152e;

                {
                    this.f21148a = i14;
                }

                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    switch (this.f21148a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iX = l0.p.X(1);
                            p1.h(this.f21149b, this.f21150c, this.f21151d, this.f21152e, (l0.o) obj, iX);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iX2 = l0.p.X(1);
                            p1.h(this.f21149b, this.f21150c, this.f21151d, this.f21152e, (l0.o) obj, iX2);
                            break;
                    }
                    return vf.r.f34459a;
                }
            };
            i1VarW.f26296d = eVar;
        }
    }

    public static final void i(d3 d3Var, boolean z2, int i4, x0.o oVar, kg.a aVar, l0.o oVar2, int i10) throws Throwable {
        oVar2.X(-1508596782);
        int i11 = i10 | (oVar2.g(d3Var) ? 4 : 2) | (oVar2.h(z2) ? 32 : 16) | (oVar2.e(i4) ? 256 : 128) | (oVar2.g(oVar) ? 2048 : 1024) | (oVar2.i(aVar) ? 16384 : 8192);
        if ((i11 & 9363) == 9362 && oVar2.E()) {
            oVar2.Q();
        } else {
            d1.m0 m0VarA = of.h0.a(14);
            long j = z2 ? of.k.D : of.k.f28724a;
            u.n nVarB = pj.b(z2 ? 2 : 1, z2 ? of.k.A : of.k.f28727d);
            oVar2.W(5004770);
            boolean z8 = (i11 & 112) == 32;
            Object objM = oVar2.M();
            if (z8 || objM == l0.k.f26310a) {
                objM = new j1(0, z2);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            k6.b(aVar, y1.l.a(oVar, false, (kg.c) objM), false, m0VarA, j, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, nVarB, null, t0.f.b(oVar2, 503937063, new k1(d3Var, z2, i4)), oVar2, (i11 >> 12) & 14, 740);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new l1(d3Var, z2, i4, oVar, aVar, i10);
        }
    }

    public static final void j(int i4, l0.o oVar) {
        l0.o oVar2 = oVar;
        Integer num = 0;
        oVar2.X(594890946);
        if (i4 == 0 && oVar2.E()) {
            oVar2.Q();
        } else {
            x.d dVar = x.i.f35174a;
            float f10 = 12;
            q1.h0 h0VarA = x.s.a(x8.b.e(f10, oVar2, -483455358), x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i10 = oVar2.P;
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
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                l.c.r(i10, oVar2, i10, hVar);
            }
            l.c.v(oVar2, aVarH, oVar2, num, 2058660585);
            j0.t1.h(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, d1.u.c(0.2f, of.k.A), oVar2, 384, 3);
            oVar2.W(-685030782);
            vf.g gVar = new vf.g(cf.f0.n(), qf.c.f(R.string.t_df76b5bc09, "No ads"));
            vf.g gVar2 = new vf.g(v6.a.k(), qf.c.f(R.string.t_996c4bf93d, "Unlimited server time"));
            vf.g gVar3 = new vf.g(pj.p(), qf.c.b(new Object[]{10, 5}, R.string.c109p_benefit_view, "See twice as far: view distance %1$d instead of %2$d"));
            vf.g gVar4 = new vf.g(ea.z.h(), qf.c.f(R.string.shop_row_address, "Own server address"));
            vf.g gVar5 = new vf.g(t5.m(), qf.c.f(R.string.t_ac090aa1d2, "More saved servers"));
            h1.f fVarF = ii.f3998c;
            if (fVarF == null) {
                h1.e eVar = new h1.e("Filled.PriorityHigh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i11 = h1.i0.f23008a;
                long j = d1.u.f19344b;
                d1.o0 o0Var = new d1.o0(j);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new h1.o(12.0f, 19.0f));
                arrayList.add(new h1.w(-2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                arrayList.add(new h1.s(2.0f, 2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true, true, 4.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                arrayList.add(new h1.s(2.0f, 2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true, true, -4.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                h1.e.a(eVar, arrayList, o0Var);
                d1.o0 o0Var2 = new d1.o0(j);
                ArrayList arrayList2 = new ArrayList(32);
                arrayList2.add(new h1.o(10.0f, 3.0f));
                arrayList2.add(new h1.u(4.0f));
                arrayList2.add(new h1.a0(12.0f));
                arrayList2.add(new h1.u(-4.0f));
                fVarF = com.google.android.recaptcha.internal.a.f(arrayList2, h1.k.f23016c, eVar, arrayList2, o0Var2);
                ii.f3998c = fVarF;
            }
            vf.g gVar6 = new vf.g(fVarF, qf.c.f(R.string.t_4c13e80905, "Priority queue"));
            vf.g gVar7 = new vf.g(ii.q(), qf.c.f(R.string.t_c70ed39c13, "Simulation distance up to 8 chunks"));
            vf.g gVar8 = new vf.g(n5.q(), J());
            h1.f fVarB = cf.f0.f3646d;
            if (fVarB == null) {
                h1.e eVar2 = new h1.e("Filled.Message", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i12 = h1.i0.f23008a;
                d1.o0 o0Var3 = new d1.o0(d1.u.f19344b);
                h1.g gVar9 = new h1.g(0);
                gVar9.j(20.0f, 2.0f);
                gVar9.h(4.0f, 2.0f);
                gVar9.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.99f, 0.9f, -1.99f, 2.0f);
                gVar9.h(2.0f, 22.0f);
                gVar9.i(4.0f, -4.0f);
                gVar9.g(14.0f);
                gVar9.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
                gVar9.h(22.0f, 4.0f);
                gVar9.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                gVar9.c();
                gVar9.j(18.0f, 14.0f);
                gVar9.h(6.0f, 14.0f);
                gVar9.o(-2.0f);
                gVar9.g(12.0f);
                gVar9.o(2.0f);
                gVar9.c();
                gVar9.j(18.0f, 11.0f);
                gVar9.h(6.0f, 11.0f);
                gVar9.h(6.0f, 9.0f);
                gVar9.g(12.0f);
                gVar9.o(2.0f);
                gVar9.c();
                gVar9.j(18.0f, 8.0f);
                gVar9.h(6.0f, 8.0f);
                gVar9.h(6.0f, 6.0f);
                gVar9.g(12.0f);
                gVar9.o(2.0f);
                gVar9.c();
                h1.e.a(eVar2, gVar9.f22978a, o0Var3);
                fVarB = eVar2.b();
                cf.f0.f3646d = fVarB;
            }
            vf.g gVar10 = new vf.g(fVarB, qf.c.f(R.string.c109p_benefit_motd, "Colored server message without the McHost line"));
            vf.g gVar11 = new vf.g(th.z(), qf.c.f(R.string.t_f603caf05c, "Custom server icon"));
            vf.g gVar12 = new vf.g(pj.n(), qf.c.f(R.string.t_1b6a507a5a, "Hardcore worlds"));
            h1.f fVarB2 = z7.e0.f36994b;
            if (fVarB2 == null) {
                h1.e eVar3 = new h1.e("Filled.Event", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i13 = h1.i0.f23008a;
                d1.o0 o0Var4 = new d1.o0(d1.u.f19344b);
                h1.g gVar13 = new h1.g(0);
                gVar13.j(17.0f, 12.0f);
                gVar13.g(-5.0f);
                gVar13.o(5.0f);
                gVar13.g(5.0f);
                gVar13.o(-5.0f);
                gVar13.c();
                gVar13.j(16.0f, 1.0f);
                gVar13.o(2.0f);
                gVar13.h(8.0f, 3.0f);
                gVar13.h(8.0f, 1.0f);
                gVar13.h(6.0f, 1.0f);
                gVar13.o(2.0f);
                gVar13.h(5.0f, 3.0f);
                gVar13.e(-1.11f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.99f, 0.9f, -1.99f, 2.0f);
                gVar13.h(3.0f, 19.0f);
                gVar13.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
                gVar13.g(14.0f);
                gVar13.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
                gVar13.h(21.0f, 5.0f);
                gVar13.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                gVar13.g(-1.0f);
                gVar13.h(18.0f, 1.0f);
                gVar13.g(-2.0f);
                gVar13.c();
                gVar13.j(19.0f, 19.0f);
                gVar13.h(5.0f, 19.0f);
                gVar13.h(5.0f, 8.0f);
                gVar13.g(14.0f);
                gVar13.o(11.0f);
                gVar13.c();
                h1.e.a(eVar3, gVar13.f22978a, o0Var4);
                fVarB2 = eVar3.b();
                z7.e0.f36994b = fVarB2;
            }
            vf.g gVar14 = new vf.g(fVarB2, qf.c.f(R.string.pst_benefit_tools, "Planned start and stop, Discord alert, player statistics"));
            vf.g gVar15 = new vf.g(th.x(), qf.c.f(R.string.pst_benefit_drive, "10 Google Drive backups per server"));
            vf.g gVar16 = new vf.g(a5.o(), qf.c.f(R.string.pst_benefit_modes, "Extra game modes"));
            h1.f fVarF2 = pc.f4600d;
            if (fVarF2 == null) {
                h1.e eVar4 = new h1.e("Filled.SupportAgent", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i14 = h1.i0.f23008a;
                long j10 = d1.u.f19344b;
                d1.o0 o0Var5 = new d1.o0(j10);
                h1.g gVarG = com.google.android.recaptcha.internal.a.g(21.0f, 12.22f);
                gVarG.d(21.0f, 6.73f, 16.74f, 3.0f, 12.0f, 3.0f);
                gVarG.e(-4.69f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -9.0f, 3.65f, -9.0f, 9.28f);
                gVarG.d(2.4f, 12.62f, 2.0f, 13.26f, 2.0f, 14.0f);
                gVarG.o(2.0f);
                gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                gVarG.g(1.0f);
                gVarG.o(-6.1f);
                gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
                gVarG.l(7.0f, 3.13f, 7.0f, 7.0f);
                gVarG.n(19.0f);
                gVarG.g(-8.0f);
                gVarG.o(2.0f);
                gVarG.g(8.0f);
                gVarG.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
                gVarG.o(-1.22f);
                gVarG.e(0.59f, -0.31f, 1.0f, -0.92f, 1.0f, -1.64f);
                gVarG.o(-2.3f);
                gVarG.d(22.0f, 13.14f, 21.59f, 12.53f, 21.0f, 12.22f);
                gVarG.c();
                h1.e.a(eVar4, gVarG.f22978a, o0Var5);
                d1.o0 o0Var6 = new d1.o0(j10);
                ArrayList arrayList3 = new ArrayList(32);
                arrayList3.add(new h1.o(9.0f, 13.0f));
                arrayList3.add(new h1.w(-1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                arrayList3.add(new h1.s(1.0f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true, true, 2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                arrayList3.add(new h1.s(1.0f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true, true, -2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                h1.e.a(eVar4, arrayList3, o0Var6);
                d1.o0 o0Var7 = new d1.o0(j10);
                ArrayList arrayList4 = new ArrayList(32);
                arrayList4.add(new h1.o(15.0f, 13.0f));
                arrayList4.add(new h1.w(-1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                arrayList4.add(new h1.s(1.0f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true, true, 2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                arrayList4.add(new h1.s(1.0f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true, true, -2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                h1.e.a(eVar4, arrayList4, o0Var7);
                d1.o0 o0Var8 = new d1.o0(j10);
                ArrayList arrayList5 = new ArrayList(32);
                arrayList5.add(new h1.o(18.0f, 11.03f));
                arrayList5.add(new h1.l(17.52f, 8.18f, 15.04f, 6.0f, 12.05f, 6.0f));
                arrayList5.add(new h1.t(-3.03f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -6.29f, 2.51f, -6.03f, 6.45f));
                arrayList5.add(new h1.t(2.47f, -1.01f, 4.33f, -3.21f, 4.86f, -5.89f));
                arrayList5.add(new h1.l(12.19f, 9.19f, 14.88f, 11.0f, 18.0f, 11.03f));
                fVarF2 = com.google.android.recaptcha.internal.a.f(arrayList5, h1.k.f23016c, eVar4, arrayList5, o0Var8);
                pc.f4600d = fVarF2;
            }
            for (vf.g gVar17 : th.F(gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar10, gVar11, gVar12, gVar14, gVar15, gVar16, new vf.g(fVarF2, qf.c.f(R.string.pst_benefit_support, "Priority support")))) {
                h1.f fVar = (h1.f) gVar17.f34445a;
                String str = (String) gVar17.f34446b;
                x0.f fVar2 = x0.b.F;
                x.d dVar2 = x.i.f35174a;
                x.f fVar3 = new x.f(f10);
                oVar2.W(693286680);
                q1.h0 h0VarA2 = x.a1.a(fVar3, fVar2, oVar2);
                oVar2.W(-1323940314);
                int i15 = oVar2.P;
                l0.e1 e1VarO2 = oVar2.o();
                s1.k.f31854y.getClass();
                s1.i iVar2 = s1.j.f31843b;
                t0.a aVarH2 = q1.v0.h(lVar);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar2);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA2, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO2, s1.j.f31846e, oVar2);
                s1.h hVar2 = s1.j.f31848g;
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i15))) {
                    l.c.r(i15, oVar2, i15, hVar2);
                }
                l.c.v(oVar2, aVarH2, oVar2, num, 2058660585);
                of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 20), of.k.A, oVar, 3504, 0);
                a7.b(str, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24016k, oVar, 384, 0, 65530);
                oVar2 = oVar;
                l.c.w(oVar2, false, true, false, false);
                f10 = f10;
                num = num;
            }
            l.c.w(oVar2, false, false, true, false);
            oVar2.s(false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new bf.b(i4, 16);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0106  */
    /* JADX WARN: Code duplicated, block: B:53:0x017c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0323  */
    public static final void k(int i4, l0.o oVar) {
        String str;
        String str2;
        String str3;
        Object objI;
        Object objI2;
        Object objI3;
        l0.o oVar2 = oVar;
        x0.l lVar = x0.l.f35300a;
        x.f0 f0Var = x.f0.f35158c;
        oVar2.X(-43749105);
        if (i4 == 0 && oVar2.E()) {
            oVar2.Q();
        } else {
            x.d dVar = x.i.f35174a;
            q1.h0 h0VarA = x.s.a(x8.b.e(6, oVar2, -483455358), x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i10 = oVar2.P;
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
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarA, hVar, oVar2);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar2);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                l.c.r(i10, oVar2, i10, hVar3);
            }
            l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
            long j = of.k.A;
            j0.t1.h(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, d1.u.c(0.2f, j), oVar2, 384, 3);
            oVar2.W(693286680);
            q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, x0.b.E, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
            l0.e1 e1VarO2 = oVar2.o();
            t0.a aVarH2 = q1.v0.h(lVar);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA2, hVar, oVar2);
            l0.p.V(e1VarO2, hVar2, oVar2);
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar3);
            }
            l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
            we.c.c(oVar2, f0Var.b(1.6f, true));
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI3 = context.getString(R.string.shop_compare_free);
                } catch (Throwable th2) {
                    objI3 = n5.i(th2);
                }
                if (objI3 instanceof vf.h) {
                    objI3 = null;
                }
                str = (String) objI3;
                if (str == null) {
                    str = "Free";
                }
            } else {
                str = "Free";
            }
            Integer num = 0;
            a7.b(str, f0Var.b(1.0f, true), of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24018m, oVar, 384, 0, 65528);
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI2 = context2.getString(R.string.shop_compare_premium);
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                if (objI2 instanceof vf.h) {
                    objI2 = null;
                }
                str2 = (String) objI2;
                if (str2 == null) {
                    str2 = "Premium";
                }
            } else {
                str2 = "Premium";
            }
            x.f0 f0Var2 = f0Var;
            a7.b(str2, f0Var.b(1.0f, true), j, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24018m, oVar, 196992, 0, 65496);
            l0.o oVar3 = oVar;
            boolean z2 = false;
            l.c.w(oVar3, false, true, false, false);
            oVar3.W(409536829);
            for (vf.l lVar2 : f21074a) {
                vf.g gVar = (vf.g) lVar2.f34455a;
                vf.g gVar2 = (vf.g) lVar2.f34456b;
                vf.g gVar3 = (vf.g) lVar2.f34457c;
                x0.f fVar = x0.b.F;
                oVar3.W(693286680);
                q1.h0 h0VarA3 = x.a1.a(x.i.f35174a, fVar, oVar3);
                oVar3.W(-1323940314);
                int i12 = oVar3.P;
                l0.e1 e1VarO3 = oVar3.o();
                s1.k.f31854y.getClass();
                s1.i iVar2 = s1.j.f31843b;
                t0.a aVarH3 = q1.v0.h(lVar);
                oVar3.Z();
                if (oVar3.O) {
                    oVar3.n(iVar2);
                } else {
                    oVar3.l0();
                }
                l0.p.V(h0VarA3, s1.j.f31847f, oVar3);
                l0.p.V(e1VarO3, s1.j.f31846e, oVar3);
                s1.h hVar4 = s1.j.f31848g;
                if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i12))) {
                    l.c.r(i12, oVar3, i12, hVar4);
                }
                Integer num2 = num;
                l.c.v(oVar3, aVarH3, oVar3, num2, 2058660585);
                String strL = l(gVar);
                x0.o oVarB = f0Var2.b(1.6f, true);
                long j10 = d1.u.f19345c;
                i2 i2Var = d7.f24060a;
                num = num2;
                x.f0 f0Var3 = f0Var2;
                a7.b(strL, oVarB, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(i2Var)).f24017l, oVar, 384, 0, 65528);
                a7.b(l(gVar2), f0Var3.b(1.0f, true), of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24017l, oVar, 384, 0, 65528);
                f0Var2 = f0Var3;
                a7.b(l(gVar3), f0Var3.b(1.0f, true), of.k.A, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24017l, oVar, 196992, 0, 65496);
                oVar3 = oVar;
                z2 = false;
                l.c.w(oVar3, false, true, false, false);
            }
            oVar3.s(z2);
            Context context3 = qf.c.f30553c;
            if (context3 != null) {
                try {
                    objI = context3.getString(R.string.shop_players_note_weak);
                } catch (Throwable th4) {
                    objI = n5.i(th4);
                }
                str3 = (String) (objI instanceof vf.h ? null : objI);
                if (str3 == null) {
                    str3 = "How many players run smoothly depends on your phone's performance. On a weaker phone, games with more players can be slower.";
                }
            } else {
                str3 = "How many players run smoothly depends on your phone's performance. On a weaker phone, games with more players can be slower.";
            }
            a7.b(str3, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24020o, oVar, 384, 0, 65530);
            oVar2 = oVar;
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new bf.b(i4, 15);
        }
    }

    public static final String l(vf.g gVar) {
        Object objI;
        int iIntValue = ((Number) gVar.f34445a).intValue();
        if (iIntValue == -1) {
            return qf.c.b(new Object[]{20}, R.string.players_upto_cell, "up to %1$s");
        }
        if (iIntValue == 0) {
            return (String) gVar.f34446b;
        }
        int iIntValue2 = ((Number) gVar.f34445a).intValue();
        String fallback = (String) gVar.f34446b;
        kotlin.jvm.internal.m.f(fallback, "fallback");
        Context context = qf.c.f30553c;
        if (context == null) {
            return fallback;
        }
        try {
            objI = context.getString(iIntValue2);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        String str = (String) objI;
        return str == null ? fallback : str;
    }

    public static final void m(int i4, l0.o oVar) {
        boolean z2 = false;
        Integer num = 0;
        oVar.X(730144965);
        if (i4 == 0 && oVar.E()) {
            oVar.Q();
        } else {
            List listF = th.F(new vf.g(cf.f0.n(), qf.c.f(R.string.t_df76b5bc09, "No ads")), new vf.g(v6.a.k(), qf.c.f(R.string.t_996c4bf93d, "Unlimited server time")), new vf.g(pj.p(), qf.c.b(new Object[]{10, 5}, R.string.c109p_tile_view, "View distance up to %1$d (free: %2$d)")), new vf.g(n5.q(), J()), new vf.g(ea.z.h(), qf.c.f(R.string.shop_row_address, "Own server address")), new vf.g(t5.m(), qf.c.f(R.string.t_ac090aa1d2, "More saved servers")));
            x.d dVar = x.i.f35174a;
            float f10 = 8;
            q1.h0 h0VarA = x.s.a(x8.b.e(f10, oVar, -483455358), x0.b.H, oVar);
            int i10 = -1323940314;
            oVar.W(-1323940314);
            int i11 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(x0.l.f35300a);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar);
            l0.p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar, i11, hVar);
            }
            int i12 = 2058660585;
            l.c.v(oVar, aVarH, oVar, num, 2058660585);
            oVar.W(1092381262);
            ArrayList arrayListT0 = wf.m.T0(listF, 2, 2);
            int size = arrayListT0.size();
            int i13 = 0;
            while (true) {
                boolean z8 = true;
                if (i13 >= size) {
                    boolean z10 = z2;
                    l.c.w(oVar, z10, z10, true, z10);
                    oVar.s(z10);
                    break;
                }
                int i14 = i13 + 1;
                List<vf.g> list = (List) arrayListT0.get(i13);
                x0.o oVarF = androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.c.f1153a);
                x.d dVar2 = x.i.f35174a;
                q1.h0 h0VarA2 = x.a1.a(x8.b.e(f10, oVar, 693286680), x0.b.E, oVar);
                oVar.W(i10);
                int i15 = oVar.P;
                l0.e1 e1VarO2 = oVar.o();
                s1.k.f31854y.getClass();
                s1.i iVar2 = s1.j.f31843b;
                t0.a aVarH2 = q1.v0.h(oVarF);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar2);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA2, s1.j.f31847f, oVar);
                l0.p.V(e1VarO2, s1.j.f31846e, oVar);
                s1.h hVar2 = s1.j.f31848g;
                if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i15))) {
                    l.c.r(i15, oVar, i15, hVar2);
                }
                l.c.v(oVar, aVarH2, oVar, num, i12);
                oVar.W(703073682);
                for (vf.g gVar : list) {
                    h1.f fVar = (h1.f) gVar.f34445a;
                    String str = (String) gVar.f34446b;
                    d1.m0 m0VarA = of.h0.a(12);
                    long jC = d1.u.c(0.28f, d1.u.f19344b);
                    Integer num2 = num;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    float f11 = Float.MAX_VALUE;
                    if (1.0f <= Float.MAX_VALUE) {
                        f11 = 1.0f;
                    }
                    k6.a(androidx.compose.foundation.layout.c.c(new LayoutWeightElement(f11, z8), 1.0f), m0VarA, jC, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar, 768832214, new af.a1(11, fVar, str)), oVar, 12583296, 120);
                    z8 = z8;
                    size = size;
                    num = num2;
                    arrayListT0 = arrayListT0;
                    f10 = f10;
                    i12 = i12;
                    z2 = false;
                }
                ArrayList arrayList = arrayListT0;
                boolean z11 = z2;
                l.c.w(oVar, z11, z11, z8, z11);
                oVar.s(z11);
                z2 = z11;
                i13 = i14;
                i10 = -1323940314;
                num = num;
                arrayListT0 = arrayList;
            }
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new bf.b(i4, 17);
        }
    }

    public static final void n(String addressDomain, l0.o oVar, int i4) throws Throwable {
        l0.o oVar2 = oVar;
        int i10 = 10;
        boolean z2 = false;
        Integer num = 0;
        kotlin.jvm.internal.m.f(addressDomain, "addressDomain");
        oVar2.X(-203362626);
        if (((i4 | (oVar2.g(addressDomain) ? 4 : 2)) & 3) == 2 && oVar2.E()) {
            oVar2.Q();
        } else {
            List<vf.g> listF = th.F(new vf.g(v6.a.k(), qf.c.f(R.string.p109b_benefit_no_limit, "Play over the internet with no ads and no 2-hour limit")), new vf.g(ea.z.h(), qf.c.b(new Object[]{addressDomain}, R.string.p109b_benefit_address, "Your own fixed address for friends: name.%1$s")), new vf.g(pj.p(), qf.c.b(new Object[]{10, 5}, R.string.c109p_benefit_view, "See twice as far: view distance %1$d instead of %2$d")), new vf.g(n5.q(), qf.c.b(new Object[]{20, 10}, R.string.p109b_benefit_players, "Up to %1$d players instead of %2$d (depending on the phone)")));
            x.d dVar = x.i.f35174a;
            q1.h0 h0VarA = x.s.a(x8.b.e(5, oVar2, -483455358), x0.b.H, oVar2);
            int i11 = -1323940314;
            oVar2.W(-1323940314);
            int i12 = oVar2.P;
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
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar2, i12, hVar);
            }
            int i13 = 2058660585;
            l.c.v(oVar2, aVarH, oVar2, num, 2058660585);
            oVar2.W(-803043023);
            for (vf.g gVar : listF) {
                h1.f fVar = (h1.f) gVar.f34445a;
                String str = (String) gVar.f34446b;
                x0.f fVar2 = x0.b.F;
                x.d dVar2 = x.i.f35174a;
                x.f fVar3 = new x.f(i10);
                oVar2.W(693286680);
                q1.h0 h0VarA2 = x.a1.a(fVar3, fVar2, oVar2);
                oVar2.W(i11);
                int i14 = oVar2.P;
                l0.e1 e1VarO2 = oVar2.o();
                s1.k.f31854y.getClass();
                s1.i iVar2 = s1.j.f31843b;
                t0.a aVarH2 = q1.v0.h(lVar);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar2);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA2, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO2, s1.j.f31846e, oVar2);
                s1.h hVar2 = s1.j.f31848g;
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i14))) {
                    l.c.r(i14, oVar2, i14, hVar2);
                }
                l.c.v(oVar2, aVarH2, oVar2, num, i13);
                of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 18), of.k.A, oVar2, 3504, 0);
                a7.b(str, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                oVar2 = oVar;
                l.c.w(oVar2, false, true, false, false);
                z2 = false;
                num = num;
                i13 = i13;
                i11 = i11;
                i10 = i10;
                lVar = lVar;
            }
            boolean z8 = z2;
            l.c.w(oVar2, z8, z8, true, z8);
            oVar2.s(z8);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.g0(addressDomain, i4, 7);
        }
    }

    public static final void o(final d3 d3Var, final Integer num, final boolean z2, final boolean z8, final boolean z10, final kg.a aVar, l0.o oVar, final int i4) throws Throwable {
        int i10;
        boolean z11;
        l0.o oVar2;
        oVar.X(-561570921);
        if ((i4 & 6) == 0) {
            i10 = (oVar.g(d3Var) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar.g(num) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            z11 = z2;
            i10 |= oVar.h(z11) ? 256 : 128;
        } else {
            z11 = z2;
        }
        if ((i4 & 3072) == 0) {
            i10 |= oVar.h(z8) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i10 |= oVar.h(z10) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i10 |= oVar.i(aVar) ? 131072 : 65536;
        }
        if ((74899 & i10) == 74898 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            LocalDate localDateNow = LocalDate.now();
            kotlin.jvm.internal.m.e(localDateNow, "now(...)");
            n nVarH = H(d3Var, localDateNow, true);
            x.d dVar = x.i.f35174a;
            q1.h0 h0VarA = x.s.a(x8.b.e(z10 ? 4 : 6, oVar, -483455358), x0.b.H, oVar);
            oVar.W(-1323940314);
            int i11 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(x0.l.f35300a);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar);
            l0.p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar, i11, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
            String strF = F(nVarH, num);
            long j = of.k.f28742t;
            i2 i2Var = d7.f24060a;
            a7.b(strF, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24015i, oVar, 384, 0, 65530);
            int i12 = i10 & 14;
            int i13 = i10 >> 3;
            g(d3Var, z11, z8, z10, aVar, oVar, (i13 & 57344) | i12 | (i13 & 112) | (i13 & 896) | (i13 & 7168));
            a7.b(nVarH.f21041b, null, d1.u.c(0.82f, d1.u.f19345c), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24017l, oVar, 384, 0, 65530);
            oVar2 = oVar;
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: ef.y0
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    p1.o(d3Var, num, z2, z8, z10, aVar, (l0.o) obj, l0.p.X(i4 | 1));
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x022c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0122  */
    /* JADX WARN: Code duplicated, block: B:76:0x0144  */
    public static final void p(q1 q1Var, kg.c onBuy, boolean z2, l0.o oVar, int i4) throws Throwable {
        Object next;
        Object next2;
        Object obj;
        boolean z8;
        boolean z10;
        Integer numValueOf;
        boolean z11;
        d3 d3Var;
        l0.o oVar2;
        boolean z12;
        int iRound;
        String str;
        Object objI;
        Object objI2;
        l0.o oVar3 = oVar;
        x0.l lVar = x0.l.f35300a;
        l0.o0 o0Var = l0.k.f26310a;
        kotlin.jvm.internal.m.f(onBuy, "onBuy");
        oVar3.X(1331167674);
        int i10 = i4 | (oVar3.i(q1Var) ? 4 : 2) | (oVar3.i(onBuy) ? 32 : 16);
        if ((i10 & 147) == 146 && oVar3.E()) {
            oVar3.Q();
            onBuy = onBuy;
            q1Var = q1Var;
        } else {
            Iterator it = q1Var.f21092e.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((d3) next).b());
            d3 d3Var2 = (d3) next;
            Iterator it2 = q1Var.f21092e.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!((d3) next2).b());
            d3 d3Var3 = (d3) next2;
            Context context = (Context) oVar3.l(t1.n0.f32617b);
            x.d dVar = x.i.f35174a;
            q1.h0 h0VarA = x.s.a(x8.b.e(z2 ? 6 : 10, oVar3, -483455358), x0.b.H, oVar3);
            oVar3.W(-1323940314);
            int i11 = oVar3.P;
            l0.e1 e1VarO = oVar3.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(lVar);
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
            oVar3.W(1837668305);
            if (d3Var2 == null && d3Var3 == null) {
                oVar3.W(1837661577);
                if (q1Var.f21088a) {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI2 = context2.getString(R.string.t_33ce417454);
                        } catch (Throwable th2) {
                            objI2 = n5.i(th2);
                        }
                        str = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str == null) {
                            str = "Loading…";
                        }
                    } else {
                        str = "Loading…";
                    }
                } else {
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI = context3.getString(R.string.trial_prices_unavailable);
                        } catch (Throwable th3) {
                            objI = n5.i(th3);
                        }
                        str = (String) (objI instanceof vf.h ? null : objI);
                        if (str == null) {
                            str = "Google Play prices are not available right now. Tap Refresh to try again.";
                        }
                    } else {
                        str = "Google Play prices are not available right now. Tap Refresh to try again.";
                    }
                }
                a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                oVar3 = oVar;
                oVar3.s(false);
                oVar3.s(false);
                z10 = true;
                z8 = false;
            } else {
                int i12 = 1;
                boolean z13 = false;
                oVar3.W(1838008498);
                oVar3.s(false);
                ArrayList arrayListH = wf.l.H(new d3[]{d3Var2, d3Var3});
                int size = arrayListH.size();
                int i13 = 0;
                do {
                    if (i13 >= size) {
                        obj = null;
                        break;
                    } else {
                        obj = arrayListH.get(i13);
                        i13++;
                    }
                } while (((d3) obj).f30586d <= 0);
                d3 d3Var4 = (d3) obj;
                d3 d3Var5 = d3Var4 == null ? d3Var2 == null ? d3Var3 : d3Var2 : d3Var4;
                oVar3.W(-633436093);
                for (d3 d3Var6 : wf.m.H0(wf.l.H(new d3[]{d3Var2, d3Var3}), new j(d3Var5, i12))) {
                    if (d3Var6.b()) {
                        if (d3Var2 == null) {
                            iRound = 0;
                        } else {
                            d3 d3Var7 = d3Var2.f30585c > 0 ? d3Var2 : null;
                            if (d3Var7 != null) {
                                iRound = (int) Math.round(((double) 100) - ((d3Var6.f30585c * 100.0d) / (d3Var7.f30585c * ((long) 12))));
                            } else {
                                iRound = 0;
                            }
                        }
                        numValueOf = Integer.valueOf(iRound);
                    } else {
                        i12 = i12;
                        numValueOf = null;
                    }
                    if (!z2 || d3Var6.equals(d3Var5)) {
                        Integer num = numValueOf;
                        l0.o oVar4 = oVar3;
                        oVar4.W(-775182578);
                        boolean zEquals = d3Var6.equals(d3Var5);
                        boolean z14 = !q1Var.f21089b;
                        oVar4.W(-1633490746);
                        int i14 = ((i10 & 112) == 32 ? i12 : 0) | (oVar4.g(d3Var6) ? 1 : 0);
                        Object objM = oVar4.M();
                        if (i14 != 0 || objM == o0Var) {
                            objM = new p0(onBuy, d3Var6, i12);
                            oVar4.i0(objM);
                        }
                        kg.a aVar = (kg.a) objM;
                        z11 = false;
                        oVar4.s(false);
                        d3Var = d3Var2;
                        o(d3Var6, num, zEquals, z14, z2, aVar, oVar4, 24576);
                        oVar2 = oVar4;
                        oVar2.s(false);
                    } else {
                        oVar3.W(-775185099);
                        boolean z15 = !q1Var.f21089b;
                        oVar3.W(-1633490746);
                        int i15 = (oVar3.g(d3Var6) ? 1 : 0) | ((i10 & 112) == 32 ? i12 : 0);
                        Object objM2 = oVar3.M();
                        if (i15 != 0 || objM2 == o0Var) {
                            z12 = false;
                            objM2 = new p0(onBuy, d3Var6, 0);
                            oVar3.i0(objM2);
                        } else {
                            z12 = false;
                        }
                        kg.a aVar2 = (kg.a) objM2;
                        oVar3.s(z12);
                        l0.o oVar5 = oVar3;
                        z11 = z12;
                        oVar2 = oVar5;
                        b(d3Var6, numValueOf, z15, aVar2, oVar2, 0);
                        oVar2.s(z11);
                        d3Var = d3Var2;
                    }
                    context = context;
                    z13 = z11;
                    i10 = i10;
                    d3Var2 = d3Var;
                    i12 = 1;
                    oVar3 = oVar2;
                }
                Context context4 = context;
                l0.o oVar6 = oVar3;
                oVar6.s(z13);
                if (z2) {
                    oVar3 = oVar6;
                    z8 = false;
                    oVar3.W(1839269330);
                    oVar3.s(false);
                } else {
                    oVar6.W(1838753273);
                    x.u0 u0VarA = androidx.compose.foundation.layout.a.a(2, 6);
                    x0.o oVarI = androidx.compose.foundation.layout.c.i(lVar, 36, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                    oVar6.W(-1633490746);
                    boolean zI = oVar6.i(context4);
                    Object objM3 = oVar6.M();
                    if (zI || objM3 == o0Var) {
                        objM3 = new com.unity3d.services.core.di.l(context4, 4);
                        oVar6.i0(objM3);
                    }
                    z8 = false;
                    oVar6.s(false);
                    oVar3 = oVar;
                    of.f0.o((kg.a) objM3, oVarI, false, null, null, u0VarA, null, a.f20898t, oVar3, 817889328, 380);
                    oVar3.s(false);
                }
                oVar3.s(z8);
                z10 = true;
            }
            l.c.w(oVar3, z8, z10, z8, z8);
        }
        l0.i1 i1VarW = oVar3.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new bf.z0(q1Var, onBuy, z2, i4, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0278  */
    /* JADX WARN: Code duplicated, block: B:109:0x027c  */
    /* JADX WARN: Code duplicated, block: B:116:0x029c  */
    /* JADX WARN: Code duplicated, block: B:120:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:122:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:123:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:126:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:129:0x02de  */
    /* JADX WARN: Code duplicated, block: B:133:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:139:0x034d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0352  */
    /* JADX WARN: Code duplicated, block: B:143:0x03af  */
    /* JADX WARN: Code duplicated, block: B:145:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:147:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:154:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:158:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:159:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:162:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:163:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:169:0x0404  */
    /* JADX WARN: Code duplicated, block: B:174:0x048d  */
    /* JADX WARN: Code duplicated, block: B:198:0x031e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00df  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e8  */
    /* JADX WARN: Instruction removed from duplicated block: B:126:0x02d4, please report this as an issue */
    public static final void q(q1 q1Var, kg.c onBuy, l0.o oVar, int i4) throws Throwable {
        Object next;
        Object next2;
        Object obj;
        int iRound;
        int i10;
        int i11;
        int size;
        int i12;
        Integer numValueOf;
        int i13;
        Context context;
        String strB;
        Object objI;
        Object obj2;
        String str;
        boolean z2;
        boolean zG;
        Object objM;
        boolean zI;
        Object objM2;
        int i14;
        d3 d3Var;
        boolean zA;
        int i15;
        boolean zG2;
        Object objM3;
        Object obj3;
        String str2;
        Object objI2;
        Object objI3;
        q1 s3 = q1Var;
        l0.o oVar2 = oVar;
        x0.l lVar = x0.l.f35300a;
        l0.o0 o0Var = l0.k.f26310a;
        kotlin.jvm.internal.m.f(s3, "s");
        kotlin.jvm.internal.m.f(onBuy, "onBuy");
        oVar2.X(-498000827);
        int i16 = i4 | (oVar2.i(s3) ? 4 : 2) | (oVar2.i(onBuy) ? 32 : 16);
        if ((i16 & 19) == 18 && oVar2.E()) {
            oVar2.Q();
        } else {
            Iterator it = s3.f21092e.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((d3) next).b());
            d3 d3Var2 = (d3) next;
            Iterator it2 = s3.f21092e.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!((d3) next2).b());
            d3 d3Var3 = (d3) next2;
            Context context2 = (Context) oVar2.l(t1.n0.f32617b);
            ArrayList arrayListH = wf.l.H(new d3[]{d3Var2, d3Var3});
            if (arrayListH.isEmpty()) {
                oVar2.W(-1125317461);
                if (s3.f21088a) {
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI3 = context3.getString(R.string.t_33ce417454);
                        } catch (Throwable th2) {
                            objI3 = n5.i(th2);
                        }
                        str2 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str2 == null) {
                            str2 = "Loading…";
                        }
                    } else {
                        str2 = "Loading…";
                    }
                } else {
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI2 = context4.getString(R.string.trial_prices_unavailable);
                        } catch (Throwable th3) {
                            objI2 = n5.i(th3);
                        }
                        str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str2 == null) {
                            str2 = "Google Play prices are not available right now. Tap Refresh to try again.";
                        }
                    } else {
                        str2 = "Google Play prices are not available right now. Tap Refresh to try again.";
                    }
                }
                a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                oVar.s(false);
                l0.i1 i1VarW = oVar.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new c(q1Var, onBuy, i4, 2);
                    return;
                }
                return;
            }
            oVar2.W(-1124992643);
            oVar2.s(false);
            Object[] objArr = new Object[0];
            oVar2.W(1849434622);
            Object objM4 = oVar2.M();
            if (objM4 == o0Var) {
                objM4 = new com.unity3d.services.core.di.k(10);
                oVar2.i0(objM4);
            }
            oVar2.s(false);
            l0.t0 t0Var = (l0.t0) we.c.k(objArr, null, (kg.a) objM4, oVar2, 6);
            int size2 = arrayListH.size();
            int i17 = 0;
            do {
                if (i17 >= size2) {
                    obj = null;
                    break;
                } else {
                    obj = arrayListH.get(i17);
                    i17++;
                }
            } while (!((d3) obj).f30583a.equals((String) t0Var.getValue()));
            d3 d3Var4 = (d3) obj;
            if (d3Var4 == null) {
                int size3 = arrayListH.size();
                int i18 = 0;
                do {
                    if (i18 >= size3) {
                        obj3 = null;
                        break;
                    } else {
                        obj3 = arrayListH.get(i18);
                        i18++;
                    }
                } while (((d3) obj3).f30586d <= 0);
                d3Var4 = (d3) obj3;
                if (d3Var4 == null) {
                    d3Var4 = (d3) wf.m.k0(arrayListH);
                }
            }
            d3 d3Var5 = d3Var4;
            if (d3Var2 == null || d3Var3 == null) {
                iRound = 0;
            } else {
                long j = d3Var2.f30585c;
                if (j > 0) {
                    iRound = (int) Math.round(((double) 100) - ((d3Var3.f30585c * 100.0d) / (j * ((long) 12))));
                } else {
                    iRound = 0;
                }
            }
            x.d dVar = x.i.f35174a;
            float f10 = 10;
            q1.h0 h0VarA = x.s.a(x8.b.e(f10, oVar2, -483455358), x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i19 = oVar2.P;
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
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarA, hVar, oVar2);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar2);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar2.O) {
                i10 = iRound;
            } else {
                i10 = iRound;
                if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i19))) {
                }
                l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
                x0.o oVarF = androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.c.f1153a);
                q1.h0 h0VarA2 = x.a1.a(x8.b.e(f10, oVar2, 693286680), x0.b.E, oVar2);
                oVar2.W(-1323940314);
                i11 = oVar2.P;
                l0.e1 e1VarO2 = oVar2.o();
                t0.a aVarH2 = q1.v0.h(oVarF);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA2, hVar, oVar2);
                l0.p.V(e1VarO2, hVar2, oVar2);
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                    l.c.r(i11, oVar2, i11, hVar3);
                }
                l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                oVar2.W(57726690);
                size = arrayListH.size();
                i12 = 0;
                while (i12 < size) {
                    i14 = i12 + 1;
                    d3Var = (d3) arrayListH.get(i12);
                    zA = kotlin.jvm.internal.m.a(d3Var, d3Var5);
                    if (d3Var.b()) {
                        i15 = i10;
                    } else {
                        i15 = 0;
                    }
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    x0.o oVarC = androidx.compose.foundation.layout.c.c(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 1.0f);
                    oVar2.W(-1633490746);
                    zG2 = oVar2.g(t0Var) | oVar2.g(d3Var);
                    objM3 = oVar2.M();
                    if (zG2 || objM3 == o0Var) {
                        objM3 = new af.c0(11, d3Var, t0Var);
                        oVar2.i0(objM3);
                    }
                    oVar2.s(false);
                    l0.o oVar3 = oVar2;
                    i(d3Var, zA, i15, oVarC, (kg.a) objM3, oVar3, 0);
                    oVar2 = oVar3;
                    arrayListH = arrayListH;
                    i12 = i14;
                }
                l0.o oVar4 = oVar2;
                l.c.w(oVar4, false, false, true, false);
                oVar4.s(false);
                LocalDate localDateNow = LocalDate.now();
                kotlin.jvm.internal.m.e(localDateNow, "now(...)");
                n nVarH = H(d3Var5, localDateNow, false);
                if (d3Var5.b()) {
                    numValueOf = Integer.valueOf(i10);
                } else {
                    numValueOf = null;
                }
                a7.b(F(nVarH, numValueOf), null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(d7.f24060a)).f24015i, oVar, 384, 0, 65530);
                i13 = d3Var5.f30586d;
                if (i13 > 0) {
                    strB = qf.c.b(new Object[]{Integer.valueOf(i13)}, R.string.trial_button, "Start %1$s-day free trial");
                } else {
                    context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.trial_subscribe);
                        } catch (Throwable th4) {
                            objI = n5.i(th4);
                        }
                        obj2 = objI;
                        if (obj2 instanceof vf.h) {
                            obj2 = null;
                        }
                        str = (String) obj2;
                        if (str == null) {
                            strB = "Subscribe";
                        } else {
                            strB = str;
                        }
                    } else {
                        strB = "Subscribe";
                    }
                }
                String str3 = strB;
                oVar.W(-1633490746);
                if ((i16 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zG = z2 | oVar.g(d3Var5);
                objM = oVar.M();
                if (zG || objM == o0Var) {
                    objM = new p0(onBuy, d3Var5, 4);
                    oVar.i0(objM);
                }
                oVar.s(false);
                s3 = q1Var;
                of.l.b(str3, (kg.a) objM, androidx.compose.foundation.layout.c.f1153a, of.a.Gold, null, !s3.f21089b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar, 3456, 464);
                a7.b(nVarH.f21041b, null, d1.u.c(0.82f, d1.u.f19345c), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                x.u0 u0VarA = androidx.compose.foundation.layout.a.a(2, 6);
                x0.o oVarI = androidx.compose.foundation.layout.c.i(lVar, 36, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                oVar.W(-1633490746);
                zI = oVar.i(context2);
                objM2 = oVar.M();
                if (zI || objM2 == o0Var) {
                    objM2 = new com.unity3d.services.core.di.l(context2, 5);
                    oVar.i0(objM2);
                }
                oVar.s(false);
                of.f0.o((kg.a) objM2, oVarI, false, null, null, u0VarA, null, a.f20896r, oVar, 817889328, 380);
                oVar2 = oVar;
                l.c.w(oVar2, false, true, false, false);
            }
            l.c.r(i19, oVar2, i19, hVar3);
            l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
            x0.o oVarF2 = androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.c.f1153a);
            q1.h0 h0VarA3 = x.a1.a(x8.b.e(f10, oVar2, 693286680), x0.b.E, oVar2);
            oVar2.W(-1323940314);
            i11 = oVar2.P;
            l0.e1 e1VarO3 = oVar2.o();
            t0.a aVarH3 = q1.v0.h(oVarF2);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA3, hVar, oVar2);
            l0.p.V(e1VarO3, hVar2, oVar2);
            if (oVar2.O) {
                l.c.r(i11, oVar2, i11, hVar3);
            } else {
                l.c.r(i11, oVar2, i11, hVar3);
            }
            l.c.v(oVar2, aVarH3, oVar2, 0, 2058660585);
            oVar2.W(57726690);
            size = arrayListH.size();
            i12 = 0;
            while (i12 < size) {
                i14 = i12 + 1;
                d3Var = (d3) arrayListH.get(i12);
                zA = kotlin.jvm.internal.m.a(d3Var, d3Var5);
                if (d3Var.b()) {
                    i15 = i10;
                } else {
                    i15 = 0;
                }
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                x0.o oVarC2 = androidx.compose.foundation.layout.c.c(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 1.0f);
                oVar2.W(-1633490746);
                zG2 = oVar2.g(t0Var) | oVar2.g(d3Var);
                objM3 = oVar2.M();
                if (zG2) {
                    objM3 = new af.c0(11, d3Var, t0Var);
                    oVar2.i0(objM3);
                } else {
                    objM3 = new af.c0(11, d3Var, t0Var);
                    oVar2.i0(objM3);
                }
                oVar2.s(false);
                l0.o oVar5 = oVar2;
                i(d3Var, zA, i15, oVarC2, (kg.a) objM3, oVar5, 0);
                oVar2 = oVar5;
                arrayListH = arrayListH;
                i12 = i14;
            }
            l0.o oVar6 = oVar2;
            l.c.w(oVar6, false, false, true, false);
            oVar6.s(false);
            LocalDate localDateNow2 = LocalDate.now();
            kotlin.jvm.internal.m.e(localDateNow2, "now(...)");
            n nVarH2 = H(d3Var5, localDateNow2, false);
            if (d3Var5.b()) {
                numValueOf = Integer.valueOf(i10);
            } else {
                numValueOf = null;
            }
            a7.b(F(nVarH2, numValueOf), null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar6.l(d7.f24060a)).f24015i, oVar, 384, 0, 65530);
            i13 = d3Var5.f30586d;
            if (i13 > 0) {
                strB = qf.c.b(new Object[]{Integer.valueOf(i13)}, R.string.trial_button, "Start %1$s-day free trial");
            } else {
                context = qf.c.f30553c;
                if (context != null) {
                    objI = context.getString(R.string.trial_subscribe);
                    obj2 = objI;
                    if (obj2 instanceof vf.h) {
                        obj2 = null;
                    }
                    str = (String) obj2;
                    if (str == null) {
                        strB = "Subscribe";
                    } else {
                        strB = str;
                    }
                } else {
                    strB = "Subscribe";
                }
            }
            String str4 = strB;
            oVar.W(-1633490746);
            if ((i16 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            zG = z2 | oVar.g(d3Var5);
            objM = oVar.M();
            if (zG) {
                objM = new p0(onBuy, d3Var5, 4);
                oVar.i0(objM);
            } else {
                objM = new p0(onBuy, d3Var5, 4);
                oVar.i0(objM);
            }
            oVar.s(false);
            s3 = q1Var;
            of.l.b(str4, (kg.a) objM, androidx.compose.foundation.layout.c.f1153a, of.a.Gold, null, !s3.f21089b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar, 3456, 464);
            a7.b(nVarH2.f21041b, null, d1.u.c(0.82f, d1.u.f19345c), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
            x.u0 u0VarA2 = androidx.compose.foundation.layout.a.a(2, 6);
            x0.o oVarI2 = androidx.compose.foundation.layout.c.i(lVar, 36, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
            oVar.W(-1633490746);
            zI = oVar.i(context2);
            objM2 = oVar.M();
            if (zI) {
                objM2 = new com.unity3d.services.core.di.l(context2, 5);
                oVar.i0(objM2);
            } else {
                objM2 = new com.unity3d.services.core.di.l(context2, 5);
                oVar.i0(objM2);
            }
            oVar.s(false);
            of.f0.o((kg.a) objM2, oVarI2, false, null, null, u0VarA2, null, a.f20896r, oVar, 817889328, 380);
            oVar2 = oVar;
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW2 = oVar2.w();
        if (i1VarW2 != null) {
            i1VarW2.f26296d = new c(s3, onBuy, i4, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0154  */
    public static final void r(final q1 s3, final boolean z2, final Long l10, final boolean z8, final List list, final kg.c cVar, final Long l11, final Long l12, final boolean z10, final kg.c onBuy, l0.o oVar, int i4) throws Throwable {
        boolean z11;
        kotlin.jvm.internal.m.f(s3, "s");
        kotlin.jvm.internal.m.f(onBuy, "onBuy");
        oVar.X(-1707988565);
        if (((i4 | (oVar.i(s3) ? 4 : 2) | (oVar.h(z2) ? 32 : 16) | (oVar.g(l10) ? 256 : 128) | (oVar.h(z8) ? 2048 : 1024) | (oVar.i(list) ? 16384 : 8192) | (oVar.i(cVar) ? 131072 : 65536) | (oVar.g(l11) ? 1048576 : 524288) | (oVar.g(l12) ? 8388608 : 4194304) | (oVar.h(z10) ? 67108864 : 33554432) | (oVar.i(onBuy) ? 536870912 : 268435456)) & 306783379) == 306783378 && oVar.E()) {
            oVar.Q();
        } else {
            Object[] objArr = new Object[0];
            oVar.W(1849434622);
            Object objM = oVar.M();
            if (objM == l0.k.f26310a) {
                objM = new com.unity3d.services.core.di.k(7);
                oVar.i0(objM);
            }
            oVar.s(false);
            Integer num = null;
            final l0.t0 t0Var = (l0.t0) we.c.k(objArr, null, (kg.a) objM, oVar, 6);
            Iterator it = s3.f21092e.iterator();
            if (it.hasNext()) {
                Integer numValueOf = Integer.valueOf(((d3) it.next()).f30586d);
                loop0: while (true) {
                    num = numValueOf;
                    do {
                        if (!it.hasNext()) {
                            break loop0;
                        } else {
                            numValueOf = Integer.valueOf(((d3) it.next()).f30586d);
                        }
                    } while (num.compareTo(numValueOf) >= 0);
                }
            }
            int iIntValue = num != null ? num.intValue() : 0;
            if (z10) {
                long jLongValue = s3.f21105s;
                if (l11 != null) {
                    jLongValue = l11.longValue();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue2 = l12 != null ? l12.longValue() : 0L;
                if (!z2 || l10 == null || iIntValue <= 0 || l10.longValue() - jCurrentTimeMillis >= 86400000) {
                    z11 = false;
                } else {
                    long jLongValue3 = l10.longValue() + 60000;
                    if (jLongValue <= jLongValue3 && jLongValue2 <= jLongValue3) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                }
            } else {
                z11 = false;
            }
            final boolean z12 = z11;
            final int i10 = iIntValue;
            x(of.k.A, t0.f.b(oVar, -695728473, new kg.f() { // from class: ef.s0
                /* JADX WARN: Code duplicated, block: B:124:0x061c  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v16 */
                /* JADX WARN: Type inference failed for: r1v18, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r1v21 */
                /* JADX WARN: Type inference failed for: r1v25 */
                @Override // kg.f
                public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
                    int i11;
                    String str;
                    boolean z13;
                    l0.t0 t0Var2;
                    char c10;
                    l0.o0 o0Var;
                    int i12;
                    l0.o oVar2;
                    x.t tVar;
                    l0.o oVar3;
                    l0.t0 t0Var3;
                    x.t tVar2;
                    i2 i2Var;
                    long j;
                    Long l13;
                    boolean z14;
                    List list2;
                    long j10;
                    l0.o0 o0Var2;
                    l0.o oVar4;
                    boolean z15;
                    l0.o oVar5;
                    s0 s0Var;
                    l0.o oVar6;
                    boolean z16;
                    l0.o oVar7;
                    l0.o oVar8;
                    Object obj4;
                    x.t ShopCard = (x.t) obj;
                    l0.o oVar9 = (l0.o) obj2;
                    int iIntValue2 = ((Integer) obj3).intValue();
                    kotlin.jvm.internal.m.f(ShopCard, "$this$ShopCard");
                    if ((iIntValue2 & 6) == 0) {
                        iIntValue2 |= oVar9.g(ShopCard) ? 4 : 2;
                    }
                    int i13 = iIntValue2;
                    if ((i13 & 19) == 18 && oVar9.E()) {
                        oVar9.Q();
                    } else {
                        x0.f fVar = x0.b.F;
                        x.d dVar = x.i.f35174a;
                        x.f fVar2 = new x.f(12);
                        oVar9.W(693286680);
                        q1.h0 h0VarA = x.a1.a(fVar2, fVar, oVar9);
                        oVar9.W(-1323940314);
                        int i14 = oVar9.P;
                        l0.e1 e1VarO = oVar9.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar = s1.j.f31843b;
                        t0.a aVarH = q1.v0.h(x0.l.f35300a);
                        oVar9.Z();
                        if (oVar9.O) {
                            oVar9.n(iVar);
                        } else {
                            oVar9.l0();
                        }
                        s1.h hVar = s1.j.f31847f;
                        l0.p.V(h0VarA, hVar, oVar9);
                        s1.h hVar2 = s1.j.f31846e;
                        l0.p.V(e1VarO, hVar2, oVar9);
                        s1.h hVar3 = s1.j.f31848g;
                        if (oVar9.O || !kotlin.jvm.internal.m.a(oVar9.M(), Integer.valueOf(i14))) {
                            l.c.r(i14, oVar9, i14, hVar3);
                        }
                        l.c.v(oVar9, aVarH, oVar9, 0, 2058660585);
                        x.f0 f0Var = x.f0.f35158c;
                        h1.f fVarR = j5.r();
                        long j11 = of.k.A;
                        p1.z(fVarR, j11, oVar9, 48, 0);
                        x0.o oVarB = f0Var.b(1.0f, true);
                        oVar9.W(-483455358);
                        q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar9);
                        oVar9.W(-1323940314);
                        int i15 = oVar9.P;
                        l0.e1 e1VarO2 = oVar9.o();
                        t0.a aVarH2 = q1.v0.h(oVarB);
                        oVar9.Z();
                        if (oVar9.O) {
                            oVar9.n(iVar);
                        } else {
                            oVar9.l0();
                        }
                        l0.p.V(h0VarA2, hVar, oVar9);
                        l0.p.V(e1VarO2, hVar2, oVar9);
                        if (oVar9.O || !kotlin.jvm.internal.m.a(oVar9.M(), Integer.valueOf(i15))) {
                            l.c.r(i15, oVar9, i15, hVar3);
                        }
                        l.c.v(oVar9, aVarH2, oVar9, 0, 2058660585);
                        String strF = qf.c.f(R.string.t_4ab07e2e05, "McHost Premium");
                        i2 i2Var2 = d7.f24060a;
                        a7.b(strF, null, j11, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar9.l(i2Var2)).f24013g, oVar9, 196992, 0, 65498);
                        boolean z17 = z2;
                        if (z17) {
                            i11 = R.string.t_ad7eea2c0f;
                            str = "Premium active";
                        } else {
                            i11 = R.string.t_a6ee370ad0;
                            str = "Your complete McHost experience";
                        }
                        a7.b(qf.c.f(i11, str), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar9.l(i2Var2)).f24017l, oVar9, 384, 0, 65530);
                        l0.o oVar10 = oVar9;
                        l.c.w(oVar10, false, true, false, false);
                        l.c.w(oVar10, false, true, false, false);
                        l0.t0 t0Var4 = t0Var;
                        l0.o0 o0Var3 = l0.k.f26310a;
                        if (z17) {
                            oVar10.W(1419857750);
                            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                            oVar10.W(693286680);
                            q1.h0 h0VarA3 = x.a1.a(x.i.f35174a, fVar, oVar10);
                            oVar10.W(-1323940314);
                            int i16 = oVar10.P;
                            l0.e1 e1VarO3 = oVar10.o();
                            t0.a aVarH3 = q1.v0.h(fillElement);
                            oVar10.Z();
                            if (oVar10.O) {
                                oVar10.n(iVar);
                            } else {
                                oVar10.l0();
                            }
                            l0.p.V(h0VarA3, hVar, oVar10);
                            l0.p.V(e1VarO3, hVar2, oVar10);
                            if (oVar10.O || !kotlin.jvm.internal.m.a(oVar10.M(), Integer.valueOf(i16))) {
                                l.c.r(i16, oVar10, i16, hVar3);
                            }
                            l.c.v(oVar10, aVarH3, oVar10, 0, 2058660585);
                            t0Var2 = t0Var4;
                            c10 = 24034;
                            a7.b(qf.c.f(R.string.t_e4b86c9592, "Unlimited time · No ads · Higher limits"), f0Var.b(1.0f, true), d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar10.l(i2Var2)).f24016k, oVar10, 384, 0, 65528);
                            oVar10.W(5004770);
                            boolean zG = oVar10.g(t0Var2);
                            Object objM2 = oVar10.M();
                            o0Var = o0Var3;
                            Object obj5 = objM2;
                            if (zG || objM2 == o0Var) {
                                af.i0 i0Var = new af.i0(t0Var2, 23);
                                oVar10.i0(i0Var);
                                obj5 = i0Var;
                            }
                            z13 = false;
                            oVar10.s(false);
                            i12 = 2;
                            j0.t1.i((kg.a) obj5, null, false, null, null, t0.f.b(oVar10, -1063870837, new j2(t0Var2, i12)), oVar10, 196608, 30);
                            l0.o oVar11 = oVar10;
                            l.c.w(oVar11, false, true, false, false);
                            oVar11.s(false);
                            oVar2 = oVar11;
                        } else {
                            z13 = false;
                            t0Var2 = t0Var4;
                            c10 = 24034;
                            o0Var = o0Var3;
                            i12 = 2;
                            oVar10.W(1066608251);
                            oVar10.s(false);
                            oVar2 = oVar10;
                        }
                        if (z17) {
                            oVar2.W(1419880897);
                            l0.o oVar12 = oVar2;
                            tVar = ShopCard;
                            androidx.compose.animation.a.b(tVar, p1.s(t0Var2), null, null, null, null, a.f20894p, oVar12, (i13 & 14) | 1572864, 30);
                            oVar3 = oVar12;
                        } else {
                            tVar = ShopCard;
                            oVar2.W(1066690587);
                            oVar3 = oVar2;
                        }
                        oVar3.s(z13);
                        boolean z18 = z12;
                        Long l14 = l10;
                        int i17 = i10;
                        q1 q1Var = s3;
                        kg.c cVar2 = onBuy;
                        if (!z18 || l14 == null) {
                            t0Var3 = t0Var2;
                            tVar2 = tVar;
                            l0.o0 o0Var4 = o0Var;
                            boolean z19 = z13;
                            i2Var = r1;
                            j = j11;
                            l13 = l14;
                            if (z17) {
                                oVar3.W(1419897071);
                                String strF2 = qf.c.f(R.string.t_a733b809d2, "Active");
                                oVar3.W(1849434622);
                                Object objM3 = oVar3.M();
                                Object obj6 = objM3;
                                if (objM3 == o0Var4) {
                                    com.unity3d.services.core.di.k kVar = new com.unity3d.services.core.di.k(9);
                                    oVar3.i0(kVar);
                                    obj6 = kVar;
                                }
                                oVar3.s(z19);
                                l0.o oVar13 = oVar3;
                                of.l.b(strF2, (kg.a) obj6, androidx.compose.foundation.layout.c.f1153a, of.a.Gold, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar13, 200112, 464);
                                l0.o oVar14 = oVar13;
                                oVar14.s(z19);
                                s0Var = this;
                                z16 = z19 ? 1 : 0;
                                o0Var2 = o0Var4;
                                i2Var = i2Var;
                                oVar7 = oVar14;
                            } else {
                                oVar3.W(1067319887);
                                p1.m(z19 ? 1 : 0, oVar3);
                                boolean z20 = z10;
                                List list3 = list;
                                if (z20 && z8 && i17 > 0 && list3.isEmpty()) {
                                    oVar3.W(1419910358);
                                    String strB = qf.c.b(new Object[]{Integer.valueOf(i17)}, R.string.p109b_promo_ended, "Your Premium has ended. Continue with a %1$d-day free trial in Google Play.");
                                    a2.b0 b0Var = ((c7) oVar3.l(i2Var)).f24015i;
                                    l0.o oVar15 = oVar3;
                                    z14 = z20;
                                    list2 = list3;
                                    boolean z21 = z19 ? 1 : 0;
                                    o0Var2 = o0Var4;
                                    a7.b(strB, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar15, 384, 0, 65530);
                                    j10 = j;
                                    l0.o oVar16 = oVar15;
                                    oVar16.s(z21);
                                    z15 = z21;
                                    oVar4 = oVar16;
                                } else {
                                    boolean z22 = z19 ? 1 : 0;
                                    z14 = z20;
                                    list2 = list3;
                                    j10 = j;
                                    o0Var2 = o0Var4;
                                    oVar3.W(1067777819);
                                    oVar3.s(z22);
                                    z15 = z22;
                                    oVar4 = oVar3;
                                }
                                if (q1Var.f21099m <= 0 || (!z14 && list2.isEmpty())) {
                                    j = j10;
                                    oVar4.W(1068140891);
                                    oVar5 = oVar4;
                                } else {
                                    oVar4.W(1419923403);
                                    long j12 = j10;
                                    l0.o oVar17 = oVar4;
                                    a7.b(qf.c.b(new Object[]{Integer.valueOf(q1Var.f21099m)}, R.string.shop_ads_week, "This week you watched %1$s ads. Premium removes them."), null, j12, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(i2Var)).f24015i, oVar17, 384, 0, 65530);
                                    j = j12;
                                    oVar5 = oVar17;
                                }
                                oVar5.s(z15);
                                if (list2.isEmpty()) {
                                    s0Var = this;
                                    if (z14) {
                                        oVar5.W(1419936833);
                                        p1.q(r0, r1, oVar5, z15 ? 1 : 0);
                                    } else {
                                        oVar5.W(1068393851);
                                    }
                                    oVar5.s(z15);
                                    oVar6 = oVar5;
                                } else {
                                    oVar5.W(1068190026);
                                    s0Var = this;
                                    l0.o oVar18 = oVar5;
                                    p1.e(q1Var, list2, cVar, false, oVar18, 0, 8);
                                    l0.o oVar19 = oVar18;
                                    if (z14) {
                                        oVar19.W(1419934053);
                                        p1.v(q1Var, cVar2, false, oVar19, 0, 4);
                                    } else {
                                        oVar19.W(1068311515);
                                    }
                                    oVar19.s(z15);
                                    oVar19.s(z15);
                                    oVar6 = oVar19;
                                }
                                oVar6.s(z15);
                                z16 = z15;
                                oVar7 = oVar6;
                            }
                        } else {
                            oVar3.W(1066752463);
                            t0Var3 = t0Var2;
                            tVar2 = tVar;
                            l0.o oVar20 = oVar3;
                            l13 = l14;
                            a7.b(qf.c.b(new Object[]{r1.b(l14.longValue()), Integer.valueOf(i17)}, R.string.p109b_promo_ending, "Your Premium ends on %1$s. Continue without a break with a %2$d-day free trial in Google Play."), null, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(r1)).f24015i, oVar20, 384, 0, 65530);
                            j = j11;
                            l0.o oVar21 = oVar20;
                            p1.q(q1Var, cVar2, oVar21, 0);
                            oVar21.s(false);
                            s0Var = this;
                            z16 = 0;
                            i2Var = i2Var2;
                            o0Var2 = o0Var;
                            oVar7 = oVar21;
                        }
                        if (!z17 || l13 == null) {
                            oVar7.W(1068765851);
                            oVar7.s(z16);
                            oVar8 = oVar7;
                        } else {
                            oVar7.W(1419943563);
                            long jLongValue4 = l13.longValue();
                            Long l15 = l11;
                            long jLongValue5 = l15 != null ? l15.longValue() : 0L;
                            Long l16 = l12;
                            l0.o oVar22 = oVar7;
                            a7.b(qf.c.b(new Object[]{r1.b(Math.max(jLongValue4, Math.max(jLongValue5, l16 != null ? l16.longValue() : 0L)))}, R.string.premium_ends_on, "Premium until %1$s · one-time, does not renew"), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar7.l(i2Var)).f24016k, oVar22, 384, 0, 65530);
                            l0.o oVar23 = oVar22;
                            oVar23.s(z16);
                            oVar8 = oVar23;
                        }
                        if (z17) {
                            oVar8.W(1069704283);
                            oVar8.s(z16);
                        } else {
                            oVar8.W(1069146903);
                            x.u0 u0VarA = androidx.compose.foundation.layout.a.a(2, 6);
                            FillElement fillElement2 = androidx.compose.foundation.layout.c.f1153a;
                            oVar8.W(5004770);
                            l0.t0 t0Var5 = t0Var3;
                            boolean zG2 = oVar8.g(t0Var5);
                            Object objM4 = oVar8.M();
                            if (zG2) {
                                af.i0 i0Var2 = new af.i0(t0Var5, 24);
                                oVar8.i0(i0Var2);
                                obj4 = i0Var2;
                            } else {
                                obj4 = objM4;
                                if (objM4 == o0Var2) {
                                    af.i0 i0Var3 = new af.i0(t0Var5, 24);
                                    oVar8.i0(i0Var3);
                                    obj4 = i0Var3;
                                }
                            }
                            oVar8.s(z16);
                            l0.o oVar24 = oVar8;
                            of.f0.o((kg.a) obj4, fillElement2, false, null, null, u0VarA, null, t0.f.b(oVar8, 1114686485, new b1(t0Var5, z16)), oVar24, 817889328, 380);
                            androidx.compose.animation.a.b(tVar2, p1.s(t0Var5), null, null, null, null, a.f20895q, oVar24, (i13 & 14) | 1572864, 30);
                            oVar24.s(z16);
                        }
                    }
                    return vf.r.f34459a;
                }
            }), oVar, 54, 0);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new t0(s3, z2, l10, z8, list, cVar, l11, l12, z10, onBuy, i4);
        }
    }

    public static final boolean s(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0122  */
    /* JADX WARN: Code duplicated, block: B:105:0x0127  */
    /* JADX WARN: Code duplicated, block: B:108:0x0145  */
    /* JADX WARN: Code duplicated, block: B:110:0x0152  */
    /* JADX WARN: Code duplicated, block: B:113:0x0161  */
    /* JADX WARN: Code duplicated, block: B:115:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:117:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:124:0x0205  */
    /* JADX WARN: Code duplicated, block: B:127:0x020a  */
    /* JADX WARN: Code duplicated, block: B:129:0x020e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0212  */
    /* JADX WARN: Code duplicated, block: B:138:0x0223  */
    /* JADX WARN: Code duplicated, block: B:141:0x0228  */
    /* JADX WARN: Code duplicated, block: B:143:0x0244  */
    /* JADX WARN: Code duplicated, block: B:145:0x0248  */
    /* JADX WARN: Code duplicated, block: B:148:0x0257  */
    /* JADX WARN: Code duplicated, block: B:150:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:152:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:154:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:162:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:165:0x0409  */
    /* JADX WARN: Code duplicated, block: B:167:0x040d  */
    /* JADX WARN: Code duplicated, block: B:174:0x041e  */
    /* JADX WARN: Code duplicated, block: B:177:0x0423  */
    /* JADX WARN: Code duplicated, block: B:179:0x044d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0455  */
    /* JADX WARN: Code duplicated, block: B:190:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:194:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:88:0x0104  */
    /* JADX WARN: Code duplicated, block: B:91:0x0109  */
    /* JADX WARN: Code duplicated, block: B:92:0x010c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0110  */
    public static final void t(final o3 sub, boolean z2, final kg.a onManage, List list, boolean z8, kg.c cVar, l0.o oVar, int i4, int i10) throws Throwable {
        int i11;
        List list2;
        int i12;
        boolean z10;
        int i13;
        int i14;
        kg.c cVar2;
        int i15;
        List list3;
        final int i16;
        boolean z11;
        kg.c cVar3;
        c3 c3Var;
        List list4;
        boolean z12;
        kg.c cVar4;
        boolean z13;
        Integer num;
        Context context;
        String str;
        Object objI;
        Object[] objArr;
        Object objI2;
        h1.f fVarB;
        h1.f fVarB2;
        Context context2;
        String str2;
        Object objI3;
        Context context3;
        Object objI4;
        boolean z14;
        kg.c cVar5;
        Object obj;
        c3 payment;
        Context context4;
        String str3;
        Object objI5;
        Context context5;
        Object objI6;
        l0.i1 i1VarW;
        kotlin.jvm.internal.m.f(sub, "sub");
        kotlin.jvm.internal.m.f(onManage, "onManage");
        oVar.X(-1409700938);
        if ((i4 & 6) == 0) {
            i11 = (oVar.g(sub) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar.h(z2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i11 |= oVar.i(onManage) ? 256 : 128;
        }
        int i17 = i10 & 8;
        if (i17 == 0) {
            if ((i4 & 3072) == 0) {
                list2 = list;
                i11 |= oVar.i(list2) ? 2048 : 1024;
            }
            i12 = i10 & 16;
            if (i12 != 0) {
                if ((i4 & 24576) == 0) {
                    z10 = z8;
                    if (oVar.h(z10)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i11 |= i13;
                }
                i14 = i10 & 32;
                if (i14 != 0) {
                    if ((196608 & i4) == 0) {
                        cVar2 = cVar;
                        if (oVar.i(cVar2)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i11 |= i15;
                    }
                    if ((74899 & i11) == 74898 || !oVar.E()) {
                        if (i17 != 0) {
                            list3 = wf.t.f35060a;
                        } else {
                            list3 = list2;
                        }
                        i16 = 0;
                        if (i12 != 0) {
                            z11 = false;
                        } else {
                            z11 = z10;
                        }
                        if (i14 != 0) {
                            cVar3 = null;
                        } else {
                            cVar3 = cVar2;
                        }
                        if (f21075b.contains(sub.f30871a)) {
                            oVar.W(-1807892962);
                            long j = of.k.f28739q;
                            long j10 = of.k.f28748z;
                            obj = null;
                            h1.f fVarI = x2.i();
                            payment = sub.f30871a;
                            kotlin.jvm.internal.m.f(payment, "payment");
                            if (payment == c3.C) {
                                context5 = qf.c.f30553c;
                                if (context5 != null) {
                                    try {
                                        objI6 = context5.getString(R.string.c109b_not_active_title);
                                    } catch (Throwable th2) {
                                        objI6 = n5.i(th2);
                                    }
                                    if (!(objI6 instanceof vf.h)) {
                                        obj = objI6;
                                    }
                                    str3 = (String) obj;
                                    if (str3 == null) {
                                        str3 = "Subscription not active";
                                    }
                                } else {
                                    str3 = "Subscription not active";
                                }
                            } else {
                                context4 = qf.c.f30553c;
                                if (context4 != null) {
                                    try {
                                        objI5 = context4.getString(R.string.p109b_payment_title);
                                    } catch (Throwable th3) {
                                        objI5 = n5.i(th3);
                                    }
                                    if (!(objI5 instanceof vf.h)) {
                                        obj = objI5;
                                    }
                                    str3 = (String) obj;
                                    if (str3 == null) {
                                        str3 = "Payment didn't go through";
                                    }
                                } else {
                                    str3 = "Payment didn't go through";
                                }
                            }
                            C(j, j10, fVarI, str3, t0.f.b(oVar, -1710128037, new kg.f() { // from class: ef.l0
                                /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                                /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                                @Override // kg.f
                                public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                    String str4;
                                    Object objI7;
                                    Object objI8;
                                    switch (i16) {
                                        case 0:
                                            o3 o3Var = sub;
                                            kg.a aVar = onManage;
                                            x.t StatusCard = (x.t) obj2;
                                            l0.o oVar2 = (l0.o) obj3;
                                            int iIntValue = ((Integer) obj4).intValue();
                                            kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                            if ((iIntValue & 17) == 16 && oVar2.E()) {
                                                oVar2.Q();
                                            } else {
                                                sg.i iVar = q2.f30958a;
                                                String strB = q2.b(o3Var.f30871a);
                                                a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                                c3 payment2 = o3Var.f30871a;
                                                kotlin.jvm.internal.m.f(payment2, "payment");
                                                if (payment2 == c3.C) {
                                                    Context context6 = qf.c.f30553c;
                                                    if (context6 != null) {
                                                        try {
                                                            objI8 = context6.getString(R.string.c109b_check_in_play);
                                                        } catch (Throwable th4) {
                                                            objI8 = n5.i(th4);
                                                        }
                                                        str4 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                        if (str4 == null) {
                                                            str4 = "Check in Google Play";
                                                        }
                                                    } else {
                                                        str4 = "Check in Google Play";
                                                    }
                                                } else {
                                                    Context context7 = qf.c.f30553c;
                                                    if (context7 != null) {
                                                        try {
                                                            objI7 = context7.getString(R.string.p109b_fix_in_play);
                                                        } catch (Throwable th5) {
                                                            objI7 = n5.i(th5);
                                                        }
                                                        str4 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                        if (str4 == null) {
                                                            str4 = "Fix it in Google Play";
                                                        }
                                                    } else {
                                                        str4 = "Fix it in Google Play";
                                                    }
                                                }
                                                of.l.b(str4, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                            }
                                            break;
                                        default:
                                            o3 o3Var2 = sub;
                                            kg.a aVar2 = onManage;
                                            x.t StatusCard2 = (x.t) obj2;
                                            l0.o oVar3 = (l0.o) obj3;
                                            int iIntValue2 = ((Integer) obj4).intValue();
                                            kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                            if ((iIntValue2 & 17) == 16 && oVar3.E()) {
                                                oVar3.Q();
                                            } else {
                                                sg.i iVar2 = q2.f30958a;
                                                String strB2 = q2.b(o3Var2.f30871a);
                                                a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                                p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                            }
                                            break;
                                    }
                                    return vf.r.f34459a;
                                }
                            }), oVar, 24630);
                            oVar.s(false);
                        } else {
                            c3Var = sub.f30871a;
                            if (c3Var == c3.f30567e) {
                                oVar.W(-1807871487);
                                long j11 = of.k.f28737o;
                                fVarB2 = a5.f3204d;
                                if (fVarB2 == null) {
                                    h1.e eVar = new h1.e("Filled.PauseCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    int i18 = h1.i0.f23008a;
                                    d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                                    h1.g gVarG = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                    gVarG.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                    gVarG.l(4.48f, 10.0f, 10.0f, 10.0f);
                                    gVarG.l(10.0f, -4.48f, 10.0f, -10.0f);
                                    gVarG.k(17.52f, 2.0f, 12.0f, 2.0f);
                                    gVarG.c();
                                    gVarG.j(11.0f, 16.0f);
                                    gVarG.f(9.0f);
                                    gVarG.n(8.0f);
                                    gVarG.g(2.0f);
                                    gVarG.n(16.0f);
                                    gVarG.c();
                                    gVarG.j(15.0f, 16.0f);
                                    gVarG.g(-2.0f);
                                    gVarG.n(8.0f);
                                    gVarG.g(2.0f);
                                    gVarG.n(16.0f);
                                    gVarG.c();
                                    h1.e.a(eVar, gVarG.f22978a, o0Var);
                                    fVarB2 = eVar.b();
                                    a5.f3204d = fVarB2;
                                }
                                h1.f fVar = fVarB2;
                                if (z2) {
                                    context3 = qf.c.f30553c;
                                    if (context3 != null) {
                                        try {
                                            objI4 = context3.getString(R.string.c109p_sub_paused_title);
                                        } catch (Throwable th4) {
                                            objI4 = n5.i(th4);
                                        }
                                        if (objI4 instanceof vf.h) {
                                            objI4 = null;
                                        }
                                        str2 = (String) objI4;
                                        if (str2 == null) {
                                            str2 = "Subscription is paused";
                                        }
                                    } else {
                                        str2 = "Subscription is paused";
                                    }
                                } else {
                                    context2 = qf.c.f30553c;
                                    if (context2 != null) {
                                        try {
                                            objI3 = context2.getString(R.string.b109_suspended_title);
                                        } catch (Throwable th5) {
                                            objI3 = n5.i(th5);
                                        }
                                        if (objI3 instanceof vf.h) {
                                            objI3 = null;
                                        }
                                        str2 = (String) objI3;
                                        if (str2 == null) {
                                            str2 = "Premium is paused";
                                        }
                                    } else {
                                        str2 = "Premium is paused";
                                    }
                                }
                                final int i19 = 1;
                                C(j11, j11, fVar, str2, t0.f.b(oVar, -851228654, new kg.f() { // from class: ef.l0
                                    /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                                    /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                                    @Override // kg.f
                                    public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                        String str4;
                                        Object objI7;
                                        Object objI8;
                                        switch (i19) {
                                            case 0:
                                                o3 o3Var = sub;
                                                kg.a aVar = onManage;
                                                x.t StatusCard = (x.t) obj2;
                                                l0.o oVar2 = (l0.o) obj3;
                                                int iIntValue = ((Integer) obj4).intValue();
                                                kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                                if ((iIntValue & 17) == 16 && oVar2.E()) {
                                                    oVar2.Q();
                                                } else {
                                                    sg.i iVar = q2.f30958a;
                                                    String strB = q2.b(o3Var.f30871a);
                                                    a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                                    c3 payment2 = o3Var.f30871a;
                                                    kotlin.jvm.internal.m.f(payment2, "payment");
                                                    if (payment2 == c3.C) {
                                                        Context context6 = qf.c.f30553c;
                                                        if (context6 != null) {
                                                            try {
                                                                objI8 = context6.getString(R.string.c109b_check_in_play);
                                                            } catch (Throwable th6) {
                                                                objI8 = n5.i(th6);
                                                            }
                                                            str4 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                            if (str4 == null) {
                                                                str4 = "Check in Google Play";
                                                            }
                                                        } else {
                                                            str4 = "Check in Google Play";
                                                        }
                                                    } else {
                                                        Context context7 = qf.c.f30553c;
                                                        if (context7 != null) {
                                                            try {
                                                                objI7 = context7.getString(R.string.p109b_fix_in_play);
                                                            } catch (Throwable th7) {
                                                                objI7 = n5.i(th7);
                                                            }
                                                            str4 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                            if (str4 == null) {
                                                                str4 = "Fix it in Google Play";
                                                            }
                                                        } else {
                                                            str4 = "Fix it in Google Play";
                                                        }
                                                    }
                                                    of.l.b(str4, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                                }
                                                break;
                                            default:
                                                o3 o3Var2 = sub;
                                                kg.a aVar2 = onManage;
                                                x.t StatusCard2 = (x.t) obj2;
                                                l0.o oVar3 = (l0.o) obj3;
                                                int iIntValue2 = ((Integer) obj4).intValue();
                                                kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                                if ((iIntValue2 & 17) == 16 && oVar3.E()) {
                                                    oVar3.Q();
                                                } else {
                                                    sg.i iVar2 = q2.f30958a;
                                                    String strB2 = q2.b(o3Var2.f30871a);
                                                    a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                                    p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar, 24630);
                                oVar.s(false);
                            } else {
                                if (c3Var == c3.f30568f) {
                                    oVar.W(-1807859696);
                                    long j12 = of.k.f28737o;
                                    fVarB = j5.f4033d;
                                    if (fVarB == null) {
                                        h1.e eVar2 = new h1.e("Filled.Pending", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                        int i20 = h1.i0.f23008a;
                                        d1.o0 o0Var2 = new d1.o0(d1.u.f19344b);
                                        h1.g gVarG2 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                        gVarG2.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                        gVarG2.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
                                        gVarG2.l(10.0f, -4.48f, 10.0f, -10.0f);
                                        gVarG2.d(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
                                        gVarG2.c();
                                        gVarG2.j(7.0f, 13.5f);
                                        gVarG2.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                        gVarG2.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                        gVarG2.l(1.5f, 0.67f, 1.5f, 1.5f);
                                        gVarG2.d(8.5f, 12.83f, 7.83f, 13.5f, 7.0f, 13.5f);
                                        gVarG2.c();
                                        gVarG2.j(12.0f, 13.5f);
                                        gVarG2.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                        gVarG2.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                        gVarG2.l(1.5f, 0.67f, 1.5f, 1.5f);
                                        gVarG2.d(13.5f, 12.83f, 12.83f, 13.5f, 12.0f, 13.5f);
                                        gVarG2.c();
                                        gVarG2.j(17.0f, 13.5f);
                                        gVarG2.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                        gVarG2.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                        gVarG2.l(1.5f, 0.67f, 1.5f, 1.5f);
                                        gVarG2.d(18.5f, 12.83f, 17.83f, 13.5f, 17.0f, 13.5f);
                                        gVarG2.c();
                                        h1.e.a(eVar2, gVarG2.f22978a, o0Var2);
                                        fVarB = eVar2.b();
                                        j5.f4033d = fVarB;
                                    }
                                    C(j12, j12, fVarB, qf.c.f(R.string.b109_title_pending, "Payment pending"), t0.f.b(oVar, 114334163, new m0(0, onManage, z2)), oVar, 24630);
                                    oVar.s(false);
                                } else if (kotlin.jvm.internal.m.a(sub.f30874d, Boolean.TRUE)) {
                                    oVar.W(-1807849011);
                                    long j13 = of.k.A;
                                    h1.f fVarK = nh.k();
                                    num = sub.f30875e;
                                    if (num != null) {
                                        int iIntValue = num.intValue();
                                        objArr = new Object[]{num};
                                        try {
                                            Context context6 = qf.c.f30553c;
                                            kotlin.jvm.internal.m.c(context6);
                                            objI2 = context6.getResources().getQuantityString(R.plurals.p109b_trial_days_left, iIntValue, Arrays.copyOf(objArr, 1));
                                        } catch (Throwable th6) {
                                            objI2 = n5.i(th6);
                                        }
                                        if (vf.i.b(objI2) != null) {
                                            Object[] objArrCopyOf = Arrays.copyOf(objArr, 1);
                                            objI2 = String.format("Free trial: %1$d days left", Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                                        }
                                        str = (String) objI2;
                                    } else {
                                        context = qf.c.f30553c;
                                        if (context != null) {
                                            try {
                                                objI = context.getString(R.string.p109b_trial_active);
                                            } catch (Throwable th7) {
                                                objI = n5.i(th7);
                                            }
                                            if (objI instanceof vf.h) {
                                                objI = null;
                                            }
                                            str = (String) objI;
                                            if (str == null) {
                                                str = "Your free trial is running";
                                            }
                                        } else {
                                            str = "Your free trial is running";
                                        }
                                    }
                                    String str4 = str;
                                    boolean z15 = z11;
                                    kg.c cVar6 = cVar3;
                                    n0 n0Var = new n0(sub, cVar6, list3, z15, onManage);
                                    cVar4 = cVar6;
                                    list4 = list3;
                                    z12 = z15;
                                    C(j13, j13, fVarK, str4, t0.f.b(oVar, 1079896980, n0Var), oVar, 24630);
                                    oVar.s(false);
                                } else {
                                    list4 = list3;
                                    z12 = z11;
                                    cVar4 = cVar3;
                                    if (z2 || sub.f30872b == null) {
                                        oVar.W(-207354420);
                                        oVar.s(false);
                                    } else {
                                        oVar.W(-207744772);
                                        if (cVar4 == null || G(sub, list4) == null) {
                                            z13 = false;
                                            oVar.W(-1807806046);
                                            c(onManage, of.k.A, oVar, ((i11 >> 6) & 14) | 48);
                                            oVar.s(false);
                                        } else {
                                            oVar.W(-1807814664);
                                            long j14 = of.k.A;
                                            z13 = false;
                                            C(j14, j14, j5.r(), qf.c.f(R.string.t_ad7eea2c0f, "Premium active"), t0.f.b(oVar, -335226470, new n0(sub, list4, z12, cVar4, onManage)), oVar, 24630);
                                            oVar.s(false);
                                        }
                                        oVar.s(z13);
                                    }
                                }
                                z14 = z12;
                                cVar5 = cVar4;
                                list2 = list4;
                            }
                        }
                        list4 = list3;
                        z12 = z11;
                        cVar4 = cVar3;
                        z14 = z12;
                        cVar5 = cVar4;
                        list2 = list4;
                    } else {
                        oVar.Q();
                        z14 = z10;
                        cVar5 = cVar2;
                    }
                    i1VarW = oVar.w();
                    if (i1VarW != null) {
                        i1VarW.f26296d = new o0(sub, z2, onManage, list2, z14, cVar5, i4, i10);
                    }
                }
                i11 |= 196608;
                cVar2 = cVar;
                if ((74899 & i11) == 74898) {
                    if (i17 != 0) {
                        list3 = wf.t.f35060a;
                    } else {
                        list3 = list2;
                    }
                    i16 = 0;
                    if (i12 != 0) {
                        z11 = false;
                    } else {
                        z11 = z10;
                    }
                    if (i14 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (f21075b.contains(sub.f30871a)) {
                        oVar.W(-1807892962);
                        long j15 = of.k.f28739q;
                        long j16 = of.k.f28748z;
                        obj = null;
                        h1.f fVarI2 = x2.i();
                        payment = sub.f30871a;
                        kotlin.jvm.internal.m.f(payment, "payment");
                        if (payment == c3.C) {
                            context5 = qf.c.f30553c;
                            if (context5 != null) {
                                objI6 = context5.getString(R.string.c109b_not_active_title);
                                if (!(objI6 instanceof vf.h)) {
                                    obj = objI6;
                                }
                                str3 = (String) obj;
                                if (str3 == null) {
                                    str3 = "Subscription not active";
                                }
                            } else {
                                str3 = "Subscription not active";
                            }
                        } else {
                            context4 = qf.c.f30553c;
                            if (context4 != null) {
                                objI5 = context4.getString(R.string.p109b_payment_title);
                                if (!(objI5 instanceof vf.h)) {
                                    obj = objI5;
                                }
                                str3 = (String) obj;
                                if (str3 == null) {
                                    str3 = "Payment didn't go through";
                                }
                            } else {
                                str3 = "Payment didn't go through";
                            }
                        }
                        C(j15, j16, fVarI2, str3, t0.f.b(oVar, -1710128037, new kg.f() { // from class: ef.l0
                            /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                            /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                            @Override // kg.f
                            public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                String str5;
                                Object objI7;
                                Object objI8;
                                switch (i16) {
                                    case 0:
                                        o3 o3Var = sub;
                                        kg.a aVar = onManage;
                                        x.t StatusCard = (x.t) obj2;
                                        l0.o oVar2 = (l0.o) obj3;
                                        int iIntValue2 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                        if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                                            oVar2.Q();
                                        } else {
                                            sg.i iVar = q2.f30958a;
                                            String strB = q2.b(o3Var.f30871a);
                                            a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                            c3 payment2 = o3Var.f30871a;
                                            kotlin.jvm.internal.m.f(payment2, "payment");
                                            if (payment2 == c3.C) {
                                                Context context7 = qf.c.f30553c;
                                                if (context7 != null) {
                                                    try {
                                                        objI8 = context7.getString(R.string.c109b_check_in_play);
                                                    } catch (Throwable th8) {
                                                        objI8 = n5.i(th8);
                                                    }
                                                    str5 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                    if (str5 == null) {
                                                        str5 = "Check in Google Play";
                                                    }
                                                } else {
                                                    str5 = "Check in Google Play";
                                                }
                                            } else {
                                                Context context8 = qf.c.f30553c;
                                                if (context8 != null) {
                                                    try {
                                                        objI7 = context8.getString(R.string.p109b_fix_in_play);
                                                    } catch (Throwable th9) {
                                                        objI7 = n5.i(th9);
                                                    }
                                                    str5 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                    if (str5 == null) {
                                                        str5 = "Fix it in Google Play";
                                                    }
                                                } else {
                                                    str5 = "Fix it in Google Play";
                                                }
                                            }
                                            of.l.b(str5, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                        }
                                        break;
                                    default:
                                        o3 o3Var2 = sub;
                                        kg.a aVar2 = onManage;
                                        x.t StatusCard2 = (x.t) obj2;
                                        l0.o oVar3 = (l0.o) obj3;
                                        int iIntValue3 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                        if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                            oVar3.Q();
                                        } else {
                                            sg.i iVar2 = q2.f30958a;
                                            String strB2 = q2.b(o3Var2.f30871a);
                                            a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                            p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                        }
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        }), oVar, 24630);
                        oVar.s(false);
                    } else {
                        c3Var = sub.f30871a;
                        if (c3Var == c3.f30567e) {
                            oVar.W(-1807871487);
                            long j17 = of.k.f28737o;
                            fVarB2 = a5.f3204d;
                            if (fVarB2 == null) {
                                h1.e eVar3 = new h1.e("Filled.PauseCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i110 = h1.i0.f23008a;
                                d1.o0 o0Var3 = new d1.o0(d1.u.f19344b);
                                h1.g gVarG3 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                gVarG3.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                gVarG3.l(4.48f, 10.0f, 10.0f, 10.0f);
                                gVarG3.l(10.0f, -4.48f, 10.0f, -10.0f);
                                gVarG3.k(17.52f, 2.0f, 12.0f, 2.0f);
                                gVarG3.c();
                                gVarG3.j(11.0f, 16.0f);
                                gVarG3.f(9.0f);
                                gVarG3.n(8.0f);
                                gVarG3.g(2.0f);
                                gVarG3.n(16.0f);
                                gVarG3.c();
                                gVarG3.j(15.0f, 16.0f);
                                gVarG3.g(-2.0f);
                                gVarG3.n(8.0f);
                                gVarG3.g(2.0f);
                                gVarG3.n(16.0f);
                                gVarG3.c();
                                h1.e.a(eVar3, gVarG3.f22978a, o0Var3);
                                fVarB2 = eVar3.b();
                                a5.f3204d = fVarB2;
                            }
                            h1.f fVar2 = fVarB2;
                            if (z2) {
                                context3 = qf.c.f30553c;
                                if (context3 != null) {
                                    objI4 = context3.getString(R.string.c109p_sub_paused_title);
                                    if (objI4 instanceof vf.h) {
                                        objI4 = null;
                                    }
                                    str2 = (String) objI4;
                                    if (str2 == null) {
                                        str2 = "Subscription is paused";
                                    }
                                } else {
                                    str2 = "Subscription is paused";
                                }
                            } else {
                                context2 = qf.c.f30553c;
                                if (context2 != null) {
                                    objI3 = context2.getString(R.string.b109_suspended_title);
                                    if (objI3 instanceof vf.h) {
                                        objI3 = null;
                                    }
                                    str2 = (String) objI3;
                                    if (str2 == null) {
                                        str2 = "Premium is paused";
                                    }
                                } else {
                                    str2 = "Premium is paused";
                                }
                            }
                            final int i111 = 1;
                            C(j17, j17, fVar2, str2, t0.f.b(oVar, -851228654, new kg.f() { // from class: ef.l0
                                /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                                /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                                @Override // kg.f
                                public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                    String str5;
                                    Object objI7;
                                    Object objI8;
                                    switch (i111) {
                                        case 0:
                                            o3 o3Var = sub;
                                            kg.a aVar = onManage;
                                            x.t StatusCard = (x.t) obj2;
                                            l0.o oVar2 = (l0.o) obj3;
                                            int iIntValue2 = ((Integer) obj4).intValue();
                                            kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                            if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                                                oVar2.Q();
                                            } else {
                                                sg.i iVar = q2.f30958a;
                                                String strB = q2.b(o3Var.f30871a);
                                                a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                                c3 payment2 = o3Var.f30871a;
                                                kotlin.jvm.internal.m.f(payment2, "payment");
                                                if (payment2 == c3.C) {
                                                    Context context7 = qf.c.f30553c;
                                                    if (context7 != null) {
                                                        try {
                                                            objI8 = context7.getString(R.string.c109b_check_in_play);
                                                        } catch (Throwable th8) {
                                                            objI8 = n5.i(th8);
                                                        }
                                                        str5 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                        if (str5 == null) {
                                                            str5 = "Check in Google Play";
                                                        }
                                                    } else {
                                                        str5 = "Check in Google Play";
                                                    }
                                                } else {
                                                    Context context8 = qf.c.f30553c;
                                                    if (context8 != null) {
                                                        try {
                                                            objI7 = context8.getString(R.string.p109b_fix_in_play);
                                                        } catch (Throwable th9) {
                                                            objI7 = n5.i(th9);
                                                        }
                                                        str5 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                        if (str5 == null) {
                                                            str5 = "Fix it in Google Play";
                                                        }
                                                    } else {
                                                        str5 = "Fix it in Google Play";
                                                    }
                                                }
                                                of.l.b(str5, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                            }
                                            break;
                                        default:
                                            o3 o3Var2 = sub;
                                            kg.a aVar2 = onManage;
                                            x.t StatusCard2 = (x.t) obj2;
                                            l0.o oVar3 = (l0.o) obj3;
                                            int iIntValue3 = ((Integer) obj4).intValue();
                                            kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                            if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                oVar3.Q();
                                            } else {
                                                sg.i iVar2 = q2.f30958a;
                                                String strB2 = q2.b(o3Var2.f30871a);
                                                a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                                p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                            }
                                            break;
                                    }
                                    return vf.r.f34459a;
                                }
                            }), oVar, 24630);
                            oVar.s(false);
                        } else {
                            if (c3Var == c3.f30568f) {
                                oVar.W(-1807859696);
                                long j18 = of.k.f28737o;
                                fVarB = j5.f4033d;
                                if (fVarB == null) {
                                    h1.e eVar4 = new h1.e("Filled.Pending", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    int i21 = h1.i0.f23008a;
                                    d1.o0 o0Var4 = new d1.o0(d1.u.f19344b);
                                    h1.g gVarG4 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                    gVarG4.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                    gVarG4.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
                                    gVarG4.l(10.0f, -4.48f, 10.0f, -10.0f);
                                    gVarG4.d(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
                                    gVarG4.c();
                                    gVarG4.j(7.0f, 13.5f);
                                    gVarG4.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG4.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG4.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG4.d(8.5f, 12.83f, 7.83f, 13.5f, 7.0f, 13.5f);
                                    gVarG4.c();
                                    gVarG4.j(12.0f, 13.5f);
                                    gVarG4.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG4.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG4.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG4.d(13.5f, 12.83f, 12.83f, 13.5f, 12.0f, 13.5f);
                                    gVarG4.c();
                                    gVarG4.j(17.0f, 13.5f);
                                    gVarG4.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG4.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG4.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG4.d(18.5f, 12.83f, 17.83f, 13.5f, 17.0f, 13.5f);
                                    gVarG4.c();
                                    h1.e.a(eVar4, gVarG4.f22978a, o0Var4);
                                    fVarB = eVar4.b();
                                    j5.f4033d = fVarB;
                                }
                                C(j18, j18, fVarB, qf.c.f(R.string.b109_title_pending, "Payment pending"), t0.f.b(oVar, 114334163, new m0(0, onManage, z2)), oVar, 24630);
                                oVar.s(false);
                            } else if (kotlin.jvm.internal.m.a(sub.f30874d, Boolean.TRUE)) {
                                oVar.W(-1807849011);
                                long j19 = of.k.A;
                                h1.f fVarK2 = nh.k();
                                num = sub.f30875e;
                                if (num != null) {
                                    int iIntValue2 = num.intValue();
                                    objArr = new Object[]{num};
                                    Context context7 = qf.c.f30553c;
                                    kotlin.jvm.internal.m.c(context7);
                                    objI2 = context7.getResources().getQuantityString(R.plurals.p109b_trial_days_left, iIntValue2, Arrays.copyOf(objArr, 1));
                                    if (vf.i.b(objI2) != null) {
                                        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 1);
                                        objI2 = String.format("Free trial: %1$d days left", Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
                                    }
                                    str = (String) objI2;
                                } else {
                                    context = qf.c.f30553c;
                                    if (context != null) {
                                        objI = context.getString(R.string.p109b_trial_active);
                                        if (objI instanceof vf.h) {
                                            objI = null;
                                        }
                                        str = (String) objI;
                                        if (str == null) {
                                            str = "Your free trial is running";
                                        }
                                    } else {
                                        str = "Your free trial is running";
                                    }
                                }
                                String str5 = str;
                                boolean z16 = z11;
                                kg.c cVar7 = cVar3;
                                n0 n0Var2 = new n0(sub, cVar7, list3, z16, onManage);
                                cVar4 = cVar7;
                                list4 = list3;
                                z12 = z16;
                                C(j19, j19, fVarK2, str5, t0.f.b(oVar, 1079896980, n0Var2), oVar, 24630);
                                oVar.s(false);
                            } else {
                                list4 = list3;
                                z12 = z11;
                                cVar4 = cVar3;
                                if (z2) {
                                    oVar.W(-207354420);
                                    oVar.s(false);
                                } else {
                                    oVar.W(-207354420);
                                    oVar.s(false);
                                }
                            }
                            z14 = z12;
                            cVar5 = cVar4;
                            list2 = list4;
                        }
                    }
                    list4 = list3;
                    z12 = z11;
                    cVar4 = cVar3;
                    z14 = z12;
                    cVar5 = cVar4;
                    list2 = list4;
                } else {
                    if (i17 != 0) {
                        list3 = wf.t.f35060a;
                    } else {
                        list3 = list2;
                    }
                    i16 = 0;
                    if (i12 != 0) {
                        z11 = false;
                    } else {
                        z11 = z10;
                    }
                    if (i14 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (f21075b.contains(sub.f30871a)) {
                        oVar.W(-1807892962);
                        long j110 = of.k.f28739q;
                        long j111 = of.k.f28748z;
                        obj = null;
                        h1.f fVarI3 = x2.i();
                        payment = sub.f30871a;
                        kotlin.jvm.internal.m.f(payment, "payment");
                        if (payment == c3.C) {
                            context5 = qf.c.f30553c;
                            if (context5 != null) {
                                objI6 = context5.getString(R.string.c109b_not_active_title);
                                if (!(objI6 instanceof vf.h)) {
                                    obj = objI6;
                                }
                                str3 = (String) obj;
                                if (str3 == null) {
                                    str3 = "Subscription not active";
                                }
                            } else {
                                str3 = "Subscription not active";
                            }
                        } else {
                            context4 = qf.c.f30553c;
                            if (context4 != null) {
                                objI5 = context4.getString(R.string.p109b_payment_title);
                                if (!(objI5 instanceof vf.h)) {
                                    obj = objI5;
                                }
                                str3 = (String) obj;
                                if (str3 == null) {
                                    str3 = "Payment didn't go through";
                                }
                            } else {
                                str3 = "Payment didn't go through";
                            }
                        }
                        C(j110, j111, fVarI3, str3, t0.f.b(oVar, -1710128037, new kg.f() { // from class: ef.l0
                            /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                            /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                            @Override // kg.f
                            public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                String str6;
                                Object objI7;
                                Object objI8;
                                switch (i16) {
                                    case 0:
                                        o3 o3Var = sub;
                                        kg.a aVar = onManage;
                                        x.t StatusCard = (x.t) obj2;
                                        l0.o oVar2 = (l0.o) obj3;
                                        int iIntValue3 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                        if ((iIntValue3 & 17) == 16 && oVar2.E()) {
                                            oVar2.Q();
                                        } else {
                                            sg.i iVar = q2.f30958a;
                                            String strB = q2.b(o3Var.f30871a);
                                            a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                            c3 payment2 = o3Var.f30871a;
                                            kotlin.jvm.internal.m.f(payment2, "payment");
                                            if (payment2 == c3.C) {
                                                Context context8 = qf.c.f30553c;
                                                if (context8 != null) {
                                                    try {
                                                        objI8 = context8.getString(R.string.c109b_check_in_play);
                                                    } catch (Throwable th8) {
                                                        objI8 = n5.i(th8);
                                                    }
                                                    str6 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                    if (str6 == null) {
                                                        str6 = "Check in Google Play";
                                                    }
                                                } else {
                                                    str6 = "Check in Google Play";
                                                }
                                            } else {
                                                Context context9 = qf.c.f30553c;
                                                if (context9 != null) {
                                                    try {
                                                        objI7 = context9.getString(R.string.p109b_fix_in_play);
                                                    } catch (Throwable th9) {
                                                        objI7 = n5.i(th9);
                                                    }
                                                    str6 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                    if (str6 == null) {
                                                        str6 = "Fix it in Google Play";
                                                    }
                                                } else {
                                                    str6 = "Fix it in Google Play";
                                                }
                                            }
                                            of.l.b(str6, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                        }
                                        break;
                                    default:
                                        o3 o3Var2 = sub;
                                        kg.a aVar2 = onManage;
                                        x.t StatusCard2 = (x.t) obj2;
                                        l0.o oVar3 = (l0.o) obj3;
                                        int iIntValue4 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                        if ((iIntValue4 & 17) == 16 && oVar3.E()) {
                                            oVar3.Q();
                                        } else {
                                            sg.i iVar2 = q2.f30958a;
                                            String strB2 = q2.b(o3Var2.f30871a);
                                            a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                            p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                        }
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        }), oVar, 24630);
                        oVar.s(false);
                    } else {
                        c3Var = sub.f30871a;
                        if (c3Var == c3.f30567e) {
                            oVar.W(-1807871487);
                            long j112 = of.k.f28737o;
                            fVarB2 = a5.f3204d;
                            if (fVarB2 == null) {
                                h1.e eVar5 = new h1.e("Filled.PauseCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i112 = h1.i0.f23008a;
                                d1.o0 o0Var5 = new d1.o0(d1.u.f19344b);
                                h1.g gVarG5 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                gVarG5.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                gVarG5.l(4.48f, 10.0f, 10.0f, 10.0f);
                                gVarG5.l(10.0f, -4.48f, 10.0f, -10.0f);
                                gVarG5.k(17.52f, 2.0f, 12.0f, 2.0f);
                                gVarG5.c();
                                gVarG5.j(11.0f, 16.0f);
                                gVarG5.f(9.0f);
                                gVarG5.n(8.0f);
                                gVarG5.g(2.0f);
                                gVarG5.n(16.0f);
                                gVarG5.c();
                                gVarG5.j(15.0f, 16.0f);
                                gVarG5.g(-2.0f);
                                gVarG5.n(8.0f);
                                gVarG5.g(2.0f);
                                gVarG5.n(16.0f);
                                gVarG5.c();
                                h1.e.a(eVar5, gVarG5.f22978a, o0Var5);
                                fVarB2 = eVar5.b();
                                a5.f3204d = fVarB2;
                            }
                            h1.f fVar3 = fVarB2;
                            if (z2) {
                                context3 = qf.c.f30553c;
                                if (context3 != null) {
                                    objI4 = context3.getString(R.string.c109p_sub_paused_title);
                                    if (objI4 instanceof vf.h) {
                                        objI4 = null;
                                    }
                                    str2 = (String) objI4;
                                    if (str2 == null) {
                                        str2 = "Subscription is paused";
                                    }
                                } else {
                                    str2 = "Subscription is paused";
                                }
                            } else {
                                context2 = qf.c.f30553c;
                                if (context2 != null) {
                                    objI3 = context2.getString(R.string.b109_suspended_title);
                                    if (objI3 instanceof vf.h) {
                                        objI3 = null;
                                    }
                                    str2 = (String) objI3;
                                    if (str2 == null) {
                                        str2 = "Premium is paused";
                                    }
                                } else {
                                    str2 = "Premium is paused";
                                }
                            }
                            final int i113 = 1;
                            C(j112, j112, fVar3, str2, t0.f.b(oVar, -851228654, new kg.f() { // from class: ef.l0
                                /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                                /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                                @Override // kg.f
                                public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                    String str6;
                                    Object objI7;
                                    Object objI8;
                                    switch (i113) {
                                        case 0:
                                            o3 o3Var = sub;
                                            kg.a aVar = onManage;
                                            x.t StatusCard = (x.t) obj2;
                                            l0.o oVar2 = (l0.o) obj3;
                                            int iIntValue3 = ((Integer) obj4).intValue();
                                            kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                            if ((iIntValue3 & 17) == 16 && oVar2.E()) {
                                                oVar2.Q();
                                            } else {
                                                sg.i iVar = q2.f30958a;
                                                String strB = q2.b(o3Var.f30871a);
                                                a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                                c3 payment2 = o3Var.f30871a;
                                                kotlin.jvm.internal.m.f(payment2, "payment");
                                                if (payment2 == c3.C) {
                                                    Context context8 = qf.c.f30553c;
                                                    if (context8 != null) {
                                                        try {
                                                            objI8 = context8.getString(R.string.c109b_check_in_play);
                                                        } catch (Throwable th8) {
                                                            objI8 = n5.i(th8);
                                                        }
                                                        str6 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                        if (str6 == null) {
                                                            str6 = "Check in Google Play";
                                                        }
                                                    } else {
                                                        str6 = "Check in Google Play";
                                                    }
                                                } else {
                                                    Context context9 = qf.c.f30553c;
                                                    if (context9 != null) {
                                                        try {
                                                            objI7 = context9.getString(R.string.p109b_fix_in_play);
                                                        } catch (Throwable th9) {
                                                            objI7 = n5.i(th9);
                                                        }
                                                        str6 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                        if (str6 == null) {
                                                            str6 = "Fix it in Google Play";
                                                        }
                                                    } else {
                                                        str6 = "Fix it in Google Play";
                                                    }
                                                }
                                                of.l.b(str6, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                            }
                                            break;
                                        default:
                                            o3 o3Var2 = sub;
                                            kg.a aVar2 = onManage;
                                            x.t StatusCard2 = (x.t) obj2;
                                            l0.o oVar3 = (l0.o) obj3;
                                            int iIntValue4 = ((Integer) obj4).intValue();
                                            kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                            if ((iIntValue4 & 17) == 16 && oVar3.E()) {
                                                oVar3.Q();
                                            } else {
                                                sg.i iVar2 = q2.f30958a;
                                                String strB2 = q2.b(o3Var2.f30871a);
                                                a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                                p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                            }
                                            break;
                                    }
                                    return vf.r.f34459a;
                                }
                            }), oVar, 24630);
                            oVar.s(false);
                        } else {
                            if (c3Var == c3.f30568f) {
                                oVar.W(-1807859696);
                                long j113 = of.k.f28737o;
                                fVarB = j5.f4033d;
                                if (fVarB == null) {
                                    h1.e eVar6 = new h1.e("Filled.Pending", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    int i22 = h1.i0.f23008a;
                                    d1.o0 o0Var6 = new d1.o0(d1.u.f19344b);
                                    h1.g gVarG6 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                    gVarG6.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                    gVarG6.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
                                    gVarG6.l(10.0f, -4.48f, 10.0f, -10.0f);
                                    gVarG6.d(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
                                    gVarG6.c();
                                    gVarG6.j(7.0f, 13.5f);
                                    gVarG6.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG6.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG6.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG6.d(8.5f, 12.83f, 7.83f, 13.5f, 7.0f, 13.5f);
                                    gVarG6.c();
                                    gVarG6.j(12.0f, 13.5f);
                                    gVarG6.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG6.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG6.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG6.d(13.5f, 12.83f, 12.83f, 13.5f, 12.0f, 13.5f);
                                    gVarG6.c();
                                    gVarG6.j(17.0f, 13.5f);
                                    gVarG6.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG6.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG6.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG6.d(18.5f, 12.83f, 17.83f, 13.5f, 17.0f, 13.5f);
                                    gVarG6.c();
                                    h1.e.a(eVar6, gVarG6.f22978a, o0Var6);
                                    fVarB = eVar6.b();
                                    j5.f4033d = fVarB;
                                }
                                C(j113, j113, fVarB, qf.c.f(R.string.b109_title_pending, "Payment pending"), t0.f.b(oVar, 114334163, new m0(0, onManage, z2)), oVar, 24630);
                                oVar.s(false);
                            } else if (kotlin.jvm.internal.m.a(sub.f30874d, Boolean.TRUE)) {
                                oVar.W(-1807849011);
                                long j114 = of.k.A;
                                h1.f fVarK3 = nh.k();
                                num = sub.f30875e;
                                if (num != null) {
                                    int iIntValue3 = num.intValue();
                                    objArr = new Object[]{num};
                                    Context context8 = qf.c.f30553c;
                                    kotlin.jvm.internal.m.c(context8);
                                    objI2 = context8.getResources().getQuantityString(R.plurals.p109b_trial_days_left, iIntValue3, Arrays.copyOf(objArr, 1));
                                    if (vf.i.b(objI2) != null) {
                                        Object[] objArrCopyOf3 = Arrays.copyOf(objArr, 1);
                                        objI2 = String.format("Free trial: %1$d days left", Arrays.copyOf(objArrCopyOf3, objArrCopyOf3.length));
                                    }
                                    str = (String) objI2;
                                } else {
                                    context = qf.c.f30553c;
                                    if (context != null) {
                                        objI = context.getString(R.string.p109b_trial_active);
                                        if (objI instanceof vf.h) {
                                            objI = null;
                                        }
                                        str = (String) objI;
                                        if (str == null) {
                                            str = "Your free trial is running";
                                        }
                                    } else {
                                        str = "Your free trial is running";
                                    }
                                }
                                String str6 = str;
                                boolean z17 = z11;
                                kg.c cVar8 = cVar3;
                                n0 n0Var3 = new n0(sub, cVar8, list3, z17, onManage);
                                cVar4 = cVar8;
                                list4 = list3;
                                z12 = z17;
                                C(j114, j114, fVarK3, str6, t0.f.b(oVar, 1079896980, n0Var3), oVar, 24630);
                                oVar.s(false);
                            } else {
                                list4 = list3;
                                z12 = z11;
                                cVar4 = cVar3;
                                if (z2) {
                                    oVar.W(-207354420);
                                    oVar.s(false);
                                } else {
                                    oVar.W(-207354420);
                                    oVar.s(false);
                                }
                            }
                            z14 = z12;
                            cVar5 = cVar4;
                            list2 = list4;
                        }
                    }
                    list4 = list3;
                    z12 = z11;
                    cVar4 = cVar3;
                    z14 = z12;
                    cVar5 = cVar4;
                    list2 = list4;
                }
                i1VarW = oVar.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new o0(sub, z2, onManage, list2, z14, cVar5, i4, i10);
                }
            }
            i11 |= 24576;
            z10 = z8;
            i14 = i10 & 32;
            if (i14 != 0) {
                if ((196608 & i4) == 0) {
                    cVar2 = cVar;
                    if (oVar.i(cVar2)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i11 |= i15;
                }
                if ((74899 & i11) == 74898) {
                    if (i17 != 0) {
                        list3 = wf.t.f35060a;
                    } else {
                        list3 = list2;
                    }
                    i16 = 0;
                    if (i12 != 0) {
                        z11 = false;
                    } else {
                        z11 = z10;
                    }
                    if (i14 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (f21075b.contains(sub.f30871a)) {
                        oVar.W(-1807892962);
                        long j115 = of.k.f28739q;
                        long j116 = of.k.f28748z;
                        obj = null;
                        h1.f fVarI4 = x2.i();
                        payment = sub.f30871a;
                        kotlin.jvm.internal.m.f(payment, "payment");
                        if (payment == c3.C) {
                            context5 = qf.c.f30553c;
                            if (context5 != null) {
                                objI6 = context5.getString(R.string.c109b_not_active_title);
                                if (!(objI6 instanceof vf.h)) {
                                    obj = objI6;
                                }
                                str3 = (String) obj;
                                if (str3 == null) {
                                    str3 = "Subscription not active";
                                }
                            } else {
                                str3 = "Subscription not active";
                            }
                        } else {
                            context4 = qf.c.f30553c;
                            if (context4 != null) {
                                objI5 = context4.getString(R.string.p109b_payment_title);
                                if (!(objI5 instanceof vf.h)) {
                                    obj = objI5;
                                }
                                str3 = (String) obj;
                                if (str3 == null) {
                                    str3 = "Payment didn't go through";
                                }
                            } else {
                                str3 = "Payment didn't go through";
                            }
                        }
                        C(j115, j116, fVarI4, str3, t0.f.b(oVar, -1710128037, new kg.f() { // from class: ef.l0
                            /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                            /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                            @Override // kg.f
                            public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                String str7;
                                Object objI7;
                                Object objI8;
                                switch (i16) {
                                    case 0:
                                        o3 o3Var = sub;
                                        kg.a aVar = onManage;
                                        x.t StatusCard = (x.t) obj2;
                                        l0.o oVar2 = (l0.o) obj3;
                                        int iIntValue4 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                        if ((iIntValue4 & 17) == 16 && oVar2.E()) {
                                            oVar2.Q();
                                        } else {
                                            sg.i iVar = q2.f30958a;
                                            String strB = q2.b(o3Var.f30871a);
                                            a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                            c3 payment2 = o3Var.f30871a;
                                            kotlin.jvm.internal.m.f(payment2, "payment");
                                            if (payment2 == c3.C) {
                                                Context context9 = qf.c.f30553c;
                                                if (context9 != null) {
                                                    try {
                                                        objI8 = context9.getString(R.string.c109b_check_in_play);
                                                    } catch (Throwable th8) {
                                                        objI8 = n5.i(th8);
                                                    }
                                                    str7 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                    if (str7 == null) {
                                                        str7 = "Check in Google Play";
                                                    }
                                                } else {
                                                    str7 = "Check in Google Play";
                                                }
                                            } else {
                                                Context context10 = qf.c.f30553c;
                                                if (context10 != null) {
                                                    try {
                                                        objI7 = context10.getString(R.string.p109b_fix_in_play);
                                                    } catch (Throwable th9) {
                                                        objI7 = n5.i(th9);
                                                    }
                                                    str7 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                    if (str7 == null) {
                                                        str7 = "Fix it in Google Play";
                                                    }
                                                } else {
                                                    str7 = "Fix it in Google Play";
                                                }
                                            }
                                            of.l.b(str7, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                        }
                                        break;
                                    default:
                                        o3 o3Var2 = sub;
                                        kg.a aVar2 = onManage;
                                        x.t StatusCard2 = (x.t) obj2;
                                        l0.o oVar3 = (l0.o) obj3;
                                        int iIntValue5 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                        if ((iIntValue5 & 17) == 16 && oVar3.E()) {
                                            oVar3.Q();
                                        } else {
                                            sg.i iVar2 = q2.f30958a;
                                            String strB2 = q2.b(o3Var2.f30871a);
                                            a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                            p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                        }
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        }), oVar, 24630);
                        oVar.s(false);
                    } else {
                        c3Var = sub.f30871a;
                        if (c3Var == c3.f30567e) {
                            oVar.W(-1807871487);
                            long j117 = of.k.f28737o;
                            fVarB2 = a5.f3204d;
                            if (fVarB2 == null) {
                                h1.e eVar7 = new h1.e("Filled.PauseCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i114 = h1.i0.f23008a;
                                d1.o0 o0Var7 = new d1.o0(d1.u.f19344b);
                                h1.g gVarG7 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                gVarG7.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                gVarG7.l(4.48f, 10.0f, 10.0f, 10.0f);
                                gVarG7.l(10.0f, -4.48f, 10.0f, -10.0f);
                                gVarG7.k(17.52f, 2.0f, 12.0f, 2.0f);
                                gVarG7.c();
                                gVarG7.j(11.0f, 16.0f);
                                gVarG7.f(9.0f);
                                gVarG7.n(8.0f);
                                gVarG7.g(2.0f);
                                gVarG7.n(16.0f);
                                gVarG7.c();
                                gVarG7.j(15.0f, 16.0f);
                                gVarG7.g(-2.0f);
                                gVarG7.n(8.0f);
                                gVarG7.g(2.0f);
                                gVarG7.n(16.0f);
                                gVarG7.c();
                                h1.e.a(eVar7, gVarG7.f22978a, o0Var7);
                                fVarB2 = eVar7.b();
                                a5.f3204d = fVarB2;
                            }
                            h1.f fVar4 = fVarB2;
                            if (z2) {
                                context3 = qf.c.f30553c;
                                if (context3 != null) {
                                    objI4 = context3.getString(R.string.c109p_sub_paused_title);
                                    if (objI4 instanceof vf.h) {
                                        objI4 = null;
                                    }
                                    str2 = (String) objI4;
                                    if (str2 == null) {
                                        str2 = "Subscription is paused";
                                    }
                                } else {
                                    str2 = "Subscription is paused";
                                }
                            } else {
                                context2 = qf.c.f30553c;
                                if (context2 != null) {
                                    objI3 = context2.getString(R.string.b109_suspended_title);
                                    if (objI3 instanceof vf.h) {
                                        objI3 = null;
                                    }
                                    str2 = (String) objI3;
                                    if (str2 == null) {
                                        str2 = "Premium is paused";
                                    }
                                } else {
                                    str2 = "Premium is paused";
                                }
                            }
                            final int i115 = 1;
                            C(j117, j117, fVar4, str2, t0.f.b(oVar, -851228654, new kg.f() { // from class: ef.l0
                                /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                                /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                                @Override // kg.f
                                public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                    String str7;
                                    Object objI7;
                                    Object objI8;
                                    switch (i115) {
                                        case 0:
                                            o3 o3Var = sub;
                                            kg.a aVar = onManage;
                                            x.t StatusCard = (x.t) obj2;
                                            l0.o oVar2 = (l0.o) obj3;
                                            int iIntValue4 = ((Integer) obj4).intValue();
                                            kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                            if ((iIntValue4 & 17) == 16 && oVar2.E()) {
                                                oVar2.Q();
                                            } else {
                                                sg.i iVar = q2.f30958a;
                                                String strB = q2.b(o3Var.f30871a);
                                                a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                                c3 payment2 = o3Var.f30871a;
                                                kotlin.jvm.internal.m.f(payment2, "payment");
                                                if (payment2 == c3.C) {
                                                    Context context9 = qf.c.f30553c;
                                                    if (context9 != null) {
                                                        try {
                                                            objI8 = context9.getString(R.string.c109b_check_in_play);
                                                        } catch (Throwable th8) {
                                                            objI8 = n5.i(th8);
                                                        }
                                                        str7 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                        if (str7 == null) {
                                                            str7 = "Check in Google Play";
                                                        }
                                                    } else {
                                                        str7 = "Check in Google Play";
                                                    }
                                                } else {
                                                    Context context10 = qf.c.f30553c;
                                                    if (context10 != null) {
                                                        try {
                                                            objI7 = context10.getString(R.string.p109b_fix_in_play);
                                                        } catch (Throwable th9) {
                                                            objI7 = n5.i(th9);
                                                        }
                                                        str7 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                        if (str7 == null) {
                                                            str7 = "Fix it in Google Play";
                                                        }
                                                    } else {
                                                        str7 = "Fix it in Google Play";
                                                    }
                                                }
                                                of.l.b(str7, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                            }
                                            break;
                                        default:
                                            o3 o3Var2 = sub;
                                            kg.a aVar2 = onManage;
                                            x.t StatusCard2 = (x.t) obj2;
                                            l0.o oVar3 = (l0.o) obj3;
                                            int iIntValue5 = ((Integer) obj4).intValue();
                                            kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                            if ((iIntValue5 & 17) == 16 && oVar3.E()) {
                                                oVar3.Q();
                                            } else {
                                                sg.i iVar2 = q2.f30958a;
                                                String strB2 = q2.b(o3Var2.f30871a);
                                                a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                                p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                            }
                                            break;
                                    }
                                    return vf.r.f34459a;
                                }
                            }), oVar, 24630);
                            oVar.s(false);
                        } else {
                            if (c3Var == c3.f30568f) {
                                oVar.W(-1807859696);
                                long j118 = of.k.f28737o;
                                fVarB = j5.f4033d;
                                if (fVarB == null) {
                                    h1.e eVar8 = new h1.e("Filled.Pending", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    int i23 = h1.i0.f23008a;
                                    d1.o0 o0Var8 = new d1.o0(d1.u.f19344b);
                                    h1.g gVarG8 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                    gVarG8.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                    gVarG8.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
                                    gVarG8.l(10.0f, -4.48f, 10.0f, -10.0f);
                                    gVarG8.d(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
                                    gVarG8.c();
                                    gVarG8.j(7.0f, 13.5f);
                                    gVarG8.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG8.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG8.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG8.d(8.5f, 12.83f, 7.83f, 13.5f, 7.0f, 13.5f);
                                    gVarG8.c();
                                    gVarG8.j(12.0f, 13.5f);
                                    gVarG8.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG8.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG8.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG8.d(13.5f, 12.83f, 12.83f, 13.5f, 12.0f, 13.5f);
                                    gVarG8.c();
                                    gVarG8.j(17.0f, 13.5f);
                                    gVarG8.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG8.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG8.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG8.d(18.5f, 12.83f, 17.83f, 13.5f, 17.0f, 13.5f);
                                    gVarG8.c();
                                    h1.e.a(eVar8, gVarG8.f22978a, o0Var8);
                                    fVarB = eVar8.b();
                                    j5.f4033d = fVarB;
                                }
                                C(j118, j118, fVarB, qf.c.f(R.string.b109_title_pending, "Payment pending"), t0.f.b(oVar, 114334163, new m0(0, onManage, z2)), oVar, 24630);
                                oVar.s(false);
                            } else if (kotlin.jvm.internal.m.a(sub.f30874d, Boolean.TRUE)) {
                                oVar.W(-1807849011);
                                long j119 = of.k.A;
                                h1.f fVarK4 = nh.k();
                                num = sub.f30875e;
                                if (num != null) {
                                    int iIntValue4 = num.intValue();
                                    objArr = new Object[]{num};
                                    Context context9 = qf.c.f30553c;
                                    kotlin.jvm.internal.m.c(context9);
                                    objI2 = context9.getResources().getQuantityString(R.plurals.p109b_trial_days_left, iIntValue4, Arrays.copyOf(objArr, 1));
                                    if (vf.i.b(objI2) != null) {
                                        Object[] objArrCopyOf4 = Arrays.copyOf(objArr, 1);
                                        objI2 = String.format("Free trial: %1$d days left", Arrays.copyOf(objArrCopyOf4, objArrCopyOf4.length));
                                    }
                                    str = (String) objI2;
                                } else {
                                    context = qf.c.f30553c;
                                    if (context != null) {
                                        objI = context.getString(R.string.p109b_trial_active);
                                        if (objI instanceof vf.h) {
                                            objI = null;
                                        }
                                        str = (String) objI;
                                        if (str == null) {
                                            str = "Your free trial is running";
                                        }
                                    } else {
                                        str = "Your free trial is running";
                                    }
                                }
                                String str7 = str;
                                boolean z18 = z11;
                                kg.c cVar9 = cVar3;
                                n0 n0Var4 = new n0(sub, cVar9, list3, z18, onManage);
                                cVar4 = cVar9;
                                list4 = list3;
                                z12 = z18;
                                C(j119, j119, fVarK4, str7, t0.f.b(oVar, 1079896980, n0Var4), oVar, 24630);
                                oVar.s(false);
                            } else {
                                list4 = list3;
                                z12 = z11;
                                cVar4 = cVar3;
                                if (z2) {
                                    oVar.W(-207354420);
                                    oVar.s(false);
                                } else {
                                    oVar.W(-207354420);
                                    oVar.s(false);
                                }
                            }
                            z14 = z12;
                            cVar5 = cVar4;
                            list2 = list4;
                        }
                    }
                    list4 = list3;
                    z12 = z11;
                    cVar4 = cVar3;
                    z14 = z12;
                    cVar5 = cVar4;
                    list2 = list4;
                } else {
                    if (i17 != 0) {
                        list3 = wf.t.f35060a;
                    } else {
                        list3 = list2;
                    }
                    i16 = 0;
                    if (i12 != 0) {
                        z11 = false;
                    } else {
                        z11 = z10;
                    }
                    if (i14 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (f21075b.contains(sub.f30871a)) {
                        oVar.W(-1807892962);
                        long j1110 = of.k.f28739q;
                        long j1111 = of.k.f28748z;
                        obj = null;
                        h1.f fVarI5 = x2.i();
                        payment = sub.f30871a;
                        kotlin.jvm.internal.m.f(payment, "payment");
                        if (payment == c3.C) {
                            context5 = qf.c.f30553c;
                            if (context5 != null) {
                                objI6 = context5.getString(R.string.c109b_not_active_title);
                                if (!(objI6 instanceof vf.h)) {
                                    obj = objI6;
                                }
                                str3 = (String) obj;
                                if (str3 == null) {
                                    str3 = "Subscription not active";
                                }
                            } else {
                                str3 = "Subscription not active";
                            }
                        } else {
                            context4 = qf.c.f30553c;
                            if (context4 != null) {
                                objI5 = context4.getString(R.string.p109b_payment_title);
                                if (!(objI5 instanceof vf.h)) {
                                    obj = objI5;
                                }
                                str3 = (String) obj;
                                if (str3 == null) {
                                    str3 = "Payment didn't go through";
                                }
                            } else {
                                str3 = "Payment didn't go through";
                            }
                        }
                        C(j1110, j1111, fVarI5, str3, t0.f.b(oVar, -1710128037, new kg.f() { // from class: ef.l0
                            /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                            /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                            @Override // kg.f
                            public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                String str8;
                                Object objI7;
                                Object objI8;
                                switch (i16) {
                                    case 0:
                                        o3 o3Var = sub;
                                        kg.a aVar = onManage;
                                        x.t StatusCard = (x.t) obj2;
                                        l0.o oVar2 = (l0.o) obj3;
                                        int iIntValue5 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                        if ((iIntValue5 & 17) == 16 && oVar2.E()) {
                                            oVar2.Q();
                                        } else {
                                            sg.i iVar = q2.f30958a;
                                            String strB = q2.b(o3Var.f30871a);
                                            a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                            c3 payment2 = o3Var.f30871a;
                                            kotlin.jvm.internal.m.f(payment2, "payment");
                                            if (payment2 == c3.C) {
                                                Context context10 = qf.c.f30553c;
                                                if (context10 != null) {
                                                    try {
                                                        objI8 = context10.getString(R.string.c109b_check_in_play);
                                                    } catch (Throwable th8) {
                                                        objI8 = n5.i(th8);
                                                    }
                                                    str8 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                    if (str8 == null) {
                                                        str8 = "Check in Google Play";
                                                    }
                                                } else {
                                                    str8 = "Check in Google Play";
                                                }
                                            } else {
                                                Context context11 = qf.c.f30553c;
                                                if (context11 != null) {
                                                    try {
                                                        objI7 = context11.getString(R.string.p109b_fix_in_play);
                                                    } catch (Throwable th9) {
                                                        objI7 = n5.i(th9);
                                                    }
                                                    str8 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                    if (str8 == null) {
                                                        str8 = "Fix it in Google Play";
                                                    }
                                                } else {
                                                    str8 = "Fix it in Google Play";
                                                }
                                            }
                                            of.l.b(str8, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                        }
                                        break;
                                    default:
                                        o3 o3Var2 = sub;
                                        kg.a aVar2 = onManage;
                                        x.t StatusCard2 = (x.t) obj2;
                                        l0.o oVar3 = (l0.o) obj3;
                                        int iIntValue6 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                        if ((iIntValue6 & 17) == 16 && oVar3.E()) {
                                            oVar3.Q();
                                        } else {
                                            sg.i iVar2 = q2.f30958a;
                                            String strB2 = q2.b(o3Var2.f30871a);
                                            a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                            p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                        }
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        }), oVar, 24630);
                        oVar.s(false);
                    } else {
                        c3Var = sub.f30871a;
                        if (c3Var == c3.f30567e) {
                            oVar.W(-1807871487);
                            long j1112 = of.k.f28737o;
                            fVarB2 = a5.f3204d;
                            if (fVarB2 == null) {
                                h1.e eVar9 = new h1.e("Filled.PauseCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i116 = h1.i0.f23008a;
                                d1.o0 o0Var9 = new d1.o0(d1.u.f19344b);
                                h1.g gVarG9 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                gVarG9.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                gVarG9.l(4.48f, 10.0f, 10.0f, 10.0f);
                                gVarG9.l(10.0f, -4.48f, 10.0f, -10.0f);
                                gVarG9.k(17.52f, 2.0f, 12.0f, 2.0f);
                                gVarG9.c();
                                gVarG9.j(11.0f, 16.0f);
                                gVarG9.f(9.0f);
                                gVarG9.n(8.0f);
                                gVarG9.g(2.0f);
                                gVarG9.n(16.0f);
                                gVarG9.c();
                                gVarG9.j(15.0f, 16.0f);
                                gVarG9.g(-2.0f);
                                gVarG9.n(8.0f);
                                gVarG9.g(2.0f);
                                gVarG9.n(16.0f);
                                gVarG9.c();
                                h1.e.a(eVar9, gVarG9.f22978a, o0Var9);
                                fVarB2 = eVar9.b();
                                a5.f3204d = fVarB2;
                            }
                            h1.f fVar5 = fVarB2;
                            if (z2) {
                                context3 = qf.c.f30553c;
                                if (context3 != null) {
                                    objI4 = context3.getString(R.string.c109p_sub_paused_title);
                                    if (objI4 instanceof vf.h) {
                                        objI4 = null;
                                    }
                                    str2 = (String) objI4;
                                    if (str2 == null) {
                                        str2 = "Subscription is paused";
                                    }
                                } else {
                                    str2 = "Subscription is paused";
                                }
                            } else {
                                context2 = qf.c.f30553c;
                                if (context2 != null) {
                                    objI3 = context2.getString(R.string.b109_suspended_title);
                                    if (objI3 instanceof vf.h) {
                                        objI3 = null;
                                    }
                                    str2 = (String) objI3;
                                    if (str2 == null) {
                                        str2 = "Premium is paused";
                                    }
                                } else {
                                    str2 = "Premium is paused";
                                }
                            }
                            final int i117 = 1;
                            C(j1112, j1112, fVar5, str2, t0.f.b(oVar, -851228654, new kg.f() { // from class: ef.l0
                                /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                                /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                                @Override // kg.f
                                public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                    String str8;
                                    Object objI7;
                                    Object objI8;
                                    switch (i117) {
                                        case 0:
                                            o3 o3Var = sub;
                                            kg.a aVar = onManage;
                                            x.t StatusCard = (x.t) obj2;
                                            l0.o oVar2 = (l0.o) obj3;
                                            int iIntValue5 = ((Integer) obj4).intValue();
                                            kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                            if ((iIntValue5 & 17) == 16 && oVar2.E()) {
                                                oVar2.Q();
                                            } else {
                                                sg.i iVar = q2.f30958a;
                                                String strB = q2.b(o3Var.f30871a);
                                                a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                                c3 payment2 = o3Var.f30871a;
                                                kotlin.jvm.internal.m.f(payment2, "payment");
                                                if (payment2 == c3.C) {
                                                    Context context10 = qf.c.f30553c;
                                                    if (context10 != null) {
                                                        try {
                                                            objI8 = context10.getString(R.string.c109b_check_in_play);
                                                        } catch (Throwable th8) {
                                                            objI8 = n5.i(th8);
                                                        }
                                                        str8 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                        if (str8 == null) {
                                                            str8 = "Check in Google Play";
                                                        }
                                                    } else {
                                                        str8 = "Check in Google Play";
                                                    }
                                                } else {
                                                    Context context11 = qf.c.f30553c;
                                                    if (context11 != null) {
                                                        try {
                                                            objI7 = context11.getString(R.string.p109b_fix_in_play);
                                                        } catch (Throwable th9) {
                                                            objI7 = n5.i(th9);
                                                        }
                                                        str8 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                        if (str8 == null) {
                                                            str8 = "Fix it in Google Play";
                                                        }
                                                    } else {
                                                        str8 = "Fix it in Google Play";
                                                    }
                                                }
                                                of.l.b(str8, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                            }
                                            break;
                                        default:
                                            o3 o3Var2 = sub;
                                            kg.a aVar2 = onManage;
                                            x.t StatusCard2 = (x.t) obj2;
                                            l0.o oVar3 = (l0.o) obj3;
                                            int iIntValue6 = ((Integer) obj4).intValue();
                                            kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                            if ((iIntValue6 & 17) == 16 && oVar3.E()) {
                                                oVar3.Q();
                                            } else {
                                                sg.i iVar2 = q2.f30958a;
                                                String strB2 = q2.b(o3Var2.f30871a);
                                                a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                                p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                            }
                                            break;
                                    }
                                    return vf.r.f34459a;
                                }
                            }), oVar, 24630);
                            oVar.s(false);
                        } else {
                            if (c3Var == c3.f30568f) {
                                oVar.W(-1807859696);
                                long j1113 = of.k.f28737o;
                                fVarB = j5.f4033d;
                                if (fVarB == null) {
                                    h1.e eVar10 = new h1.e("Filled.Pending", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    int i24 = h1.i0.f23008a;
                                    d1.o0 o0Var10 = new d1.o0(d1.u.f19344b);
                                    h1.g gVarG10 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                    gVarG10.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                    gVarG10.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
                                    gVarG10.l(10.0f, -4.48f, 10.0f, -10.0f);
                                    gVarG10.d(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
                                    gVarG10.c();
                                    gVarG10.j(7.0f, 13.5f);
                                    gVarG10.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG10.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG10.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG10.d(8.5f, 12.83f, 7.83f, 13.5f, 7.0f, 13.5f);
                                    gVarG10.c();
                                    gVarG10.j(12.0f, 13.5f);
                                    gVarG10.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG10.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG10.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG10.d(13.5f, 12.83f, 12.83f, 13.5f, 12.0f, 13.5f);
                                    gVarG10.c();
                                    gVarG10.j(17.0f, 13.5f);
                                    gVarG10.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG10.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG10.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG10.d(18.5f, 12.83f, 17.83f, 13.5f, 17.0f, 13.5f);
                                    gVarG10.c();
                                    h1.e.a(eVar10, gVarG10.f22978a, o0Var10);
                                    fVarB = eVar10.b();
                                    j5.f4033d = fVarB;
                                }
                                C(j1113, j1113, fVarB, qf.c.f(R.string.b109_title_pending, "Payment pending"), t0.f.b(oVar, 114334163, new m0(0, onManage, z2)), oVar, 24630);
                                oVar.s(false);
                            } else if (kotlin.jvm.internal.m.a(sub.f30874d, Boolean.TRUE)) {
                                oVar.W(-1807849011);
                                long j1114 = of.k.A;
                                h1.f fVarK5 = nh.k();
                                num = sub.f30875e;
                                if (num != null) {
                                    int iIntValue5 = num.intValue();
                                    objArr = new Object[]{num};
                                    Context context10 = qf.c.f30553c;
                                    kotlin.jvm.internal.m.c(context10);
                                    objI2 = context10.getResources().getQuantityString(R.plurals.p109b_trial_days_left, iIntValue5, Arrays.copyOf(objArr, 1));
                                    if (vf.i.b(objI2) != null) {
                                        Object[] objArrCopyOf5 = Arrays.copyOf(objArr, 1);
                                        objI2 = String.format("Free trial: %1$d days left", Arrays.copyOf(objArrCopyOf5, objArrCopyOf5.length));
                                    }
                                    str = (String) objI2;
                                } else {
                                    context = qf.c.f30553c;
                                    if (context != null) {
                                        objI = context.getString(R.string.p109b_trial_active);
                                        if (objI instanceof vf.h) {
                                            objI = null;
                                        }
                                        str = (String) objI;
                                        if (str == null) {
                                            str = "Your free trial is running";
                                        }
                                    } else {
                                        str = "Your free trial is running";
                                    }
                                }
                                String str8 = str;
                                boolean z19 = z11;
                                kg.c cVar10 = cVar3;
                                n0 n0Var5 = new n0(sub, cVar10, list3, z19, onManage);
                                cVar4 = cVar10;
                                list4 = list3;
                                z12 = z19;
                                C(j1114, j1114, fVarK5, str8, t0.f.b(oVar, 1079896980, n0Var5), oVar, 24630);
                                oVar.s(false);
                            } else {
                                list4 = list3;
                                z12 = z11;
                                cVar4 = cVar3;
                                if (z2) {
                                    oVar.W(-207354420);
                                    oVar.s(false);
                                } else {
                                    oVar.W(-207354420);
                                    oVar.s(false);
                                }
                            }
                            z14 = z12;
                            cVar5 = cVar4;
                            list2 = list4;
                        }
                    }
                    list4 = list3;
                    z12 = z11;
                    cVar4 = cVar3;
                    z14 = z12;
                    cVar5 = cVar4;
                    list2 = list4;
                }
                i1VarW = oVar.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new o0(sub, z2, onManage, list2, z14, cVar5, i4, i10);
                }
            }
            i11 |= 196608;
            cVar2 = cVar;
            if ((74899 & i11) == 74898) {
                if (i17 != 0) {
                    list3 = wf.t.f35060a;
                } else {
                    list3 = list2;
                }
                i16 = 0;
                if (i12 != 0) {
                    z11 = false;
                } else {
                    z11 = z10;
                }
                if (i14 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar2;
                }
                if (f21075b.contains(sub.f30871a)) {
                    oVar.W(-1807892962);
                    long j1115 = of.k.f28739q;
                    long j1116 = of.k.f28748z;
                    obj = null;
                    h1.f fVarI6 = x2.i();
                    payment = sub.f30871a;
                    kotlin.jvm.internal.m.f(payment, "payment");
                    if (payment == c3.C) {
                        context5 = qf.c.f30553c;
                        if (context5 != null) {
                            objI6 = context5.getString(R.string.c109b_not_active_title);
                            if (!(objI6 instanceof vf.h)) {
                                obj = objI6;
                            }
                            str3 = (String) obj;
                            if (str3 == null) {
                                str3 = "Subscription not active";
                            }
                        } else {
                            str3 = "Subscription not active";
                        }
                    } else {
                        context4 = qf.c.f30553c;
                        if (context4 != null) {
                            objI5 = context4.getString(R.string.p109b_payment_title);
                            if (!(objI5 instanceof vf.h)) {
                                obj = objI5;
                            }
                            str3 = (String) obj;
                            if (str3 == null) {
                                str3 = "Payment didn't go through";
                            }
                        } else {
                            str3 = "Payment didn't go through";
                        }
                    }
                    C(j1115, j1116, fVarI6, str3, t0.f.b(oVar, -1710128037, new kg.f() { // from class: ef.l0
                        /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                        /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                        @Override // kg.f
                        public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                            String str9;
                            Object objI7;
                            Object objI8;
                            switch (i16) {
                                case 0:
                                    o3 o3Var = sub;
                                    kg.a aVar = onManage;
                                    x.t StatusCard = (x.t) obj2;
                                    l0.o oVar2 = (l0.o) obj3;
                                    int iIntValue6 = ((Integer) obj4).intValue();
                                    kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                    if ((iIntValue6 & 17) == 16 && oVar2.E()) {
                                        oVar2.Q();
                                    } else {
                                        sg.i iVar = q2.f30958a;
                                        String strB = q2.b(o3Var.f30871a);
                                        a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                        c3 payment2 = o3Var.f30871a;
                                        kotlin.jvm.internal.m.f(payment2, "payment");
                                        if (payment2 == c3.C) {
                                            Context context11 = qf.c.f30553c;
                                            if (context11 != null) {
                                                try {
                                                    objI8 = context11.getString(R.string.c109b_check_in_play);
                                                } catch (Throwable th8) {
                                                    objI8 = n5.i(th8);
                                                }
                                                str9 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                if (str9 == null) {
                                                    str9 = "Check in Google Play";
                                                }
                                            } else {
                                                str9 = "Check in Google Play";
                                            }
                                        } else {
                                            Context context12 = qf.c.f30553c;
                                            if (context12 != null) {
                                                try {
                                                    objI7 = context12.getString(R.string.p109b_fix_in_play);
                                                } catch (Throwable th9) {
                                                    objI7 = n5.i(th9);
                                                }
                                                str9 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                if (str9 == null) {
                                                    str9 = "Fix it in Google Play";
                                                }
                                            } else {
                                                str9 = "Fix it in Google Play";
                                            }
                                        }
                                        of.l.b(str9, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                    }
                                    break;
                                default:
                                    o3 o3Var2 = sub;
                                    kg.a aVar2 = onManage;
                                    x.t StatusCard2 = (x.t) obj2;
                                    l0.o oVar3 = (l0.o) obj3;
                                    int iIntValue7 = ((Integer) obj4).intValue();
                                    kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                    if ((iIntValue7 & 17) == 16 && oVar3.E()) {
                                        oVar3.Q();
                                    } else {
                                        sg.i iVar2 = q2.f30958a;
                                        String strB2 = q2.b(o3Var2.f30871a);
                                        a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                        p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                    }
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    }), oVar, 24630);
                    oVar.s(false);
                } else {
                    c3Var = sub.f30871a;
                    if (c3Var == c3.f30567e) {
                        oVar.W(-1807871487);
                        long j1117 = of.k.f28737o;
                        fVarB2 = a5.f3204d;
                        if (fVarB2 == null) {
                            h1.e eVar11 = new h1.e("Filled.PauseCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i118 = h1.i0.f23008a;
                            d1.o0 o0Var11 = new d1.o0(d1.u.f19344b);
                            h1.g gVarG11 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                            gVarG11.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                            gVarG11.l(4.48f, 10.0f, 10.0f, 10.0f);
                            gVarG11.l(10.0f, -4.48f, 10.0f, -10.0f);
                            gVarG11.k(17.52f, 2.0f, 12.0f, 2.0f);
                            gVarG11.c();
                            gVarG11.j(11.0f, 16.0f);
                            gVarG11.f(9.0f);
                            gVarG11.n(8.0f);
                            gVarG11.g(2.0f);
                            gVarG11.n(16.0f);
                            gVarG11.c();
                            gVarG11.j(15.0f, 16.0f);
                            gVarG11.g(-2.0f);
                            gVarG11.n(8.0f);
                            gVarG11.g(2.0f);
                            gVarG11.n(16.0f);
                            gVarG11.c();
                            h1.e.a(eVar11, gVarG11.f22978a, o0Var11);
                            fVarB2 = eVar11.b();
                            a5.f3204d = fVarB2;
                        }
                        h1.f fVar6 = fVarB2;
                        if (z2) {
                            context3 = qf.c.f30553c;
                            if (context3 != null) {
                                objI4 = context3.getString(R.string.c109p_sub_paused_title);
                                if (objI4 instanceof vf.h) {
                                    objI4 = null;
                                }
                                str2 = (String) objI4;
                                if (str2 == null) {
                                    str2 = "Subscription is paused";
                                }
                            } else {
                                str2 = "Subscription is paused";
                            }
                        } else {
                            context2 = qf.c.f30553c;
                            if (context2 != null) {
                                objI3 = context2.getString(R.string.b109_suspended_title);
                                if (objI3 instanceof vf.h) {
                                    objI3 = null;
                                }
                                str2 = (String) objI3;
                                if (str2 == null) {
                                    str2 = "Premium is paused";
                                }
                            } else {
                                str2 = "Premium is paused";
                            }
                        }
                        final int i119 = 1;
                        C(j1117, j1117, fVar6, str2, t0.f.b(oVar, -851228654, new kg.f() { // from class: ef.l0
                            /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                            /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                            @Override // kg.f
                            public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                String str9;
                                Object objI7;
                                Object objI8;
                                switch (i119) {
                                    case 0:
                                        o3 o3Var = sub;
                                        kg.a aVar = onManage;
                                        x.t StatusCard = (x.t) obj2;
                                        l0.o oVar2 = (l0.o) obj3;
                                        int iIntValue6 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                        if ((iIntValue6 & 17) == 16 && oVar2.E()) {
                                            oVar2.Q();
                                        } else {
                                            sg.i iVar = q2.f30958a;
                                            String strB = q2.b(o3Var.f30871a);
                                            a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                            c3 payment2 = o3Var.f30871a;
                                            kotlin.jvm.internal.m.f(payment2, "payment");
                                            if (payment2 == c3.C) {
                                                Context context11 = qf.c.f30553c;
                                                if (context11 != null) {
                                                    try {
                                                        objI8 = context11.getString(R.string.c109b_check_in_play);
                                                    } catch (Throwable th8) {
                                                        objI8 = n5.i(th8);
                                                    }
                                                    str9 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                    if (str9 == null) {
                                                        str9 = "Check in Google Play";
                                                    }
                                                } else {
                                                    str9 = "Check in Google Play";
                                                }
                                            } else {
                                                Context context12 = qf.c.f30553c;
                                                if (context12 != null) {
                                                    try {
                                                        objI7 = context12.getString(R.string.p109b_fix_in_play);
                                                    } catch (Throwable th9) {
                                                        objI7 = n5.i(th9);
                                                    }
                                                    str9 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                    if (str9 == null) {
                                                        str9 = "Fix it in Google Play";
                                                    }
                                                } else {
                                                    str9 = "Fix it in Google Play";
                                                }
                                            }
                                            of.l.b(str9, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                        }
                                        break;
                                    default:
                                        o3 o3Var2 = sub;
                                        kg.a aVar2 = onManage;
                                        x.t StatusCard2 = (x.t) obj2;
                                        l0.o oVar3 = (l0.o) obj3;
                                        int iIntValue7 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                        if ((iIntValue7 & 17) == 16 && oVar3.E()) {
                                            oVar3.Q();
                                        } else {
                                            sg.i iVar2 = q2.f30958a;
                                            String strB2 = q2.b(o3Var2.f30871a);
                                            a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                            p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                        }
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        }), oVar, 24630);
                        oVar.s(false);
                    } else {
                        if (c3Var == c3.f30568f) {
                            oVar.W(-1807859696);
                            long j1118 = of.k.f28737o;
                            fVarB = j5.f4033d;
                            if (fVarB == null) {
                                h1.e eVar12 = new h1.e("Filled.Pending", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i25 = h1.i0.f23008a;
                                d1.o0 o0Var12 = new d1.o0(d1.u.f19344b);
                                h1.g gVarG12 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                gVarG12.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                gVarG12.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
                                gVarG12.l(10.0f, -4.48f, 10.0f, -10.0f);
                                gVarG12.d(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
                                gVarG12.c();
                                gVarG12.j(7.0f, 13.5f);
                                gVarG12.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG12.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG12.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG12.d(8.5f, 12.83f, 7.83f, 13.5f, 7.0f, 13.5f);
                                gVarG12.c();
                                gVarG12.j(12.0f, 13.5f);
                                gVarG12.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG12.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG12.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG12.d(13.5f, 12.83f, 12.83f, 13.5f, 12.0f, 13.5f);
                                gVarG12.c();
                                gVarG12.j(17.0f, 13.5f);
                                gVarG12.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG12.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG12.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG12.d(18.5f, 12.83f, 17.83f, 13.5f, 17.0f, 13.5f);
                                gVarG12.c();
                                h1.e.a(eVar12, gVarG12.f22978a, o0Var12);
                                fVarB = eVar12.b();
                                j5.f4033d = fVarB;
                            }
                            C(j1118, j1118, fVarB, qf.c.f(R.string.b109_title_pending, "Payment pending"), t0.f.b(oVar, 114334163, new m0(0, onManage, z2)), oVar, 24630);
                            oVar.s(false);
                        } else if (kotlin.jvm.internal.m.a(sub.f30874d, Boolean.TRUE)) {
                            oVar.W(-1807849011);
                            long j1119 = of.k.A;
                            h1.f fVarK6 = nh.k();
                            num = sub.f30875e;
                            if (num != null) {
                                int iIntValue6 = num.intValue();
                                objArr = new Object[]{num};
                                Context context11 = qf.c.f30553c;
                                kotlin.jvm.internal.m.c(context11);
                                objI2 = context11.getResources().getQuantityString(R.plurals.p109b_trial_days_left, iIntValue6, Arrays.copyOf(objArr, 1));
                                if (vf.i.b(objI2) != null) {
                                    Object[] objArrCopyOf6 = Arrays.copyOf(objArr, 1);
                                    objI2 = String.format("Free trial: %1$d days left", Arrays.copyOf(objArrCopyOf6, objArrCopyOf6.length));
                                }
                                str = (String) objI2;
                            } else {
                                context = qf.c.f30553c;
                                if (context != null) {
                                    objI = context.getString(R.string.p109b_trial_active);
                                    if (objI instanceof vf.h) {
                                        objI = null;
                                    }
                                    str = (String) objI;
                                    if (str == null) {
                                        str = "Your free trial is running";
                                    }
                                } else {
                                    str = "Your free trial is running";
                                }
                            }
                            String str9 = str;
                            boolean z110 = z11;
                            kg.c cVar11 = cVar3;
                            n0 n0Var6 = new n0(sub, cVar11, list3, z110, onManage);
                            cVar4 = cVar11;
                            list4 = list3;
                            z12 = z110;
                            C(j1119, j1119, fVarK6, str9, t0.f.b(oVar, 1079896980, n0Var6), oVar, 24630);
                            oVar.s(false);
                        } else {
                            list4 = list3;
                            z12 = z11;
                            cVar4 = cVar3;
                            if (z2) {
                                oVar.W(-207354420);
                                oVar.s(false);
                            } else {
                                oVar.W(-207354420);
                                oVar.s(false);
                            }
                        }
                        z14 = z12;
                        cVar5 = cVar4;
                        list2 = list4;
                    }
                }
                list4 = list3;
                z12 = z11;
                cVar4 = cVar3;
                z14 = z12;
                cVar5 = cVar4;
                list2 = list4;
            } else {
                if (i17 != 0) {
                    list3 = wf.t.f35060a;
                } else {
                    list3 = list2;
                }
                i16 = 0;
                if (i12 != 0) {
                    z11 = false;
                } else {
                    z11 = z10;
                }
                if (i14 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar2;
                }
                if (f21075b.contains(sub.f30871a)) {
                    oVar.W(-1807892962);
                    long j11110 = of.k.f28739q;
                    long j11111 = of.k.f28748z;
                    obj = null;
                    h1.f fVarI7 = x2.i();
                    payment = sub.f30871a;
                    kotlin.jvm.internal.m.f(payment, "payment");
                    if (payment == c3.C) {
                        context5 = qf.c.f30553c;
                        if (context5 != null) {
                            objI6 = context5.getString(R.string.c109b_not_active_title);
                            if (!(objI6 instanceof vf.h)) {
                                obj = objI6;
                            }
                            str3 = (String) obj;
                            if (str3 == null) {
                                str3 = "Subscription not active";
                            }
                        } else {
                            str3 = "Subscription not active";
                        }
                    } else {
                        context4 = qf.c.f30553c;
                        if (context4 != null) {
                            objI5 = context4.getString(R.string.p109b_payment_title);
                            if (!(objI5 instanceof vf.h)) {
                                obj = objI5;
                            }
                            str3 = (String) obj;
                            if (str3 == null) {
                                str3 = "Payment didn't go through";
                            }
                        } else {
                            str3 = "Payment didn't go through";
                        }
                    }
                    C(j11110, j11111, fVarI7, str3, t0.f.b(oVar, -1710128037, new kg.f() { // from class: ef.l0
                        /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                        /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                        @Override // kg.f
                        public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                            String str10;
                            Object objI7;
                            Object objI8;
                            switch (i16) {
                                case 0:
                                    o3 o3Var = sub;
                                    kg.a aVar = onManage;
                                    x.t StatusCard = (x.t) obj2;
                                    l0.o oVar2 = (l0.o) obj3;
                                    int iIntValue7 = ((Integer) obj4).intValue();
                                    kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                    if ((iIntValue7 & 17) == 16 && oVar2.E()) {
                                        oVar2.Q();
                                    } else {
                                        sg.i iVar = q2.f30958a;
                                        String strB = q2.b(o3Var.f30871a);
                                        a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                        c3 payment2 = o3Var.f30871a;
                                        kotlin.jvm.internal.m.f(payment2, "payment");
                                        if (payment2 == c3.C) {
                                            Context context12 = qf.c.f30553c;
                                            if (context12 != null) {
                                                try {
                                                    objI8 = context12.getString(R.string.c109b_check_in_play);
                                                } catch (Throwable th8) {
                                                    objI8 = n5.i(th8);
                                                }
                                                str10 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                if (str10 == null) {
                                                    str10 = "Check in Google Play";
                                                }
                                            } else {
                                                str10 = "Check in Google Play";
                                            }
                                        } else {
                                            Context context13 = qf.c.f30553c;
                                            if (context13 != null) {
                                                try {
                                                    objI7 = context13.getString(R.string.p109b_fix_in_play);
                                                } catch (Throwable th9) {
                                                    objI7 = n5.i(th9);
                                                }
                                                str10 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                if (str10 == null) {
                                                    str10 = "Fix it in Google Play";
                                                }
                                            } else {
                                                str10 = "Fix it in Google Play";
                                            }
                                        }
                                        of.l.b(str10, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                    }
                                    break;
                                default:
                                    o3 o3Var2 = sub;
                                    kg.a aVar2 = onManage;
                                    x.t StatusCard2 = (x.t) obj2;
                                    l0.o oVar3 = (l0.o) obj3;
                                    int iIntValue8 = ((Integer) obj4).intValue();
                                    kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                    if ((iIntValue8 & 17) == 16 && oVar3.E()) {
                                        oVar3.Q();
                                    } else {
                                        sg.i iVar2 = q2.f30958a;
                                        String strB2 = q2.b(o3Var2.f30871a);
                                        a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                        p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                    }
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    }), oVar, 24630);
                    oVar.s(false);
                } else {
                    c3Var = sub.f30871a;
                    if (c3Var == c3.f30567e) {
                        oVar.W(-1807871487);
                        long j11112 = of.k.f28737o;
                        fVarB2 = a5.f3204d;
                        if (fVarB2 == null) {
                            h1.e eVar13 = new h1.e("Filled.PauseCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i1110 = h1.i0.f23008a;
                            d1.o0 o0Var13 = new d1.o0(d1.u.f19344b);
                            h1.g gVarG13 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                            gVarG13.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                            gVarG13.l(4.48f, 10.0f, 10.0f, 10.0f);
                            gVarG13.l(10.0f, -4.48f, 10.0f, -10.0f);
                            gVarG13.k(17.52f, 2.0f, 12.0f, 2.0f);
                            gVarG13.c();
                            gVarG13.j(11.0f, 16.0f);
                            gVarG13.f(9.0f);
                            gVarG13.n(8.0f);
                            gVarG13.g(2.0f);
                            gVarG13.n(16.0f);
                            gVarG13.c();
                            gVarG13.j(15.0f, 16.0f);
                            gVarG13.g(-2.0f);
                            gVarG13.n(8.0f);
                            gVarG13.g(2.0f);
                            gVarG13.n(16.0f);
                            gVarG13.c();
                            h1.e.a(eVar13, gVarG13.f22978a, o0Var13);
                            fVarB2 = eVar13.b();
                            a5.f3204d = fVarB2;
                        }
                        h1.f fVar7 = fVarB2;
                        if (z2) {
                            context3 = qf.c.f30553c;
                            if (context3 != null) {
                                objI4 = context3.getString(R.string.c109p_sub_paused_title);
                                if (objI4 instanceof vf.h) {
                                    objI4 = null;
                                }
                                str2 = (String) objI4;
                                if (str2 == null) {
                                    str2 = "Subscription is paused";
                                }
                            } else {
                                str2 = "Subscription is paused";
                            }
                        } else {
                            context2 = qf.c.f30553c;
                            if (context2 != null) {
                                objI3 = context2.getString(R.string.b109_suspended_title);
                                if (objI3 instanceof vf.h) {
                                    objI3 = null;
                                }
                                str2 = (String) objI3;
                                if (str2 == null) {
                                    str2 = "Premium is paused";
                                }
                            } else {
                                str2 = "Premium is paused";
                            }
                        }
                        final int i1111 = 1;
                        C(j11112, j11112, fVar7, str2, t0.f.b(oVar, -851228654, new kg.f() { // from class: ef.l0
                            /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                            /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                            @Override // kg.f
                            public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                String str10;
                                Object objI7;
                                Object objI8;
                                switch (i1111) {
                                    case 0:
                                        o3 o3Var = sub;
                                        kg.a aVar = onManage;
                                        x.t StatusCard = (x.t) obj2;
                                        l0.o oVar2 = (l0.o) obj3;
                                        int iIntValue7 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                        if ((iIntValue7 & 17) == 16 && oVar2.E()) {
                                            oVar2.Q();
                                        } else {
                                            sg.i iVar = q2.f30958a;
                                            String strB = q2.b(o3Var.f30871a);
                                            a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                            c3 payment2 = o3Var.f30871a;
                                            kotlin.jvm.internal.m.f(payment2, "payment");
                                            if (payment2 == c3.C) {
                                                Context context12 = qf.c.f30553c;
                                                if (context12 != null) {
                                                    try {
                                                        objI8 = context12.getString(R.string.c109b_check_in_play);
                                                    } catch (Throwable th8) {
                                                        objI8 = n5.i(th8);
                                                    }
                                                    str10 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                    if (str10 == null) {
                                                        str10 = "Check in Google Play";
                                                    }
                                                } else {
                                                    str10 = "Check in Google Play";
                                                }
                                            } else {
                                                Context context13 = qf.c.f30553c;
                                                if (context13 != null) {
                                                    try {
                                                        objI7 = context13.getString(R.string.p109b_fix_in_play);
                                                    } catch (Throwable th9) {
                                                        objI7 = n5.i(th9);
                                                    }
                                                    str10 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                    if (str10 == null) {
                                                        str10 = "Fix it in Google Play";
                                                    }
                                                } else {
                                                    str10 = "Fix it in Google Play";
                                                }
                                            }
                                            of.l.b(str10, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                        }
                                        break;
                                    default:
                                        o3 o3Var2 = sub;
                                        kg.a aVar2 = onManage;
                                        x.t StatusCard2 = (x.t) obj2;
                                        l0.o oVar3 = (l0.o) obj3;
                                        int iIntValue8 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                        if ((iIntValue8 & 17) == 16 && oVar3.E()) {
                                            oVar3.Q();
                                        } else {
                                            sg.i iVar2 = q2.f30958a;
                                            String strB2 = q2.b(o3Var2.f30871a);
                                            a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                            p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                        }
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        }), oVar, 24630);
                        oVar.s(false);
                    } else {
                        if (c3Var == c3.f30568f) {
                            oVar.W(-1807859696);
                            long j11113 = of.k.f28737o;
                            fVarB = j5.f4033d;
                            if (fVarB == null) {
                                h1.e eVar14 = new h1.e("Filled.Pending", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i26 = h1.i0.f23008a;
                                d1.o0 o0Var14 = new d1.o0(d1.u.f19344b);
                                h1.g gVarG14 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                gVarG14.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                gVarG14.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
                                gVarG14.l(10.0f, -4.48f, 10.0f, -10.0f);
                                gVarG14.d(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
                                gVarG14.c();
                                gVarG14.j(7.0f, 13.5f);
                                gVarG14.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG14.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG14.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG14.d(8.5f, 12.83f, 7.83f, 13.5f, 7.0f, 13.5f);
                                gVarG14.c();
                                gVarG14.j(12.0f, 13.5f);
                                gVarG14.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG14.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG14.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG14.d(13.5f, 12.83f, 12.83f, 13.5f, 12.0f, 13.5f);
                                gVarG14.c();
                                gVarG14.j(17.0f, 13.5f);
                                gVarG14.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG14.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG14.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG14.d(18.5f, 12.83f, 17.83f, 13.5f, 17.0f, 13.5f);
                                gVarG14.c();
                                h1.e.a(eVar14, gVarG14.f22978a, o0Var14);
                                fVarB = eVar14.b();
                                j5.f4033d = fVarB;
                            }
                            C(j11113, j11113, fVarB, qf.c.f(R.string.b109_title_pending, "Payment pending"), t0.f.b(oVar, 114334163, new m0(0, onManage, z2)), oVar, 24630);
                            oVar.s(false);
                        } else if (kotlin.jvm.internal.m.a(sub.f30874d, Boolean.TRUE)) {
                            oVar.W(-1807849011);
                            long j11114 = of.k.A;
                            h1.f fVarK7 = nh.k();
                            num = sub.f30875e;
                            if (num != null) {
                                int iIntValue7 = num.intValue();
                                objArr = new Object[]{num};
                                Context context12 = qf.c.f30553c;
                                kotlin.jvm.internal.m.c(context12);
                                objI2 = context12.getResources().getQuantityString(R.plurals.p109b_trial_days_left, iIntValue7, Arrays.copyOf(objArr, 1));
                                if (vf.i.b(objI2) != null) {
                                    Object[] objArrCopyOf7 = Arrays.copyOf(objArr, 1);
                                    objI2 = String.format("Free trial: %1$d days left", Arrays.copyOf(objArrCopyOf7, objArrCopyOf7.length));
                                }
                                str = (String) objI2;
                            } else {
                                context = qf.c.f30553c;
                                if (context != null) {
                                    objI = context.getString(R.string.p109b_trial_active);
                                    if (objI instanceof vf.h) {
                                        objI = null;
                                    }
                                    str = (String) objI;
                                    if (str == null) {
                                        str = "Your free trial is running";
                                    }
                                } else {
                                    str = "Your free trial is running";
                                }
                            }
                            String str10 = str;
                            boolean z111 = z11;
                            kg.c cVar12 = cVar3;
                            n0 n0Var7 = new n0(sub, cVar12, list3, z111, onManage);
                            cVar4 = cVar12;
                            list4 = list3;
                            z12 = z111;
                            C(j11114, j11114, fVarK7, str10, t0.f.b(oVar, 1079896980, n0Var7), oVar, 24630);
                            oVar.s(false);
                        } else {
                            list4 = list3;
                            z12 = z11;
                            cVar4 = cVar3;
                            if (z2) {
                                oVar.W(-207354420);
                                oVar.s(false);
                            } else {
                                oVar.W(-207354420);
                                oVar.s(false);
                            }
                        }
                        z14 = z12;
                        cVar5 = cVar4;
                        list2 = list4;
                    }
                }
                list4 = list3;
                z12 = z11;
                cVar4 = cVar3;
                z14 = z12;
                cVar5 = cVar4;
                list2 = list4;
            }
            i1VarW = oVar.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new o0(sub, z2, onManage, list2, z14, cVar5, i4, i10);
            }
        }
        i11 |= 3072;
        list2 = list;
        i12 = i10 & 16;
        if (i12 != 0) {
            if ((i4 & 24576) == 0) {
                z10 = z8;
                if (oVar.h(z10)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i11 |= i13;
            }
            i14 = i10 & 32;
            if (i14 != 0) {
                if ((196608 & i4) == 0) {
                    cVar2 = cVar;
                    if (oVar.i(cVar2)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i11 |= i15;
                }
                if ((74899 & i11) == 74898) {
                    if (i17 != 0) {
                        list3 = wf.t.f35060a;
                    } else {
                        list3 = list2;
                    }
                    i16 = 0;
                    if (i12 != 0) {
                        z11 = false;
                    } else {
                        z11 = z10;
                    }
                    if (i14 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (f21075b.contains(sub.f30871a)) {
                        oVar.W(-1807892962);
                        long j11115 = of.k.f28739q;
                        long j11116 = of.k.f28748z;
                        obj = null;
                        h1.f fVarI8 = x2.i();
                        payment = sub.f30871a;
                        kotlin.jvm.internal.m.f(payment, "payment");
                        if (payment == c3.C) {
                            context5 = qf.c.f30553c;
                            if (context5 != null) {
                                objI6 = context5.getString(R.string.c109b_not_active_title);
                                if (!(objI6 instanceof vf.h)) {
                                    obj = objI6;
                                }
                                str3 = (String) obj;
                                if (str3 == null) {
                                    str3 = "Subscription not active";
                                }
                            } else {
                                str3 = "Subscription not active";
                            }
                        } else {
                            context4 = qf.c.f30553c;
                            if (context4 != null) {
                                objI5 = context4.getString(R.string.p109b_payment_title);
                                if (!(objI5 instanceof vf.h)) {
                                    obj = objI5;
                                }
                                str3 = (String) obj;
                                if (str3 == null) {
                                    str3 = "Payment didn't go through";
                                }
                            } else {
                                str3 = "Payment didn't go through";
                            }
                        }
                        C(j11115, j11116, fVarI8, str3, t0.f.b(oVar, -1710128037, new kg.f() { // from class: ef.l0
                            /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                            /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                            @Override // kg.f
                            public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                String str11;
                                Object objI7;
                                Object objI8;
                                switch (i16) {
                                    case 0:
                                        o3 o3Var = sub;
                                        kg.a aVar = onManage;
                                        x.t StatusCard = (x.t) obj2;
                                        l0.o oVar2 = (l0.o) obj3;
                                        int iIntValue8 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                        if ((iIntValue8 & 17) == 16 && oVar2.E()) {
                                            oVar2.Q();
                                        } else {
                                            sg.i iVar = q2.f30958a;
                                            String strB = q2.b(o3Var.f30871a);
                                            a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                            c3 payment2 = o3Var.f30871a;
                                            kotlin.jvm.internal.m.f(payment2, "payment");
                                            if (payment2 == c3.C) {
                                                Context context13 = qf.c.f30553c;
                                                if (context13 != null) {
                                                    try {
                                                        objI8 = context13.getString(R.string.c109b_check_in_play);
                                                    } catch (Throwable th8) {
                                                        objI8 = n5.i(th8);
                                                    }
                                                    str11 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                    if (str11 == null) {
                                                        str11 = "Check in Google Play";
                                                    }
                                                } else {
                                                    str11 = "Check in Google Play";
                                                }
                                            } else {
                                                Context context14 = qf.c.f30553c;
                                                if (context14 != null) {
                                                    try {
                                                        objI7 = context14.getString(R.string.p109b_fix_in_play);
                                                    } catch (Throwable th9) {
                                                        objI7 = n5.i(th9);
                                                    }
                                                    str11 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                    if (str11 == null) {
                                                        str11 = "Fix it in Google Play";
                                                    }
                                                } else {
                                                    str11 = "Fix it in Google Play";
                                                }
                                            }
                                            of.l.b(str11, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                        }
                                        break;
                                    default:
                                        o3 o3Var2 = sub;
                                        kg.a aVar2 = onManage;
                                        x.t StatusCard2 = (x.t) obj2;
                                        l0.o oVar3 = (l0.o) obj3;
                                        int iIntValue9 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                        if ((iIntValue9 & 17) == 16 && oVar3.E()) {
                                            oVar3.Q();
                                        } else {
                                            sg.i iVar2 = q2.f30958a;
                                            String strB2 = q2.b(o3Var2.f30871a);
                                            a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                            p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                        }
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        }), oVar, 24630);
                        oVar.s(false);
                    } else {
                        c3Var = sub.f30871a;
                        if (c3Var == c3.f30567e) {
                            oVar.W(-1807871487);
                            long j11117 = of.k.f28737o;
                            fVarB2 = a5.f3204d;
                            if (fVarB2 == null) {
                                h1.e eVar15 = new h1.e("Filled.PauseCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i1112 = h1.i0.f23008a;
                                d1.o0 o0Var15 = new d1.o0(d1.u.f19344b);
                                h1.g gVarG15 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                gVarG15.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                gVarG15.l(4.48f, 10.0f, 10.0f, 10.0f);
                                gVarG15.l(10.0f, -4.48f, 10.0f, -10.0f);
                                gVarG15.k(17.52f, 2.0f, 12.0f, 2.0f);
                                gVarG15.c();
                                gVarG15.j(11.0f, 16.0f);
                                gVarG15.f(9.0f);
                                gVarG15.n(8.0f);
                                gVarG15.g(2.0f);
                                gVarG15.n(16.0f);
                                gVarG15.c();
                                gVarG15.j(15.0f, 16.0f);
                                gVarG15.g(-2.0f);
                                gVarG15.n(8.0f);
                                gVarG15.g(2.0f);
                                gVarG15.n(16.0f);
                                gVarG15.c();
                                h1.e.a(eVar15, gVarG15.f22978a, o0Var15);
                                fVarB2 = eVar15.b();
                                a5.f3204d = fVarB2;
                            }
                            h1.f fVar8 = fVarB2;
                            if (z2) {
                                context3 = qf.c.f30553c;
                                if (context3 != null) {
                                    objI4 = context3.getString(R.string.c109p_sub_paused_title);
                                    if (objI4 instanceof vf.h) {
                                        objI4 = null;
                                    }
                                    str2 = (String) objI4;
                                    if (str2 == null) {
                                        str2 = "Subscription is paused";
                                    }
                                } else {
                                    str2 = "Subscription is paused";
                                }
                            } else {
                                context2 = qf.c.f30553c;
                                if (context2 != null) {
                                    objI3 = context2.getString(R.string.b109_suspended_title);
                                    if (objI3 instanceof vf.h) {
                                        objI3 = null;
                                    }
                                    str2 = (String) objI3;
                                    if (str2 == null) {
                                        str2 = "Premium is paused";
                                    }
                                } else {
                                    str2 = "Premium is paused";
                                }
                            }
                            final int i1113 = 1;
                            C(j11117, j11117, fVar8, str2, t0.f.b(oVar, -851228654, new kg.f() { // from class: ef.l0
                                /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                                /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                                @Override // kg.f
                                public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                    String str11;
                                    Object objI7;
                                    Object objI8;
                                    switch (i1113) {
                                        case 0:
                                            o3 o3Var = sub;
                                            kg.a aVar = onManage;
                                            x.t StatusCard = (x.t) obj2;
                                            l0.o oVar2 = (l0.o) obj3;
                                            int iIntValue8 = ((Integer) obj4).intValue();
                                            kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                            if ((iIntValue8 & 17) == 16 && oVar2.E()) {
                                                oVar2.Q();
                                            } else {
                                                sg.i iVar = q2.f30958a;
                                                String strB = q2.b(o3Var.f30871a);
                                                a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                                c3 payment2 = o3Var.f30871a;
                                                kotlin.jvm.internal.m.f(payment2, "payment");
                                                if (payment2 == c3.C) {
                                                    Context context13 = qf.c.f30553c;
                                                    if (context13 != null) {
                                                        try {
                                                            objI8 = context13.getString(R.string.c109b_check_in_play);
                                                        } catch (Throwable th8) {
                                                            objI8 = n5.i(th8);
                                                        }
                                                        str11 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                        if (str11 == null) {
                                                            str11 = "Check in Google Play";
                                                        }
                                                    } else {
                                                        str11 = "Check in Google Play";
                                                    }
                                                } else {
                                                    Context context14 = qf.c.f30553c;
                                                    if (context14 != null) {
                                                        try {
                                                            objI7 = context14.getString(R.string.p109b_fix_in_play);
                                                        } catch (Throwable th9) {
                                                            objI7 = n5.i(th9);
                                                        }
                                                        str11 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                        if (str11 == null) {
                                                            str11 = "Fix it in Google Play";
                                                        }
                                                    } else {
                                                        str11 = "Fix it in Google Play";
                                                    }
                                                }
                                                of.l.b(str11, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                            }
                                            break;
                                        default:
                                            o3 o3Var2 = sub;
                                            kg.a aVar2 = onManage;
                                            x.t StatusCard2 = (x.t) obj2;
                                            l0.o oVar3 = (l0.o) obj3;
                                            int iIntValue9 = ((Integer) obj4).intValue();
                                            kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                            if ((iIntValue9 & 17) == 16 && oVar3.E()) {
                                                oVar3.Q();
                                            } else {
                                                sg.i iVar2 = q2.f30958a;
                                                String strB2 = q2.b(o3Var2.f30871a);
                                                a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                                p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                            }
                                            break;
                                    }
                                    return vf.r.f34459a;
                                }
                            }), oVar, 24630);
                            oVar.s(false);
                        } else {
                            if (c3Var == c3.f30568f) {
                                oVar.W(-1807859696);
                                long j11118 = of.k.f28737o;
                                fVarB = j5.f4033d;
                                if (fVarB == null) {
                                    h1.e eVar16 = new h1.e("Filled.Pending", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    int i27 = h1.i0.f23008a;
                                    d1.o0 o0Var16 = new d1.o0(d1.u.f19344b);
                                    h1.g gVarG16 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                    gVarG16.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                    gVarG16.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
                                    gVarG16.l(10.0f, -4.48f, 10.0f, -10.0f);
                                    gVarG16.d(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
                                    gVarG16.c();
                                    gVarG16.j(7.0f, 13.5f);
                                    gVarG16.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG16.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG16.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG16.d(8.5f, 12.83f, 7.83f, 13.5f, 7.0f, 13.5f);
                                    gVarG16.c();
                                    gVarG16.j(12.0f, 13.5f);
                                    gVarG16.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG16.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG16.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG16.d(13.5f, 12.83f, 12.83f, 13.5f, 12.0f, 13.5f);
                                    gVarG16.c();
                                    gVarG16.j(17.0f, 13.5f);
                                    gVarG16.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG16.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG16.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG16.d(18.5f, 12.83f, 17.83f, 13.5f, 17.0f, 13.5f);
                                    gVarG16.c();
                                    h1.e.a(eVar16, gVarG16.f22978a, o0Var16);
                                    fVarB = eVar16.b();
                                    j5.f4033d = fVarB;
                                }
                                C(j11118, j11118, fVarB, qf.c.f(R.string.b109_title_pending, "Payment pending"), t0.f.b(oVar, 114334163, new m0(0, onManage, z2)), oVar, 24630);
                                oVar.s(false);
                            } else if (kotlin.jvm.internal.m.a(sub.f30874d, Boolean.TRUE)) {
                                oVar.W(-1807849011);
                                long j11119 = of.k.A;
                                h1.f fVarK8 = nh.k();
                                num = sub.f30875e;
                                if (num != null) {
                                    int iIntValue8 = num.intValue();
                                    objArr = new Object[]{num};
                                    Context context13 = qf.c.f30553c;
                                    kotlin.jvm.internal.m.c(context13);
                                    objI2 = context13.getResources().getQuantityString(R.plurals.p109b_trial_days_left, iIntValue8, Arrays.copyOf(objArr, 1));
                                    if (vf.i.b(objI2) != null) {
                                        Object[] objArrCopyOf8 = Arrays.copyOf(objArr, 1);
                                        objI2 = String.format("Free trial: %1$d days left", Arrays.copyOf(objArrCopyOf8, objArrCopyOf8.length));
                                    }
                                    str = (String) objI2;
                                } else {
                                    context = qf.c.f30553c;
                                    if (context != null) {
                                        objI = context.getString(R.string.p109b_trial_active);
                                        if (objI instanceof vf.h) {
                                            objI = null;
                                        }
                                        str = (String) objI;
                                        if (str == null) {
                                            str = "Your free trial is running";
                                        }
                                    } else {
                                        str = "Your free trial is running";
                                    }
                                }
                                String str11 = str;
                                boolean z112 = z11;
                                kg.c cVar13 = cVar3;
                                n0 n0Var8 = new n0(sub, cVar13, list3, z112, onManage);
                                cVar4 = cVar13;
                                list4 = list3;
                                z12 = z112;
                                C(j11119, j11119, fVarK8, str11, t0.f.b(oVar, 1079896980, n0Var8), oVar, 24630);
                                oVar.s(false);
                            } else {
                                list4 = list3;
                                z12 = z11;
                                cVar4 = cVar3;
                                if (z2) {
                                    oVar.W(-207354420);
                                    oVar.s(false);
                                } else {
                                    oVar.W(-207354420);
                                    oVar.s(false);
                                }
                            }
                            z14 = z12;
                            cVar5 = cVar4;
                            list2 = list4;
                        }
                    }
                    list4 = list3;
                    z12 = z11;
                    cVar4 = cVar3;
                    z14 = z12;
                    cVar5 = cVar4;
                    list2 = list4;
                } else {
                    if (i17 != 0) {
                        list3 = wf.t.f35060a;
                    } else {
                        list3 = list2;
                    }
                    i16 = 0;
                    if (i12 != 0) {
                        z11 = false;
                    } else {
                        z11 = z10;
                    }
                    if (i14 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (f21075b.contains(sub.f30871a)) {
                        oVar.W(-1807892962);
                        long j111110 = of.k.f28739q;
                        long j111111 = of.k.f28748z;
                        obj = null;
                        h1.f fVarI9 = x2.i();
                        payment = sub.f30871a;
                        kotlin.jvm.internal.m.f(payment, "payment");
                        if (payment == c3.C) {
                            context5 = qf.c.f30553c;
                            if (context5 != null) {
                                objI6 = context5.getString(R.string.c109b_not_active_title);
                                if (!(objI6 instanceof vf.h)) {
                                    obj = objI6;
                                }
                                str3 = (String) obj;
                                if (str3 == null) {
                                    str3 = "Subscription not active";
                                }
                            } else {
                                str3 = "Subscription not active";
                            }
                        } else {
                            context4 = qf.c.f30553c;
                            if (context4 != null) {
                                objI5 = context4.getString(R.string.p109b_payment_title);
                                if (!(objI5 instanceof vf.h)) {
                                    obj = objI5;
                                }
                                str3 = (String) obj;
                                if (str3 == null) {
                                    str3 = "Payment didn't go through";
                                }
                            } else {
                                str3 = "Payment didn't go through";
                            }
                        }
                        C(j111110, j111111, fVarI9, str3, t0.f.b(oVar, -1710128037, new kg.f() { // from class: ef.l0
                            /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                            /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                            @Override // kg.f
                            public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                String str12;
                                Object objI7;
                                Object objI8;
                                switch (i16) {
                                    case 0:
                                        o3 o3Var = sub;
                                        kg.a aVar = onManage;
                                        x.t StatusCard = (x.t) obj2;
                                        l0.o oVar2 = (l0.o) obj3;
                                        int iIntValue9 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                        if ((iIntValue9 & 17) == 16 && oVar2.E()) {
                                            oVar2.Q();
                                        } else {
                                            sg.i iVar = q2.f30958a;
                                            String strB = q2.b(o3Var.f30871a);
                                            a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                            c3 payment2 = o3Var.f30871a;
                                            kotlin.jvm.internal.m.f(payment2, "payment");
                                            if (payment2 == c3.C) {
                                                Context context14 = qf.c.f30553c;
                                                if (context14 != null) {
                                                    try {
                                                        objI8 = context14.getString(R.string.c109b_check_in_play);
                                                    } catch (Throwable th8) {
                                                        objI8 = n5.i(th8);
                                                    }
                                                    str12 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                    if (str12 == null) {
                                                        str12 = "Check in Google Play";
                                                    }
                                                } else {
                                                    str12 = "Check in Google Play";
                                                }
                                            } else {
                                                Context context15 = qf.c.f30553c;
                                                if (context15 != null) {
                                                    try {
                                                        objI7 = context15.getString(R.string.p109b_fix_in_play);
                                                    } catch (Throwable th9) {
                                                        objI7 = n5.i(th9);
                                                    }
                                                    str12 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                    if (str12 == null) {
                                                        str12 = "Fix it in Google Play";
                                                    }
                                                } else {
                                                    str12 = "Fix it in Google Play";
                                                }
                                            }
                                            of.l.b(str12, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                        }
                                        break;
                                    default:
                                        o3 o3Var2 = sub;
                                        kg.a aVar2 = onManage;
                                        x.t StatusCard2 = (x.t) obj2;
                                        l0.o oVar3 = (l0.o) obj3;
                                        int iIntValue10 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                        if ((iIntValue10 & 17) == 16 && oVar3.E()) {
                                            oVar3.Q();
                                        } else {
                                            sg.i iVar2 = q2.f30958a;
                                            String strB2 = q2.b(o3Var2.f30871a);
                                            a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                            p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                        }
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        }), oVar, 24630);
                        oVar.s(false);
                    } else {
                        c3Var = sub.f30871a;
                        if (c3Var == c3.f30567e) {
                            oVar.W(-1807871487);
                            long j111112 = of.k.f28737o;
                            fVarB2 = a5.f3204d;
                            if (fVarB2 == null) {
                                h1.e eVar17 = new h1.e("Filled.PauseCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i1114 = h1.i0.f23008a;
                                d1.o0 o0Var17 = new d1.o0(d1.u.f19344b);
                                h1.g gVarG17 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                gVarG17.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                gVarG17.l(4.48f, 10.0f, 10.0f, 10.0f);
                                gVarG17.l(10.0f, -4.48f, 10.0f, -10.0f);
                                gVarG17.k(17.52f, 2.0f, 12.0f, 2.0f);
                                gVarG17.c();
                                gVarG17.j(11.0f, 16.0f);
                                gVarG17.f(9.0f);
                                gVarG17.n(8.0f);
                                gVarG17.g(2.0f);
                                gVarG17.n(16.0f);
                                gVarG17.c();
                                gVarG17.j(15.0f, 16.0f);
                                gVarG17.g(-2.0f);
                                gVarG17.n(8.0f);
                                gVarG17.g(2.0f);
                                gVarG17.n(16.0f);
                                gVarG17.c();
                                h1.e.a(eVar17, gVarG17.f22978a, o0Var17);
                                fVarB2 = eVar17.b();
                                a5.f3204d = fVarB2;
                            }
                            h1.f fVar9 = fVarB2;
                            if (z2) {
                                context3 = qf.c.f30553c;
                                if (context3 != null) {
                                    objI4 = context3.getString(R.string.c109p_sub_paused_title);
                                    if (objI4 instanceof vf.h) {
                                        objI4 = null;
                                    }
                                    str2 = (String) objI4;
                                    if (str2 == null) {
                                        str2 = "Subscription is paused";
                                    }
                                } else {
                                    str2 = "Subscription is paused";
                                }
                            } else {
                                context2 = qf.c.f30553c;
                                if (context2 != null) {
                                    objI3 = context2.getString(R.string.b109_suspended_title);
                                    if (objI3 instanceof vf.h) {
                                        objI3 = null;
                                    }
                                    str2 = (String) objI3;
                                    if (str2 == null) {
                                        str2 = "Premium is paused";
                                    }
                                } else {
                                    str2 = "Premium is paused";
                                }
                            }
                            final int i1115 = 1;
                            C(j111112, j111112, fVar9, str2, t0.f.b(oVar, -851228654, new kg.f() { // from class: ef.l0
                                /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                                /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                                @Override // kg.f
                                public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                    String str12;
                                    Object objI7;
                                    Object objI8;
                                    switch (i1115) {
                                        case 0:
                                            o3 o3Var = sub;
                                            kg.a aVar = onManage;
                                            x.t StatusCard = (x.t) obj2;
                                            l0.o oVar2 = (l0.o) obj3;
                                            int iIntValue9 = ((Integer) obj4).intValue();
                                            kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                            if ((iIntValue9 & 17) == 16 && oVar2.E()) {
                                                oVar2.Q();
                                            } else {
                                                sg.i iVar = q2.f30958a;
                                                String strB = q2.b(o3Var.f30871a);
                                                a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                                c3 payment2 = o3Var.f30871a;
                                                kotlin.jvm.internal.m.f(payment2, "payment");
                                                if (payment2 == c3.C) {
                                                    Context context14 = qf.c.f30553c;
                                                    if (context14 != null) {
                                                        try {
                                                            objI8 = context14.getString(R.string.c109b_check_in_play);
                                                        } catch (Throwable th8) {
                                                            objI8 = n5.i(th8);
                                                        }
                                                        str12 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                        if (str12 == null) {
                                                            str12 = "Check in Google Play";
                                                        }
                                                    } else {
                                                        str12 = "Check in Google Play";
                                                    }
                                                } else {
                                                    Context context15 = qf.c.f30553c;
                                                    if (context15 != null) {
                                                        try {
                                                            objI7 = context15.getString(R.string.p109b_fix_in_play);
                                                        } catch (Throwable th9) {
                                                            objI7 = n5.i(th9);
                                                        }
                                                        str12 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                        if (str12 == null) {
                                                            str12 = "Fix it in Google Play";
                                                        }
                                                    } else {
                                                        str12 = "Fix it in Google Play";
                                                    }
                                                }
                                                of.l.b(str12, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                            }
                                            break;
                                        default:
                                            o3 o3Var2 = sub;
                                            kg.a aVar2 = onManage;
                                            x.t StatusCard2 = (x.t) obj2;
                                            l0.o oVar3 = (l0.o) obj3;
                                            int iIntValue10 = ((Integer) obj4).intValue();
                                            kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                            if ((iIntValue10 & 17) == 16 && oVar3.E()) {
                                                oVar3.Q();
                                            } else {
                                                sg.i iVar2 = q2.f30958a;
                                                String strB2 = q2.b(o3Var2.f30871a);
                                                a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                                p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                            }
                                            break;
                                    }
                                    return vf.r.f34459a;
                                }
                            }), oVar, 24630);
                            oVar.s(false);
                        } else {
                            if (c3Var == c3.f30568f) {
                                oVar.W(-1807859696);
                                long j111113 = of.k.f28737o;
                                fVarB = j5.f4033d;
                                if (fVarB == null) {
                                    h1.e eVar18 = new h1.e("Filled.Pending", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    int i28 = h1.i0.f23008a;
                                    d1.o0 o0Var18 = new d1.o0(d1.u.f19344b);
                                    h1.g gVarG18 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                    gVarG18.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                    gVarG18.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
                                    gVarG18.l(10.0f, -4.48f, 10.0f, -10.0f);
                                    gVarG18.d(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
                                    gVarG18.c();
                                    gVarG18.j(7.0f, 13.5f);
                                    gVarG18.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG18.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG18.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG18.d(8.5f, 12.83f, 7.83f, 13.5f, 7.0f, 13.5f);
                                    gVarG18.c();
                                    gVarG18.j(12.0f, 13.5f);
                                    gVarG18.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG18.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG18.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG18.d(13.5f, 12.83f, 12.83f, 13.5f, 12.0f, 13.5f);
                                    gVarG18.c();
                                    gVarG18.j(17.0f, 13.5f);
                                    gVarG18.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                    gVarG18.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                    gVarG18.l(1.5f, 0.67f, 1.5f, 1.5f);
                                    gVarG18.d(18.5f, 12.83f, 17.83f, 13.5f, 17.0f, 13.5f);
                                    gVarG18.c();
                                    h1.e.a(eVar18, gVarG18.f22978a, o0Var18);
                                    fVarB = eVar18.b();
                                    j5.f4033d = fVarB;
                                }
                                C(j111113, j111113, fVarB, qf.c.f(R.string.b109_title_pending, "Payment pending"), t0.f.b(oVar, 114334163, new m0(0, onManage, z2)), oVar, 24630);
                                oVar.s(false);
                            } else if (kotlin.jvm.internal.m.a(sub.f30874d, Boolean.TRUE)) {
                                oVar.W(-1807849011);
                                long j111114 = of.k.A;
                                h1.f fVarK9 = nh.k();
                                num = sub.f30875e;
                                if (num != null) {
                                    int iIntValue9 = num.intValue();
                                    objArr = new Object[]{num};
                                    Context context14 = qf.c.f30553c;
                                    kotlin.jvm.internal.m.c(context14);
                                    objI2 = context14.getResources().getQuantityString(R.plurals.p109b_trial_days_left, iIntValue9, Arrays.copyOf(objArr, 1));
                                    if (vf.i.b(objI2) != null) {
                                        Object[] objArrCopyOf9 = Arrays.copyOf(objArr, 1);
                                        objI2 = String.format("Free trial: %1$d days left", Arrays.copyOf(objArrCopyOf9, objArrCopyOf9.length));
                                    }
                                    str = (String) objI2;
                                } else {
                                    context = qf.c.f30553c;
                                    if (context != null) {
                                        objI = context.getString(R.string.p109b_trial_active);
                                        if (objI instanceof vf.h) {
                                            objI = null;
                                        }
                                        str = (String) objI;
                                        if (str == null) {
                                            str = "Your free trial is running";
                                        }
                                    } else {
                                        str = "Your free trial is running";
                                    }
                                }
                                String str12 = str;
                                boolean z113 = z11;
                                kg.c cVar14 = cVar3;
                                n0 n0Var9 = new n0(sub, cVar14, list3, z113, onManage);
                                cVar4 = cVar14;
                                list4 = list3;
                                z12 = z113;
                                C(j111114, j111114, fVarK9, str12, t0.f.b(oVar, 1079896980, n0Var9), oVar, 24630);
                                oVar.s(false);
                            } else {
                                list4 = list3;
                                z12 = z11;
                                cVar4 = cVar3;
                                if (z2) {
                                    oVar.W(-207354420);
                                    oVar.s(false);
                                } else {
                                    oVar.W(-207354420);
                                    oVar.s(false);
                                }
                            }
                            z14 = z12;
                            cVar5 = cVar4;
                            list2 = list4;
                        }
                    }
                    list4 = list3;
                    z12 = z11;
                    cVar4 = cVar3;
                    z14 = z12;
                    cVar5 = cVar4;
                    list2 = list4;
                }
                i1VarW = oVar.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new o0(sub, z2, onManage, list2, z14, cVar5, i4, i10);
                }
            }
            i11 |= 196608;
            cVar2 = cVar;
            if ((74899 & i11) == 74898) {
                if (i17 != 0) {
                    list3 = wf.t.f35060a;
                } else {
                    list3 = list2;
                }
                i16 = 0;
                if (i12 != 0) {
                    z11 = false;
                } else {
                    z11 = z10;
                }
                if (i14 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar2;
                }
                if (f21075b.contains(sub.f30871a)) {
                    oVar.W(-1807892962);
                    long j111115 = of.k.f28739q;
                    long j111116 = of.k.f28748z;
                    obj = null;
                    h1.f fVarI10 = x2.i();
                    payment = sub.f30871a;
                    kotlin.jvm.internal.m.f(payment, "payment");
                    if (payment == c3.C) {
                        context5 = qf.c.f30553c;
                        if (context5 != null) {
                            objI6 = context5.getString(R.string.c109b_not_active_title);
                            if (!(objI6 instanceof vf.h)) {
                                obj = objI6;
                            }
                            str3 = (String) obj;
                            if (str3 == null) {
                                str3 = "Subscription not active";
                            }
                        } else {
                            str3 = "Subscription not active";
                        }
                    } else {
                        context4 = qf.c.f30553c;
                        if (context4 != null) {
                            objI5 = context4.getString(R.string.p109b_payment_title);
                            if (!(objI5 instanceof vf.h)) {
                                obj = objI5;
                            }
                            str3 = (String) obj;
                            if (str3 == null) {
                                str3 = "Payment didn't go through";
                            }
                        } else {
                            str3 = "Payment didn't go through";
                        }
                    }
                    C(j111115, j111116, fVarI10, str3, t0.f.b(oVar, -1710128037, new kg.f() { // from class: ef.l0
                        /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                        /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                        @Override // kg.f
                        public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                            String str13;
                            Object objI7;
                            Object objI8;
                            switch (i16) {
                                case 0:
                                    o3 o3Var = sub;
                                    kg.a aVar = onManage;
                                    x.t StatusCard = (x.t) obj2;
                                    l0.o oVar2 = (l0.o) obj3;
                                    int iIntValue10 = ((Integer) obj4).intValue();
                                    kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                    if ((iIntValue10 & 17) == 16 && oVar2.E()) {
                                        oVar2.Q();
                                    } else {
                                        sg.i iVar = q2.f30958a;
                                        String strB = q2.b(o3Var.f30871a);
                                        a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                        c3 payment2 = o3Var.f30871a;
                                        kotlin.jvm.internal.m.f(payment2, "payment");
                                        if (payment2 == c3.C) {
                                            Context context15 = qf.c.f30553c;
                                            if (context15 != null) {
                                                try {
                                                    objI8 = context15.getString(R.string.c109b_check_in_play);
                                                } catch (Throwable th8) {
                                                    objI8 = n5.i(th8);
                                                }
                                                str13 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                if (str13 == null) {
                                                    str13 = "Check in Google Play";
                                                }
                                            } else {
                                                str13 = "Check in Google Play";
                                            }
                                        } else {
                                            Context context16 = qf.c.f30553c;
                                            if (context16 != null) {
                                                try {
                                                    objI7 = context16.getString(R.string.p109b_fix_in_play);
                                                } catch (Throwable th9) {
                                                    objI7 = n5.i(th9);
                                                }
                                                str13 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                if (str13 == null) {
                                                    str13 = "Fix it in Google Play";
                                                }
                                            } else {
                                                str13 = "Fix it in Google Play";
                                            }
                                        }
                                        of.l.b(str13, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                    }
                                    break;
                                default:
                                    o3 o3Var2 = sub;
                                    kg.a aVar2 = onManage;
                                    x.t StatusCard2 = (x.t) obj2;
                                    l0.o oVar3 = (l0.o) obj3;
                                    int iIntValue11 = ((Integer) obj4).intValue();
                                    kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                    if ((iIntValue11 & 17) == 16 && oVar3.E()) {
                                        oVar3.Q();
                                    } else {
                                        sg.i iVar2 = q2.f30958a;
                                        String strB2 = q2.b(o3Var2.f30871a);
                                        a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                        p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                    }
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    }), oVar, 24630);
                    oVar.s(false);
                } else {
                    c3Var = sub.f30871a;
                    if (c3Var == c3.f30567e) {
                        oVar.W(-1807871487);
                        long j111117 = of.k.f28737o;
                        fVarB2 = a5.f3204d;
                        if (fVarB2 == null) {
                            h1.e eVar19 = new h1.e("Filled.PauseCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i1116 = h1.i0.f23008a;
                            d1.o0 o0Var19 = new d1.o0(d1.u.f19344b);
                            h1.g gVarG19 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                            gVarG19.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                            gVarG19.l(4.48f, 10.0f, 10.0f, 10.0f);
                            gVarG19.l(10.0f, -4.48f, 10.0f, -10.0f);
                            gVarG19.k(17.52f, 2.0f, 12.0f, 2.0f);
                            gVarG19.c();
                            gVarG19.j(11.0f, 16.0f);
                            gVarG19.f(9.0f);
                            gVarG19.n(8.0f);
                            gVarG19.g(2.0f);
                            gVarG19.n(16.0f);
                            gVarG19.c();
                            gVarG19.j(15.0f, 16.0f);
                            gVarG19.g(-2.0f);
                            gVarG19.n(8.0f);
                            gVarG19.g(2.0f);
                            gVarG19.n(16.0f);
                            gVarG19.c();
                            h1.e.a(eVar19, gVarG19.f22978a, o0Var19);
                            fVarB2 = eVar19.b();
                            a5.f3204d = fVarB2;
                        }
                        h1.f fVar10 = fVarB2;
                        if (z2) {
                            context3 = qf.c.f30553c;
                            if (context3 != null) {
                                objI4 = context3.getString(R.string.c109p_sub_paused_title);
                                if (objI4 instanceof vf.h) {
                                    objI4 = null;
                                }
                                str2 = (String) objI4;
                                if (str2 == null) {
                                    str2 = "Subscription is paused";
                                }
                            } else {
                                str2 = "Subscription is paused";
                            }
                        } else {
                            context2 = qf.c.f30553c;
                            if (context2 != null) {
                                objI3 = context2.getString(R.string.b109_suspended_title);
                                if (objI3 instanceof vf.h) {
                                    objI3 = null;
                                }
                                str2 = (String) objI3;
                                if (str2 == null) {
                                    str2 = "Premium is paused";
                                }
                            } else {
                                str2 = "Premium is paused";
                            }
                        }
                        final int i1117 = 1;
                        C(j111117, j111117, fVar10, str2, t0.f.b(oVar, -851228654, new kg.f() { // from class: ef.l0
                            /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                            /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                            @Override // kg.f
                            public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                String str13;
                                Object objI7;
                                Object objI8;
                                switch (i1117) {
                                    case 0:
                                        o3 o3Var = sub;
                                        kg.a aVar = onManage;
                                        x.t StatusCard = (x.t) obj2;
                                        l0.o oVar2 = (l0.o) obj3;
                                        int iIntValue10 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                        if ((iIntValue10 & 17) == 16 && oVar2.E()) {
                                            oVar2.Q();
                                        } else {
                                            sg.i iVar = q2.f30958a;
                                            String strB = q2.b(o3Var.f30871a);
                                            a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                            c3 payment2 = o3Var.f30871a;
                                            kotlin.jvm.internal.m.f(payment2, "payment");
                                            if (payment2 == c3.C) {
                                                Context context15 = qf.c.f30553c;
                                                if (context15 != null) {
                                                    try {
                                                        objI8 = context15.getString(R.string.c109b_check_in_play);
                                                    } catch (Throwable th8) {
                                                        objI8 = n5.i(th8);
                                                    }
                                                    str13 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                    if (str13 == null) {
                                                        str13 = "Check in Google Play";
                                                    }
                                                } else {
                                                    str13 = "Check in Google Play";
                                                }
                                            } else {
                                                Context context16 = qf.c.f30553c;
                                                if (context16 != null) {
                                                    try {
                                                        objI7 = context16.getString(R.string.p109b_fix_in_play);
                                                    } catch (Throwable th9) {
                                                        objI7 = n5.i(th9);
                                                    }
                                                    str13 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                    if (str13 == null) {
                                                        str13 = "Fix it in Google Play";
                                                    }
                                                } else {
                                                    str13 = "Fix it in Google Play";
                                                }
                                            }
                                            of.l.b(str13, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                        }
                                        break;
                                    default:
                                        o3 o3Var2 = sub;
                                        kg.a aVar2 = onManage;
                                        x.t StatusCard2 = (x.t) obj2;
                                        l0.o oVar3 = (l0.o) obj3;
                                        int iIntValue11 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                        if ((iIntValue11 & 17) == 16 && oVar3.E()) {
                                            oVar3.Q();
                                        } else {
                                            sg.i iVar2 = q2.f30958a;
                                            String strB2 = q2.b(o3Var2.f30871a);
                                            a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                            p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                        }
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        }), oVar, 24630);
                        oVar.s(false);
                    } else {
                        if (c3Var == c3.f30568f) {
                            oVar.W(-1807859696);
                            long j111118 = of.k.f28737o;
                            fVarB = j5.f4033d;
                            if (fVarB == null) {
                                h1.e eVar110 = new h1.e("Filled.Pending", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i29 = h1.i0.f23008a;
                                d1.o0 o0Var110 = new d1.o0(d1.u.f19344b);
                                h1.g gVarG110 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                gVarG110.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                gVarG110.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
                                gVarG110.l(10.0f, -4.48f, 10.0f, -10.0f);
                                gVarG110.d(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
                                gVarG110.c();
                                gVarG110.j(7.0f, 13.5f);
                                gVarG110.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG110.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG110.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG110.d(8.5f, 12.83f, 7.83f, 13.5f, 7.0f, 13.5f);
                                gVarG110.c();
                                gVarG110.j(12.0f, 13.5f);
                                gVarG110.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG110.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG110.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG110.d(13.5f, 12.83f, 12.83f, 13.5f, 12.0f, 13.5f);
                                gVarG110.c();
                                gVarG110.j(17.0f, 13.5f);
                                gVarG110.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG110.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG110.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG110.d(18.5f, 12.83f, 17.83f, 13.5f, 17.0f, 13.5f);
                                gVarG110.c();
                                h1.e.a(eVar110, gVarG110.f22978a, o0Var110);
                                fVarB = eVar110.b();
                                j5.f4033d = fVarB;
                            }
                            C(j111118, j111118, fVarB, qf.c.f(R.string.b109_title_pending, "Payment pending"), t0.f.b(oVar, 114334163, new m0(0, onManage, z2)), oVar, 24630);
                            oVar.s(false);
                        } else if (kotlin.jvm.internal.m.a(sub.f30874d, Boolean.TRUE)) {
                            oVar.W(-1807849011);
                            long j111119 = of.k.A;
                            h1.f fVarK10 = nh.k();
                            num = sub.f30875e;
                            if (num != null) {
                                int iIntValue10 = num.intValue();
                                objArr = new Object[]{num};
                                Context context15 = qf.c.f30553c;
                                kotlin.jvm.internal.m.c(context15);
                                objI2 = context15.getResources().getQuantityString(R.plurals.p109b_trial_days_left, iIntValue10, Arrays.copyOf(objArr, 1));
                                if (vf.i.b(objI2) != null) {
                                    Object[] objArrCopyOf10 = Arrays.copyOf(objArr, 1);
                                    objI2 = String.format("Free trial: %1$d days left", Arrays.copyOf(objArrCopyOf10, objArrCopyOf10.length));
                                }
                                str = (String) objI2;
                            } else {
                                context = qf.c.f30553c;
                                if (context != null) {
                                    objI = context.getString(R.string.p109b_trial_active);
                                    if (objI instanceof vf.h) {
                                        objI = null;
                                    }
                                    str = (String) objI;
                                    if (str == null) {
                                        str = "Your free trial is running";
                                    }
                                } else {
                                    str = "Your free trial is running";
                                }
                            }
                            String str13 = str;
                            boolean z114 = z11;
                            kg.c cVar15 = cVar3;
                            n0 n0Var10 = new n0(sub, cVar15, list3, z114, onManage);
                            cVar4 = cVar15;
                            list4 = list3;
                            z12 = z114;
                            C(j111119, j111119, fVarK10, str13, t0.f.b(oVar, 1079896980, n0Var10), oVar, 24630);
                            oVar.s(false);
                        } else {
                            list4 = list3;
                            z12 = z11;
                            cVar4 = cVar3;
                            if (z2) {
                                oVar.W(-207354420);
                                oVar.s(false);
                            } else {
                                oVar.W(-207354420);
                                oVar.s(false);
                            }
                        }
                        z14 = z12;
                        cVar5 = cVar4;
                        list2 = list4;
                    }
                }
                list4 = list3;
                z12 = z11;
                cVar4 = cVar3;
                z14 = z12;
                cVar5 = cVar4;
                list2 = list4;
            } else {
                if (i17 != 0) {
                    list3 = wf.t.f35060a;
                } else {
                    list3 = list2;
                }
                i16 = 0;
                if (i12 != 0) {
                    z11 = false;
                } else {
                    z11 = z10;
                }
                if (i14 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar2;
                }
                if (f21075b.contains(sub.f30871a)) {
                    oVar.W(-1807892962);
                    long j1111110 = of.k.f28739q;
                    long j1111111 = of.k.f28748z;
                    obj = null;
                    h1.f fVarI11 = x2.i();
                    payment = sub.f30871a;
                    kotlin.jvm.internal.m.f(payment, "payment");
                    if (payment == c3.C) {
                        context5 = qf.c.f30553c;
                        if (context5 != null) {
                            objI6 = context5.getString(R.string.c109b_not_active_title);
                            if (!(objI6 instanceof vf.h)) {
                                obj = objI6;
                            }
                            str3 = (String) obj;
                            if (str3 == null) {
                                str3 = "Subscription not active";
                            }
                        } else {
                            str3 = "Subscription not active";
                        }
                    } else {
                        context4 = qf.c.f30553c;
                        if (context4 != null) {
                            objI5 = context4.getString(R.string.p109b_payment_title);
                            if (!(objI5 instanceof vf.h)) {
                                obj = objI5;
                            }
                            str3 = (String) obj;
                            if (str3 == null) {
                                str3 = "Payment didn't go through";
                            }
                        } else {
                            str3 = "Payment didn't go through";
                        }
                    }
                    C(j1111110, j1111111, fVarI11, str3, t0.f.b(oVar, -1710128037, new kg.f() { // from class: ef.l0
                        /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                        /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                        @Override // kg.f
                        public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                            String str14;
                            Object objI7;
                            Object objI8;
                            switch (i16) {
                                case 0:
                                    o3 o3Var = sub;
                                    kg.a aVar = onManage;
                                    x.t StatusCard = (x.t) obj2;
                                    l0.o oVar2 = (l0.o) obj3;
                                    int iIntValue11 = ((Integer) obj4).intValue();
                                    kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                    if ((iIntValue11 & 17) == 16 && oVar2.E()) {
                                        oVar2.Q();
                                    } else {
                                        sg.i iVar = q2.f30958a;
                                        String strB = q2.b(o3Var.f30871a);
                                        a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                        c3 payment2 = o3Var.f30871a;
                                        kotlin.jvm.internal.m.f(payment2, "payment");
                                        if (payment2 == c3.C) {
                                            Context context16 = qf.c.f30553c;
                                            if (context16 != null) {
                                                try {
                                                    objI8 = context16.getString(R.string.c109b_check_in_play);
                                                } catch (Throwable th8) {
                                                    objI8 = n5.i(th8);
                                                }
                                                str14 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                if (str14 == null) {
                                                    str14 = "Check in Google Play";
                                                }
                                            } else {
                                                str14 = "Check in Google Play";
                                            }
                                        } else {
                                            Context context17 = qf.c.f30553c;
                                            if (context17 != null) {
                                                try {
                                                    objI7 = context17.getString(R.string.p109b_fix_in_play);
                                                } catch (Throwable th9) {
                                                    objI7 = n5.i(th9);
                                                }
                                                str14 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                if (str14 == null) {
                                                    str14 = "Fix it in Google Play";
                                                }
                                            } else {
                                                str14 = "Fix it in Google Play";
                                            }
                                        }
                                        of.l.b(str14, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                    }
                                    break;
                                default:
                                    o3 o3Var2 = sub;
                                    kg.a aVar2 = onManage;
                                    x.t StatusCard2 = (x.t) obj2;
                                    l0.o oVar3 = (l0.o) obj3;
                                    int iIntValue12 = ((Integer) obj4).intValue();
                                    kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                    if ((iIntValue12 & 17) == 16 && oVar3.E()) {
                                        oVar3.Q();
                                    } else {
                                        sg.i iVar2 = q2.f30958a;
                                        String strB2 = q2.b(o3Var2.f30871a);
                                        a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                        p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                    }
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    }), oVar, 24630);
                    oVar.s(false);
                } else {
                    c3Var = sub.f30871a;
                    if (c3Var == c3.f30567e) {
                        oVar.W(-1807871487);
                        long j1111112 = of.k.f28737o;
                        fVarB2 = a5.f3204d;
                        if (fVarB2 == null) {
                            h1.e eVar111 = new h1.e("Filled.PauseCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i1118 = h1.i0.f23008a;
                            d1.o0 o0Var111 = new d1.o0(d1.u.f19344b);
                            h1.g gVarG111 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                            gVarG111.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                            gVarG111.l(4.48f, 10.0f, 10.0f, 10.0f);
                            gVarG111.l(10.0f, -4.48f, 10.0f, -10.0f);
                            gVarG111.k(17.52f, 2.0f, 12.0f, 2.0f);
                            gVarG111.c();
                            gVarG111.j(11.0f, 16.0f);
                            gVarG111.f(9.0f);
                            gVarG111.n(8.0f);
                            gVarG111.g(2.0f);
                            gVarG111.n(16.0f);
                            gVarG111.c();
                            gVarG111.j(15.0f, 16.0f);
                            gVarG111.g(-2.0f);
                            gVarG111.n(8.0f);
                            gVarG111.g(2.0f);
                            gVarG111.n(16.0f);
                            gVarG111.c();
                            h1.e.a(eVar111, gVarG111.f22978a, o0Var111);
                            fVarB2 = eVar111.b();
                            a5.f3204d = fVarB2;
                        }
                        h1.f fVar11 = fVarB2;
                        if (z2) {
                            context3 = qf.c.f30553c;
                            if (context3 != null) {
                                objI4 = context3.getString(R.string.c109p_sub_paused_title);
                                if (objI4 instanceof vf.h) {
                                    objI4 = null;
                                }
                                str2 = (String) objI4;
                                if (str2 == null) {
                                    str2 = "Subscription is paused";
                                }
                            } else {
                                str2 = "Subscription is paused";
                            }
                        } else {
                            context2 = qf.c.f30553c;
                            if (context2 != null) {
                                objI3 = context2.getString(R.string.b109_suspended_title);
                                if (objI3 instanceof vf.h) {
                                    objI3 = null;
                                }
                                str2 = (String) objI3;
                                if (str2 == null) {
                                    str2 = "Premium is paused";
                                }
                            } else {
                                str2 = "Premium is paused";
                            }
                        }
                        final int i1119 = 1;
                        C(j1111112, j1111112, fVar11, str2, t0.f.b(oVar, -851228654, new kg.f() { // from class: ef.l0
                            /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                            /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                            @Override // kg.f
                            public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                String str14;
                                Object objI7;
                                Object objI8;
                                switch (i1119) {
                                    case 0:
                                        o3 o3Var = sub;
                                        kg.a aVar = onManage;
                                        x.t StatusCard = (x.t) obj2;
                                        l0.o oVar2 = (l0.o) obj3;
                                        int iIntValue11 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                        if ((iIntValue11 & 17) == 16 && oVar2.E()) {
                                            oVar2.Q();
                                        } else {
                                            sg.i iVar = q2.f30958a;
                                            String strB = q2.b(o3Var.f30871a);
                                            a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                            c3 payment2 = o3Var.f30871a;
                                            kotlin.jvm.internal.m.f(payment2, "payment");
                                            if (payment2 == c3.C) {
                                                Context context16 = qf.c.f30553c;
                                                if (context16 != null) {
                                                    try {
                                                        objI8 = context16.getString(R.string.c109b_check_in_play);
                                                    } catch (Throwable th8) {
                                                        objI8 = n5.i(th8);
                                                    }
                                                    str14 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                    if (str14 == null) {
                                                        str14 = "Check in Google Play";
                                                    }
                                                } else {
                                                    str14 = "Check in Google Play";
                                                }
                                            } else {
                                                Context context17 = qf.c.f30553c;
                                                if (context17 != null) {
                                                    try {
                                                        objI7 = context17.getString(R.string.p109b_fix_in_play);
                                                    } catch (Throwable th9) {
                                                        objI7 = n5.i(th9);
                                                    }
                                                    str14 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                    if (str14 == null) {
                                                        str14 = "Fix it in Google Play";
                                                    }
                                                } else {
                                                    str14 = "Fix it in Google Play";
                                                }
                                            }
                                            of.l.b(str14, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                        }
                                        break;
                                    default:
                                        o3 o3Var2 = sub;
                                        kg.a aVar2 = onManage;
                                        x.t StatusCard2 = (x.t) obj2;
                                        l0.o oVar3 = (l0.o) obj3;
                                        int iIntValue12 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                        if ((iIntValue12 & 17) == 16 && oVar3.E()) {
                                            oVar3.Q();
                                        } else {
                                            sg.i iVar2 = q2.f30958a;
                                            String strB2 = q2.b(o3Var2.f30871a);
                                            a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                            p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                        }
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        }), oVar, 24630);
                        oVar.s(false);
                    } else {
                        if (c3Var == c3.f30568f) {
                            oVar.W(-1807859696);
                            long j1111113 = of.k.f28737o;
                            fVarB = j5.f4033d;
                            if (fVarB == null) {
                                h1.e eVar112 = new h1.e("Filled.Pending", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i210 = h1.i0.f23008a;
                                d1.o0 o0Var112 = new d1.o0(d1.u.f19344b);
                                h1.g gVarG112 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                gVarG112.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                gVarG112.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
                                gVarG112.l(10.0f, -4.48f, 10.0f, -10.0f);
                                gVarG112.d(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
                                gVarG112.c();
                                gVarG112.j(7.0f, 13.5f);
                                gVarG112.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG112.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG112.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG112.d(8.5f, 12.83f, 7.83f, 13.5f, 7.0f, 13.5f);
                                gVarG112.c();
                                gVarG112.j(12.0f, 13.5f);
                                gVarG112.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG112.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG112.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG112.d(13.5f, 12.83f, 12.83f, 13.5f, 12.0f, 13.5f);
                                gVarG112.c();
                                gVarG112.j(17.0f, 13.5f);
                                gVarG112.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG112.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG112.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG112.d(18.5f, 12.83f, 17.83f, 13.5f, 17.0f, 13.5f);
                                gVarG112.c();
                                h1.e.a(eVar112, gVarG112.f22978a, o0Var112);
                                fVarB = eVar112.b();
                                j5.f4033d = fVarB;
                            }
                            C(j1111113, j1111113, fVarB, qf.c.f(R.string.b109_title_pending, "Payment pending"), t0.f.b(oVar, 114334163, new m0(0, onManage, z2)), oVar, 24630);
                            oVar.s(false);
                        } else if (kotlin.jvm.internal.m.a(sub.f30874d, Boolean.TRUE)) {
                            oVar.W(-1807849011);
                            long j1111114 = of.k.A;
                            h1.f fVarK11 = nh.k();
                            num = sub.f30875e;
                            if (num != null) {
                                int iIntValue11 = num.intValue();
                                objArr = new Object[]{num};
                                Context context16 = qf.c.f30553c;
                                kotlin.jvm.internal.m.c(context16);
                                objI2 = context16.getResources().getQuantityString(R.plurals.p109b_trial_days_left, iIntValue11, Arrays.copyOf(objArr, 1));
                                if (vf.i.b(objI2) != null) {
                                    Object[] objArrCopyOf11 = Arrays.copyOf(objArr, 1);
                                    objI2 = String.format("Free trial: %1$d days left", Arrays.copyOf(objArrCopyOf11, objArrCopyOf11.length));
                                }
                                str = (String) objI2;
                            } else {
                                context = qf.c.f30553c;
                                if (context != null) {
                                    objI = context.getString(R.string.p109b_trial_active);
                                    if (objI instanceof vf.h) {
                                        objI = null;
                                    }
                                    str = (String) objI;
                                    if (str == null) {
                                        str = "Your free trial is running";
                                    }
                                } else {
                                    str = "Your free trial is running";
                                }
                            }
                            String str14 = str;
                            boolean z115 = z11;
                            kg.c cVar16 = cVar3;
                            n0 n0Var11 = new n0(sub, cVar16, list3, z115, onManage);
                            cVar4 = cVar16;
                            list4 = list3;
                            z12 = z115;
                            C(j1111114, j1111114, fVarK11, str14, t0.f.b(oVar, 1079896980, n0Var11), oVar, 24630);
                            oVar.s(false);
                        } else {
                            list4 = list3;
                            z12 = z11;
                            cVar4 = cVar3;
                            if (z2) {
                                oVar.W(-207354420);
                                oVar.s(false);
                            } else {
                                oVar.W(-207354420);
                                oVar.s(false);
                            }
                        }
                        z14 = z12;
                        cVar5 = cVar4;
                        list2 = list4;
                    }
                }
                list4 = list3;
                z12 = z11;
                cVar4 = cVar3;
                z14 = z12;
                cVar5 = cVar4;
                list2 = list4;
            }
            i1VarW = oVar.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new o0(sub, z2, onManage, list2, z14, cVar5, i4, i10);
            }
        }
        i11 |= 24576;
        z10 = z8;
        i14 = i10 & 32;
        if (i14 != 0) {
            if ((196608 & i4) == 0) {
                cVar2 = cVar;
                if (oVar.i(cVar2)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i11 |= i15;
            }
            if ((74899 & i11) == 74898) {
                if (i17 != 0) {
                    list3 = wf.t.f35060a;
                } else {
                    list3 = list2;
                }
                i16 = 0;
                if (i12 != 0) {
                    z11 = false;
                } else {
                    z11 = z10;
                }
                if (i14 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar2;
                }
                if (f21075b.contains(sub.f30871a)) {
                    oVar.W(-1807892962);
                    long j1111115 = of.k.f28739q;
                    long j1111116 = of.k.f28748z;
                    obj = null;
                    h1.f fVarI12 = x2.i();
                    payment = sub.f30871a;
                    kotlin.jvm.internal.m.f(payment, "payment");
                    if (payment == c3.C) {
                        context5 = qf.c.f30553c;
                        if (context5 != null) {
                            objI6 = context5.getString(R.string.c109b_not_active_title);
                            if (!(objI6 instanceof vf.h)) {
                                obj = objI6;
                            }
                            str3 = (String) obj;
                            if (str3 == null) {
                                str3 = "Subscription not active";
                            }
                        } else {
                            str3 = "Subscription not active";
                        }
                    } else {
                        context4 = qf.c.f30553c;
                        if (context4 != null) {
                            objI5 = context4.getString(R.string.p109b_payment_title);
                            if (!(objI5 instanceof vf.h)) {
                                obj = objI5;
                            }
                            str3 = (String) obj;
                            if (str3 == null) {
                                str3 = "Payment didn't go through";
                            }
                        } else {
                            str3 = "Payment didn't go through";
                        }
                    }
                    C(j1111115, j1111116, fVarI12, str3, t0.f.b(oVar, -1710128037, new kg.f() { // from class: ef.l0
                        /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                        /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                        @Override // kg.f
                        public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                            String str15;
                            Object objI7;
                            Object objI8;
                            switch (i16) {
                                case 0:
                                    o3 o3Var = sub;
                                    kg.a aVar = onManage;
                                    x.t StatusCard = (x.t) obj2;
                                    l0.o oVar2 = (l0.o) obj3;
                                    int iIntValue12 = ((Integer) obj4).intValue();
                                    kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                    if ((iIntValue12 & 17) == 16 && oVar2.E()) {
                                        oVar2.Q();
                                    } else {
                                        sg.i iVar = q2.f30958a;
                                        String strB = q2.b(o3Var.f30871a);
                                        a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                        c3 payment2 = o3Var.f30871a;
                                        kotlin.jvm.internal.m.f(payment2, "payment");
                                        if (payment2 == c3.C) {
                                            Context context17 = qf.c.f30553c;
                                            if (context17 != null) {
                                                try {
                                                    objI8 = context17.getString(R.string.c109b_check_in_play);
                                                } catch (Throwable th8) {
                                                    objI8 = n5.i(th8);
                                                }
                                                str15 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                if (str15 == null) {
                                                    str15 = "Check in Google Play";
                                                }
                                            } else {
                                                str15 = "Check in Google Play";
                                            }
                                        } else {
                                            Context context18 = qf.c.f30553c;
                                            if (context18 != null) {
                                                try {
                                                    objI7 = context18.getString(R.string.p109b_fix_in_play);
                                                } catch (Throwable th9) {
                                                    objI7 = n5.i(th9);
                                                }
                                                str15 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                if (str15 == null) {
                                                    str15 = "Fix it in Google Play";
                                                }
                                            } else {
                                                str15 = "Fix it in Google Play";
                                            }
                                        }
                                        of.l.b(str15, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                    }
                                    break;
                                default:
                                    o3 o3Var2 = sub;
                                    kg.a aVar2 = onManage;
                                    x.t StatusCard2 = (x.t) obj2;
                                    l0.o oVar3 = (l0.o) obj3;
                                    int iIntValue13 = ((Integer) obj4).intValue();
                                    kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                    if ((iIntValue13 & 17) == 16 && oVar3.E()) {
                                        oVar3.Q();
                                    } else {
                                        sg.i iVar2 = q2.f30958a;
                                        String strB2 = q2.b(o3Var2.f30871a);
                                        a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                        p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                    }
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    }), oVar, 24630);
                    oVar.s(false);
                } else {
                    c3Var = sub.f30871a;
                    if (c3Var == c3.f30567e) {
                        oVar.W(-1807871487);
                        long j1111117 = of.k.f28737o;
                        fVarB2 = a5.f3204d;
                        if (fVarB2 == null) {
                            h1.e eVar113 = new h1.e("Filled.PauseCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i11110 = h1.i0.f23008a;
                            d1.o0 o0Var113 = new d1.o0(d1.u.f19344b);
                            h1.g gVarG113 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                            gVarG113.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                            gVarG113.l(4.48f, 10.0f, 10.0f, 10.0f);
                            gVarG113.l(10.0f, -4.48f, 10.0f, -10.0f);
                            gVarG113.k(17.52f, 2.0f, 12.0f, 2.0f);
                            gVarG113.c();
                            gVarG113.j(11.0f, 16.0f);
                            gVarG113.f(9.0f);
                            gVarG113.n(8.0f);
                            gVarG113.g(2.0f);
                            gVarG113.n(16.0f);
                            gVarG113.c();
                            gVarG113.j(15.0f, 16.0f);
                            gVarG113.g(-2.0f);
                            gVarG113.n(8.0f);
                            gVarG113.g(2.0f);
                            gVarG113.n(16.0f);
                            gVarG113.c();
                            h1.e.a(eVar113, gVarG113.f22978a, o0Var113);
                            fVarB2 = eVar113.b();
                            a5.f3204d = fVarB2;
                        }
                        h1.f fVar12 = fVarB2;
                        if (z2) {
                            context3 = qf.c.f30553c;
                            if (context3 != null) {
                                objI4 = context3.getString(R.string.c109p_sub_paused_title);
                                if (objI4 instanceof vf.h) {
                                    objI4 = null;
                                }
                                str2 = (String) objI4;
                                if (str2 == null) {
                                    str2 = "Subscription is paused";
                                }
                            } else {
                                str2 = "Subscription is paused";
                            }
                        } else {
                            context2 = qf.c.f30553c;
                            if (context2 != null) {
                                objI3 = context2.getString(R.string.b109_suspended_title);
                                if (objI3 instanceof vf.h) {
                                    objI3 = null;
                                }
                                str2 = (String) objI3;
                                if (str2 == null) {
                                    str2 = "Premium is paused";
                                }
                            } else {
                                str2 = "Premium is paused";
                            }
                        }
                        final int i11111 = 1;
                        C(j1111117, j1111117, fVar12, str2, t0.f.b(oVar, -851228654, new kg.f() { // from class: ef.l0
                            /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                            /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                            @Override // kg.f
                            public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                String str15;
                                Object objI7;
                                Object objI8;
                                switch (i11111) {
                                    case 0:
                                        o3 o3Var = sub;
                                        kg.a aVar = onManage;
                                        x.t StatusCard = (x.t) obj2;
                                        l0.o oVar2 = (l0.o) obj3;
                                        int iIntValue12 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                        if ((iIntValue12 & 17) == 16 && oVar2.E()) {
                                            oVar2.Q();
                                        } else {
                                            sg.i iVar = q2.f30958a;
                                            String strB = q2.b(o3Var.f30871a);
                                            a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                            c3 payment2 = o3Var.f30871a;
                                            kotlin.jvm.internal.m.f(payment2, "payment");
                                            if (payment2 == c3.C) {
                                                Context context17 = qf.c.f30553c;
                                                if (context17 != null) {
                                                    try {
                                                        objI8 = context17.getString(R.string.c109b_check_in_play);
                                                    } catch (Throwable th8) {
                                                        objI8 = n5.i(th8);
                                                    }
                                                    str15 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                    if (str15 == null) {
                                                        str15 = "Check in Google Play";
                                                    }
                                                } else {
                                                    str15 = "Check in Google Play";
                                                }
                                            } else {
                                                Context context18 = qf.c.f30553c;
                                                if (context18 != null) {
                                                    try {
                                                        objI7 = context18.getString(R.string.p109b_fix_in_play);
                                                    } catch (Throwable th9) {
                                                        objI7 = n5.i(th9);
                                                    }
                                                    str15 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                    if (str15 == null) {
                                                        str15 = "Fix it in Google Play";
                                                    }
                                                } else {
                                                    str15 = "Fix it in Google Play";
                                                }
                                            }
                                            of.l.b(str15, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                        }
                                        break;
                                    default:
                                        o3 o3Var2 = sub;
                                        kg.a aVar2 = onManage;
                                        x.t StatusCard2 = (x.t) obj2;
                                        l0.o oVar3 = (l0.o) obj3;
                                        int iIntValue13 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                        if ((iIntValue13 & 17) == 16 && oVar3.E()) {
                                            oVar3.Q();
                                        } else {
                                            sg.i iVar2 = q2.f30958a;
                                            String strB2 = q2.b(o3Var2.f30871a);
                                            a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                            p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                        }
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        }), oVar, 24630);
                        oVar.s(false);
                    } else {
                        if (c3Var == c3.f30568f) {
                            oVar.W(-1807859696);
                            long j1111118 = of.k.f28737o;
                            fVarB = j5.f4033d;
                            if (fVarB == null) {
                                h1.e eVar114 = new h1.e("Filled.Pending", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i211 = h1.i0.f23008a;
                                d1.o0 o0Var114 = new d1.o0(d1.u.f19344b);
                                h1.g gVarG114 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                gVarG114.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                gVarG114.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
                                gVarG114.l(10.0f, -4.48f, 10.0f, -10.0f);
                                gVarG114.d(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
                                gVarG114.c();
                                gVarG114.j(7.0f, 13.5f);
                                gVarG114.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG114.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG114.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG114.d(8.5f, 12.83f, 7.83f, 13.5f, 7.0f, 13.5f);
                                gVarG114.c();
                                gVarG114.j(12.0f, 13.5f);
                                gVarG114.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG114.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG114.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG114.d(13.5f, 12.83f, 12.83f, 13.5f, 12.0f, 13.5f);
                                gVarG114.c();
                                gVarG114.j(17.0f, 13.5f);
                                gVarG114.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG114.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG114.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG114.d(18.5f, 12.83f, 17.83f, 13.5f, 17.0f, 13.5f);
                                gVarG114.c();
                                h1.e.a(eVar114, gVarG114.f22978a, o0Var114);
                                fVarB = eVar114.b();
                                j5.f4033d = fVarB;
                            }
                            C(j1111118, j1111118, fVarB, qf.c.f(R.string.b109_title_pending, "Payment pending"), t0.f.b(oVar, 114334163, new m0(0, onManage, z2)), oVar, 24630);
                            oVar.s(false);
                        } else if (kotlin.jvm.internal.m.a(sub.f30874d, Boolean.TRUE)) {
                            oVar.W(-1807849011);
                            long j1111119 = of.k.A;
                            h1.f fVarK12 = nh.k();
                            num = sub.f30875e;
                            if (num != null) {
                                int iIntValue12 = num.intValue();
                                objArr = new Object[]{num};
                                Context context17 = qf.c.f30553c;
                                kotlin.jvm.internal.m.c(context17);
                                objI2 = context17.getResources().getQuantityString(R.plurals.p109b_trial_days_left, iIntValue12, Arrays.copyOf(objArr, 1));
                                if (vf.i.b(objI2) != null) {
                                    Object[] objArrCopyOf12 = Arrays.copyOf(objArr, 1);
                                    objI2 = String.format("Free trial: %1$d days left", Arrays.copyOf(objArrCopyOf12, objArrCopyOf12.length));
                                }
                                str = (String) objI2;
                            } else {
                                context = qf.c.f30553c;
                                if (context != null) {
                                    objI = context.getString(R.string.p109b_trial_active);
                                    if (objI instanceof vf.h) {
                                        objI = null;
                                    }
                                    str = (String) objI;
                                    if (str == null) {
                                        str = "Your free trial is running";
                                    }
                                } else {
                                    str = "Your free trial is running";
                                }
                            }
                            String str15 = str;
                            boolean z116 = z11;
                            kg.c cVar17 = cVar3;
                            n0 n0Var12 = new n0(sub, cVar17, list3, z116, onManage);
                            cVar4 = cVar17;
                            list4 = list3;
                            z12 = z116;
                            C(j1111119, j1111119, fVarK12, str15, t0.f.b(oVar, 1079896980, n0Var12), oVar, 24630);
                            oVar.s(false);
                        } else {
                            list4 = list3;
                            z12 = z11;
                            cVar4 = cVar3;
                            if (z2) {
                                oVar.W(-207354420);
                                oVar.s(false);
                            } else {
                                oVar.W(-207354420);
                                oVar.s(false);
                            }
                        }
                        z14 = z12;
                        cVar5 = cVar4;
                        list2 = list4;
                    }
                }
                list4 = list3;
                z12 = z11;
                cVar4 = cVar3;
                z14 = z12;
                cVar5 = cVar4;
                list2 = list4;
            } else {
                if (i17 != 0) {
                    list3 = wf.t.f35060a;
                } else {
                    list3 = list2;
                }
                i16 = 0;
                if (i12 != 0) {
                    z11 = false;
                } else {
                    z11 = z10;
                }
                if (i14 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar2;
                }
                if (f21075b.contains(sub.f30871a)) {
                    oVar.W(-1807892962);
                    long j11111110 = of.k.f28739q;
                    long j11111111 = of.k.f28748z;
                    obj = null;
                    h1.f fVarI13 = x2.i();
                    payment = sub.f30871a;
                    kotlin.jvm.internal.m.f(payment, "payment");
                    if (payment == c3.C) {
                        context5 = qf.c.f30553c;
                        if (context5 != null) {
                            objI6 = context5.getString(R.string.c109b_not_active_title);
                            if (!(objI6 instanceof vf.h)) {
                                obj = objI6;
                            }
                            str3 = (String) obj;
                            if (str3 == null) {
                                str3 = "Subscription not active";
                            }
                        } else {
                            str3 = "Subscription not active";
                        }
                    } else {
                        context4 = qf.c.f30553c;
                        if (context4 != null) {
                            objI5 = context4.getString(R.string.p109b_payment_title);
                            if (!(objI5 instanceof vf.h)) {
                                obj = objI5;
                            }
                            str3 = (String) obj;
                            if (str3 == null) {
                                str3 = "Payment didn't go through";
                            }
                        } else {
                            str3 = "Payment didn't go through";
                        }
                    }
                    C(j11111110, j11111111, fVarI13, str3, t0.f.b(oVar, -1710128037, new kg.f() { // from class: ef.l0
                        /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                        /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                        @Override // kg.f
                        public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                            String str16;
                            Object objI7;
                            Object objI8;
                            switch (i16) {
                                case 0:
                                    o3 o3Var = sub;
                                    kg.a aVar = onManage;
                                    x.t StatusCard = (x.t) obj2;
                                    l0.o oVar2 = (l0.o) obj3;
                                    int iIntValue13 = ((Integer) obj4).intValue();
                                    kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                    if ((iIntValue13 & 17) == 16 && oVar2.E()) {
                                        oVar2.Q();
                                    } else {
                                        sg.i iVar = q2.f30958a;
                                        String strB = q2.b(o3Var.f30871a);
                                        a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                        c3 payment2 = o3Var.f30871a;
                                        kotlin.jvm.internal.m.f(payment2, "payment");
                                        if (payment2 == c3.C) {
                                            Context context18 = qf.c.f30553c;
                                            if (context18 != null) {
                                                try {
                                                    objI8 = context18.getString(R.string.c109b_check_in_play);
                                                } catch (Throwable th8) {
                                                    objI8 = n5.i(th8);
                                                }
                                                str16 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                if (str16 == null) {
                                                    str16 = "Check in Google Play";
                                                }
                                            } else {
                                                str16 = "Check in Google Play";
                                            }
                                        } else {
                                            Context context19 = qf.c.f30553c;
                                            if (context19 != null) {
                                                try {
                                                    objI7 = context19.getString(R.string.p109b_fix_in_play);
                                                } catch (Throwable th9) {
                                                    objI7 = n5.i(th9);
                                                }
                                                str16 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                if (str16 == null) {
                                                    str16 = "Fix it in Google Play";
                                                }
                                            } else {
                                                str16 = "Fix it in Google Play";
                                            }
                                        }
                                        of.l.b(str16, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                    }
                                    break;
                                default:
                                    o3 o3Var2 = sub;
                                    kg.a aVar2 = onManage;
                                    x.t StatusCard2 = (x.t) obj2;
                                    l0.o oVar3 = (l0.o) obj3;
                                    int iIntValue14 = ((Integer) obj4).intValue();
                                    kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                    if ((iIntValue14 & 17) == 16 && oVar3.E()) {
                                        oVar3.Q();
                                    } else {
                                        sg.i iVar2 = q2.f30958a;
                                        String strB2 = q2.b(o3Var2.f30871a);
                                        a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                        p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                    }
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    }), oVar, 24630);
                    oVar.s(false);
                } else {
                    c3Var = sub.f30871a;
                    if (c3Var == c3.f30567e) {
                        oVar.W(-1807871487);
                        long j11111112 = of.k.f28737o;
                        fVarB2 = a5.f3204d;
                        if (fVarB2 == null) {
                            h1.e eVar115 = new h1.e("Filled.PauseCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i11112 = h1.i0.f23008a;
                            d1.o0 o0Var115 = new d1.o0(d1.u.f19344b);
                            h1.g gVarG115 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                            gVarG115.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                            gVarG115.l(4.48f, 10.0f, 10.0f, 10.0f);
                            gVarG115.l(10.0f, -4.48f, 10.0f, -10.0f);
                            gVarG115.k(17.52f, 2.0f, 12.0f, 2.0f);
                            gVarG115.c();
                            gVarG115.j(11.0f, 16.0f);
                            gVarG115.f(9.0f);
                            gVarG115.n(8.0f);
                            gVarG115.g(2.0f);
                            gVarG115.n(16.0f);
                            gVarG115.c();
                            gVarG115.j(15.0f, 16.0f);
                            gVarG115.g(-2.0f);
                            gVarG115.n(8.0f);
                            gVarG115.g(2.0f);
                            gVarG115.n(16.0f);
                            gVarG115.c();
                            h1.e.a(eVar115, gVarG115.f22978a, o0Var115);
                            fVarB2 = eVar115.b();
                            a5.f3204d = fVarB2;
                        }
                        h1.f fVar13 = fVarB2;
                        if (z2) {
                            context3 = qf.c.f30553c;
                            if (context3 != null) {
                                objI4 = context3.getString(R.string.c109p_sub_paused_title);
                                if (objI4 instanceof vf.h) {
                                    objI4 = null;
                                }
                                str2 = (String) objI4;
                                if (str2 == null) {
                                    str2 = "Subscription is paused";
                                }
                            } else {
                                str2 = "Subscription is paused";
                            }
                        } else {
                            context2 = qf.c.f30553c;
                            if (context2 != null) {
                                objI3 = context2.getString(R.string.b109_suspended_title);
                                if (objI3 instanceof vf.h) {
                                    objI3 = null;
                                }
                                str2 = (String) objI3;
                                if (str2 == null) {
                                    str2 = "Premium is paused";
                                }
                            } else {
                                str2 = "Premium is paused";
                            }
                        }
                        final int i11113 = 1;
                        C(j11111112, j11111112, fVar13, str2, t0.f.b(oVar, -851228654, new kg.f() { // from class: ef.l0
                            /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                            /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                            @Override // kg.f
                            public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                String str16;
                                Object objI7;
                                Object objI8;
                                switch (i11113) {
                                    case 0:
                                        o3 o3Var = sub;
                                        kg.a aVar = onManage;
                                        x.t StatusCard = (x.t) obj2;
                                        l0.o oVar2 = (l0.o) obj3;
                                        int iIntValue13 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                        if ((iIntValue13 & 17) == 16 && oVar2.E()) {
                                            oVar2.Q();
                                        } else {
                                            sg.i iVar = q2.f30958a;
                                            String strB = q2.b(o3Var.f30871a);
                                            a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                            c3 payment2 = o3Var.f30871a;
                                            kotlin.jvm.internal.m.f(payment2, "payment");
                                            if (payment2 == c3.C) {
                                                Context context18 = qf.c.f30553c;
                                                if (context18 != null) {
                                                    try {
                                                        objI8 = context18.getString(R.string.c109b_check_in_play);
                                                    } catch (Throwable th8) {
                                                        objI8 = n5.i(th8);
                                                    }
                                                    str16 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                    if (str16 == null) {
                                                        str16 = "Check in Google Play";
                                                    }
                                                } else {
                                                    str16 = "Check in Google Play";
                                                }
                                            } else {
                                                Context context19 = qf.c.f30553c;
                                                if (context19 != null) {
                                                    try {
                                                        objI7 = context19.getString(R.string.p109b_fix_in_play);
                                                    } catch (Throwable th9) {
                                                        objI7 = n5.i(th9);
                                                    }
                                                    str16 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                    if (str16 == null) {
                                                        str16 = "Fix it in Google Play";
                                                    }
                                                } else {
                                                    str16 = "Fix it in Google Play";
                                                }
                                            }
                                            of.l.b(str16, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                        }
                                        break;
                                    default:
                                        o3 o3Var2 = sub;
                                        kg.a aVar2 = onManage;
                                        x.t StatusCard2 = (x.t) obj2;
                                        l0.o oVar3 = (l0.o) obj3;
                                        int iIntValue14 = ((Integer) obj4).intValue();
                                        kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                        if ((iIntValue14 & 17) == 16 && oVar3.E()) {
                                            oVar3.Q();
                                        } else {
                                            sg.i iVar2 = q2.f30958a;
                                            String strB2 = q2.b(o3Var2.f30871a);
                                            a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                            p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                        }
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        }), oVar, 24630);
                        oVar.s(false);
                    } else {
                        if (c3Var == c3.f30568f) {
                            oVar.W(-1807859696);
                            long j11111113 = of.k.f28737o;
                            fVarB = j5.f4033d;
                            if (fVarB == null) {
                                h1.e eVar116 = new h1.e("Filled.Pending", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i212 = h1.i0.f23008a;
                                d1.o0 o0Var116 = new d1.o0(d1.u.f19344b);
                                h1.g gVarG116 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                                gVarG116.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                gVarG116.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
                                gVarG116.l(10.0f, -4.48f, 10.0f, -10.0f);
                                gVarG116.d(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
                                gVarG116.c();
                                gVarG116.j(7.0f, 13.5f);
                                gVarG116.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG116.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG116.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG116.d(8.5f, 12.83f, 7.83f, 13.5f, 7.0f, 13.5f);
                                gVarG116.c();
                                gVarG116.j(12.0f, 13.5f);
                                gVarG116.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG116.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG116.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG116.d(13.5f, 12.83f, 12.83f, 13.5f, 12.0f, 13.5f);
                                gVarG116.c();
                                gVarG116.j(17.0f, 13.5f);
                                gVarG116.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                                gVarG116.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                                gVarG116.l(1.5f, 0.67f, 1.5f, 1.5f);
                                gVarG116.d(18.5f, 12.83f, 17.83f, 13.5f, 17.0f, 13.5f);
                                gVarG116.c();
                                h1.e.a(eVar116, gVarG116.f22978a, o0Var116);
                                fVarB = eVar116.b();
                                j5.f4033d = fVarB;
                            }
                            C(j11111113, j11111113, fVarB, qf.c.f(R.string.b109_title_pending, "Payment pending"), t0.f.b(oVar, 114334163, new m0(0, onManage, z2)), oVar, 24630);
                            oVar.s(false);
                        } else if (kotlin.jvm.internal.m.a(sub.f30874d, Boolean.TRUE)) {
                            oVar.W(-1807849011);
                            long j11111114 = of.k.A;
                            h1.f fVarK13 = nh.k();
                            num = sub.f30875e;
                            if (num != null) {
                                int iIntValue13 = num.intValue();
                                objArr = new Object[]{num};
                                Context context18 = qf.c.f30553c;
                                kotlin.jvm.internal.m.c(context18);
                                objI2 = context18.getResources().getQuantityString(R.plurals.p109b_trial_days_left, iIntValue13, Arrays.copyOf(objArr, 1));
                                if (vf.i.b(objI2) != null) {
                                    Object[] objArrCopyOf13 = Arrays.copyOf(objArr, 1);
                                    objI2 = String.format("Free trial: %1$d days left", Arrays.copyOf(objArrCopyOf13, objArrCopyOf13.length));
                                }
                                str = (String) objI2;
                            } else {
                                context = qf.c.f30553c;
                                if (context != null) {
                                    objI = context.getString(R.string.p109b_trial_active);
                                    if (objI instanceof vf.h) {
                                        objI = null;
                                    }
                                    str = (String) objI;
                                    if (str == null) {
                                        str = "Your free trial is running";
                                    }
                                } else {
                                    str = "Your free trial is running";
                                }
                            }
                            String str16 = str;
                            boolean z117 = z11;
                            kg.c cVar18 = cVar3;
                            n0 n0Var13 = new n0(sub, cVar18, list3, z117, onManage);
                            cVar4 = cVar18;
                            list4 = list3;
                            z12 = z117;
                            C(j11111114, j11111114, fVarK13, str16, t0.f.b(oVar, 1079896980, n0Var13), oVar, 24630);
                            oVar.s(false);
                        } else {
                            list4 = list3;
                            z12 = z11;
                            cVar4 = cVar3;
                            if (z2) {
                                oVar.W(-207354420);
                                oVar.s(false);
                            } else {
                                oVar.W(-207354420);
                                oVar.s(false);
                            }
                        }
                        z14 = z12;
                        cVar5 = cVar4;
                        list2 = list4;
                    }
                }
                list4 = list3;
                z12 = z11;
                cVar4 = cVar3;
                z14 = z12;
                cVar5 = cVar4;
                list2 = list4;
            }
            i1VarW = oVar.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new o0(sub, z2, onManage, list2, z14, cVar5, i4, i10);
            }
        }
        i11 |= 196608;
        cVar2 = cVar;
        if ((74899 & i11) == 74898) {
            if (i17 != 0) {
                list3 = wf.t.f35060a;
            } else {
                list3 = list2;
            }
            i16 = 0;
            if (i12 != 0) {
                z11 = false;
            } else {
                z11 = z10;
            }
            if (i14 != 0) {
                cVar3 = null;
            } else {
                cVar3 = cVar2;
            }
            if (f21075b.contains(sub.f30871a)) {
                oVar.W(-1807892962);
                long j11111115 = of.k.f28739q;
                long j11111116 = of.k.f28748z;
                obj = null;
                h1.f fVarI14 = x2.i();
                payment = sub.f30871a;
                kotlin.jvm.internal.m.f(payment, "payment");
                if (payment == c3.C) {
                    context5 = qf.c.f30553c;
                    if (context5 != null) {
                        objI6 = context5.getString(R.string.c109b_not_active_title);
                        if (!(objI6 instanceof vf.h)) {
                            obj = objI6;
                        }
                        str3 = (String) obj;
                        if (str3 == null) {
                            str3 = "Subscription not active";
                        }
                    } else {
                        str3 = "Subscription not active";
                    }
                } else {
                    context4 = qf.c.f30553c;
                    if (context4 != null) {
                        objI5 = context4.getString(R.string.p109b_payment_title);
                        if (!(objI5 instanceof vf.h)) {
                            obj = objI5;
                        }
                        str3 = (String) obj;
                        if (str3 == null) {
                            str3 = "Payment didn't go through";
                        }
                    } else {
                        str3 = "Payment didn't go through";
                    }
                }
                C(j11111115, j11111116, fVarI14, str3, t0.f.b(oVar, -1710128037, new kg.f() { // from class: ef.l0
                    /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                    /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                    @Override // kg.f
                    public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                        String str17;
                        Object objI7;
                        Object objI8;
                        switch (i16) {
                            case 0:
                                o3 o3Var = sub;
                                kg.a aVar = onManage;
                                x.t StatusCard = (x.t) obj2;
                                l0.o oVar2 = (l0.o) obj3;
                                int iIntValue14 = ((Integer) obj4).intValue();
                                kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                if ((iIntValue14 & 17) == 16 && oVar2.E()) {
                                    oVar2.Q();
                                } else {
                                    sg.i iVar = q2.f30958a;
                                    String strB = q2.b(o3Var.f30871a);
                                    a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                    c3 payment2 = o3Var.f30871a;
                                    kotlin.jvm.internal.m.f(payment2, "payment");
                                    if (payment2 == c3.C) {
                                        Context context19 = qf.c.f30553c;
                                        if (context19 != null) {
                                            try {
                                                objI8 = context19.getString(R.string.c109b_check_in_play);
                                            } catch (Throwable th8) {
                                                objI8 = n5.i(th8);
                                            }
                                            str17 = (String) (objI8 instanceof vf.h ? null : objI8);
                                            if (str17 == null) {
                                                str17 = "Check in Google Play";
                                            }
                                        } else {
                                            str17 = "Check in Google Play";
                                        }
                                    } else {
                                        Context context110 = qf.c.f30553c;
                                        if (context110 != null) {
                                            try {
                                                objI7 = context110.getString(R.string.p109b_fix_in_play);
                                            } catch (Throwable th9) {
                                                objI7 = n5.i(th9);
                                            }
                                            str17 = (String) (objI7 instanceof vf.h ? null : objI7);
                                            if (str17 == null) {
                                                str17 = "Fix it in Google Play";
                                            }
                                        } else {
                                            str17 = "Fix it in Google Play";
                                        }
                                    }
                                    of.l.b(str17, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                }
                                break;
                            default:
                                o3 o3Var2 = sub;
                                kg.a aVar2 = onManage;
                                x.t StatusCard2 = (x.t) obj2;
                                l0.o oVar3 = (l0.o) obj3;
                                int iIntValue15 = ((Integer) obj4).intValue();
                                kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                if ((iIntValue15 & 17) == 16 && oVar3.E()) {
                                    oVar3.Q();
                                } else {
                                    sg.i iVar2 = q2.f30958a;
                                    String strB2 = q2.b(o3Var2.f30871a);
                                    a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                    p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                }
                                break;
                        }
                        return vf.r.f34459a;
                    }
                }), oVar, 24630);
                oVar.s(false);
            } else {
                c3Var = sub.f30871a;
                if (c3Var == c3.f30567e) {
                    oVar.W(-1807871487);
                    long j11111117 = of.k.f28737o;
                    fVarB2 = a5.f3204d;
                    if (fVarB2 == null) {
                        h1.e eVar117 = new h1.e("Filled.PauseCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i11114 = h1.i0.f23008a;
                        d1.o0 o0Var117 = new d1.o0(d1.u.f19344b);
                        h1.g gVarG117 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                        gVarG117.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                        gVarG117.l(4.48f, 10.0f, 10.0f, 10.0f);
                        gVarG117.l(10.0f, -4.48f, 10.0f, -10.0f);
                        gVarG117.k(17.52f, 2.0f, 12.0f, 2.0f);
                        gVarG117.c();
                        gVarG117.j(11.0f, 16.0f);
                        gVarG117.f(9.0f);
                        gVarG117.n(8.0f);
                        gVarG117.g(2.0f);
                        gVarG117.n(16.0f);
                        gVarG117.c();
                        gVarG117.j(15.0f, 16.0f);
                        gVarG117.g(-2.0f);
                        gVarG117.n(8.0f);
                        gVarG117.g(2.0f);
                        gVarG117.n(16.0f);
                        gVarG117.c();
                        h1.e.a(eVar117, gVarG117.f22978a, o0Var117);
                        fVarB2 = eVar117.b();
                        a5.f3204d = fVarB2;
                    }
                    h1.f fVar14 = fVarB2;
                    if (z2) {
                        context3 = qf.c.f30553c;
                        if (context3 != null) {
                            objI4 = context3.getString(R.string.c109p_sub_paused_title);
                            if (objI4 instanceof vf.h) {
                                objI4 = null;
                            }
                            str2 = (String) objI4;
                            if (str2 == null) {
                                str2 = "Subscription is paused";
                            }
                        } else {
                            str2 = "Subscription is paused";
                        }
                    } else {
                        context2 = qf.c.f30553c;
                        if (context2 != null) {
                            objI3 = context2.getString(R.string.b109_suspended_title);
                            if (objI3 instanceof vf.h) {
                                objI3 = null;
                            }
                            str2 = (String) objI3;
                            if (str2 == null) {
                                str2 = "Premium is paused";
                            }
                        } else {
                            str2 = "Premium is paused";
                        }
                    }
                    final int i11115 = 1;
                    C(j11111117, j11111117, fVar14, str2, t0.f.b(oVar, -851228654, new kg.f() { // from class: ef.l0
                        /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                        /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                        @Override // kg.f
                        public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                            String str17;
                            Object objI7;
                            Object objI8;
                            switch (i11115) {
                                case 0:
                                    o3 o3Var = sub;
                                    kg.a aVar = onManage;
                                    x.t StatusCard = (x.t) obj2;
                                    l0.o oVar2 = (l0.o) obj3;
                                    int iIntValue14 = ((Integer) obj4).intValue();
                                    kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                    if ((iIntValue14 & 17) == 16 && oVar2.E()) {
                                        oVar2.Q();
                                    } else {
                                        sg.i iVar = q2.f30958a;
                                        String strB = q2.b(o3Var.f30871a);
                                        a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                        c3 payment2 = o3Var.f30871a;
                                        kotlin.jvm.internal.m.f(payment2, "payment");
                                        if (payment2 == c3.C) {
                                            Context context19 = qf.c.f30553c;
                                            if (context19 != null) {
                                                try {
                                                    objI8 = context19.getString(R.string.c109b_check_in_play);
                                                } catch (Throwable th8) {
                                                    objI8 = n5.i(th8);
                                                }
                                                str17 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                if (str17 == null) {
                                                    str17 = "Check in Google Play";
                                                }
                                            } else {
                                                str17 = "Check in Google Play";
                                            }
                                        } else {
                                            Context context110 = qf.c.f30553c;
                                            if (context110 != null) {
                                                try {
                                                    objI7 = context110.getString(R.string.p109b_fix_in_play);
                                                } catch (Throwable th9) {
                                                    objI7 = n5.i(th9);
                                                }
                                                str17 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                if (str17 == null) {
                                                    str17 = "Fix it in Google Play";
                                                }
                                            } else {
                                                str17 = "Fix it in Google Play";
                                            }
                                        }
                                        of.l.b(str17, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                    }
                                    break;
                                default:
                                    o3 o3Var2 = sub;
                                    kg.a aVar2 = onManage;
                                    x.t StatusCard2 = (x.t) obj2;
                                    l0.o oVar3 = (l0.o) obj3;
                                    int iIntValue15 = ((Integer) obj4).intValue();
                                    kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                    if ((iIntValue15 & 17) == 16 && oVar3.E()) {
                                        oVar3.Q();
                                    } else {
                                        sg.i iVar2 = q2.f30958a;
                                        String strB2 = q2.b(o3Var2.f30871a);
                                        a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                        p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                    }
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    }), oVar, 24630);
                    oVar.s(false);
                } else {
                    if (c3Var == c3.f30568f) {
                        oVar.W(-1807859696);
                        long j11111118 = of.k.f28737o;
                        fVarB = j5.f4033d;
                        if (fVarB == null) {
                            h1.e eVar118 = new h1.e("Filled.Pending", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i213 = h1.i0.f23008a;
                            d1.o0 o0Var118 = new d1.o0(d1.u.f19344b);
                            h1.g gVarG118 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                            gVarG118.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                            gVarG118.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
                            gVarG118.l(10.0f, -4.48f, 10.0f, -10.0f);
                            gVarG118.d(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
                            gVarG118.c();
                            gVarG118.j(7.0f, 13.5f);
                            gVarG118.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                            gVarG118.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                            gVarG118.l(1.5f, 0.67f, 1.5f, 1.5f);
                            gVarG118.d(8.5f, 12.83f, 7.83f, 13.5f, 7.0f, 13.5f);
                            gVarG118.c();
                            gVarG118.j(12.0f, 13.5f);
                            gVarG118.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                            gVarG118.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                            gVarG118.l(1.5f, 0.67f, 1.5f, 1.5f);
                            gVarG118.d(13.5f, 12.83f, 12.83f, 13.5f, 12.0f, 13.5f);
                            gVarG118.c();
                            gVarG118.j(17.0f, 13.5f);
                            gVarG118.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                            gVarG118.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                            gVarG118.l(1.5f, 0.67f, 1.5f, 1.5f);
                            gVarG118.d(18.5f, 12.83f, 17.83f, 13.5f, 17.0f, 13.5f);
                            gVarG118.c();
                            h1.e.a(eVar118, gVarG118.f22978a, o0Var118);
                            fVarB = eVar118.b();
                            j5.f4033d = fVarB;
                        }
                        C(j11111118, j11111118, fVarB, qf.c.f(R.string.b109_title_pending, "Payment pending"), t0.f.b(oVar, 114334163, new m0(0, onManage, z2)), oVar, 24630);
                        oVar.s(false);
                    } else if (kotlin.jvm.internal.m.a(sub.f30874d, Boolean.TRUE)) {
                        oVar.W(-1807849011);
                        long j11111119 = of.k.A;
                        h1.f fVarK14 = nh.k();
                        num = sub.f30875e;
                        if (num != null) {
                            int iIntValue14 = num.intValue();
                            objArr = new Object[]{num};
                            Context context19 = qf.c.f30553c;
                            kotlin.jvm.internal.m.c(context19);
                            objI2 = context19.getResources().getQuantityString(R.plurals.p109b_trial_days_left, iIntValue14, Arrays.copyOf(objArr, 1));
                            if (vf.i.b(objI2) != null) {
                                Object[] objArrCopyOf14 = Arrays.copyOf(objArr, 1);
                                objI2 = String.format("Free trial: %1$d days left", Arrays.copyOf(objArrCopyOf14, objArrCopyOf14.length));
                            }
                            str = (String) objI2;
                        } else {
                            context = qf.c.f30553c;
                            if (context != null) {
                                objI = context.getString(R.string.p109b_trial_active);
                                if (objI instanceof vf.h) {
                                    objI = null;
                                }
                                str = (String) objI;
                                if (str == null) {
                                    str = "Your free trial is running";
                                }
                            } else {
                                str = "Your free trial is running";
                            }
                        }
                        String str17 = str;
                        boolean z118 = z11;
                        kg.c cVar19 = cVar3;
                        n0 n0Var14 = new n0(sub, cVar19, list3, z118, onManage);
                        cVar4 = cVar19;
                        list4 = list3;
                        z12 = z118;
                        C(j11111119, j11111119, fVarK14, str17, t0.f.b(oVar, 1079896980, n0Var14), oVar, 24630);
                        oVar.s(false);
                    } else {
                        list4 = list3;
                        z12 = z11;
                        cVar4 = cVar3;
                        if (z2) {
                            oVar.W(-207354420);
                            oVar.s(false);
                        } else {
                            oVar.W(-207354420);
                            oVar.s(false);
                        }
                    }
                    z14 = z12;
                    cVar5 = cVar4;
                    list2 = list4;
                }
            }
            list4 = list3;
            z12 = z11;
            cVar4 = cVar3;
            z14 = z12;
            cVar5 = cVar4;
            list2 = list4;
        } else {
            if (i17 != 0) {
                list3 = wf.t.f35060a;
            } else {
                list3 = list2;
            }
            i16 = 0;
            if (i12 != 0) {
                z11 = false;
            } else {
                z11 = z10;
            }
            if (i14 != 0) {
                cVar3 = null;
            } else {
                cVar3 = cVar2;
            }
            if (f21075b.contains(sub.f30871a)) {
                oVar.W(-1807892962);
                long j111111110 = of.k.f28739q;
                long j111111111 = of.k.f28748z;
                obj = null;
                h1.f fVarI15 = x2.i();
                payment = sub.f30871a;
                kotlin.jvm.internal.m.f(payment, "payment");
                if (payment == c3.C) {
                    context5 = qf.c.f30553c;
                    if (context5 != null) {
                        objI6 = context5.getString(R.string.c109b_not_active_title);
                        if (!(objI6 instanceof vf.h)) {
                            obj = objI6;
                        }
                        str3 = (String) obj;
                        if (str3 == null) {
                            str3 = "Subscription not active";
                        }
                    } else {
                        str3 = "Subscription not active";
                    }
                } else {
                    context4 = qf.c.f30553c;
                    if (context4 != null) {
                        objI5 = context4.getString(R.string.p109b_payment_title);
                        if (!(objI5 instanceof vf.h)) {
                            obj = objI5;
                        }
                        str3 = (String) obj;
                        if (str3 == null) {
                            str3 = "Payment didn't go through";
                        }
                    } else {
                        str3 = "Payment didn't go through";
                    }
                }
                C(j111111110, j111111111, fVarI15, str3, t0.f.b(oVar, -1710128037, new kg.f() { // from class: ef.l0
                    /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                    /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                    @Override // kg.f
                    public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                        String str18;
                        Object objI7;
                        Object objI8;
                        switch (i16) {
                            case 0:
                                o3 o3Var = sub;
                                kg.a aVar = onManage;
                                x.t StatusCard = (x.t) obj2;
                                l0.o oVar2 = (l0.o) obj3;
                                int iIntValue15 = ((Integer) obj4).intValue();
                                kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                if ((iIntValue15 & 17) == 16 && oVar2.E()) {
                                    oVar2.Q();
                                } else {
                                    sg.i iVar = q2.f30958a;
                                    String strB = q2.b(o3Var.f30871a);
                                    a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                    c3 payment2 = o3Var.f30871a;
                                    kotlin.jvm.internal.m.f(payment2, "payment");
                                    if (payment2 == c3.C) {
                                        Context context110 = qf.c.f30553c;
                                        if (context110 != null) {
                                            try {
                                                objI8 = context110.getString(R.string.c109b_check_in_play);
                                            } catch (Throwable th8) {
                                                objI8 = n5.i(th8);
                                            }
                                            str18 = (String) (objI8 instanceof vf.h ? null : objI8);
                                            if (str18 == null) {
                                                str18 = "Check in Google Play";
                                            }
                                        } else {
                                            str18 = "Check in Google Play";
                                        }
                                    } else {
                                        Context context111 = qf.c.f30553c;
                                        if (context111 != null) {
                                            try {
                                                objI7 = context111.getString(R.string.p109b_fix_in_play);
                                            } catch (Throwable th9) {
                                                objI7 = n5.i(th9);
                                            }
                                            str18 = (String) (objI7 instanceof vf.h ? null : objI7);
                                            if (str18 == null) {
                                                str18 = "Fix it in Google Play";
                                            }
                                        } else {
                                            str18 = "Fix it in Google Play";
                                        }
                                    }
                                    of.l.b(str18, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                }
                                break;
                            default:
                                o3 o3Var2 = sub;
                                kg.a aVar2 = onManage;
                                x.t StatusCard2 = (x.t) obj2;
                                l0.o oVar3 = (l0.o) obj3;
                                int iIntValue16 = ((Integer) obj4).intValue();
                                kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                if ((iIntValue16 & 17) == 16 && oVar3.E()) {
                                    oVar3.Q();
                                } else {
                                    sg.i iVar2 = q2.f30958a;
                                    String strB2 = q2.b(o3Var2.f30871a);
                                    a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                    p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                }
                                break;
                        }
                        return vf.r.f34459a;
                    }
                }), oVar, 24630);
                oVar.s(false);
            } else {
                c3Var = sub.f30871a;
                if (c3Var == c3.f30567e) {
                    oVar.W(-1807871487);
                    long j111111112 = of.k.f28737o;
                    fVarB2 = a5.f3204d;
                    if (fVarB2 == null) {
                        h1.e eVar119 = new h1.e("Filled.PauseCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i11116 = h1.i0.f23008a;
                        d1.o0 o0Var119 = new d1.o0(d1.u.f19344b);
                        h1.g gVarG119 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                        gVarG119.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                        gVarG119.l(4.48f, 10.0f, 10.0f, 10.0f);
                        gVarG119.l(10.0f, -4.48f, 10.0f, -10.0f);
                        gVarG119.k(17.52f, 2.0f, 12.0f, 2.0f);
                        gVarG119.c();
                        gVarG119.j(11.0f, 16.0f);
                        gVarG119.f(9.0f);
                        gVarG119.n(8.0f);
                        gVarG119.g(2.0f);
                        gVarG119.n(16.0f);
                        gVarG119.c();
                        gVarG119.j(15.0f, 16.0f);
                        gVarG119.g(-2.0f);
                        gVarG119.n(8.0f);
                        gVarG119.g(2.0f);
                        gVarG119.n(16.0f);
                        gVarG119.c();
                        h1.e.a(eVar119, gVarG119.f22978a, o0Var119);
                        fVarB2 = eVar119.b();
                        a5.f3204d = fVarB2;
                    }
                    h1.f fVar15 = fVarB2;
                    if (z2) {
                        context3 = qf.c.f30553c;
                        if (context3 != null) {
                            objI4 = context3.getString(R.string.c109p_sub_paused_title);
                            if (objI4 instanceof vf.h) {
                                objI4 = null;
                            }
                            str2 = (String) objI4;
                            if (str2 == null) {
                                str2 = "Subscription is paused";
                            }
                        } else {
                            str2 = "Subscription is paused";
                        }
                    } else {
                        context2 = qf.c.f30553c;
                        if (context2 != null) {
                            objI3 = context2.getString(R.string.b109_suspended_title);
                            if (objI3 instanceof vf.h) {
                                objI3 = null;
                            }
                            str2 = (String) objI3;
                            if (str2 == null) {
                                str2 = "Premium is paused";
                            }
                        } else {
                            str2 = "Premium is paused";
                        }
                    }
                    final int i11117 = 1;
                    C(j111111112, j111111112, fVar15, str2, t0.f.b(oVar, -851228654, new kg.f() { // from class: ef.l0
                        /* JADX WARN: Code duplicated, block: B:42:0x0101  */
                        /* JADX WARN: Code duplicated, block: B:57:0x0120  */
                        @Override // kg.f
                        public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                            String str18;
                            Object objI7;
                            Object objI8;
                            switch (i11117) {
                                case 0:
                                    o3 o3Var = sub;
                                    kg.a aVar = onManage;
                                    x.t StatusCard = (x.t) obj2;
                                    l0.o oVar2 = (l0.o) obj3;
                                    int iIntValue15 = ((Integer) obj4).intValue();
                                    kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                                    if ((iIntValue15 & 17) == 16 && oVar2.E()) {
                                        oVar2.Q();
                                    } else {
                                        sg.i iVar = q2.f30958a;
                                        String strB = q2.b(o3Var.f30871a);
                                        a7.b(strB == null ? "" : strB, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                                        c3 payment2 = o3Var.f30871a;
                                        kotlin.jvm.internal.m.f(payment2, "payment");
                                        if (payment2 == c3.C) {
                                            Context context110 = qf.c.f30553c;
                                            if (context110 != null) {
                                                try {
                                                    objI8 = context110.getString(R.string.c109b_check_in_play);
                                                } catch (Throwable th8) {
                                                    objI8 = n5.i(th8);
                                                }
                                                str18 = (String) (objI8 instanceof vf.h ? null : objI8);
                                                if (str18 == null) {
                                                    str18 = "Check in Google Play";
                                                }
                                            } else {
                                                str18 = "Check in Google Play";
                                            }
                                        } else {
                                            Context context111 = qf.c.f30553c;
                                            if (context111 != null) {
                                                try {
                                                    objI7 = context111.getString(R.string.p109b_fix_in_play);
                                                } catch (Throwable th9) {
                                                    objI7 = n5.i(th9);
                                                }
                                                str18 = (String) (objI7 instanceof vf.h ? null : objI7);
                                                if (str18 == null) {
                                                    str18 = "Fix it in Google Play";
                                                }
                                            } else {
                                                str18 = "Fix it in Google Play";
                                            }
                                        }
                                        of.l.b(str18, aVar, androidx.compose.foundation.layout.c.f1153a, of.a.Redstone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                    }
                                    break;
                                default:
                                    o3 o3Var2 = sub;
                                    kg.a aVar2 = onManage;
                                    x.t StatusCard2 = (x.t) obj2;
                                    l0.o oVar3 = (l0.o) obj3;
                                    int iIntValue16 = ((Integer) obj4).intValue();
                                    kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                                    if ((iIntValue16 & 17) == 16 && oVar3.E()) {
                                        oVar3.Q();
                                    } else {
                                        sg.i iVar2 = q2.f30958a;
                                        String strB2 = q2.b(o3Var2.f30871a);
                                        a7.b(strB2 != null ? strB2 : "", null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                        p1.c(aVar2, of.k.f28737o, oVar3, 48);
                                    }
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    }), oVar, 24630);
                    oVar.s(false);
                } else {
                    if (c3Var == c3.f30568f) {
                        oVar.W(-1807859696);
                        long j111111113 = of.k.f28737o;
                        fVarB = j5.f4033d;
                        if (fVarB == null) {
                            h1.e eVar1110 = new h1.e("Filled.Pending", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i214 = h1.i0.f23008a;
                            d1.o0 o0Var1110 = new d1.o0(d1.u.f19344b);
                            h1.g gVarG1110 = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                            gVarG1110.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                            gVarG1110.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
                            gVarG1110.l(10.0f, -4.48f, 10.0f, -10.0f);
                            gVarG1110.d(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
                            gVarG1110.c();
                            gVarG1110.j(7.0f, 13.5f);
                            gVarG1110.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                            gVarG1110.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                            gVarG1110.l(1.5f, 0.67f, 1.5f, 1.5f);
                            gVarG1110.d(8.5f, 12.83f, 7.83f, 13.5f, 7.0f, 13.5f);
                            gVarG1110.c();
                            gVarG1110.j(12.0f, 13.5f);
                            gVarG1110.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                            gVarG1110.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                            gVarG1110.l(1.5f, 0.67f, 1.5f, 1.5f);
                            gVarG1110.d(13.5f, 12.83f, 12.83f, 13.5f, 12.0f, 13.5f);
                            gVarG1110.c();
                            gVarG1110.j(17.0f, 13.5f);
                            gVarG1110.e(-0.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, -0.67f, -1.5f, -1.5f);
                            gVarG1110.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                            gVarG1110.l(1.5f, 0.67f, 1.5f, 1.5f);
                            gVarG1110.d(18.5f, 12.83f, 17.83f, 13.5f, 17.0f, 13.5f);
                            gVarG1110.c();
                            h1.e.a(eVar1110, gVarG1110.f22978a, o0Var1110);
                            fVarB = eVar1110.b();
                            j5.f4033d = fVarB;
                        }
                        C(j111111113, j111111113, fVarB, qf.c.f(R.string.b109_title_pending, "Payment pending"), t0.f.b(oVar, 114334163, new m0(0, onManage, z2)), oVar, 24630);
                        oVar.s(false);
                    } else if (kotlin.jvm.internal.m.a(sub.f30874d, Boolean.TRUE)) {
                        oVar.W(-1807849011);
                        long j111111114 = of.k.A;
                        h1.f fVarK15 = nh.k();
                        num = sub.f30875e;
                        if (num != null) {
                            int iIntValue15 = num.intValue();
                            objArr = new Object[]{num};
                            Context context110 = qf.c.f30553c;
                            kotlin.jvm.internal.m.c(context110);
                            objI2 = context110.getResources().getQuantityString(R.plurals.p109b_trial_days_left, iIntValue15, Arrays.copyOf(objArr, 1));
                            if (vf.i.b(objI2) != null) {
                                Object[] objArrCopyOf15 = Arrays.copyOf(objArr, 1);
                                objI2 = String.format("Free trial: %1$d days left", Arrays.copyOf(objArrCopyOf15, objArrCopyOf15.length));
                            }
                            str = (String) objI2;
                        } else {
                            context = qf.c.f30553c;
                            if (context != null) {
                                objI = context.getString(R.string.p109b_trial_active);
                                if (objI instanceof vf.h) {
                                    objI = null;
                                }
                                str = (String) objI;
                                if (str == null) {
                                    str = "Your free trial is running";
                                }
                            } else {
                                str = "Your free trial is running";
                            }
                        }
                        String str18 = str;
                        boolean z119 = z11;
                        kg.c cVar110 = cVar3;
                        n0 n0Var15 = new n0(sub, cVar110, list3, z119, onManage);
                        cVar4 = cVar110;
                        list4 = list3;
                        z12 = z119;
                        C(j111111114, j111111114, fVarK15, str18, t0.f.b(oVar, 1079896980, n0Var15), oVar, 24630);
                        oVar.s(false);
                    } else {
                        list4 = list3;
                        z12 = z11;
                        cVar4 = cVar3;
                        if (z2) {
                            oVar.W(-207354420);
                            oVar.s(false);
                        } else {
                            oVar.W(-207354420);
                            oVar.s(false);
                        }
                    }
                    z14 = z12;
                    cVar5 = cVar4;
                    list2 = list4;
                }
            }
            list4 = list3;
            z12 = z11;
            cVar4 = cVar3;
            z14 = z12;
            cVar5 = cVar4;
            list2 = list4;
        }
        i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new o0(sub, z2, onManage, list2, z14, cVar5, i4, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0119  */
    /* JADX WARN: Code duplicated, block: B:106:0x013f  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:56:0x00af  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e3 A[PHI: r8
      0x00e3: PHI (r8v17 java.lang.String) = (r8v15 java.lang.String), (r8v19 java.lang.String) binds: [B:92:0x0101, B:76:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:80:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:95:0x0107  */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x00c2, please report this as an issue */
    public static final void u(q1 s3, String id2, boolean z2, x0.o oVar, of.a aVar, kg.a onClick, l0.o oVar2, int i4, int i10) throws Throwable {
        x0.o oVar3;
        int i11;
        int iOrdinal;
        int i12;
        int i13;
        int i14;
        x0.o oVar4;
        of.a aVar2;
        String str;
        boolean z8;
        x0.o oVar5;
        of.a aVar3;
        Context context;
        Object objI;
        String str2;
        Context context2;
        Object objI2;
        l0.i1 i1VarW;
        kotlin.jvm.internal.m.f(s3, "s");
        kotlin.jvm.internal.m.f(id2, "id");
        kotlin.jvm.internal.m.f(onClick, "onClick");
        oVar2.X(1129190291);
        int i15 = (oVar2.i(s3) ? 4 : 2) | i4;
        if ((i4 & 48) == 0) {
            i15 |= oVar2.g(id2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i15 |= oVar2.h(z2) ? 256 : 128;
        }
        int i16 = i10 & 8;
        if (i16 == 0) {
            if ((i4 & 3072) == 0) {
                oVar3 = oVar;
                i15 |= oVar2.g(oVar3) ? 2048 : 1024;
            }
            i11 = i10 & 16;
            if (i11 != 0) {
                i15 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (aVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = aVar.ordinal();
                }
                if (oVar2.e(iOrdinal)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i15 |= i12;
            }
            if (oVar2.i(onClick)) {
                i13 = 131072;
            } else {
                i13 = 65536;
            }
            i14 = i13 | i15;
            if ((74899 & i14) == 74898 || !oVar2.E()) {
                if (i16 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i11 != 0) {
                    aVar2 = of.a.Grass;
                } else {
                    aVar2 = aVar;
                }
                str = (String) s3.f21090c.get(id2);
                if (str == null) {
                    if (s3.f21088a) {
                        context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI2 = context2.getString(R.string.t_33ce417454);
                            } catch (Throwable th2) {
                                objI2 = n5.i(th2);
                            }
                            str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                            if (str2 != null) {
                                str = str2;
                            }
                        }
                        str = "Loading…";
                    } else {
                        context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI = context.getString(R.string.t_2c9c1f7914);
                            } catch (Throwable th3) {
                                objI = n5.i(th3);
                            }
                            str2 = (String) (objI instanceof vf.h ? null : objI);
                            if (str2 != null) {
                                str = str2;
                            }
                        }
                        str = "Unavailable";
                    }
                }
                if (z2 || !s3.f21093f || s3.f21089b || !s3.f21090c.containsKey(id2)) {
                    z8 = false;
                } else {
                    z8 = true;
                }
                int i17 = ((i14 >> 12) & 112) | 1572864;
                int i18 = i14 >> 3;
                of.l.b(str, onClick, oVar4, aVar2, null, z8, 48, false, false, oVar2, i17 | (i18 & 896) | (i18 & 7168), CommonGatewayClient.CODE_400);
                oVar5 = oVar4;
                aVar3 = aVar2;
            } else {
                oVar2.Q();
                aVar3 = aVar;
                oVar5 = oVar3;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new g1(s3, id2, z2, oVar5, aVar3, onClick, i4, i10);
            }
        }
        i15 |= 3072;
        oVar3 = oVar;
        i11 = i10 & 16;
        if (i11 != 0) {
            i15 |= 24576;
        } else if ((i4 & 24576) == 0) {
            if (aVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = aVar.ordinal();
            }
            if (oVar2.e(iOrdinal)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i15 |= i12;
        }
        if (oVar2.i(onClick)) {
            i13 = 131072;
        } else {
            i13 = 65536;
        }
        i14 = i13 | i15;
        if ((74899 & i14) == 74898) {
            if (i16 != 0) {
                oVar4 = x0.l.f35300a;
            } else {
                oVar4 = oVar3;
            }
            if (i11 != 0) {
                aVar2 = of.a.Grass;
            } else {
                aVar2 = aVar;
            }
            str = (String) s3.f21090c.get(id2);
            if (str == null) {
                if (s3.f21088a) {
                    context2 = qf.c.f30553c;
                    if (context2 != null) {
                        objI2 = context2.getString(R.string.t_33ce417454);
                        str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str2 != null) {
                            str = str2;
                        }
                    }
                    str = "Loading…";
                } else {
                    context = qf.c.f30553c;
                    if (context != null) {
                        objI = context.getString(R.string.t_2c9c1f7914);
                        str2 = (String) (objI instanceof vf.h ? null : objI);
                        if (str2 != null) {
                            str = str2;
                        }
                    }
                    str = "Unavailable";
                }
            }
            if (z2) {
                z8 = false;
            } else {
                z8 = false;
            }
            int i19 = ((i14 >> 12) & 112) | 1572864;
            int i110 = i14 >> 3;
            of.l.b(str, onClick, oVar4, aVar2, null, z8, 48, false, false, oVar2, i19 | (i110 & 896) | (i110 & 7168), CommonGatewayClient.CODE_400);
            oVar5 = oVar4;
            aVar3 = aVar2;
        } else {
            if (i16 != 0) {
                oVar4 = x0.l.f35300a;
            } else {
                oVar4 = oVar3;
            }
            if (i11 != 0) {
                aVar2 = of.a.Grass;
            } else {
                aVar2 = aVar;
            }
            str = (String) s3.f21090c.get(id2);
            if (str == null) {
                if (s3.f21088a) {
                    context2 = qf.c.f30553c;
                    if (context2 != null) {
                        objI2 = context2.getString(R.string.t_33ce417454);
                        str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str2 != null) {
                            str = str2;
                        }
                    }
                    str = "Loading…";
                } else {
                    context = qf.c.f30553c;
                    if (context != null) {
                        objI = context.getString(R.string.t_2c9c1f7914);
                        str2 = (String) (objI instanceof vf.h ? null : objI);
                        if (str2 != null) {
                            str = str2;
                        }
                    }
                    str = "Unavailable";
                }
            }
            if (z2) {
                z8 = false;
            } else {
                z8 = false;
            }
            int i111 = ((i14 >> 12) & 112) | 1572864;
            int i112 = i14 >> 3;
            of.l.b(str, onClick, oVar4, aVar2, null, z8, 48, false, false, oVar2, i111 | (i112 & 896) | (i112 & 7168), CommonGatewayClient.CODE_400);
            oVar5 = oVar4;
            aVar3 = aVar2;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new g1(s3, id2, z2, oVar5, aVar3, onClick, i4, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:107:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:111:0x021f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0222  */
    /* JADX WARN: Code duplicated, block: B:115:0x022c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0240  */
    /* JADX WARN: Code duplicated, block: B:126:0x0251  */
    /* JADX WARN: Code duplicated, block: B:127:0x0253  */
    /* JADX WARN: Code duplicated, block: B:132:0x025b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0299 A[LOOP:5: B:113:0x0226->B:135:0x0299, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:140:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:141:0x02c3 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:144:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x021f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0236 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x0094  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d1 A[DONT_INVERT, PHI: r14
      0x00d1: PHI (r14v3 qf.d3) = (r14v2 qf.d3), (r14v8 qf.d3) binds: [B:52:0x00c2, B:54:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:70:0x010b  */
    /* JADX WARN: Code duplicated, block: B:76:0x014d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0151  */
    /* JADX WARN: Code duplicated, block: B:80:0x0164  */
    /* JADX WARN: Code duplicated, block: B:82:0x0172  */
    /* JADX WARN: Code duplicated, block: B:86:0x0190  */
    /* JADX WARN: Code duplicated, block: B:88:0x019c  */
    /* JADX WARN: Code duplicated, block: B:89:0x019e  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d3  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void v(final q1 s3, final kg.c onBuy, boolean z2, l0.o oVar, final int i4, final int i10) throws Throwable {
        boolean z8;
        int i11;
        int i12;
        Iterator it;
        Object next;
        Iterator it2;
        Object next2;
        boolean z10;
        ArrayList arrayListH;
        int size;
        int i13;
        Object obj;
        d3 d3Var;
        List listH0;
        List<d3> list;
        Iterator it3;
        Object next3;
        d3 d3Var2;
        int i14;
        kg.a aVar;
        s1.h hVar;
        boolean z11;
        Iterator it4;
        Context context;
        String str;
        boolean z12;
        Object objI;
        Object obj2;
        l0.o oVar2;
        final boolean z13;
        Integer numValueOf;
        boolean z14;
        boolean zG;
        Object objM;
        int iRound;
        d3 d3Var3;
        l0.i1 i1VarW;
        kg.e eVar;
        l0.o oVar3;
        l0.o oVar4 = oVar;
        kotlin.jvm.internal.m.f(s3, "s");
        kotlin.jvm.internal.m.f(onBuy, "onBuy");
        oVar4.X(2147125616);
        int i15 = (oVar4.i(s3) ? 4 : 2) | i4 | (oVar4.i(onBuy) ? 32 : 16);
        int i16 = i10 & 4;
        if (i16 == 0) {
            if ((i4 & 384) == 0) {
                z8 = z2;
                i15 |= oVar4.h(z8) ? 256 : 128;
            }
            i11 = i15;
            if ((i11 & 147) == 146 || !oVar4.E()) {
                i12 = 0;
                if (i16 != 0) {
                    z8 = false;
                }
                Set set = k.f21006a;
                List plans = s3.f21092e;
                kotlin.jvm.internal.m.f(plans, "plans");
                d3[] d3VarArr = new d3[2];
                it = plans.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((d3) next).b());
                d3VarArr[0] = next;
                it2 = plans.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!((d3) next2).b());
                z10 = true;
                d3VarArr[1] = next2;
                arrayListH = wf.l.H(d3VarArr);
                size = arrayListH.size();
                i13 = 0;
                do {
                    if (i13 >= size) {
                        obj = null;
                        break;
                    } else {
                        obj = arrayListH.get(i13);
                        i13++;
                    }
                } while (((d3) obj).f30586d <= 0);
                d3Var = (d3) obj;
                if (d3Var != null && (d3Var = (d3) wf.m.m0(arrayListH)) == null) {
                    listH0 = wf.t.f35060a;
                } else if (z8) {
                    listH0 = th.E(d3Var);
                } else {
                    listH0 = wf.m.H0(arrayListH, new j(d3Var, i12));
                }
                list = listH0;
                if (list.isEmpty()) {
                    i1VarW = oVar4.w();
                    if (i1VarW == null) {
                        return;
                    }
                    final int i17 = 0;
                    final boolean z15 = z8;
                    eVar = new kg.e() { // from class: ef.x0
                        @Override // kg.e
                        public final Object invoke(Object obj3, Object obj4) throws Throwable {
                            switch (i17) {
                                case 0:
                                    ((Integer) obj4).getClass();
                                    p1.v(s3, onBuy, z15, (l0.o) obj3, l0.p.X(i4 | 1), i10);
                                    break;
                                default:
                                    ((Integer) obj4).getClass();
                                    p1.v(s3, onBuy, z15, (l0.o) obj3, l0.p.X(i4 | 1), i10);
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    };
                } else {
                    boolean z16 = z8;
                    it3 = s3.f21092e.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it3.next();
                    } while (((d3) next3).b());
                    d3Var2 = (d3) next3;
                    x.d dVar = x.i.f35174a;
                    x.f fVarE = x8.b.e(4, oVar4, -483455358);
                    x0.l lVar = x0.l.f35300a;
                    q1.h0 h0VarA = x.s.a(fVarE, x0.b.H, oVar4);
                    oVar4.W(-1323940314);
                    i14 = oVar4.P;
                    l0.e1 e1VarO = oVar4.o();
                    s1.k.f31854y.getClass();
                    aVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(lVar);
                    oVar4.Z();
                    if (oVar4.O) {
                        oVar4.n(aVar);
                    } else {
                        oVar4.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar4);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar4);
                    hVar = s1.j.f31848g;
                    if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i14))) {
                        l.c.r(i14, oVar4, i14, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar4), oVar4, 2058660585);
                    oVar4.W(466813247);
                    for (d3 d3Var4 : list) {
                        if (d3Var4.b()) {
                            if (d3Var2 == null) {
                                iRound = 0;
                            } else {
                                if (d3Var2.f30585c > 0) {
                                    d3Var3 = d3Var2;
                                } else {
                                    d3Var3 = null;
                                }
                                if (d3Var3 != null) {
                                    iRound = (int) Math.round(((double) 100) - ((d3Var4.f30585c * 100.0d) / (d3Var3.f30585c * ((long) 12))));
                                } else {
                                    iRound = 0;
                                }
                            }
                            numValueOf = Integer.valueOf(iRound);
                        } else {
                            z10 = z10;
                            numValueOf = null;
                        }
                        boolean z17 = !s3.f21089b;
                        oVar4.W(-1633490746);
                        if ((i11 & 112) == 32) {
                            z14 = z10;
                        } else {
                            z14 = false;
                        }
                        zG = z14 | oVar4.g(d3Var4);
                        objM = oVar4.M();
                        if (zG || objM == l0.k.f26310a) {
                            objM = new p0(onBuy, d3Var4, 3);
                            oVar4.i0(objM);
                        }
                        oVar4.s(false);
                        b(d3Var4, numValueOf, z17, (kg.a) objM, oVar4, 0);
                        i12 = 0;
                        z10 = z10;
                    }
                    z11 = i12;
                    oVar4.s(z11);
                    if (list.isEmpty()) {
                        z12 = z11 ? 1 : 0;
                        oVar4.W(1586803624);
                        oVar4.s(z12);
                        oVar2 = oVar4;
                    } else {
                        it4 = list.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                z12 = z11 ? 1 : 0;
                                oVar4.W(1586803624);
                                oVar4.s(z12);
                                oVar2 = oVar4;
                            } else if (((d3) it4.next()).f30586d > 0) {
                                oVar4.W(466822917);
                                context = qf.c.f30553c;
                                if (context != null) {
                                    try {
                                        objI = context.getString(R.string.c109s_trial_needs_card);
                                    } catch (Throwable th2) {
                                        objI = n5.i(th2);
                                    }
                                    if (objI instanceof vf.h) {
                                        obj2 = null;
                                    } else {
                                        obj2 = objI;
                                    }
                                    str = (String) obj2;
                                    if (str == null) {
                                        str = "The free trial needs a card or UPI AutoPay in Google Play.";
                                    }
                                } else {
                                    str = "The free trial needs a card or UPI AutoPay in Google Play.";
                                }
                                a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                                l0.o oVar5 = oVar;
                                z12 = false;
                                oVar5.s(false);
                                oVar2 = oVar5;
                            }
                        }
                    }
                    l.c.w(oVar2, z12, true, z12, z12);
                    z13 = z16;
                    oVar3 = oVar2;
                }
                i1VarW.f26296d = eVar;
            }
            oVar4.Q();
            z13 = z8;
            oVar3 = oVar4;
            i1VarW = oVar3.w();
            if (i1VarW != null) {
                final int i18 = 1;
                eVar = new kg.e() { // from class: ef.x0
                    @Override // kg.e
                    public final Object invoke(Object obj3, Object obj4) throws Throwable {
                        switch (i18) {
                            case 0:
                                ((Integer) obj4).getClass();
                                p1.v(s3, onBuy, z13, (l0.o) obj3, l0.p.X(i4 | 1), i10);
                                break;
                            default:
                                ((Integer) obj4).getClass();
                                p1.v(s3, onBuy, z13, (l0.o) obj3, l0.p.X(i4 | 1), i10);
                                break;
                        }
                        return vf.r.f34459a;
                    }
                };
                i1VarW.f26296d = eVar;
            }
            return;
        }
        i15 |= 384;
        z8 = z2;
        i11 = i15;
        if ((i11 & 147) == 146) {
            i12 = 0;
            if (i16 != 0) {
                z8 = false;
            }
            Set set2 = k.f21006a;
            List plans2 = s3.f21092e;
            kotlin.jvm.internal.m.f(plans2, "plans");
            d3[] d3VarArr2 = new d3[2];
            it = plans2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((d3) next).b());
            d3VarArr2[0] = next;
            it2 = plans2.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!((d3) next2).b());
            z10 = true;
            d3VarArr2[1] = next2;
            arrayListH = wf.l.H(d3VarArr2);
            size = arrayListH.size();
            i13 = 0;
            do {
                if (i13 >= size) {
                    obj = null;
                    break;
                } else {
                    obj = arrayListH.get(i13);
                    i13++;
                }
            } while (((d3) obj).f30586d <= 0);
            d3Var = (d3) obj;
            if (d3Var != null) {
                if (z8) {
                    listH0 = th.E(d3Var);
                } else {
                    listH0 = wf.m.H0(arrayListH, new j(d3Var, i12));
                }
            } else if (z8) {
                listH0 = th.E(d3Var);
            } else {
                listH0 = wf.m.H0(arrayListH, new j(d3Var, i12));
            }
            list = listH0;
            if (list.isEmpty()) {
                i1VarW = oVar4.w();
                if (i1VarW == null) {
                    return;
                }
                final int i19 = 0;
                final boolean z18 = z8;
                eVar = new kg.e() { // from class: ef.x0
                    @Override // kg.e
                    public final Object invoke(Object obj3, Object obj4) throws Throwable {
                        switch (i19) {
                            case 0:
                                ((Integer) obj4).getClass();
                                p1.v(s3, onBuy, z18, (l0.o) obj3, l0.p.X(i4 | 1), i10);
                                break;
                            default:
                                ((Integer) obj4).getClass();
                                p1.v(s3, onBuy, z18, (l0.o) obj3, l0.p.X(i4 | 1), i10);
                                break;
                        }
                        return vf.r.f34459a;
                    }
                };
            } else {
                boolean z19 = z8;
                it3 = s3.f21092e.iterator();
                do {
                    if (!it3.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it3.next();
                } while (((d3) next3).b());
                d3Var2 = (d3) next3;
                x.d dVar2 = x.i.f35174a;
                x.f fVarE2 = x8.b.e(4, oVar4, -483455358);
                x0.l lVar2 = x0.l.f35300a;
                q1.h0 h0VarA2 = x.s.a(fVarE2, x0.b.H, oVar4);
                oVar4.W(-1323940314);
                i14 = oVar4.P;
                l0.e1 e1VarO2 = oVar4.o();
                s1.k.f31854y.getClass();
                aVar = s1.j.f31843b;
                t0.a aVarH2 = q1.v0.h(lVar2);
                oVar4.Z();
                if (oVar4.O) {
                    oVar4.n(aVar);
                } else {
                    oVar4.l0();
                }
                l0.p.V(h0VarA2, s1.j.f31847f, oVar4);
                l0.p.V(e1VarO2, s1.j.f31846e, oVar4);
                hVar = s1.j.f31848g;
                if (oVar4.O) {
                    l.c.r(i14, oVar4, i14, hVar);
                } else {
                    l.c.r(i14, oVar4, i14, hVar);
                }
                l.c.s(0, aVarH2, new l0.r1(oVar4), oVar4, 2058660585);
                oVar4.W(466813247);
                while (r6.hasNext()) {
                    if (d3Var4.b()) {
                        if (d3Var2 == null) {
                            iRound = 0;
                        } else {
                            if (d3Var2.f30585c > 0) {
                                d3Var3 = d3Var2;
                            } else {
                                d3Var3 = null;
                            }
                            if (d3Var3 != null) {
                                iRound = (int) Math.round(((double) 100) - ((d3Var4.f30585c * 100.0d) / (d3Var3.f30585c * ((long) 12))));
                            } else {
                                iRound = 0;
                            }
                        }
                        numValueOf = Integer.valueOf(iRound);
                    } else {
                        z10 = z10;
                        numValueOf = null;
                    }
                    boolean z110 = !s3.f21089b;
                    oVar4.W(-1633490746);
                    if ((i11 & 112) == 32) {
                        z14 = z10;
                    } else {
                        z14 = false;
                    }
                    zG = z14 | oVar4.g(d3Var4);
                    objM = oVar4.M();
                    if (zG) {
                        objM = new p0(onBuy, d3Var4, 3);
                        oVar4.i0(objM);
                    } else {
                        objM = new p0(onBuy, d3Var4, 3);
                        oVar4.i0(objM);
                    }
                    oVar4.s(false);
                    b(d3Var4, numValueOf, z110, (kg.a) objM, oVar4, 0);
                    i12 = 0;
                    z10 = z10;
                }
                z11 = i12;
                oVar4.s(z11);
                if (list.isEmpty()) {
                    z12 = z11 ? 1 : 0;
                    oVar4.W(1586803624);
                    oVar4.s(z12);
                    oVar2 = oVar4;
                } else {
                    it4 = list.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            z12 = z11 ? 1 : 0;
                            oVar4.W(1586803624);
                            oVar4.s(z12);
                            oVar2 = oVar4;
                        } else if (((d3) it4.next()).f30586d > 0) {
                            oVar4.W(466822917);
                            context = qf.c.f30553c;
                            if (context != null) {
                                objI = context.getString(R.string.c109s_trial_needs_card);
                                if (objI instanceof vf.h) {
                                    obj2 = null;
                                } else {
                                    obj2 = objI;
                                }
                                str = (String) obj2;
                                if (str == null) {
                                    str = "The free trial needs a card or UPI AutoPay in Google Play.";
                                }
                            } else {
                                str = "The free trial needs a card or UPI AutoPay in Google Play.";
                            }
                            a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                            l0.o oVar6 = oVar;
                            z12 = false;
                            oVar6.s(false);
                            oVar2 = oVar6;
                        }
                    }
                }
                l.c.w(oVar2, z12, true, z12, z12);
                z13 = z19;
                oVar3 = oVar2;
                i1VarW = oVar3.w();
                if (i1VarW != null) {
                    return;
                }
                final int i110 = 1;
                eVar = new kg.e() { // from class: ef.x0
                    @Override // kg.e
                    public final Object invoke(Object obj3, Object obj4) throws Throwable {
                        switch (i110) {
                            case 0:
                                ((Integer) obj4).getClass();
                                p1.v(s3, onBuy, z13, (l0.o) obj3, l0.p.X(i4 | 1), i10);
                                break;
                            default:
                                ((Integer) obj4).getClass();
                                p1.v(s3, onBuy, z13, (l0.o) obj3, l0.p.X(i4 | 1), i10);
                                break;
                        }
                        return vf.r.f34459a;
                    }
                };
            }
        } else {
            i12 = 0;
            if (i16 != 0) {
                z8 = false;
            }
            Set set3 = k.f21006a;
            List plans3 = s3.f21092e;
            kotlin.jvm.internal.m.f(plans3, "plans");
            d3[] d3VarArr3 = new d3[2];
            it = plans3.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((d3) next).b());
            d3VarArr3[0] = next;
            it2 = plans3.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!((d3) next2).b());
            z10 = true;
            d3VarArr3[1] = next2;
            arrayListH = wf.l.H(d3VarArr3);
            size = arrayListH.size();
            i13 = 0;
            do {
                if (i13 >= size) {
                    obj = null;
                    break;
                } else {
                    obj = arrayListH.get(i13);
                    i13++;
                }
            } while (((d3) obj).f30586d <= 0);
            d3Var = (d3) obj;
            if (d3Var != null) {
                if (z8) {
                    listH0 = th.E(d3Var);
                } else {
                    listH0 = wf.m.H0(arrayListH, new j(d3Var, i12));
                }
            } else if (z8) {
                listH0 = th.E(d3Var);
            } else {
                listH0 = wf.m.H0(arrayListH, new j(d3Var, i12));
            }
            list = listH0;
            if (list.isEmpty()) {
                i1VarW = oVar4.w();
                if (i1VarW == null) {
                    return;
                }
                final int i111 = 0;
                final boolean z111 = z8;
                eVar = new kg.e() { // from class: ef.x0
                    @Override // kg.e
                    public final Object invoke(Object obj3, Object obj4) throws Throwable {
                        switch (i111) {
                            case 0:
                                ((Integer) obj4).getClass();
                                p1.v(s3, onBuy, z111, (l0.o) obj3, l0.p.X(i4 | 1), i10);
                                break;
                            default:
                                ((Integer) obj4).getClass();
                                p1.v(s3, onBuy, z111, (l0.o) obj3, l0.p.X(i4 | 1), i10);
                                break;
                        }
                        return vf.r.f34459a;
                    }
                };
            } else {
                boolean z112 = z8;
                it3 = s3.f21092e.iterator();
                do {
                    if (!it3.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it3.next();
                } while (((d3) next3).b());
                d3Var2 = (d3) next3;
                x.d dVar3 = x.i.f35174a;
                x.f fVarE3 = x8.b.e(4, oVar4, -483455358);
                x0.l lVar3 = x0.l.f35300a;
                q1.h0 h0VarA3 = x.s.a(fVarE3, x0.b.H, oVar4);
                oVar4.W(-1323940314);
                i14 = oVar4.P;
                l0.e1 e1VarO3 = oVar4.o();
                s1.k.f31854y.getClass();
                aVar = s1.j.f31843b;
                t0.a aVarH3 = q1.v0.h(lVar3);
                oVar4.Z();
                if (oVar4.O) {
                    oVar4.n(aVar);
                } else {
                    oVar4.l0();
                }
                l0.p.V(h0VarA3, s1.j.f31847f, oVar4);
                l0.p.V(e1VarO3, s1.j.f31846e, oVar4);
                hVar = s1.j.f31848g;
                if (oVar4.O) {
                    l.c.r(i14, oVar4, i14, hVar);
                } else {
                    l.c.r(i14, oVar4, i14, hVar);
                }
                l.c.s(0, aVarH3, new l0.r1(oVar4), oVar4, 2058660585);
                oVar4.W(466813247);
                while (r6.hasNext()) {
                    if (d3Var4.b()) {
                        if (d3Var2 == null) {
                            iRound = 0;
                        } else {
                            if (d3Var2.f30585c > 0) {
                                d3Var3 = d3Var2;
                            } else {
                                d3Var3 = null;
                            }
                            if (d3Var3 != null) {
                                iRound = (int) Math.round(((double) 100) - ((d3Var4.f30585c * 100.0d) / (d3Var3.f30585c * ((long) 12))));
                            } else {
                                iRound = 0;
                            }
                        }
                        numValueOf = Integer.valueOf(iRound);
                    } else {
                        z10 = z10;
                        numValueOf = null;
                    }
                    boolean z113 = !s3.f21089b;
                    oVar4.W(-1633490746);
                    if ((i11 & 112) == 32) {
                        z14 = z10;
                    } else {
                        z14 = false;
                    }
                    zG = z14 | oVar4.g(d3Var4);
                    objM = oVar4.M();
                    if (zG) {
                        objM = new p0(onBuy, d3Var4, 3);
                        oVar4.i0(objM);
                    } else {
                        objM = new p0(onBuy, d3Var4, 3);
                        oVar4.i0(objM);
                    }
                    oVar4.s(false);
                    b(d3Var4, numValueOf, z113, (kg.a) objM, oVar4, 0);
                    i12 = 0;
                    z10 = z10;
                }
                z11 = i12;
                oVar4.s(z11);
                if (list.isEmpty()) {
                    z12 = z11 ? 1 : 0;
                    oVar4.W(1586803624);
                    oVar4.s(z12);
                    oVar2 = oVar4;
                } else {
                    it4 = list.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            z12 = z11 ? 1 : 0;
                            oVar4.W(1586803624);
                            oVar4.s(z12);
                            oVar2 = oVar4;
                        } else if (((d3) it4.next()).f30586d > 0) {
                            oVar4.W(466822917);
                            context = qf.c.f30553c;
                            if (context != null) {
                                objI = context.getString(R.string.c109s_trial_needs_card);
                                if (objI instanceof vf.h) {
                                    obj2 = null;
                                } else {
                                    obj2 = objI;
                                }
                                str = (String) obj2;
                                if (str == null) {
                                    str = "The free trial needs a card or UPI AutoPay in Google Play.";
                                }
                            } else {
                                str = "The free trial needs a card or UPI AutoPay in Google Play.";
                            }
                            a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                            l0.o oVar7 = oVar;
                            z12 = false;
                            oVar7.s(false);
                            oVar2 = oVar7;
                        }
                    }
                }
                l.c.w(oVar2, z12, true, z12, z12);
                z13 = z112;
                oVar3 = oVar2;
                i1VarW = oVar3.w();
                if (i1VarW != null) {
                    return;
                }
                final int i112 = 1;
                eVar = new kg.e() { // from class: ef.x0
                    @Override // kg.e
                    public final Object invoke(Object obj3, Object obj4) throws Throwable {
                        switch (i112) {
                            case 0:
                                ((Integer) obj4).getClass();
                                p1.v(s3, onBuy, z13, (l0.o) obj3, l0.p.X(i4 | 1), i10);
                                break;
                            default:
                                ((Integer) obj4).getClass();
                                p1.v(s3, onBuy, z13, (l0.o) obj3, l0.p.X(i4 | 1), i10);
                                break;
                        }
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i1VarW.f26296d = eVar;
    }

    public static final void w(String str, String str2, l0.o oVar, int i4) {
        String str3;
        l0.o oVar2 = oVar;
        oVar2.X(-613393494);
        int i10 = i4 | (oVar2.g(str) ? 4 : 2) | (oVar2.g(str2) ? 32 : 16);
        if ((i10 & 19) == 18 && oVar2.E()) {
            oVar2.Q();
            str3 = str2;
        } else {
            x0.o oVarN = androidx.compose.foundation.layout.a.n(x0.l.f35300a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
            oVar2.W(-483455358);
            q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarN);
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
            long j = of.k.f28742t;
            i2 i2Var = d7.f24060a;
            a7.b(str, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24013g, oVar, (i10 & 14) | 384, 0, 65530);
            str3 = str2;
            a7.b(str3, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24017l, oVar, ((i10 >> 3) & 14) | 384, 0, 65530);
            oVar2 = oVar;
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new f1(str, i4, 0, str3);
        }
    }

    public static final void x(long j, t0.a aVar, l0.o oVar, int i4, int i10) throws Throwable {
        long j10;
        int i11;
        long j11;
        oVar.X(-9931050);
        int i12 = i10 & 1;
        if (i12 != 0) {
            i11 = i4 | 6;
            j10 = j;
        } else if ((i4 & 6) == 0) {
            j10 = j;
            i11 = i4 | (oVar.f(j10) ? 4 : 2);
        } else {
            j10 = j;
            i11 = i4;
        }
        if ((i11 & 19) == 18 && oVar.E()) {
            oVar.Q();
            j11 = j10;
        } else {
            long j12 = i12 != 0 ? of.k.f28729f : j10;
            long j13 = of.k.A;
            boolean zD = d1.u.d(j12, j13);
            k6.a(androidx.compose.foundation.layout.c.f1153a, of.h0.a(20), of.k.f28725b, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, zD ? pj.b(1, d1.u.c(0.35f, j13)) : null, t0.f.b(oVar, 904392753, new c1(zD, aVar)), oVar, 12583302, 56);
            j11 = j12;
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new x(j11, aVar, i4, i10, 1);
        }
    }

    public static final void y(final q1 s3, final boolean z2, final Long l10, final kg.c onPremium, final kg.c onBuy, final kg.c onAddress, final kg.a onRefresh, final o3 sub, final kg.a aVar, final boolean z8, final Long l11, final Long l12, l0.o oVar, int i4) throws Throwable {
        l lVar;
        boolean z10;
        kotlin.jvm.internal.m.f(s3, "s");
        kotlin.jvm.internal.m.f(onPremium, "onPremium");
        kotlin.jvm.internal.m.f(onBuy, "onBuy");
        kotlin.jvm.internal.m.f(onAddress, "onAddress");
        kotlin.jvm.internal.m.f(onRefresh, "onRefresh");
        oVar.X(-230200884);
        int i10 = i4 | (oVar.i(s3) ? 4 : 2) | (oVar.h(z2) ? 32 : 16) | (oVar.g(l10) ? 256 : 128) | (oVar.i(onPremium) ? 2048 : 1024) | (oVar.i(onBuy) ? 16384 : 8192) | (oVar.i(onAddress) ? 131072 : 65536) | (oVar.i(onRefresh) ? 1048576 : 524288) | (oVar.g(sub) ? 8388608 : 4194304) | (oVar.i(aVar) ? 67108864 : 33554432) | (oVar.h(z8) ? 536870912 : 268435456);
        int i11 = (oVar.g(l11) ? (char) 4 : (char) 2) | (oVar.g(l12) ? ' ' : (char) 16);
        if ((i10 & 306783379) == 306783378 && (i11 & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.S();
            if ((i4 & 1) != 0 && !oVar.C()) {
                oVar.Q();
            }
            oVar.t();
            Set set = k.f21006a;
            Map prices = s3.f21090c;
            boolean z11 = l10 != null;
            boolean zB = s3.b();
            kotlin.jvm.internal.m.f(prices, "prices");
            kotlin.jvm.internal.m.f(sub, "sub");
            if (!k.e(sub) || (z2 && !z11)) {
                lVar = new l(null, null, 3);
            } else {
                lVar = (!zB || z2) ? new l(null, k.g(prices), 1) : new l(k.g(prices), null, 2);
            }
            x0.o oVarB = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.d(1.0f), of.k.f28724a, d1.h0.f19312a);
            float f10 = 16;
            x.u0 u0Var = new x.u0(f10, 4, f10, f10);
            x.d dVar = x.i.f35174a;
            x.f fVarE = x8.b.e(12, oVar, -1224400529);
            boolean zI = oVar.i(s3) | ((i10 & 112) == 32) | ((i10 & 896) == 256) | ((1879048192 & i10) == 536870912) | oVar.i(lVar) | ((57344 & i10) == 16384) | ((i11 & 14) == 4) | ((i11 & 112) == 32) | ((((29360128 & i10) ^ 12582912) > 8388608 && oVar.g(sub)) || (i10 & 12582912) == 8388608) | ((i10 & 7168) == 2048) | ((234881024 & i10) == 67108864) | ((458752 & i10) == 131072) | ((i10 & 3670016) == 1048576);
            Object objM = oVar.M();
            if (zI || objM == l0.k.f26310a) {
                final l lVar2 = lVar;
                z10 = false;
                kg.c cVar = new kg.c() { // from class: ef.i1
                    @Override // kg.c
                    public final Object invoke(Object obj) {
                        final l lVar3 = lVar2;
                        List list = lVar3.f21017b;
                        y.f LazyColumn = (y.f) obj;
                        kotlin.jvm.internal.m.f(LazyColumn, "$this$LazyColumn");
                        y.f.a(LazyColumn, null, a.j, 3);
                        final q1 s10 = s3;
                        final boolean z12 = z2;
                        final Long l13 = l10;
                        final boolean z13 = z8;
                        final kg.c cVar2 = onBuy;
                        final Long l14 = l11;
                        final Long l15 = l12;
                        final o3 o3Var = sub;
                        final kg.c cVar3 = onPremium;
                        y.f.a(LazyColumn, null, new t0.a(-356969705, new kg.f() { // from class: ef.i0
                            @Override // kg.f
                            public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                y.c item = (y.c) obj2;
                                l0.o oVar2 = (l0.o) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                kotlin.jvm.internal.m.f(item, "$this$item");
                                if ((iIntValue & 17) == 16 && oVar2.E()) {
                                    oVar2.Q();
                                } else {
                                    List list2 = lVar3.f21016a;
                                    Set set2 = k.f21006a;
                                    p1.r(s10, z12, l13, z13, list2, cVar2, l14, l15, !k.f21009d.contains(o3Var.f30871a), cVar3, oVar2, 0);
                                }
                                return vf.r.f34459a;
                            }
                        }, true), 3);
                        if (p1.I(o3Var, z12)) {
                            y.f.a(LazyColumn, null, new t0.a(-195217605, new j0(0, o3Var, aVar, s10, cVar3, z12), true), 3);
                        }
                        if (z12 && s10.f21093f) {
                            y.f.a(LazyColumn, null, new t0.a(-1900893902, new b(s10, onAddress, 1), true), 3);
                        }
                        y.f.a(LazyColumn, null, a.f20889k, 3);
                        if (list.contains("premium_week")) {
                            y.f.a(LazyColumn, null, new t0.a(-1252666445, new r(s10, z12, cVar2, 1), true), 3);
                        }
                        if (list.contains("premium_month")) {
                            y.f.a(LazyColumn, null, new t0.a(-604438988, new r(s10, z12, cVar2, 2), true), 3);
                        }
                        kotlin.jvm.internal.m.f(s10, "s");
                        List list2 = s10.f21100n;
                        boolean z14 = s10.f21088a;
                        Map map = s10.f21090c;
                        List listE = (z12 || map.containsKey("premium_week") || (z14 && map.isEmpty())) ? wf.t.f35060a : th.E("server_time_10h");
                        LazyColumn.b(listE.size(), null, new a2(7, listE), new t0.a(-632812321, new f3(listE, s10, cVar2, 1), true));
                        y.f.a(LazyColumn, null, new t0.a(939485209, new r(s10, z12, cVar2, 3), true), 3);
                        if (i.a(map) || !list2.isEmpty()) {
                            y.f.a(LazyColumn, null, a.f20890l, 3);
                        }
                        if (i.a(map)) {
                            y.f.a(LazyColumn, null, new t0.a(692015926, new b(s10, cVar2, 2), true), 3);
                        }
                        if (!list2.isEmpty()) {
                            y.f.a(LazyColumn, null, new t0.a(1340243383, new bf.l2(s10, 3), true), 3);
                        }
                        y.f.a(LazyColumn, null, a.f20891m, 3);
                        y.f.a(LazyColumn, null, new t0.a(-2059027173, new y(s10, onRefresh, 1), true), 3);
                        String str = s10.f21096i;
                        if (str != null) {
                            y.f.a(LazyColumn, null, new t0.a(-2111813312, new k0(str, 0), true), 3);
                        }
                        if (z14) {
                            y.f.a(LazyColumn, null, a.f20893o, 3);
                        }
                        return vf.r.f34459a;
                    }
                };
                oVar.i0(cVar);
                objM = cVar;
            } else {
                z10 = false;
            }
            oVar.s(z10);
            n5.a(oVarB, null, u0Var, false, fVarE, null, null, false, (kg.c) objM, oVar, 24966, 234);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new m1(s3, z2, l10, onPremium, onBuy, onAddress, onRefresh, sub, aVar, z8, l11, l12, i4);
        }
    }

    public static final void z(h1.f fVar, long j, l0.o oVar, int i4, int i10) throws Throwable {
        long j10;
        oVar.X(-510305317);
        int i11 = (oVar.g(fVar) ? 4 : 2) | i4;
        int i12 = i10 & 2;
        if (i12 != 0) {
            i11 |= 48;
        } else if ((i4 & 48) == 0) {
            i11 |= oVar.f(j) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && oVar.E()) {
            oVar.Q();
            j10 = j;
        } else {
            long j11 = i12 != 0 ? of.k.f28729f : j;
            int i13 = (i11 & 14) | 24576 | (i11 & 112);
            long j12 = j11;
            of.l.e(fVar, j12, d1.u.d(j11, of.k.A) ? of.k.D : of.k.f28732i, null, 40, oVar, i13, 8);
            j10 = j12;
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d1(fVar, j10, i4, i10);
        }
    }
}
