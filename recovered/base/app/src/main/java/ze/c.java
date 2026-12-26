package ze;

import af.j2;
import af.u1;
import af.z0;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.FillElement;
import bf.l2;
import cf.n5;
import cf.pj;
import com.fatfrog.mchost.R;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import dagger.hilt.android.EntryPointAccessors;
import gf.h2;
import j0.a7;
import j0.c7;
import j0.t1;
import java.util.Iterator;
import java.util.List;
import l0.e1;
import l0.i1;
import l0.r1;
import lf.c6;
import lf.d1;
import lf.d7;
import lf.i4;
import lf.l1;
import lf.q4;
import lf.u3;
import lf.z4;
import org.json.JSONObject;
import q1.v0;
import qf.a1;
import qf.w0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0.a f37253a = new t0.a(-1352193049, new lf.y(10), false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t0.a f37254b = new t0.a(-882862531, new lf.y(12), false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t0.a f37255c = new t0.a(-1506144133, new lf.y(15), false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t0.a f37256d = new t0.a(714975351, new p3.b(13), false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t0.a f37257e = new t0.a(91693749, new p3.b(15), false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t0.a f37258f = new t0.a(-1798690694, new lf.y(16), false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t0.a f37259g = new t0.a(-553549135, new lf.y(17), false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t0.a f37260h = new t0.a(-1165296217, new p3.b(16), false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final t0.a f37261i = new t0.a(-2113348183, new p3.b(17), false);
    public static final t0.a j = new t0.a(641243103, new p3.b(18), false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final t0.a f37262k = new t0.a(406814206, new p3.b(14), false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final t0.a f37263l = new t0.a(-1089339503, new lf.y(18), false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final t0.a f37264m = new t0.a(293921500, new lf.y(19), false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final t0.a f37265n = new t0.a(870219671, new lf.y(20), false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final t0.a f37266o = new t0.a(-486660039, new lf.y(21), false);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final t0.a f37267p = new t0.a(-424498043, new lf.y(22), false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final t0.a f37268q = new t0.a(-1903602994, new lf.y(23), false);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final t0.a f37269r = new t0.a(-528989396, new lf.y(24), false);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final t0.a f37270s = new t0.a(-1451817207, new lf.y(25), false);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final t0.a f37271t = new t0.a(1121147403, new lf.y(11), false);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final t0.a f37272u = new t0.a(-626502128, new p3.b(9), false);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final t0.a f37273v = new t0.a(659980177, new p3.b(10), false);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final t0.a f37274w = new t0.a(198319592, new lf.y(13), false);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final t0.a f37275x = new t0.a(-1523683094, new lf.y(14), false);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final t0.a f37276y = new t0.a(1023634671, new p3.b(11), false);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final t0.a f37277z = new t0.a(-1984850320, new p3.b(12), false);
    public static final t0.a A = new t0.a(-1045433994, new lf.y(26), false);
    public static final t0.a B = new t0.a(-1179991940, new p3.b(19), false);

    public static final void a(String str, kg.a onAccept, kg.a onDecline, l0.o oVar, int i4) {
        kotlin.jvm.internal.m.f(onAccept, "onAccept");
        kotlin.jvm.internal.m.f(onDecline, "onDecline");
        oVar.X(-127041700);
        int i10 = (oVar.g(str) ? 4 : 2) | i4 | (oVar.i(onAccept) ? 32 : 16);
        if ((i4 & 384) == 0) {
            i10 |= oVar.i(onDecline) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            j0.w.a(onDecline, t0.f.b(oVar, 256781732, new q4(onDecline, onAccept, 4)), null, null, f37260h, t0.f.b(oVar, -1639322200, new c6(str, 3)), f37261i, of.h0.a(22.0f), of.k.f28725b, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, ((i10 >> 6) & 14) | 102457392, 0, 15884);
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new lf.r0(str, onAccept, onDecline, i4, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x011d  */
    public static final void b(xe.i serverState, l0.o oVar, int i4) {
        Object u1Var;
        int i10;
        SharedPreferences sharedPreferences;
        String str;
        Object objI;
        kotlin.jvm.internal.m.f(serverState, "serverState");
        oVar.X(1708108572);
        int i11 = (oVar.e(serverState.ordinal()) ? 4 : 2) | i4;
        if ((i11 & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            u uVarQ = q(oVar);
            oVar.W(773894976);
            oVar.W(-492369756);
            Object objM = oVar.M();
            Object obj = l0.k.f26310a;
            if (objM == obj) {
                objM = s.f0.s(l0.p.A(oVar), oVar);
            }
            oVar.s(false);
            zg.d dVar = ((l0.w) objM).f26446a;
            oVar.s(false);
            l0.t0 t0VarY = l0.p.y(uVarQ.f37479k, oVar);
            l0.t0 t0VarY2 = l0.p.y(uVarQ.f37481m, oVar);
            Context context = (Context) oVar.l(t1.n0.f32617b);
            oVar.W(1849434622);
            Object objM2 = oVar.M();
            if (objM2 == obj) {
                objM2 = context.getSharedPreferences("diagnostics_prompt", 0);
                oVar.i0(objM2);
            }
            SharedPreferences sharedPreferences2 = (SharedPreferences) objM2;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH == obj) {
                objH = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                oVar.i0(objH);
            }
            l0.t0 t0Var = (l0.t0) objH;
            oVar.s(false);
            Boolean bool = (Boolean) t0VarY.getValue();
            bool.getClass();
            Boolean bool2 = (Boolean) t0VarY2.getValue();
            bool2.getClass();
            oVar.W(-1224400529);
            boolean zG = ((i11 & 14) == 4) | oVar.g(t0VarY) | oVar.g(t0VarY2) | oVar.i(sharedPreferences2);
            Object objM3 = oVar.M();
            if (zG || objM3 == obj) {
                i10 = -1224400529;
                sharedPreferences = sharedPreferences2;
                u1Var = new u1(serverState, sharedPreferences, t0VarY, t0VarY2, t0Var, (ag.c) null);
                oVar.i0(u1Var);
            } else {
                u1Var = objM3;
                sharedPreferences = sharedPreferences2;
                i10 = -1224400529;
            }
            oVar.s(false);
            l0.p.f(serverState, bool, bool2, (kg.e) u1Var, oVar);
            if (((Boolean) t0Var.getValue()).booleanValue()) {
                oVar.W(814868063);
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI = context2.getString(R.string.t_aa157f1a8d);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str = (String) objI;
                    if (str == null) {
                        str = "Better servers, together";
                    }
                } else {
                    str = "Better servers, together";
                }
                oVar.W(i10);
                boolean zI = oVar.i(sharedPreferences) | oVar.i(dVar) | oVar.i(uVarQ);
                Object objM4 = oVar.M();
                if (zI || objM4 == obj) {
                    objM4 = new af.j0(dVar, sharedPreferences, t0Var, uVarQ);
                    oVar.i0(objM4);
                }
                kg.a aVar = (kg.a) objM4;
                oVar.s(false);
                oVar.W(-1633490746);
                boolean zI2 = oVar.i(sharedPreferences);
                Object objM5 = oVar.M();
                if (zI2 || objM5 == obj) {
                    objM5 = new hf.h(sharedPreferences, t0Var, 2);
                    oVar.i0(objM5);
                }
                oVar.s(false);
                a(str, aVar, (kg.a) objM5, oVar, 0);
                oVar.s(false);
            } else {
                oVar.W(-508706426);
                oVar.s(false);
            }
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new i4(serverState, i4, 1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, java.util.Map] */
    public static final void c(String category, l0.o oVar, int i4) {
        Object objI;
        Object objI2;
        l0.o oVar2;
        kotlin.jvm.internal.m.f(category, "category");
        oVar.X(-1752276518);
        int i10 = (oVar.g(category) ? 4 : 2) | i4;
        if ((i10 & 3) == 2 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            oVar.W(5004770);
            boolean z2 = (i10 & 14) == 4;
            Object objM = oVar.M();
            if (z2 || objM == l0.k.f26310a) {
                j jVar = (j) k.f37339b.get(category);
                if (jVar == null) {
                    jVar = k.f37338a;
                }
                j jVar2 = jVar;
                int i11 = jVar2.f37331a;
                String str = jVar2.f37332b;
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(i11);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    String str2 = (String) objI;
                    if (str2 != null) {
                        str = str2;
                    }
                }
                int i12 = jVar2.f37333c;
                String str3 = jVar2.f37334d;
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI2 = context2.getString(i12);
                    } catch (Throwable th3) {
                        objI2 = n5.i(th3);
                    }
                    String str4 = (String) (objI2 instanceof vf.h ? null : objI2);
                    if (str4 != null) {
                        str3 = str4;
                    }
                }
                d dVar = new d(str, str3);
                oVar.i0(dVar);
                objM = dVar;
            }
            oVar.s(false);
            oVar2 = oVar;
            t1.c(null, of.h0.a(18), t1.u(of.k.f28725b, oVar), null, pj.b(1, of.k.f28727d), t0.f.b(oVar, -817090776, new l2((d) objM, 11)), oVar2, 221184, 9);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new c6(category, i4, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0197  */
    public static final void d(kg.a onClose, l0.o oVar, int i4) {
        Object next;
        l0.t0 t0Var;
        zg.d dVar;
        u uVar;
        l0.t0 t0Var2;
        l0.o0 o0Var;
        boolean z2;
        l0.o0 o0Var2;
        final l0.t0 t0Var3;
        final l0.t0 t0Var4;
        String str;
        Object objI;
        l0.o oVar2 = oVar;
        l0.o0 o0Var3 = l0.o0.f26392e;
        l0.o0 o0Var4 = l0.k.f26310a;
        kotlin.jvm.internal.m.f(onClose, "onClose");
        oVar2.X(-333665673);
        if ((i4 & 3) == 2 && oVar2.E()) {
            oVar2.Q();
        } else {
            u uVarQ = q(oVar2);
            oVar2.W(773894976);
            oVar2.W(-492369756);
            Object objM = oVar2.M();
            if (objM == o0Var4) {
                objM = s.f0.s(l0.p.A(oVar2), oVar2);
            }
            oVar2.s(false);
            zg.d dVar2 = ((l0.w) objM).f26446a;
            oVar2.s(false);
            b5.l lVar = uVarQ.f37482n;
            wf.t tVar = wf.t.f35060a;
            l0.t0 t0VarX = l0.p.x(lVar, tVar, null, oVar2, 2);
            l0.t0 t0VarX2 = l0.p.x(uVarQ.f37483o, tVar, null, oVar2, 2);
            List list = (List) t0VarX.getValue();
            List list2 = (List) t0VarX2.getValue();
            oVar2.W(-1633490746);
            boolean zG = oVar2.g(list) | oVar2.g(list2);
            Object objM2 = oVar2.M();
            if (zG || objM2 == o0Var4) {
                objM2 = wf.m.H0(wf.m.A0((List) t0VarX2.getValue(), (List) t0VarX.getValue()), new a2.f(15));
                oVar2.i0(objM2);
            }
            List list3 = (List) objM2;
            oVar2.s(false);
            l0.t0 t0VarY = l0.p.y(uVarQ.f37479k, oVar2);
            l0.t0 t0VarY2 = l0.p.y(uVarQ.f37484p, oVar2);
            l0.t0 t0VarY3 = l0.p.y(uVarQ.f37481m, oVar2);
            oVar2.W(1849434622);
            Object objM3 = oVar2.M();
            if (objM3 == o0Var4) {
                objM3 = l0.p.M(Boolean.FALSE, o0Var3);
                oVar2.i0(objM3);
            }
            l0.t0 t0Var5 = (l0.t0) objM3;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH == o0Var4) {
                objH = l0.p.M(null, o0Var3);
                oVar2.i0(objH);
            }
            l0.t0 t0Var6 = (l0.t0) objH;
            oVar2.s(false);
            String str2 = (String) t0Var6.getValue();
            oVar2.W(5004770);
            boolean zG2 = oVar2.g(str2);
            Object objM4 = oVar2.M();
            if (zG2 || objM4 == o0Var4) {
                objM4 = l0.p.M(Boolean.FALSE, o0Var3);
                oVar2.i0(objM4);
            }
            l0.t0 t0Var7 = (l0.t0) objM4;
            oVar2.s(false);
            String str3 = (String) t0Var6.getValue();
            oVar2.W(5004770);
            boolean zG3 = oVar2.g(str3);
            Object objM5 = oVar2.M();
            if (zG3 || objM5 == o0Var4) {
                objM5 = l0.p.M(Boolean.FALSE, o0Var3);
                oVar2.i0(objM5);
            }
            l0.t0 t0Var8 = (l0.t0) objM5;
            Object objH2 = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH2 == o0Var4) {
                objH2 = l0.p.M(null, o0Var3);
                oVar2.i0(objH2);
            }
            l0.t0 t0Var9 = (l0.t0) objH2;
            Object objH3 = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH3 == o0Var4) {
                objH3 = l0.p.M(Boolean.FALSE, o0Var3);
                oVar2.i0(objH3);
            }
            l0.t0 t0Var10 = (l0.t0) objH3;
            oVar2.s(false);
            a1.b(onClose, t0.f.b(oVar2, -1621947809, new d1(onClose, t0VarY, dVar2, uVarQ, t0VarY3, t0VarY2, list3, t0Var5, t0Var6, t0Var10)), oVar2, 54);
            if (((Boolean) t0Var5.getValue()).booleanValue()) {
                oVar2.W(1470039135);
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_661bc3bda2);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str = (String) objI;
                    if (str == null) {
                        str = "Automatic server reports";
                    }
                } else {
                    str = "Automatic server reports";
                }
                oVar2.W(-1746271574);
                boolean zI = oVar2.i(dVar2) | oVar2.i(uVarQ);
                Object objM6 = oVar2.M();
                if (zI || objM6 == o0Var4) {
                    objM6 = new a0(dVar2, uVarQ, t0Var5);
                    oVar2.i0(objM6);
                }
                kg.a aVar = (kg.a) objM6;
                Object objH4 = com.google.android.recaptcha.internal.a.h(5004770, oVar2, false);
                if (objH4 == o0Var4) {
                    objH4 = new z4(t0Var5, 25);
                    oVar2.i0(objH4);
                }
                oVar2.s(false);
                a(str, aVar, (kg.a) objH4, oVar2, 384);
            } else {
                oVar2.W(-1673234869);
            }
            oVar2.s(false);
            Iterator it = list3.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.m.a(((l) next).f37347a, (String) t0Var6.getValue()));
            l lVar2 = (l) next;
            String str4 = (String) t0Var6.getValue();
            oVar2.W(5004770);
            boolean zG4 = oVar2.g(str4);
            Object objM7 = oVar2.M();
            if (zG4 || objM7 == o0Var4) {
                objM7 = l0.p.M("", o0Var3);
                oVar2.i0(objM7);
            }
            l0.t0 t0Var11 = (l0.t0) objM7;
            oVar2.s(false);
            String str5 = (String) t0Var6.getValue();
            String str6 = lVar2 != null ? lVar2.f37355i : null;
            oVar2.W(-1746271574);
            boolean zG5 = oVar2.g(lVar2) | oVar2.g(t0Var11) | oVar2.i(uVarQ);
            Object objM8 = oVar2.M();
            if (zG5 || objM8 == o0Var4) {
                h2 h2Var = new h2(lVar2, uVarQ, t0Var11, (ag.c) null, 14);
                t0Var = t0Var11;
                lVar2 = lVar2;
                uVarQ = uVarQ;
                oVar2.i0(h2Var);
                objM8 = h2Var;
            } else {
                t0Var = t0Var11;
            }
            oVar2.s(false);
            l0.p.g(str5, str6, (kg.e) objM8, oVar2);
            if (lVar2 != null) {
                oVar2.W(-1672936711);
                d1.m0 m0VarA = of.h0.a(22.0f);
                long j10 = of.k.f28725b;
                oVar2.W(5004770);
                Object objM9 = oVar2.M();
                if (objM9 == o0Var4) {
                    objM9 = new z4(t0Var6, 26);
                    oVar2.i0(objM9);
                }
                oVar2.s(false);
                u uVar2 = uVarQ;
                t0Var2 = t0Var10;
                dVar = dVar2;
                uVar = uVar2;
                o0Var = o0Var4;
                j0.w.a((kg.a) objM9, t0.f.b(oVar2, 1167366445, new u3(t0Var7, t0Var6, lVar2, uVar2, dVar2)), null, t0.f.b(oVar2, -554636241, new w0(1, lVar2, t0Var9, t0Var6)), null, t0.f.b(oVar2, 2018328369, new y(lVar2, 1)), t0.f.b(oVar2, -990156622, new z0(lVar2, t0Var8, uVar2, t0Var, t0Var7)), m0VarA, j10, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102435894, 0, 15892);
                oVar2 = oVar;
                z2 = false;
                oVar2.s(false);
            } else {
                dVar = dVar2;
                uVar = uVarQ;
                t0Var2 = t0Var10;
                o0Var = o0Var4;
                z2 = false;
                oVar2.W(-1670951285);
                oVar2.s(false);
            }
            if (((String) r15.getValue()) != null) {
                oVar2.W(-1670908040);
                d1.m0 m0VarA2 = of.h0.a(22.0f);
                long j11 = of.k.f28725b;
                oVar2.W(5004770);
                Object objM10 = oVar2.M();
                l0.o0 o0Var5 = o0Var;
                if (objM10 == o0Var5) {
                    t0Var4 = t0Var9;
                    objM10 = new z4(t0Var4, 27);
                    oVar2.i0(objM10);
                } else {
                    t0Var4 = r15;
                }
                oVar2.s(z2);
                final int i10 = 1;
                final u uVar3 = uVar;
                final zg.d dVar3 = dVar;
                o0Var2 = o0Var5;
                j0.w.a((kg.a) objM10, t0.f.b(oVar2, -1477464052, new kg.e() { // from class: ze.z
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        switch (i10) {
                            case 0:
                                l0.o oVar3 = (l0.o) obj;
                                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                                    oVar3.Q();
                                } else {
                                    oVar3.W(-1746271574);
                                    zg.d dVar4 = dVar3;
                                    boolean zI2 = oVar3.i(dVar4);
                                    u uVar4 = uVar3;
                                    boolean zI3 = zI2 | oVar3.i(uVar4);
                                    Object objM11 = oVar3.M();
                                    if (zI3 || objM11 == l0.k.f26310a) {
                                        objM11 = new a0(2, t0Var4, uVar4, dVar4);
                                        oVar3.i0(objM11);
                                    }
                                    oVar3.s(false);
                                    of.f0.o((kg.a) objM11, null, false, null, null, null, null, c.f37274w, oVar3, 805306368, 510);
                                }
                                break;
                            default:
                                l0.o oVar4 = (l0.o) obj;
                                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                                    oVar4.Q();
                                } else {
                                    oVar4.W(-1746271574);
                                    zg.d dVar5 = dVar3;
                                    boolean zI4 = oVar4.i(dVar5);
                                    u uVar5 = uVar3;
                                    boolean zI5 = zI4 | oVar4.i(uVar5);
                                    Object objM12 = oVar4.M();
                                    if (zI5 || objM12 == l0.k.f26310a) {
                                        objM12 = new a0(1, t0Var4, uVar5, dVar5);
                                        oVar4.i0(objM12);
                                    }
                                    oVar4.s(false);
                                    of.f0.o((kg.a) objM12, null, false, null, null, null, null, c.f37270s, oVar4, 805306368, 510);
                                }
                                break;
                        }
                        return vf.r.f34459a;
                    }
                }), null, t0.f.b(oVar2, 1095500558, new j2(t0Var4, 28)), null, f37272u, f37273v, m0VarA2, j11, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102435894, 0, 15892);
                oVar2 = oVar;
                z2 = false;
            } else {
                o0Var2 = o0Var;
                oVar2.W(-1670213237);
            }
            oVar2.s(z2);
            if (((Boolean) t0Var2.getValue()).booleanValue()) {
                oVar2.W(-1670171449);
                d1.m0 m0VarA3 = of.h0.a(22.0f);
                long j12 = of.k.f28725b;
                oVar2.W(5004770);
                Object objM11 = oVar2.M();
                if (objM11 == o0Var2) {
                    t0Var3 = t0Var2;
                    objM11 = new z4(t0Var3, 24);
                    oVar2.i0(objM11);
                } else {
                    t0Var3 = t0Var2;
                }
                oVar2.s(z2);
                final int i11 = 0;
                final u uVar4 = uVar;
                final zg.d dVar4 = dVar;
                j0.w.a((kg.a) objM11, t0.f.b(oVar2, 172672747, new kg.e() { // from class: ze.z
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        switch (i11) {
                            case 0:
                                l0.o oVar3 = (l0.o) obj;
                                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                                    oVar3.Q();
                                } else {
                                    oVar3.W(-1746271574);
                                    zg.d dVar5 = dVar4;
                                    boolean zI2 = oVar3.i(dVar5);
                                    u uVar5 = uVar4;
                                    boolean zI3 = zI2 | oVar3.i(uVar5);
                                    Object objM12 = oVar3.M();
                                    if (zI3 || objM12 == l0.k.f26310a) {
                                        objM12 = new a0(2, t0Var3, uVar5, dVar5);
                                        oVar3.i0(objM12);
                                    }
                                    oVar3.s(false);
                                    of.f0.o((kg.a) objM12, null, false, null, null, null, null, c.f37274w, oVar3, 805306368, 510);
                                }
                                break;
                            default:
                                l0.o oVar4 = (l0.o) obj;
                                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                                    oVar4.Q();
                                } else {
                                    oVar4.W(-1746271574);
                                    zg.d dVar6 = dVar4;
                                    boolean zI4 = oVar4.i(dVar6);
                                    u uVar6 = uVar4;
                                    boolean zI5 = zI4 | oVar4.i(uVar6);
                                    Object objM13 = oVar4.M();
                                    if (zI5 || objM13 == l0.k.f26310a) {
                                        objM13 = new a0(1, t0Var3, uVar6, dVar6);
                                        oVar4.i0(objM13);
                                    }
                                    oVar4.s(false);
                                    of.f0.o((kg.a) objM13, null, false, null, null, null, null, c.f37270s, oVar4, 805306368, 510);
                                }
                                break;
                        }
                        return vf.r.f34459a;
                    }
                }), null, t0.f.b(oVar2, -1549329939, new j2(t0Var3, 29)), null, f37276y, f37277z, m0VarA3, j12, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102435894, 0, 15892);
                oVar2 = oVar;
                z2 = false;
            } else {
                oVar2.W(-1669429557);
            }
            oVar2.s(z2);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d7(i4, onClose);
        }
    }

    public static final void e(int i4, l0.o oVar) {
        boolean z2;
        oVar.X(-1509296999);
        if (i4 == 0 && oVar.E()) {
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
            Object objH = com.google.android.recaptcha.internal.a.h(5004770, oVar, false);
            if (objH == o0Var) {
                objH = new e0(t0Var, 3);
                oVar.i0(objH);
            }
            oVar.s(false);
            of.f0.j((kg.a) objH, androidx.compose.foundation.layout.c.f1153a, false, of.h0.a(18), null, null, null, null, f37253a, oVar, 805306422, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
            if (((Boolean) t0Var.getValue()).booleanValue()) {
                Object objC = t.f.c(1264543904, 5004770, oVar);
                if (objC == o0Var) {
                    objC = new e0(t0Var, 4);
                    oVar.i0(objC);
                }
                z2 = false;
                oVar.s(false);
                d((kg.a) objC, oVar, 6);
            } else {
                z2 = false;
                oVar.W(546192841);
            }
            oVar.s(z2);
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new p3.b(i4, 22);
        }
    }

    public static final void f(int i4, l0.o oVar) {
        Object next;
        l0.o0 o0Var;
        boolean z2;
        l0.t0 t0Var;
        l0.o oVar2 = oVar;
        l0.o0 o0Var2 = l0.o0.f26392e;
        oVar2.X(-507291897);
        if (i4 == 0 && oVar2.E()) {
            oVar2.Q();
        } else {
            l0.t0 t0VarX = l0.p.x(q(oVar2).f37482n, wf.t.f35060a, null, oVar2, 2);
            l0.t0 t0VarY = l0.p.y(ff.f.f21757f, oVar2);
            Context context = (Context) oVar2.l(t1.n0.f32617b);
            oVar2.W(1849434622);
            Object objM = oVar2.M();
            l0.o0 o0Var3 = l0.k.f26310a;
            if (objM == o0Var3) {
                objM = context.getSharedPreferences("diagnostics_prompt", 0);
                oVar2.i0(objM);
            }
            SharedPreferences sharedPreferences = (SharedPreferences) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH == o0Var3) {
                objH = l0.p.M(sharedPreferences.getString("last", ""), o0Var2);
                oVar2.i0(objH);
            }
            l0.t0 t0Var2 = (l0.t0) objH;
            Object objH2 = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH2 == o0Var3) {
                objH2 = l0.p.M(Boolean.FALSE, o0Var2);
                oVar2.i0(objH2);
            }
            l0.t0 t0Var3 = (l0.t0) objH2;
            oVar2.s(false);
            Iterator it = ((List) t0VarX.getValue()).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (n0.f37397d.contains(((l) next).f37352f));
            l lVar = (l) next;
            l lVar2 = (lVar == null || !kotlin.jvm.internal.m.a(lVar.f37355i, "LOCAL") || kotlin.jvm.internal.m.a(lVar.f37347a, (String) t0Var2.getValue()) || System.currentTimeMillis() - lVar.f37350d >= 600000 || System.currentTimeMillis() - sharedPreferences.getLong("shownAt", 0L) <= 86400000) ? null : lVar;
            if (((Boolean) t0VarY.getValue()).booleanValue() || lVar2 == null || ((Boolean) t0Var3.getValue()).booleanValue()) {
                o0Var = o0Var3;
                z2 = false;
                t0Var = t0Var3;
                oVar2.W(1258647899);
                oVar2.s(false);
            } else {
                oVar2.W(1257930032);
                d1.m0 m0VarA = of.h0.a(22.0f);
                long j10 = of.k.f28725b;
                oVar2.W(-1746271574);
                boolean zG = oVar2.g(lVar2) | oVar2.i(sharedPreferences);
                Object objM2 = oVar2.M();
                if (zG || objM2 == o0Var3) {
                    objM2 = new c0(lVar2, sharedPreferences, t0Var2, 1);
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                t0Var = t0Var3;
                z2 = false;
                o0Var = o0Var3;
                j0.w.a((kg.a) objM2, t0.f.b(oVar2, -497585894, new z0((Object) lVar2, (Object) sharedPreferences, (Object) t0Var2, (Object) t0Var3, 16)), null, t0.f.b(oVar2, -1120867496, new x(lVar2, sharedPreferences, t0Var2, 0)), f37256d, t0.f.b(oVar2, -1744149098, new y(lVar2, 0)), f37257e, m0VarA, j10, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102460464, 0, 15876);
                oVar2 = oVar;
                oVar2.s(false);
            }
            if (((Boolean) t0Var.getValue()).booleanValue()) {
                Object objC = t.f.c(2118811982, 5004770, oVar2);
                if (objC == o0Var) {
                    objC = new z4(t0Var, 23);
                    oVar2.i0(objC);
                }
                oVar2.s(z2);
                d((kg.a) objC, oVar2, 6);
            } else {
                oVar2.W(1258699483);
            }
            oVar2.s(z2);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new p3.b(i4, 21);
        }
    }

    public static final void g(l lVar, SharedPreferences sharedPreferences, l0.t0 t0Var) {
        t0Var.setValue(lVar.f37347a);
        sharedPreferences.edit().putString("last", (String) t0Var.getValue()).putLong("shownAt", System.currentTimeMillis()).apply();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022e  */
    /* JADX WARN: Code duplicated, block: B:104:0x026b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0155  */
    /* JADX WARN: Code duplicated, block: B:70:0x016d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0170  */
    /* JADX WARN: Code duplicated, block: B:77:0x0198  */
    /* JADX WARN: Code duplicated, block: B:79:0x019e  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:90:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:99:0x021f  */
    public static final void h(final kg.c onRetry, final kg.c cVar, l0.o oVar, final int i4) throws Throwable {
        Object next;
        Object obj;
        final l lVar;
        Object objI;
        Object obj2;
        String phase;
        o0 o0VarJ;
        int iOrdinal;
        vf.g gVar;
        vf.g gVar2;
        boolean zG;
        Object objM;
        l0.o0 o0Var = l0.o0.f26392e;
        kotlin.jvm.internal.m.f(onRetry, "onRetry");
        oVar.X(1517630193);
        if (((i4 | (oVar.i(onRetry) ? 4 : 2) | (oVar.i(cVar) ? 32 : 16)) & 19) != 18 || !oVar.E()) {
            oVar.S();
            if ((i4 & 1) != 0 && !oVar.C()) {
                oVar.Q();
            }
            oVar.t();
            l0.t0 t0VarX = l0.p.x(q(oVar).f37482n, wf.t.f35060a, null, oVar, 2);
            Context context = (Context) oVar.l(t1.n0.f32617b);
            oVar.W(1849434622);
            Object objM2 = oVar.M();
            Object obj3 = l0.k.f26310a;
            if (objM2 == obj3) {
                objM2 = context.getSharedPreferences("server_doctor", 0);
                oVar.i0(objM2);
            }
            final SharedPreferences sharedPreferences = (SharedPreferences) objM2;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH == obj3) {
                objH = l0.p.M(sharedPreferences.getString("last", ""), o0Var);
                oVar.i0(objH);
            }
            final l0.t0 t0Var = (l0.t0) objH;
            Object objH2 = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH2 == obj3) {
                objH2 = l0.p.M(Boolean.FALSE, o0Var);
                oVar.i0(objH2);
            }
            final l0.t0 t0Var2 = (l0.t0) objH2;
            oVar.s(false);
            if (((Boolean) t0Var2.getValue()).booleanValue()) {
                Object objC = t.f.c(-1846246234, 5004770, oVar);
                if (objC == obj3) {
                    objC = new e0(t0Var2, 5);
                    oVar.i0(objC);
                }
                oVar.s(false);
                d((kg.a) objC, oVar, 6);
            } else {
                oVar.W(-1399007471);
            }
            oVar.s(false);
            Iterator it = ((List) t0VarX.getValue()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                l lVar2 = (l) next;
                String category = lVar2.f37352f;
                String payload = lVar2.f37353g;
                kotlin.jvm.internal.m.f(category, "category");
                kotlin.jvm.internal.m.f(payload, "payload");
                if (!n0.f37397d.contains(category) && !category.equals("USER_REPORTED_FUNCTIONAL_FAILURE") && !category.equals("UNCLEAN_EXIT") && !sg.k.e0(payload, "\"phase\":\"INSTALL\"", false)) {
                    break;
                }
            }
            l lVar3 = (l) next;
            if (lVar3 != null) {
                if (kotlin.jvm.internal.m.a(lVar3.f37347a, (String) t0Var.getValue())) {
                    obj = "";
                } else {
                    obj = "";
                    lVar = System.currentTimeMillis() - lVar3.f37350d < 600000 ? lVar3 : null;
                    if (lVar != null) {
                        String payload2 = lVar.f37353g;
                        kotlin.jvm.internal.m.f(payload2, "payload");
                        try {
                            objI = new JSONObject(payload2).optString("phase");
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        if (objI instanceof vf.h) {
                            obj2 = obj;
                        } else {
                            obj2 = objI;
                        }
                        phase = (String) obj2;
                        o0VarJ = j(lVar.f37352f);
                        kotlin.jvm.internal.m.f(phase, "phase");
                        if (o0VarJ == o0.f37412f || !phase.equals("RUNNING")) {
                            iOrdinal = o0VarJ.ordinal();
                            if (iOrdinal == 0) {
                                gVar = new vf.g(Integer.valueOf(R.string.doc_memory), "The server ran out of memory. Try a lower view distance, fewer plugins or a lighter modpack.");
                            } else if (iOrdinal == 1) {
                                gVar = new vf.g(Integer.valueOf(R.string.doc_port), "Another server or app is already using the same port. Stop the other server and try again.");
                            } else if (iOrdinal == 2) {
                                gVar = new vf.g(Integer.valueOf(R.string.doc_plugin), "A plugin could not load. It may be made for another Minecraft version or need another plugin. Remove the plugin you added last and try again.");
                            } else if (iOrdinal == 3) {
                                gVar = new vf.g(Integer.valueOf(R.string.doc_mods), "The modpack could not start on this phone. Some mods do not work on a server or do not fit together. Try another version of the modpack.");
                            } else if (iOrdinal == 4) {
                                gVar = new vf.g(Integer.valueOf(R.string.doc_network), "A download did not finish. Check the internet connection and try again.");
                            } else {
                                if (iOrdinal != 5) {
                                    throw new bb.m(false);
                                }
                                gVar = new vf.g(Integer.valueOf(R.string.doc_unknown), "McHost does not know the cause yet. Try again; if it keeps failing, send us the report so we can fix it.");
                            }
                        } else {
                            gVar = new vf.g(Integer.valueOf(R.string.sr_doc_unknown_running), "McHost does not know the cause yet. If the server stopped, start it again; if it keeps happening, send us the report so we can fix it.");
                        }
                        final int iIntValue = ((Number) gVar.f34445a).intValue();
                        final String str = (String) gVar.f34446b;
                        if (phase.equals("RUNNING")) {
                            gVar2 = new vf.g(Integer.valueOf(R.string.sr_doc_title_running), "The server ran into a problem");
                        } else {
                            gVar2 = new vf.g(Integer.valueOf(R.string.doc_title), "The server did not start");
                        }
                        int iIntValue2 = ((Number) gVar2.f34445a).intValue();
                        String str2 = (String) gVar2.f34446b;
                        long j10 = of.k.f28725b;
                        d1.m0 m0VarA = of.h0.a(22);
                        oVar.W(-1746271574);
                        zG = oVar.g(lVar) | oVar.i(sharedPreferences);
                        objM = oVar.M();
                        if (zG || objM == obj3) {
                            objM = new c0(lVar, sharedPreferences, t0Var, 3);
                            oVar.i0(objM);
                        }
                        oVar.s(false);
                        j0.w.a((kg.a) objM, t0.f.b(oVar, -1925906631, new x(lVar, sharedPreferences, t0Var, 1)), null, null, B, t0.f.b(oVar, 1931957821, new l1(iIntValue2, str2)), t0.f.b(oVar, 748940286, new kg.e() { // from class: ze.q0
                            @Override // kg.e
                            public final Object invoke(Object obj4, Object obj5) throws Throwable {
                                boolean z2;
                                l lVar4;
                                SharedPreferences sharedPreferences2;
                                boolean z8;
                                l0.o oVar2 = (l0.o) obj4;
                                if ((((Integer) obj5).intValue() & 3) == 2 && oVar2.E()) {
                                    oVar2.Q();
                                } else {
                                    x.d dVar = x.i.f35174a;
                                    x.f fVar = new x.f(14);
                                    oVar2.W(-483455358);
                                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar2);
                                    oVar2.W(-1323940314);
                                    int i10 = oVar2.P;
                                    e1 e1VarO = oVar2.o();
                                    s1.k.f31854y.getClass();
                                    s1.i iVar = s1.j.f31843b;
                                    t0.a aVarH = v0.h(x0.l.f35300a);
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
                                    l.c.s(0, aVarH, new r1(oVar2), oVar2, 2058660585);
                                    a7.b(qf.c.f(iIntValue, str), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(j0.d7.f24060a)).f24016k, oVar2, 384, 0, 65530);
                                    final l lVar5 = lVar;
                                    String str3 = lVar5.f37352f;
                                    o0 o0VarJ2 = c.j(str3);
                                    o0 o0Var2 = o0.f37407a;
                                    final SharedPreferences sharedPreferences3 = sharedPreferences;
                                    final l0.t0 t0Var3 = t0Var;
                                    l0.o0 o0Var3 = l0.k.f26310a;
                                    if (o0VarJ2 == o0Var2) {
                                        oVar2.W(1963270180);
                                        String strF = qf.c.f(R.string.doc_lower, "Lower the view distance and try again");
                                        oVar2.W(-1224400529);
                                        boolean zG2 = oVar2.g(lVar5) | oVar2.i(sharedPreferences3);
                                        final kg.c cVar2 = cVar;
                                        boolean zG3 = zG2 | oVar2.g(cVar2);
                                        Object objM3 = oVar2.M();
                                        if (zG3 || objM3 == o0Var3) {
                                            final int i11 = 0;
                                            kg.a aVar = new kg.a() { // from class: ze.r0
                                                @Override // kg.a
                                                public final Object invoke() {
                                                    switch (i11) {
                                                        case 0:
                                                            SharedPreferences sharedPreferences4 = sharedPreferences3;
                                                            l0.t0 t0Var4 = t0Var3;
                                                            l lVar6 = lVar5;
                                                            c.i(lVar6, sharedPreferences4, t0Var4);
                                                            cVar2.invoke(lVar6.f37349c);
                                                            break;
                                                        default:
                                                            SharedPreferences sharedPreferences5 = sharedPreferences3;
                                                            l0.t0 t0Var5 = t0Var3;
                                                            l lVar7 = lVar5;
                                                            c.i(lVar7, sharedPreferences5, t0Var5);
                                                            cVar2.invoke(lVar7.f37349c);
                                                            break;
                                                    }
                                                    return vf.r.f34459a;
                                                }
                                            };
                                            oVar2.i0(aVar);
                                            objM3 = aVar;
                                        }
                                        oVar2.s(false);
                                        sharedPreferences2 = sharedPreferences3;
                                        lVar4 = lVar5;
                                        z2 = false;
                                        of.l.b(strF, (kg.a) objM3, androidx.compose.foundation.layout.c.f1153a, null, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 384, 504);
                                    } else {
                                        t0Var3 = t0Var3;
                                        z2 = false;
                                        lVar4 = lVar5;
                                        sharedPreferences2 = sharedPreferences3;
                                        oVar2.W(731971822);
                                    }
                                    oVar2.s(z2);
                                    String strF2 = qf.c.f(R.string.doc_retry, "Try again");
                                    oVar2.W(-1224400529);
                                    boolean zG4 = oVar2.g(lVar4) | oVar2.i(sharedPreferences2);
                                    final kg.c cVar3 = onRetry;
                                    boolean zG5 = zG4 | oVar2.g(cVar3);
                                    Object objM4 = oVar2.M();
                                    if (zG5 || objM4 == o0Var3) {
                                        final int i12 = 1;
                                        final l lVar6 = lVar4;
                                        final SharedPreferences sharedPreferences4 = sharedPreferences2;
                                        final l0.t0 t0Var4 = t0Var3;
                                        kg.a aVar2 = new kg.a() { // from class: ze.r0
                                            @Override // kg.a
                                            public final Object invoke() {
                                                switch (i12) {
                                                    case 0:
                                                        SharedPreferences sharedPreferences5 = sharedPreferences4;
                                                        l0.t0 t0Var5 = t0Var4;
                                                        l lVar7 = lVar6;
                                                        c.i(lVar7, sharedPreferences5, t0Var5);
                                                        cVar3.invoke(lVar7.f37349c);
                                                        break;
                                                    default:
                                                        SharedPreferences sharedPreferences6 = sharedPreferences4;
                                                        l0.t0 t0Var6 = t0Var4;
                                                        l lVar8 = lVar6;
                                                        c.i(lVar8, sharedPreferences6, t0Var6);
                                                        cVar3.invoke(lVar8.f37349c);
                                                        break;
                                                }
                                                return vf.r.f34459a;
                                            }
                                        };
                                        oVar2.i0(aVar2);
                                        objM4 = aVar2;
                                    }
                                    kg.a aVar3 = (kg.a) objM4;
                                    oVar2.s(z2);
                                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                                    of.l.b(strF2, aVar3, fillElement, c.j(str3) == o0Var2 ? of.a.Stone : of.a.Grass, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 384, 496);
                                    if (c.j(str3) == o0.f37412f) {
                                        oVar2.W(1963290445);
                                        String strF3 = qf.c.f(R.string.t_a5b32af957, "Send report");
                                        oVar2.W(-1224400529);
                                        boolean zG6 = oVar2.g(lVar4) | oVar2.i(sharedPreferences2);
                                        Object objM5 = oVar2.M();
                                        if (zG6 || objM5 == o0Var3) {
                                            d0 d0Var = new d0(lVar4, sharedPreferences2, t0Var3, t0Var2, 1);
                                            oVar2.i0(d0Var);
                                            objM5 = d0Var;
                                        }
                                        z8 = false;
                                        oVar2.s(false);
                                        of.l.b(strF3, (kg.a) objM5, fillElement, of.a.Stone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                    } else {
                                        z8 = false;
                                        oVar2.W(732608686);
                                    }
                                    oVar2.s(z8);
                                    l.c.w(oVar2, z8, true, z8, z8);
                                }
                                return vf.r.f34459a;
                            }
                        }), m0VarA, j10, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102457392, 0, 15884);
                    }
                }
                if (lVar != null) {
                    String payload3 = lVar.f37353g;
                    kotlin.jvm.internal.m.f(payload3, "payload");
                    objI = new JSONObject(payload3).optString("phase");
                    if (objI instanceof vf.h) {
                        obj2 = obj;
                    } else {
                        obj2 = objI;
                    }
                    phase = (String) obj2;
                    o0VarJ = j(lVar.f37352f);
                    kotlin.jvm.internal.m.f(phase, "phase");
                    if (o0VarJ == o0.f37412f) {
                        iOrdinal = o0VarJ.ordinal();
                        if (iOrdinal == 0) {
                            gVar = new vf.g(Integer.valueOf(R.string.doc_memory), "The server ran out of memory. Try a lower view distance, fewer plugins or a lighter modpack.");
                        } else if (iOrdinal == 1) {
                            gVar = new vf.g(Integer.valueOf(R.string.doc_port), "Another server or app is already using the same port. Stop the other server and try again.");
                        } else if (iOrdinal == 2) {
                            gVar = new vf.g(Integer.valueOf(R.string.doc_plugin), "A plugin could not load. It may be made for another Minecraft version or need another plugin. Remove the plugin you added last and try again.");
                        } else if (iOrdinal == 3) {
                            gVar = new vf.g(Integer.valueOf(R.string.doc_mods), "The modpack could not start on this phone. Some mods do not work on a server or do not fit together. Try another version of the modpack.");
                        } else if (iOrdinal == 4) {
                            gVar = new vf.g(Integer.valueOf(R.string.doc_network), "A download did not finish. Check the internet connection and try again.");
                        } else {
                            if (iOrdinal != 5) {
                                throw new bb.m(false);
                            }
                            gVar = new vf.g(Integer.valueOf(R.string.doc_unknown), "McHost does not know the cause yet. Try again; if it keeps failing, send us the report so we can fix it.");
                        }
                    } else {
                        iOrdinal = o0VarJ.ordinal();
                        if (iOrdinal == 0) {
                            gVar = new vf.g(Integer.valueOf(R.string.doc_memory), "The server ran out of memory. Try a lower view distance, fewer plugins or a lighter modpack.");
                        } else if (iOrdinal == 1) {
                            gVar = new vf.g(Integer.valueOf(R.string.doc_port), "Another server or app is already using the same port. Stop the other server and try again.");
                        } else if (iOrdinal == 2) {
                            gVar = new vf.g(Integer.valueOf(R.string.doc_plugin), "A plugin could not load. It may be made for another Minecraft version or need another plugin. Remove the plugin you added last and try again.");
                        } else if (iOrdinal == 3) {
                            gVar = new vf.g(Integer.valueOf(R.string.doc_mods), "The modpack could not start on this phone. Some mods do not work on a server or do not fit together. Try another version of the modpack.");
                        } else if (iOrdinal == 4) {
                            gVar = new vf.g(Integer.valueOf(R.string.doc_network), "A download did not finish. Check the internet connection and try again.");
                        } else {
                            if (iOrdinal != 5) {
                                throw new bb.m(false);
                            }
                            gVar = new vf.g(Integer.valueOf(R.string.doc_unknown), "McHost does not know the cause yet. Try again; if it keeps failing, send us the report so we can fix it.");
                        }
                    }
                    final int iIntValue3 = ((Number) gVar.f34445a).intValue();
                    final String str3 = (String) gVar.f34446b;
                    if (phase.equals("RUNNING")) {
                        gVar2 = new vf.g(Integer.valueOf(R.string.sr_doc_title_running), "The server ran into a problem");
                    } else {
                        gVar2 = new vf.g(Integer.valueOf(R.string.doc_title), "The server did not start");
                    }
                    int iIntValue4 = ((Number) gVar2.f34445a).intValue();
                    String str4 = (String) gVar2.f34446b;
                    long j11 = of.k.f28725b;
                    d1.m0 m0VarA2 = of.h0.a(22);
                    oVar.W(-1746271574);
                    zG = oVar.g(lVar) | oVar.i(sharedPreferences);
                    objM = oVar.M();
                    if (zG) {
                        objM = new c0(lVar, sharedPreferences, t0Var, 3);
                        oVar.i0(objM);
                    } else {
                        objM = new c0(lVar, sharedPreferences, t0Var, 3);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    j0.w.a((kg.a) objM, t0.f.b(oVar, -1925906631, new x(lVar, sharedPreferences, t0Var, 1)), null, null, B, t0.f.b(oVar, 1931957821, new l1(iIntValue4, str4)), t0.f.b(oVar, 748940286, new kg.e() { // from class: ze.q0
                        @Override // kg.e
                        public final Object invoke(Object obj4, Object obj5) throws Throwable {
                            boolean z2;
                            l lVar4;
                            SharedPreferences sharedPreferences2;
                            boolean z8;
                            l0.o oVar2 = (l0.o) obj4;
                            if ((((Integer) obj5).intValue() & 3) == 2 && oVar2.E()) {
                                oVar2.Q();
                            } else {
                                x.d dVar = x.i.f35174a;
                                x.f fVar = new x.f(14);
                                oVar2.W(-483455358);
                                q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar2);
                                oVar2.W(-1323940314);
                                int i10 = oVar2.P;
                                e1 e1VarO = oVar2.o();
                                s1.k.f31854y.getClass();
                                s1.i iVar = s1.j.f31843b;
                                t0.a aVarH = v0.h(x0.l.f35300a);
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
                                l.c.s(0, aVarH, new r1(oVar2), oVar2, 2058660585);
                                a7.b(qf.c.f(iIntValue3, str3), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(j0.d7.f24060a)).f24016k, oVar2, 384, 0, 65530);
                                final l lVar5 = lVar;
                                String str5 = lVar5.f37352f;
                                o0 o0VarJ2 = c.j(str5);
                                o0 o0Var2 = o0.f37407a;
                                final SharedPreferences sharedPreferences3 = sharedPreferences;
                                final l0.t0 t0Var3 = t0Var;
                                l0.o0 o0Var3 = l0.k.f26310a;
                                if (o0VarJ2 == o0Var2) {
                                    oVar2.W(1963270180);
                                    String strF = qf.c.f(R.string.doc_lower, "Lower the view distance and try again");
                                    oVar2.W(-1224400529);
                                    boolean zG2 = oVar2.g(lVar5) | oVar2.i(sharedPreferences3);
                                    final kg.c cVar2 = cVar;
                                    boolean zG3 = zG2 | oVar2.g(cVar2);
                                    Object objM3 = oVar2.M();
                                    if (zG3 || objM3 == o0Var3) {
                                        final int i11 = 0;
                                        kg.a aVar = new kg.a() { // from class: ze.r0
                                            @Override // kg.a
                                            public final Object invoke() {
                                                switch (i11) {
                                                    case 0:
                                                        SharedPreferences sharedPreferences5 = sharedPreferences3;
                                                        l0.t0 t0Var5 = t0Var3;
                                                        l lVar7 = lVar5;
                                                        c.i(lVar7, sharedPreferences5, t0Var5);
                                                        cVar2.invoke(lVar7.f37349c);
                                                        break;
                                                    default:
                                                        SharedPreferences sharedPreferences6 = sharedPreferences3;
                                                        l0.t0 t0Var6 = t0Var3;
                                                        l lVar8 = lVar5;
                                                        c.i(lVar8, sharedPreferences6, t0Var6);
                                                        cVar2.invoke(lVar8.f37349c);
                                                        break;
                                                }
                                                return vf.r.f34459a;
                                            }
                                        };
                                        oVar2.i0(aVar);
                                        objM3 = aVar;
                                    }
                                    oVar2.s(false);
                                    sharedPreferences2 = sharedPreferences3;
                                    lVar4 = lVar5;
                                    z2 = false;
                                    of.l.b(strF, (kg.a) objM3, androidx.compose.foundation.layout.c.f1153a, null, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 384, 504);
                                } else {
                                    t0Var3 = t0Var3;
                                    z2 = false;
                                    lVar4 = lVar5;
                                    sharedPreferences2 = sharedPreferences3;
                                    oVar2.W(731971822);
                                }
                                oVar2.s(z2);
                                String strF2 = qf.c.f(R.string.doc_retry, "Try again");
                                oVar2.W(-1224400529);
                                boolean zG4 = oVar2.g(lVar4) | oVar2.i(sharedPreferences2);
                                final kg.c cVar3 = onRetry;
                                boolean zG5 = zG4 | oVar2.g(cVar3);
                                Object objM4 = oVar2.M();
                                if (zG5 || objM4 == o0Var3) {
                                    final int i12 = 1;
                                    final l lVar6 = lVar4;
                                    final SharedPreferences sharedPreferences4 = sharedPreferences2;
                                    final l0.t0 t0Var4 = t0Var3;
                                    kg.a aVar2 = new kg.a() { // from class: ze.r0
                                        @Override // kg.a
                                        public final Object invoke() {
                                            switch (i12) {
                                                case 0:
                                                    SharedPreferences sharedPreferences5 = sharedPreferences4;
                                                    l0.t0 t0Var5 = t0Var4;
                                                    l lVar7 = lVar6;
                                                    c.i(lVar7, sharedPreferences5, t0Var5);
                                                    cVar3.invoke(lVar7.f37349c);
                                                    break;
                                                default:
                                                    SharedPreferences sharedPreferences6 = sharedPreferences4;
                                                    l0.t0 t0Var6 = t0Var4;
                                                    l lVar8 = lVar6;
                                                    c.i(lVar8, sharedPreferences6, t0Var6);
                                                    cVar3.invoke(lVar8.f37349c);
                                                    break;
                                            }
                                            return vf.r.f34459a;
                                        }
                                    };
                                    oVar2.i0(aVar2);
                                    objM4 = aVar2;
                                }
                                kg.a aVar3 = (kg.a) objM4;
                                oVar2.s(z2);
                                FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                                of.l.b(strF2, aVar3, fillElement, c.j(str5) == o0Var2 ? of.a.Stone : of.a.Grass, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 384, 496);
                                if (c.j(str5) == o0.f37412f) {
                                    oVar2.W(1963290445);
                                    String strF3 = qf.c.f(R.string.t_a5b32af957, "Send report");
                                    oVar2.W(-1224400529);
                                    boolean zG6 = oVar2.g(lVar4) | oVar2.i(sharedPreferences2);
                                    Object objM5 = oVar2.M();
                                    if (zG6 || objM5 == o0Var3) {
                                        d0 d0Var = new d0(lVar4, sharedPreferences2, t0Var3, t0Var2, 1);
                                        oVar2.i0(d0Var);
                                        objM5 = d0Var;
                                    }
                                    z8 = false;
                                    oVar2.s(false);
                                    of.l.b(strF3, (kg.a) objM5, fillElement, of.a.Stone, null, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 496);
                                } else {
                                    z8 = false;
                                    oVar2.W(732608686);
                                }
                                oVar2.s(z8);
                                l.c.w(oVar2, z8, true, z8, z8);
                            }
                            return vf.r.f34459a;
                        }
                    }), m0VarA2, j11, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102457392, 0, 15884);
                }
            }
            i1 i1VarW = oVar.w();
            if (i1VarW != null) {
                final int i10 = 0;
                i1VarW.f26296d = new kg.e(onRetry, cVar, i4, i10) { // from class: ze.p0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f37418a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ kg.c f37419b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ kg.c f37420c;

                    {
                        this.f37418a = i10;
                    }

                    @Override // kg.e
                    public final Object invoke(Object obj4, Object obj5) throws Throwable {
                        int i11 = this.f37418a;
                        l0.o oVar2 = (l0.o) obj4;
                        ((Integer) obj5).getClass();
                        switch (i11) {
                            case 0:
                                c.h(this.f37419b, this.f37420c, oVar2, l0.p.X(1));
                                break;
                            default:
                                c.h(this.f37419b, this.f37420c, oVar2, l0.p.X(1));
                                break;
                        }
                        return vf.r.f34459a;
                    }
                };
                return;
            }
            return;
        }
        oVar.Q();
        i1 i1VarW2 = oVar.w();
        if (i1VarW2 != null) {
            final int i11 = 1;
            i1VarW2.f26296d = new kg.e(onRetry, cVar, i4, i11) { // from class: ze.p0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f37418a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ kg.c f37419b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ kg.c f37420c;

                {
                    this.f37418a = i11;
                }

                @Override // kg.e
                public final Object invoke(Object obj4, Object obj5) throws Throwable {
                    int i12 = this.f37418a;
                    l0.o oVar2 = (l0.o) obj4;
                    ((Integer) obj5).getClass();
                    switch (i12) {
                        case 0:
                            c.h(this.f37419b, this.f37420c, oVar2, l0.p.X(1));
                            break;
                        default:
                            c.h(this.f37419b, this.f37420c, oVar2, l0.p.X(1));
                            break;
                    }
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void i(l lVar, SharedPreferences sharedPreferences, l0.t0 t0Var) {
        t0Var.setValue(lVar.f37347a);
        sharedPreferences.edit().putString("last", lVar.f37347a).apply();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r1.equals("PLUGIN_LOAD_FAILED") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r1.equals("API_MISMATCH") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r1.equals("DOWNLOAD_FAILED") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
    
        return ze.o0.f37411e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        if (r1.equals("MIXIN_FAILED") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
    
        if (r1.equals("DEPENDENCY_MISSING") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        if (r1.equals("PLUGIN_RUNTIME_FAILED") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005c, code lost:
    
        return ze.o0.f37409c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007b, code lost:
    
        if (r1.equals("MODPACK_INCOMPATIBLE") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0082, code lost:
    
        return ze.o0.f37410d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r1.equals("MOD_LOADING_FAILED") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        if (r1.equals("CHECKSUM_MISMATCH") == false) goto L45;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static ze.o0 j(java.lang.String r1) {
        /*
            java.lang.String r0 = "category"
            kotlin.jvm.internal.m.f(r1, r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case -2110907523: goto L75;
                case -1603702581: goto L69;
                case -1433705576: goto L5d;
                case -1330190032: goto L51;
                case -1185941422: goto L48;
                case -912428581: goto L3f;
                case -390487084: goto L33;
                case 273206899: goto L2a;
                case 280831658: goto L21;
                case 393314890: goto L18;
                case 846283709: goto Le;
                default: goto Lc;
            }
        Lc:
            goto L7d
        Le:
            java.lang.String r0 = "MOD_LOADING_FAILED"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L80
            goto L7d
        L18:
            java.lang.String r0 = "CHECKSUM_MISMATCH"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L3c
            goto L7d
        L21:
            java.lang.String r0 = "PLUGIN_LOAD_FAILED"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L5a
            goto L7d
        L2a:
            java.lang.String r0 = "API_MISMATCH"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L5a
            goto L7d
        L33:
            java.lang.String r0 = "DOWNLOAD_FAILED"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L3c
            goto L7d
        L3c:
            ze.o0 r1 = ze.o0.f37411e
            return r1
        L3f:
            java.lang.String r0 = "MIXIN_FAILED"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L80
            goto L7d
        L48:
            java.lang.String r0 = "DEPENDENCY_MISSING"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L5a
            goto L7d
        L51:
            java.lang.String r0 = "PLUGIN_RUNTIME_FAILED"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L5a
            goto L7d
        L5a:
            ze.o0 r1 = ze.o0.f37409c
            return r1
        L5d:
            java.lang.String r0 = "JVM_HEAP_OOM"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L66
            goto L7d
        L66:
            ze.o0 r1 = ze.o0.f37407a
            return r1
        L69:
            java.lang.String r0 = "PORT_IN_USE"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L72
            goto L7d
        L72:
            ze.o0 r1 = ze.o0.f37408b
            return r1
        L75:
            java.lang.String r0 = "MODPACK_INCOMPATIBLE"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L80
        L7d:
            ze.o0 r1 = ze.o0.f37412f
            return r1
        L80:
            ze.o0 r1 = ze.o0.f37410d
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ze.c.j(java.lang.String):ze.o0");
    }

    public static i0 k(s0 s0Var) {
        int i4;
        long j10 = s0Var.f37452e;
        Integer num = s0Var.f37449b;
        l0 l0Var = s0Var.f37448a;
        i0 i0Var = l0Var.f37365k;
        if (i0Var != null) {
            return i0Var;
        }
        if (num != null && num.intValue() == 16) {
            return i0.K;
        }
        int i10 = l0Var.f37360e;
        if (i10 >= 0 && (i4 = s0Var.f37451d) >= 0 && i4 != i10) {
            int i11 = l0Var.f37363h;
            return (i11 < 0 || i11 >= 11 || l0Var.f37364i) ? i0.L : i0.C;
        }
        if (num != null && j10 > 0) {
            long j11 = s0Var.f37450c;
            if (j11 > 0 && Math.abs(j11 - j10) <= UnityAdsConstants.Timeout.INIT_TIMEOUT_MS) {
                return i0.K;
            }
        }
        if (num == null) {
            int i12 = l0Var.f37361f;
            if (i12 > 0 && i12 != 113) {
                long j12 = l0Var.f37362g;
                if (j12 <= 0 || j10 <= 0 || j10 <= j12 + UnityAdsConstants.Timeout.INIT_TIMEOUT_MS) {
                    return i0.K;
                }
            }
            return (i12 > 0 || !s0Var.f37453f) ? i0.M : i0.K;
        }
        if (num.intValue() == 2 && s0Var.f37454g == 9 && !s0Var.f37455h) {
            return i0.M;
        }
        switch (num.intValue()) {
            case 2:
            case 9:
            case 12:
            case 13:
            case 14:
                return i0.J;
            case 3:
                return i0.H;
            case 4:
            case 5:
            case 6:
            case 7:
                return i0.E;
            case 8:
            case 15:
            default:
                return i0.M;
            case 10:
            case 11:
                return i0.I;
            case 16:
                return i0.K;
        }
    }

    public static l0 l(String str) {
        Object objI;
        try {
            if (str == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            long jOptLong = jSONObject.optLong("at");
            String string = jSONObject.getString("server");
            kotlin.jvm.internal.m.e(string, "getString(...)");
            String string2 = jSONObject.getString("run");
            kotlin.jvm.internal.m.e(string2, "getString(...)");
            int iOptInt = jSONObject.optInt("app");
            String strOptString = jSONObject.optString(HandleInvocationsFromAdViewer.KEY_AD_TYPE);
            kotlin.jvm.internal.m.e(strOptString, "optString(...)");
            objI = new l0(string, string2, jOptLong, -1, iOptInt, jOptLong, strOptString);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        return (l0) (objI instanceof vf.h ? null : objI);
    }

    public static String m(String str, Integer num) {
        String str2;
        switch (str) {
            case "FIX_IN_PROGRESS":
                str2 = "Fix in progress";
                break;
            case "VERIFIED":
                str2 = "Fix verified";
                break;
            case "THIRD_PARTY":
                str2 = "Related to a third-party component";
                break;
            case "TRIAGED":
                str2 = "Under review";
                break;
            case "DUPLICATE":
                str2 = "Linked to an existing issue";
                break;
            case "NEW":
                str2 = "Received · Awaiting review";
                break;
            case "FIXED":
                str2 = "Fix available";
                break;
            case "NEEDS_INFO":
                str2 = "More information needed";
                break;
            case "REPRODUCED":
                str2 = "Issue reproduced";
                break;
            default:
                return "Status unavailable";
        }
        if (!wf.l.W(new String[]{"FIXED", "VERIFIED"}).contains(str) || num == null || num.intValue() <= 0) {
            return str2;
        }
        if (113 < num.intValue()) {
            StringBuilder sbR = s.f0.r(str2, " in build ");
            sbR.append(num.intValue());
            sbR.append(". Check for an app update.");
            return sbR.toString();
        }
        StringBuilder sbR2 = s.f0.r(str2, " in build ");
        sbR2.append(num.intValue());
        sbR2.append(". If it happens again, review the new incident.");
        return sbR2.toString();
    }

    public static u0 n(i0 code, boolean z2) {
        kotlin.jvm.internal.m.f(code, "code");
        switch (code.ordinal()) {
            case 0:
            case 1:
            case 9:
                return null;
            case 2:
                return z2 ? new u0(R.string.sr_time_check_title, "Internet play could not be checked", R.string.sr_time_check_text, "McHost lost its connection for a while and could not check internet play, so it saved the world and stopped the server. Check the internet connection and start the server again.", null, 112) : new u0(R.string.sr_time_up_title, "Internet play time ended", R.string.sr_time_up_text, "Internet play time ran out or could not be checked, so McHost saved the world and stopped the server.", t0.f37465d, 96);
            case 3:
                return new u0(R.string.sr_ad_title, "The ad was not confirmed", R.string.sr_ad_text, "McHost could not confirm the ad, so it saved the world and stopped the server. Watch the ad to the end next time, or play at home over Wi-Fi.", null, 112);
            case 4:
                return new u0(R.string.sr_battery_low_title, "Battery almost empty", R.string.sr_battery_low_text, "The battery was at %1$d%%, so McHost saved the world and stopped the server. Plug in a charger to keep playing.", null, 48);
            case 5:
                return new u0(R.string.sr_battery_empty_title, "The battery ran out", R.string.sr_battery_empty_text, "The phone most likely switched off with an empty battery, and the server stopped with it. Keep the phone on a charger while you host.", null, 112);
            case 6:
                return new u0(R.string.sr_empty_title, "Nobody was playing", R.string.sr_empty_text, "Nobody played on home Wi-Fi for a while, so McHost saved the world and stopped the server to save battery. You can turn this off in the server settings.", null, 112);
            case 7:
                return new u0(R.string.sr_crash_title, "The server crashed", R.string.sr_crash_text, "The server stopped because of an error. Start it again; if it keeps happening, send us the report so we can fix it.", t0.f37466e, 64);
            case 8:
                return new u0(R.string.doc_title, "The server did not start", R.string.sr_start_failed_text, "The server stopped before it was ready. Try again; if it keeps failing, lower the view distance or remove the plugin or mod you added last.", null, 80);
            case 10:
                return new u0(R.string.sr_memory_title, "The phone ran out of memory", R.string.sr_memory_text, "Android most likely closed McHost to free memory, and the server stopped with it. This happens most on phones with 4 GB or less, or when Minecraft runs on the same phone.", t0.f37464c, 96);
            case 11:
                return new u0(R.string.sr_user_title, "McHost was closed", R.string.sr_user_text, "McHost was most likely closed from recent apps, with Force stop or by the phone's battery manager, so the server stopped without saving. Use Stop next time; it saves the world first. Tip: lock McHost in recent apps and allow it to run without battery limits.", t0.f37463b, 96);
            case 12:
                return new u0(R.string.sr_system_title, "Your phone closed McHost", R.string.sr_system_text, "The phone's battery saver most likely closed McHost, and the server stopped with it. Allow McHost to run without battery limits so the server keeps going with the screen off.", t0.f37463b, 96);
            case 13:
                return new u0(R.string.sr_updated_title, "McHost was updated", R.string.sr_updated_text, "Google Play most likely installed a McHost update while the server was running, which closes the app. The last few minutes of play may be missing.", null, 112);
            case 14:
                return new u0(R.string.sr_restart_title, "Your phone restarted", R.string.sr_restart_text, "The phone restarted or was switched off while the server was running. The last few minutes of play may be missing.", null, 112);
            case 15:
                return new u0(R.string.sr_unknown_title, "The server stopped unexpectedly", R.string.sr_unknown_text, "McHost was closed while the server was running. Common reasons: the battery saver, low memory, or closing McHost from recent apps.", t0.f37463b, 96);
            default:
                throw new bb.m(false);
        }
    }

    public static k0 o(String str) {
        Object objI;
        try {
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("server");
                kotlin.jvm.internal.m.e(string, "getString(...)");
                String string2 = jSONObject.getString("run");
                kotlin.jvm.internal.m.e(string2, "getString(...)");
                x9.b0 b0Var = i0.f37325a;
                String string3 = jSONObject.getString("code");
                b0Var.getClass();
                i0 i0VarA = x9.b0.a(string3);
                if (i0VarA != null) {
                    objI = new k0(string, string2, i0VarA, jSONObject.optLong("at"), jSONObject.optInt("battery", -1), jSONObject.optBoolean("dismissed"), (!jSONObject.has("premium") || jSONObject.isNull("premium")) ? null : Boolean.valueOf(jSONObject.optBoolean("premium")));
                    return (k0) (objI instanceof vf.h ? null : objI);
                }
            }
            return null;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
    }

    public static l0 p(String str) {
        Object objI;
        try {
            if (str == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("server");
            kotlin.jvm.internal.m.e(string, "getString(...)");
            String string2 = jSONObject.getString("run");
            kotlin.jvm.internal.m.e(string2, "getString(...)");
            String strOptString = jSONObject.optString("state", "STARTING");
            kotlin.jvm.internal.m.e(strOptString, "optString(...)");
            long jOptLong = jSONObject.optLong("startedAt");
            int iOptInt = jSONObject.optInt("boot", -1);
            int iOptInt2 = jSONObject.optInt("app");
            long jOptLong2 = jSONObject.optLong("aliveAt");
            int iOptInt3 = jSONObject.optInt("battery", -1);
            boolean zOptBoolean = jSONObject.optBoolean("charging");
            long jOptLong3 = jSONObject.optLong("runningAt");
            x9.b0 b0Var = i0.f37325a;
            String strOptString2 = jSONObject.optString("planned");
            kotlin.jvm.internal.m.c(strOptString2);
            if (strOptString2.length() <= 0) {
                strOptString2 = null;
            }
            b0Var.getClass();
            i0 i0VarA = x9.b0.a(strOptString2);
            String strOptString3 = jSONObject.optString(HandleInvocationsFromAdViewer.KEY_AD_TYPE);
            kotlin.jvm.internal.m.e(strOptString3, "optString(...)");
            objI = new l0(string, string2, strOptString, jOptLong, iOptInt, iOptInt2, jOptLong2, iOptInt3, zOptBoolean, jOptLong3, i0VarA, strOptString3, (!jSONObject.has("premium") || jSONObject.isNull("premium")) ? null : Boolean.valueOf(jSONObject.optBoolean("premium")));
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        return (l0) (objI instanceof vf.h ? null : objI);
    }

    public static final u q(l0.o oVar) throws Throwable {
        oVar.W(660725162);
        Context context = (Context) oVar.l(t1.n0.f32617b);
        oVar.W(5004770);
        boolean zG = oVar.g(context);
        Object objM = oVar.M();
        if (zG || objM == l0.k.f26310a) {
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.m.e(applicationContext, "getApplicationContext(...)");
            objM = (u) ((ue.f) ((g) EntryPointAccessors.fromApplication(applicationContext, g.class))).f33448d.get();
            oVar.i0(objM);
        }
        u uVar = (u) objM;
        oVar.s(false);
        oVar.s(false);
        return uVar;
    }

    public static boolean r(k0 end, String serverId, boolean z2, xe.i state) {
        kotlin.jvm.internal.m.f(end, "end");
        kotlin.jvm.internal.m.f(serverId, "serverId");
        kotlin.jvm.internal.m.f(state, "state");
        return kotlin.jvm.internal.m.a(end.f37340a, serverId) && !end.f37345f && !z2 && (state == xe.i.f35980a || state == xe.i.f35983d) && n(end.f37342c, false) != null;
    }
}
