package hf;

import af.e3;
import af.t2;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.v;
import bf.q;
import bf.r2;
import cf.j5;
import cf.n5;
import com.fatfrog.mchost.R;
import com.google.firebase.auth.FirebaseAuth;
import df.n1;
import gf.m1;
import gf.v2;
import j0.t1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import l0.e1;
import l0.i1;
import l0.o;
import l0.o0;
import l0.p;
import l0.r1;
import l0.t0;
import org.json.JSONObject;
import q1.h0;
import q1.v0;
import q2.y;
import qf.a3;
import qf.b3;
import qf.w4;
import t1.c1;
import t1.l2;
import t1.m2;
import t1.n0;
import t1.y0;
import vf.r;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0.a f23375a = new t0.a(-1538951182, new gf.c(5), false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t0.a f23376b = new t0.a(-194439531, new gf.b(9), false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t0.a f23377c = new t0.a(-404525518, new gf.c(6), false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t0.a f23378d = new t0.a(184908354, new gf.c(7), false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t0.a f23379e = new t0.a(-581346562, new gf.c(8), false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t0.a f23380f = new t0.a(815182261, new gf.c(9), false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t0.a f23381g = new t0.a(497021505, new gf.c(10), false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t0.a f23382h = new t0.a(735813516, new gf.b(10), false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final t0.a f23383i = new t0.a(1898341628, new gf.b(11), false);
    public static final t0.a j = new t0.a(229673225, new gf.b(7), false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final t0.a f23384k = new t0.a(58159173, new gf.b(8), false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final t0.a f23385l = new t0.a(2047610008, new gf.c(11), false);

    public static final void a(int i4, o oVar, boolean z2) {
        oVar.X(684609788);
        int i10 = (oVar.h(z2) ? 4 : 2) | i4;
        if ((i10 & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(1849434622);
            Object objM = oVar.M();
            Object obj = l0.k.f26310a;
            if (objM == obj) {
                objM = FirebaseAuth.getInstance();
                oVar.i0(objM);
            }
            FirebaseAuth firebaseAuth = (FirebaseAuth) objM;
            oVar.s(false);
            kotlin.jvm.internal.m.c(firebaseAuth);
            oVar.W(1849434622);
            Object objM2 = oVar.M();
            if (objM2 == obj) {
                objM2 = p.M(firebaseAuth.f18329f, o0.f26392e);
                oVar.i0(objM2);
            }
            t0 t0Var = (t0) objM2;
            oVar.s(false);
            oVar.W(-1633490746);
            boolean zI = oVar.i(firebaseAuth);
            Object objM3 = oVar.M();
            if (zI || objM3 == obj) {
                objM3 = new t2(14, firebaseAuth, t0Var);
                oVar.i0(objM3);
            }
            oVar.s(false);
            p.e(firebaseAuth, (kg.c) objM3, oVar);
            ab.d dVar = (ab.d) t0Var.getValue();
            oVar.U(780025204, dVar != null ? dVar.f333b.f387a : null);
            ab.d dVar2 = (ab.d) t0Var.getValue();
            b(dVar2 != null ? dVar2.f333b.f392f : null, z2, oVar, (i10 << 3) & 112);
            oVar.s(false);
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new e3(i4, z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:83:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f6  */
    public static final void b(final String str, final boolean z2, o oVar, final int i4) throws Throwable {
        int i10;
        t0 t0Var;
        Object obj;
        String string;
        i1 i1VarW;
        kg.e eVar;
        Object objI;
        String str2;
        oVar.X(-559843155);
        if ((i4 & 6) == 0) {
            i10 = (oVar.g(str) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar.h(z2) ? 32 : 16;
        }
        if ((i10 & 19) != 18 || !oVar.E()) {
            Object[] objArr = new Object[0];
            oVar.W(1849434622);
            Object objM = oVar.M();
            Object obj2 = l0.k.f26310a;
            if (objM == obj2) {
                objM = new com.unity3d.services.core.di.k(18);
                oVar.i0(objM);
            }
            oVar.s(false);
            t0 t0Var2 = (t0) we.c.k(objArr, null, (kg.a) objM, oVar, 6);
            Object[] objArr2 = new Object[0];
            oVar.W(1849434622);
            Object objM2 = oVar.M();
            if (objM2 == obj2) {
                objM2 = new com.unity3d.services.core.di.k(19);
                oVar.i0(objM2);
            }
            oVar.s(false);
            t0 t0Var3 = (t0) we.c.k(objArr2, null, (kg.a) objM2, oVar, 6);
            Object[] objArr3 = new Object[0];
            oVar.W(1849434622);
            Object objM3 = oVar.M();
            if (objM3 == obj2) {
                objM3 = new com.unity3d.services.core.di.k(20);
                oVar.i0(objM3);
            }
            oVar.s(false);
            t0 t0Var4 = (t0) we.c.k(objArr3, null, (kg.a) objM3, oVar, 6);
            Object[] objArr4 = new Object[0];
            oVar.W(1849434622);
            Object objM4 = oVar.M();
            if (objM4 == obj2) {
                objM4 = new com.unity3d.services.core.di.k(21);
                oVar.i0(objM4);
            }
            oVar.s(false);
            t0 t0Var5 = (t0) we.c.k(objArr4, null, (kg.a) objM4, oVar, 6);
            Object[] objArr5 = new Object[0];
            oVar.W(1849434622);
            Object objM5 = oVar.M();
            if (objM5 == obj2) {
                objM5 = new com.unity3d.services.core.di.k(22);
                oVar.i0(objM5);
            }
            oVar.s(false);
            t0 t0Var6 = (t0) we.c.k(objArr5, null, (kg.a) objM5, oVar, 6);
            Object[] objArr6 = new Object[0];
            oVar.W(1849434622);
            Object objM6 = oVar.M();
            if (objM6 == obj2) {
                objM6 = new com.unity3d.services.core.di.k(23);
                oVar.i0(objM6);
            }
            oVar.s(false);
            t0 t0Var7 = (t0) we.c.k(objArr6, null, (kg.a) objM6, oVar, 6);
            Context context = (Context) oVar.l(n0.f32617b);
            oVar.W(226394727);
            b5.l lVar = ze.c.q(oVar).f37482n;
            oVar.s(false);
            Iterator it = ((List) p.x(lVar, t.f35060a, null, oVar, 2).getValue()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    t0Var = t0Var6;
                    obj = null;
                    break;
                }
                Object next = it.next();
                ze.l lVar2 = (ze.l) next;
                t0Var = t0Var6;
                if (lVar2.f37350d > System.currentTimeMillis() - 86400000) {
                    String category = lVar2.f37352f;
                    kotlin.jvm.internal.m.f(category, "category");
                    if (!ze.n0.f37397d.contains(category) && !category.equals("USER_REPORTED_FUNCTIONAL_FAILURE") && !category.equals("UNCLEAN_EXIT") && !sg.k.e0("", "\"phase\":\"INSTALL\"", false)) {
                        obj = next;
                        break;
                    }
                }
                t0Var6 = t0Var;
            }
            ze.l lVar3 = (ze.l) obj;
            if (lVar3 != null) {
                String str3 = lVar3.f37352f;
                try {
                    objI = new JSONObject(lVar3.f37353g).optString("software");
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                String str4 = (String) objI;
                if (str3 == null) {
                    string = null;
                } else {
                    if (!x8.b.f("[A-Z0-9_]{3,48}", "compile(...)", str3)) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        StringBuilder sb2 = new StringBuilder("Last server problem: ");
                        sb2.append(str3);
                        if (str4 == null) {
                            str2 = "";
                        } else {
                            String str5 = !sg.k.s0(str4) ? str4 : null;
                            if (str5 != null) {
                                str2 = " (" + sg.k.T0(40, str5) + ')';
                                if (str2 == null) {
                                    str2 = "";
                                }
                            } else {
                                str2 = "";
                            }
                        }
                        sb2.append(str2);
                        string = sb2.toString();
                    } else {
                        string = null;
                    }
                }
                if (string == null) {
                    string = "";
                }
            } else {
                string = null;
            }
            String str6 = string == null ? "" : string;
            y0 y0Var = (y0) oVar.l(c1.f32533d);
            oVar.W(5004770);
            boolean zG = oVar.g(t0Var2);
            Object objM7 = oVar.M();
            if (zG || objM7 == obj2) {
                objM7 = new v2(t0Var2, 7);
                oVar.i0(objM7);
            }
            oVar.s(false);
            c((kg.a) objM7, oVar, 48);
            if (((Boolean) t0Var2.getValue()).booleanValue()) {
                oVar.W(5004770);
                boolean zG2 = oVar.g(t0Var2);
                Object objM8 = oVar.M();
                if (zG2 || objM8 == obj2) {
                    objM8 = new v2(t0Var2, 3);
                    oVar.i0(objM8);
                }
                oVar.s(false);
                j5.a((kg.a) objM8, new q2.p(7), t0.f.b(oVar, -1559739466, new c(str, t0Var5, str6, t0Var3, t0Var4, z2, context, t0Var, t0Var7, t0Var2, y0Var, 0)), oVar, 432);
            } else {
                i1VarW = oVar.w();
                if (i1VarW == null) {
                    return;
                }
                final int i11 = 0;
                eVar = new kg.e() { // from class: hf.b
                    @Override // kg.e
                    public final Object invoke(Object obj3, Object obj4) throws Throwable {
                        int i12 = i11;
                        o oVar2 = (o) obj3;
                        ((Integer) obj4).getClass();
                        switch (i12) {
                            case 0:
                                a.b(str, z2, oVar2, p.X(i4 | 1));
                                break;
                            default:
                                a.b(str, z2, oVar2, p.X(i4 | 1));
                                break;
                        }
                        return r.f34459a;
                    }
                };
            }
            i1VarW.f26296d = eVar;
        }
        oVar.Q();
        i1VarW = oVar.w();
        if (i1VarW != null) {
            final int i12 = 1;
            eVar = new kg.e() { // from class: hf.b
                @Override // kg.e
                public final Object invoke(Object obj3, Object obj4) throws Throwable {
                    int i13 = i12;
                    o oVar2 = (o) obj3;
                    ((Integer) obj4).getClass();
                    switch (i13) {
                        case 0:
                            a.b(str, z2, oVar2, p.X(i4 | 1));
                            break;
                        default:
                            a.b(str, z2, oVar2, p.X(i4 | 1));
                            break;
                    }
                    return r.f34459a;
                }
            };
            i1VarW.f26296d = eVar;
        }
    }

    public static final void c(kg.a onOpen, o oVar, int i4) {
        kotlin.jvm.internal.m.f(onOpen, "onOpen");
        oVar.X(317913857);
        int i10 = (oVar.i(onOpen) ? 4 : 2) | i4;
        if ((i10 & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = (Context) oVar.l(n0.f32617b);
            oVar.W(1849434622);
            Object objM = oVar.M();
            Object obj = l0.k.f26310a;
            if (objM == obj) {
                objM = context.getSharedPreferences("feedback_reminder", 0);
                oVar.i0(objM);
            }
            SharedPreferences sharedPreferences = (SharedPreferences) objM;
            oVar.s(false);
            Object lifecycle = ((v) oVar.l(n0.f32619d)).getLifecycle();
            oVar.W(1849434622);
            Object objM2 = oVar.M();
            if (objM2 == obj) {
                objM2 = p.M(Boolean.FALSE, o0.f26392e);
                oVar.i0(objM2);
            }
            t0 t0Var = (t0) objM2;
            oVar.s(false);
            oVar.W(-1746271574);
            boolean zI = oVar.i(lifecycle) | oVar.i(sharedPreferences);
            Object objM3 = oVar.M();
            if (zI || objM3 == obj) {
                Object m1Var = new m1(lifecycle, sharedPreferences, t0Var, null, 6);
                oVar.i0(m1Var);
                objM3 = m1Var;
            }
            oVar.s(false);
            p.h(lifecycle, (kg.e) objM3, oVar);
            oVar.W(733328855);
            h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar);
            oVar.W(-1323940314);
            int i11 = oVar.P;
            e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            kg.a aVar = s1.j.f31843b;
            x0.l lVar = x0.l.f35300a;
            t0.a aVarH = v0.h(lVar);
            oVar.Z();
            if (oVar.O) {
                oVar.n(aVar);
            } else {
                oVar.l0();
            }
            p.V(h0VarC, s1.j.f31847f, oVar);
            p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar, i11, hVar);
            }
            l.c.s(0, aVarH, new r1(oVar), oVar, 2058660585);
            oVar.W(-1746271574);
            boolean zI2 = ((i10 & 14) == 4) | oVar.i(sharedPreferences);
            Object objM4 = oVar.M();
            if (zI2 || objM4 == obj) {
                objM4 = new g(onOpen, sharedPreferences, t0Var, 0);
                oVar.i0(objM4);
            }
            oVar.s(false);
            f23376b.invoke((kg.a) objM4, oVar, 48);
            boolean zBooleanValue = ((Boolean) t0Var.getValue()).booleanValue();
            y yVar = new y(62, false);
            x0.o oVarP = androidx.compose.foundation.layout.c.p(lVar, 280);
            oVar.W(-1633490746);
            boolean zI3 = oVar.i(sharedPreferences);
            Object objM5 = oVar.M();
            if (zI3 || objM5 == obj) {
                objM5 = new h(sharedPreferences, t0Var, 0);
                oVar.i0(objM5);
            }
            oVar.s(false);
            t1.d(zBooleanValue, (kg.a) objM5, oVarP, 0L, null, yVar, t0.f.b(oVar, 693129832, new r2(4, (Object) sharedPreferences, (Object) onOpen, (Object) t0Var)), oVar, 1769856, 24);
            l.c.w(oVar, false, true, false, false);
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.y0(onOpen, i4, 13);
        }
    }

    public static final void d(SharedPreferences sharedPreferences, t0 t0Var) {
        e(t0Var, false);
        sharedPreferences.edit().putLong("lastShown", System.currentTimeMillis()).apply();
    }

    public static final void e(t0 t0Var, boolean z2) {
        t0Var.setValue(Boolean.valueOf(z2));
    }

    public static final void f(xe.i serverState, boolean z2, boolean z8, kg.a aVar, o oVar, int i4) {
        kotlin.jvm.internal.m.f(serverState, "serverState");
        oVar.X(-581828442);
        int i10 = i4 | (oVar.e(serverState.ordinal()) ? 4 : 2) | (oVar.h(z2) ? 32 : 16) | (oVar.h(z8) ? 256 : 128) | (oVar.i(aVar) ? 2048 : 1024);
        if ((i10 & 1171) == 1170 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = (Context) oVar.l(n0.f32617b);
            v vVar = (v) oVar.l(n0.f32619d);
            t0 t0VarY = p.y(b3.f30541b, oVar);
            t0 t0VarY2 = p.y(w4.f31100c, oVar);
            Boolean bool = (Boolean) ((m2) ((l2) oVar.l(c1.f32545q))).f32612a.getValue();
            boolean zBooleanValue = bool.booleanValue();
            t0 t0VarR = p.R(aVar, oVar);
            Integer numValueOf = Integer.valueOf(((Number) t0VarY2.getValue()).intValue());
            oVar.W(-1633490746);
            boolean zI = oVar.i(context) | oVar.g(t0VarR);
            Object objM = oVar.M();
            Object obj = l0.k.f26310a;
            if (zI || objM == obj) {
                objM = new j(context, t0VarR, null, 0);
                oVar.i0(objM);
            }
            oVar.s(false);
            p.h(numValueOf, (kg.e) objM, oVar);
            Object[] objArr = {vVar, serverState, Boolean.valueOf(z2), Boolean.valueOf(z8), (a3) t0VarY.getValue(), bool, Integer.valueOf(((Number) t0VarY2.getValue()).intValue())};
            oVar.W(-1224400529);
            boolean zG = ((i10 & 14) == 4) | ((i10 & 112) == 32) | oVar.g(t0VarY) | oVar.h(zBooleanValue) | oVar.i(vVar) | oVar.i(context) | ((i10 & 896) == 256);
            Object objM2 = oVar.M();
            if (zG || objM2 == obj) {
                Object kVar = new k(serverState, z2, zBooleanValue, vVar, t0VarY, context, z8, null);
                oVar.i0(kVar);
                objM2 = kVar;
            }
            oVar.s(false);
            p.i(objArr, (kg.e) objM2, oVar);
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new q(serverState, z2, z8, aVar, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0091  */
    public static String g(String str, String details, int i4, List facts, boolean z2) {
        String str2;
        Object objI;
        kotlin.jvm.internal.m.f(details, "details");
        kotlin.jvm.internal.m.f(facts, "facts");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(sg.k.X0(qf.c.b(new Object[]{str, "1.2.110", Integer.valueOf(i4)}, R.string.t_d1af3a0051, "Account email: %1$s\nMcHost version: %2$s\nAndroid API: %3$s\n\n")).toString());
        sb2.append('\n');
        ArrayList arrayList = new ArrayList();
        for (Object obj : facts) {
            if (!sg.k.s0((String) obj)) {
                arrayList.add(obj);
            }
        }
        sb2.append(wf.m.s0(arrayList, "", null, null, new n1(21), 30));
        sb2.append('\n');
        sb2.append(sg.k.V0(details).toString());
        if (z2) {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.t_81dc217c16);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str2 = (String) objI;
                if (str2 == null) {
                    str2 = "\n\nReward request: one month of Premium, subject to McHost owner approval.";
                }
            } else {
                str2 = "\n\nReward request: one month of Premium, subject to McHost owner approval.";
            }
        } else {
            str2 = "";
        }
        sb2.append(str2);
        return sb2.toString();
    }

    public static boolean h(long j10, long j11, l lVar, long j12) {
        int i4;
        if (j11 <= 0) {
            return false;
        }
        long j13 = j10 - j11;
        if (0 > j13 || j13 >= 86400001 || (i4 = lVar.f23423a) >= 3) {
            return false;
        }
        if (i4 <= 0 || j10 - lVar.f23424b >= 2592000000L) {
            return j12 <= 0 || j10 - j12 >= 86400000;
        }
        return false;
    }

    public static String i(String title, boolean z2, boolean z8) {
        kotlin.jvm.internal.m.f(title, "title");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z8 ? "[PREMIUM] " : "");
        sb2.append("McHost ");
        sb2.append(z2 ? "bug report" : "feature suggestion");
        sb2.append(": ");
        sb2.append(sg.k.T0(120, sg.k.V0(sg.r.U(sg.r.U(title, '\r', ' '), '\n', ' ')).toString()));
        return sb2.toString();
    }
}
