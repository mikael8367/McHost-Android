package af;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import cf.a5;
import cf.n5;
import cf.nj;
import cf.pj;
import cf.sj;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import j0.i4;
import lf.x3;
import lf.z4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j2 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f632b;

    public /* synthetic */ j2(l0.t0 t0Var, int i4) {
        this.f631a = i4;
        this.f632b = t0Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    private final Object b(Object obj, Object obj2) {
        String str;
        Object objI;
        Object objI2;
        l0.t0 t0Var = this.f632b;
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            h1.f fVarM = ((Boolean) t0Var.getValue()).booleanValue() ? a5.m() : nj.i();
            if (((Boolean) t0Var.getValue()).booleanValue()) {
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI2 = context.getString(R.string.t_b87931969a);
                    } catch (Throwable th2) {
                        objI2 = n5.i(th2);
                    }
                    str = (String) (objI2 instanceof vf.h ? null : objI2);
                    if (str == null) {
                        str = "Address copied";
                    }
                } else {
                    str = "Address copied";
                }
            } else {
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI = context2.getString(R.string.t_d7c95b6f1d);
                    } catch (Throwable th3) {
                        objI = n5.i(th3);
                    }
                    str = (String) (objI instanceof vf.h ? null : objI);
                    if (str == null) {
                        str = "Copy server address";
                    }
                } else {
                    str = "Copy server address";
                }
            }
            of.f0.g(fVarM, str, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 18), of.k.f28729f, oVar, 3456, 0);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:45:0x010b  */
    private final Object c(Object obj, Object obj2) throws Throwable {
        String str;
        String str2;
        Object objI;
        Object objI2;
        l0.t0 t0Var = this.f632b;
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            x.d dVar = x.i.f35174a;
            x.f fVar = new x.f(10);
            oVar.W(-483455358);
            x0.l lVar = x0.l.f35300a;
            q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar);
            oVar.W(-1323940314);
            int i4 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(lVar);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar);
            l0.p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                l.c.r(i4, oVar, i4, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI2 = context.getString(R.string.t_228545c581);
                } catch (Throwable th2) {
                    objI2 = n5.i(th2);
                }
                if (objI2 instanceof vf.h) {
                    objI2 = null;
                }
                str = (String) objI2;
                if (str == null) {
                    str = "This will permanently delete this server and its copied server files. Saved uploads in Content stay available.";
                }
            } else {
                str = "This will permanently delete this server and its copied server files. Saved uploads in Content stay available.";
            }
            a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24016k, oVar, 384, 0, 65530);
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI = context2.getString(R.string.t_82e678b89c);
                } catch (Throwable th3) {
                    objI = n5.i(th3);
                }
                str2 = (String) (objI instanceof vf.h ? null : objI);
                if (str2 == null) {
                    str2 = "Type DELETE to confirm.";
                }
            } else {
                str2 = "Type DELETE to confirm.";
            }
            a7.b(str2, null, of.k.A, 0L, f2.s.C, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 196992, 0, 65498);
            String str3 = (String) t0Var.getValue();
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            oVar.W(5004770);
            Object objM = oVar.M();
            if (objM == l0.k.f26310a) {
                objM = new lf.g2(t0Var, 8);
                oVar.i0(objM);
            }
            oVar.s(false);
            i4.a(str3, (kg.c) objM, fillElement, false, null, lf.q.f27430z1, null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, null, oVar, 1573296, 12582912, 8257464);
            l.c.w(oVar, false, true, false, false);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    private final Object d(Object obj, Object obj2) {
        Object objI;
        l0.t0 t0Var = this.f632b;
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            String str = (String) t0Var.getValue();
            if (str == null) {
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_74f8342272);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str = (String) objI;
                    if (str == null) {
                        str = "3–16 letters, numbers or underscores";
                    }
                } else {
                    str = "3–16 letters, numbers or underscores";
                }
            }
            a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
        }
        return vf.r.f34459a;
    }

    private final Object e(Object obj, Object obj2) throws Throwable {
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(5004770);
            l0.t0 t0Var = this.f632b;
            boolean zG = oVar.g(t0Var);
            Object objM = oVar.M();
            if (zG || objM == l0.k.f26310a) {
                objM = new z4(t0Var, 13);
                oVar.i0(objM);
            }
            oVar.s(false);
            of.f0.o((kg.a) objM, null, false, null, null, null, null, lf.x.f27723k, oVar, 805306368, 510);
        }
        return vf.r.f34459a;
    }

    private final Object h(Object obj, Object obj2) throws Throwable {
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(5004770);
            Object objM = oVar.M();
            if (objM == l0.k.f26310a) {
                objM = new z4(this.f632b, 21);
                oVar.i0(objM);
            }
            oVar.s(false);
            of.f0.o((kg.a) objM, null, false, null, null, null, null, lf.x.f27734v, oVar, 805306374, 510);
        }
        return vf.r.f34459a;
    }

    private final Object i(Object obj, Object obj2) throws Throwable {
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(5004770);
            Object objM = oVar.M();
            if (objM == l0.k.f26310a) {
                objM = new ze.e0(this.f632b, 2);
                oVar.i0(objM);
            }
            oVar.s(false);
            of.f0.o((kg.a) objM, null, false, null, null, null, null, ze.c.f37271t, oVar, 805306374, 510);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:185:0x0410  */
    /* JADX WARN: Code duplicated, block: B:200:0x042f  */
    /* JADX WARN: Code duplicated, block: B:246:0x0545  */
    /* JADX WARN: Code duplicated, block: B:261:0x0564  */
    /* JADX WARN: Code duplicated, block: B:286:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:301:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:333:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:381:0x09cf  */
    /* JADX WARN: Code duplicated, block: B:423:0x0a88  */
    /* JADX WARN: Code duplicated, block: B:438:0x0aa7  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        String str;
        Object objI;
        Object objI2;
        h1.f fVarP;
        String str2;
        Object objI3;
        String str3;
        Object objI4;
        String str4;
        Object objI5;
        Object objI6;
        String str5;
        Object objI7;
        Object objI8;
        String str6;
        Object objI9;
        Object objI10;
        int i4 = 27;
        int i10 = 1;
        int i11 = 0;
        switch (this.f631a) {
            case 0:
                l0.t0 t0Var = this.f632b;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    oVar.W(5004770);
                    Object objM = oVar.M();
                    if (objM == l0.k.f26310a) {
                        objM = new i0(t0Var, 16);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    of.f0.o((kg.a) objM, null, false, null, null, null, null, c.f468v, oVar, 805306374, 510);
                }
                return vf.r.f34459a;
            case 1:
                l0.t0 t0Var2 = this.f632b;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    oVar2.W(5004770);
                    Object objM2 = oVar2.M();
                    if (objM2 == l0.k.f26310a) {
                        objM2 = new i0(t0Var2, 19);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    of.f0.o((kg.a) objM2, null, false, null, null, null, null, bf.a.f2304d, oVar2, 805306374, 510);
                }
                return vf.r.f34459a;
            case 2:
                l0.t0 t0Var3 = this.f632b;
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar3.E()) {
                    h1.f fVarK = ef.p1.s(t0Var3) ? s5.r.k() : v6.a.h();
                    if (((Boolean) t0Var3.getValue()).booleanValue()) {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI2 = context.getString(R.string.t_c89ffef089);
                            } catch (Throwable th2) {
                                objI2 = n5.i(th2);
                            }
                            str = (String) (objI2 instanceof vf.h ? null : objI2);
                            if (str == null) {
                                str = "Hide Premium benefits";
                            }
                        } else {
                            str = "Hide Premium benefits";
                        }
                    } else {
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI = context2.getString(R.string.t_cf478278e8);
                            } catch (Throwable th3) {
                                objI = n5.i(th3);
                            }
                            str = (String) (objI instanceof vf.h ? null : objI);
                            if (str == null) {
                                str = "Show Premium benefits";
                            }
                        } else {
                            str = "Show Premium benefits";
                        }
                    }
                    of.f0.g(fVarK, str, null, of.k.A, oVar3, 3072, 4);
                    break;
                } else {
                    oVar3.Q();
                }
                return vf.r.f34459a;
            case 3:
                l0.t0 t0Var4 = this.f632b;
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    oVar4.W(5004770);
                    Object objM3 = oVar4.M();
                    if (objM3 == l0.k.f26310a) {
                        objM3 = new i0(t0Var4, 29);
                        oVar4.i0(objM3);
                    }
                    oVar4.s(false);
                    j0.t1.i((kg.a) objM3, null, false, null, null, t0.f.b(oVar4, -1292125839, new j2(t0Var4, 4)), oVar4, 196614, 30);
                }
                return vf.r.f34459a;
            case 4:
                l0.t0 t0Var5 = this.f632b;
                l0.o oVar5 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar5.E()) {
                    if (((Boolean) t0Var5.getValue()).booleanValue()) {
                        fVarP = sj.f4869d;
                        if (fVarP == null) {
                            h1.e eVar = new h1.e("Filled.VisibilityOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i12 = h1.i0.f23008a;
                            d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                            h1.g gVarG = com.google.android.recaptcha.internal.a.g(12.0f, 7.0f);
                            gVarG.e(2.76f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.0f, 2.24f, 5.0f, 5.0f);
                            gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.65f, -0.13f, 1.26f, -0.36f, 1.83f);
                            gVarG.i(2.92f, 2.92f);
                            gVarG.e(1.51f, -1.26f, 2.7f, -2.89f, 3.43f, -4.75f);
                            gVarG.e(-1.73f, -4.39f, -6.0f, -7.5f, -11.0f, -7.5f);
                            gVarG.e(-1.4f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.74f, 0.25f, -3.98f, 0.7f);
                            gVarG.i(2.16f, 2.16f);
                            gVarG.d(10.74f, 7.13f, 11.35f, 7.0f, 12.0f, 7.0f);
                            gVarG.c();
                            gVarG.j(2.0f, 4.27f);
                            gVarG.i(2.28f, 2.28f);
                            gVarG.i(0.46f, 0.46f);
                            gVarG.d(3.08f, 8.3f, 1.78f, 10.02f, 1.0f, 12.0f);
                            gVarG.e(1.73f, 4.39f, 6.0f, 7.5f, 11.0f, 7.5f);
                            gVarG.e(1.55f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.03f, -0.3f, 4.38f, -0.84f);
                            gVarG.i(0.42f, 0.42f);
                            gVarG.h(19.73f, 22.0f);
                            gVarG.h(21.0f, 20.73f);
                            gVarG.h(3.27f, 3.0f);
                            gVarG.h(2.0f, 4.27f);
                            gVarG.c();
                            gVarG.j(7.53f, 9.8f);
                            gVarG.i(1.55f, 1.55f);
                            gVarG.e(-0.05f, 0.21f, -0.08f, 0.43f, -0.08f, 0.65f);
                            gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
                            gVarG.e(0.22f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.44f, -0.03f, 0.65f, -0.08f);
                            gVarG.i(1.55f, 1.55f);
                            gVarG.e(-0.67f, 0.33f, -1.41f, 0.53f, -2.2f, 0.53f);
                            gVarG.e(-2.76f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -5.0f, -2.24f, -5.0f, -5.0f);
                            gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.79f, 0.2f, -1.53f, 0.53f, -2.2f);
                            gVarG.c();
                            gVarG.j(11.84f, 9.02f);
                            gVarG.i(3.15f, 3.15f);
                            gVarG.i(0.02f, -0.16f);
                            gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
                            gVarG.i(-0.17f, 0.01f);
                            gVarG.c();
                            h1.e.a(eVar, gVarG.f22978a, o0Var);
                            fVarP = eVar.b();
                            sj.f4869d = fVarP;
                        }
                    } else {
                        fVarP = pj.p();
                    }
                    h1.f fVar = fVarP;
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI3 = context3.getString(R.string.si_show_password);
                        } catch (Throwable th4) {
                            objI3 = n5.i(th4);
                        }
                        str2 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str2 == null) {
                            str2 = "Show password";
                        }
                    } else {
                        str2 = "Show password";
                    }
                    of.f0.g(fVar, str2, null, of.k.f28743u, oVar5, 3072, 4);
                    break;
                } else {
                    oVar5.Q();
                }
                return vf.r.f34459a;
            case 5:
                l0.t0 t0Var6 = this.f632b;
                l0.o oVar6 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar6.E()) {
                    oVar6.Q();
                } else {
                    oVar6.W(5004770);
                    Object objM4 = oVar6.M();
                    if (objM4 == l0.k.f26310a) {
                        objM4 = new i0(t0Var6, 27);
                        oVar6.i0(objM4);
                    }
                    oVar6.s(false);
                    of.f0.o((kg.a) objM4, null, false, null, null, null, null, gf.c3.f22356p, oVar6, 805306374, 510);
                }
                return vf.r.f34459a;
            case 6:
                l0.t0 t0Var7 = this.f632b;
                l0.o oVar7 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar7.E()) {
                    x.d dVar = x.i.f35174a;
                    x.f fVar2 = new x.f(8);
                    oVar7.W(-483455358);
                    x0.l lVar = x0.l.f35300a;
                    q1.h0 h0VarA = x.s.a(fVar2, x0.b.H, oVar7);
                    oVar7.W(-1323940314);
                    int i13 = oVar7.P;
                    l0.e1 e1VarO = oVar7.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(lVar);
                    oVar7.Z();
                    if (oVar7.O) {
                        oVar7.n(iVar);
                    } else {
                        oVar7.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar7);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar7);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar7.O || !kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(i13))) {
                        l.c.r(i13, oVar7, i13, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar7), oVar7, 2058660585);
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI4 = context4.getString(R.string.si_set_password_hint);
                        } catch (Throwable th5) {
                            objI4 = n5.i(th5);
                        }
                        str3 = (String) (objI4 instanceof vf.h ? null : objI4);
                        if (str3 == null) {
                            str3 = "Then you can also sign in with your e-mail and this password, for example on a phone without Google.";
                        }
                    } else {
                        str3 = "Then you can also sign in with your e-mail and this password, for example on a phone without Google.";
                    }
                    a7.b(str3, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar7.l(d7.f24060a)).f24016k, oVar7, 384, 0, 65530);
                    String str7 = (String) t0Var7.getValue();
                    g2.p pVar = new g2.p();
                    d0.b1 b1Var = new d0.b1(7, 27);
                    x0.o oVarA = t1.f0.A(androidx.compose.foundation.layout.c.f1153a, "si_new_password");
                    oVar7.W(5004770);
                    Object objM5 = oVar7.M();
                    if (objM5 == l0.k.f26310a) {
                        objM5 = new z(t0Var7, 13);
                        oVar7.i0(objM5);
                    }
                    oVar7.s(false);
                    i4.a(str7, (kg.c) objM5, oVarA, false, null, gf.c3.f22358r, null, null, null, null, gf.c3.f22359s, false, pVar, b1Var, null, true, 0, 0, null, null, null, oVar7, 1573296, 12779904, 8204216);
                    l.c.w(oVar7, false, true, false, false);
                    break;
                } else {
                    oVar7.Q();
                }
                return vf.r.f34459a;
            case 7:
                l0.t0 t0Var8 = this.f632b;
                l0.o oVar8 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar8.E()) {
                    if (((Boolean) t0Var8.getValue()).booleanValue()) {
                        Context context5 = qf.c.f30553c;
                        if (context5 != null) {
                            try {
                                objI6 = context5.getString(R.string.t_71c8a4a23b);
                            } catch (Throwable th6) {
                                objI6 = n5.i(th6);
                            }
                            str4 = (String) (objI6 instanceof vf.h ? null : objI6);
                            if (str4 == null) {
                                str4 = "What went wrong?";
                            }
                        } else {
                            str4 = "What went wrong?";
                        }
                    } else {
                        Context context6 = qf.c.f30553c;
                        if (context6 != null) {
                            try {
                                objI5 = context6.getString(R.string.t_0db485c843);
                            } catch (Throwable th7) {
                                objI5 = n5.i(th7);
                            }
                            str4 = (String) (objI5 instanceof vf.h ? null : objI5);
                            if (str4 == null) {
                                str4 = "What would you improve?";
                            }
                        } else {
                            str4 = "What would you improve?";
                        }
                    }
                    a7.b(str4, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar8, 0, 0, 131070);
                    break;
                } else {
                    oVar8.Q();
                }
                return vf.r.f34459a;
            case 8:
                l0.t0 t0Var9 = this.f632b;
                l0.o oVar9 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar9.E()) {
                    if (((Boolean) t0Var9.getValue()).booleanValue()) {
                        Context context7 = qf.c.f30553c;
                        if (context7 != null) {
                            try {
                                objI8 = context7.getString(R.string.t_ae1ffdd51b);
                            } catch (Throwable th8) {
                                objI8 = n5.i(th8);
                            }
                            str5 = (String) (objI8 instanceof vf.h ? null : objI8);
                            if (str5 == null) {
                                str5 = "What happened, what you expected, and how to reproduce it.";
                            }
                        } else {
                            str5 = "What happened, what you expected, and how to reproduce it.";
                        }
                    } else {
                        Context context8 = qf.c.f30553c;
                        if (context8 != null) {
                            try {
                                objI7 = context8.getString(R.string.t_3308eb7105);
                            } catch (Throwable th9) {
                                objI7 = n5.i(th9);
                            }
                            str5 = (String) (objI7 instanceof vf.h ? null : objI7);
                            if (str5 == null) {
                                str5 = "Describe your idea and how it would help you.";
                            }
                        } else {
                            str5 = "Describe your idea and how it would help you.";
                        }
                    }
                    a7.b(str5, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar9, 0, 0, 131070);
                    break;
                } else {
                    oVar9.Q();
                }
                return vf.r.f34459a;
            case 9:
                l0.t0 t0Var10 = this.f632b;
                l0.o oVar10 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar10.E()) {
                    oVar10.Q();
                } else {
                    a7.b(((String) t0Var10.getValue()).length() + " / 6000", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar10, 0, 0, 131070);
                }
                return vf.r.f34459a;
            case 10:
                l0.t0 t0Var11 = this.f632b;
                l0.o oVar11 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar11.E()) {
                    oVar11.Q();
                } else {
                    oVar11.W(5004770);
                    Object objM6 = oVar11.M();
                    if (objM6 == l0.k.f26310a) {
                        objM6 = new gf.v2(t0Var11, 20);
                        oVar11.i0(objM6);
                    }
                    oVar11.s(false);
                    of.f0.o((kg.a) objM6, null, false, null, null, null, null, kf.i0.f25974c, oVar11, 805306374, 510);
                }
                return vf.r.f34459a;
            case 11:
                l0.t0 t0Var12 = this.f632b;
                l0.o oVar12 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar12.E()) {
                    if (kotlin.jvm.internal.m.a((String) t0Var12.getValue(), "switch")) {
                        Context context9 = qf.c.f30553c;
                        if (context9 != null) {
                            try {
                                objI10 = context9.getString(R.string.t_a14d62e070);
                            } catch (Throwable th10) {
                                objI10 = n5.i(th10);
                            }
                            str6 = (String) (objI10 instanceof vf.h ? null : objI10);
                            if (str6 == null) {
                                str6 = "Switch account?";
                            }
                        } else {
                            str6 = "Switch account?";
                        }
                    } else {
                        Context context10 = qf.c.f30553c;
                        if (context10 != null) {
                            try {
                                objI9 = context10.getString(R.string.t_b115557aa9);
                            } catch (Throwable th11) {
                                objI9 = n5.i(th11);
                            }
                            str6 = (String) (objI9 instanceof vf.h ? null : objI9);
                            if (str6 == null) {
                                str6 = "Sign out?";
                            }
                        } else {
                            str6 = "Sign out?";
                        }
                    }
                    a7.b(str6, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar12, 0, 0, 131070);
                    break;
                } else {
                    oVar12.Q();
                }
                return vf.r.f34459a;
            case 12:
                l0.t0 t0Var13 = this.f632b;
                l0.o oVar13 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar13.E()) {
                    oVar13.Q();
                } else {
                    oVar13.W(5004770);
                    Object objM7 = oVar13.M();
                    if (objM7 == l0.k.f26310a) {
                        objM7 = new gf.v2(t0Var13, 28);
                        oVar13.i0(objM7);
                    }
                    oVar13.s(false);
                    of.f0.o((kg.a) objM7, null, false, null, null, null, null, kf.i0.A, oVar13, 805306374, 510);
                }
                return vf.r.f34459a;
            case 13:
                l0.t0 t0Var14 = this.f632b;
                l0.o oVar14 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar14.E()) {
                    oVar14.Q();
                } else {
                    oVar14.W(5004770);
                    boolean zG = oVar14.g(t0Var14);
                    Object objM8 = oVar14.M();
                    if (zG || objM8 == l0.k.f26310a) {
                        objM8 = new lf.c(t0Var14, i11);
                        oVar14.i0(objM8);
                    }
                    oVar14.s(false);
                    of.f0.o((kg.a) objM8, null, false, null, null, null, null, lf.q.f27348b, oVar14, 805306368, 510);
                }
                return vf.r.f34459a;
            case 14:
                l0.t0 t0Var15 = this.f632b;
                l0.o oVar15 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar15.E()) {
                    oVar15.Q();
                } else {
                    oVar15.W(5004770);
                    Object objM9 = oVar15.M();
                    if (objM9 == l0.k.f26310a) {
                        objM9 = new lf.c(t0Var15, i10);
                        oVar15.i0(objM9);
                    }
                    oVar15.s(false);
                    of.f0.o((kg.a) objM9, null, false, null, null, null, null, lf.q.f27360e, oVar15, 805306374, 510);
                }
                return vf.r.f34459a;
            case 15:
                l0.t0 t0Var16 = this.f632b;
                l0.o oVar16 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar16.E()) {
                    oVar16.Q();
                } else {
                    oVar16.W(5004770);
                    Object objM10 = oVar16.M();
                    if (objM10 == l0.k.f26310a) {
                        objM10 = new lf.c(t0Var16, 5);
                        oVar16.i0(objM10);
                    }
                    oVar16.s(false);
                    of.f0.o((kg.a) objM10, null, false, null, null, null, null, lf.q.f27422x, oVar16, 805306374, 510);
                }
                return vf.r.f34459a;
            case 16:
                l0.t0 t0Var17 = this.f632b;
                l0.o oVar17 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar17.E()) {
                    oVar17.Q();
                } else {
                    oVar17.W(5004770);
                    boolean zG2 = oVar17.g(t0Var17);
                    Object objM11 = oVar17.M();
                    if (zG2 || objM11 == l0.k.f26310a) {
                        objM11 = new lf.c(t0Var17, 11);
                        oVar17.i0(objM11);
                    }
                    oVar17.s(false);
                    of.f0.o((kg.a) objM11, null, false, null, null, null, null, lf.q.f27394n0, oVar17, 805306368, 510);
                }
                return vf.r.f34459a;
            case 17:
                l0.t0 t0Var18 = this.f632b;
                l0.o oVar18 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar18.E()) {
                    oVar18.Q();
                } else {
                    oVar18.W(5004770);
                    Object objM12 = oVar18.M();
                    if (objM12 == l0.k.f26310a) {
                        objM12 = new lf.c(t0Var18, 26);
                        oVar18.i0(objM12);
                    }
                    oVar18.s(false);
                    of.f0.o((kg.a) objM12, null, false, null, null, null, null, lf.q.N0, oVar18, 805306374, 510);
                }
                return vf.r.f34459a;
            case 18:
                l0.t0 t0Var19 = this.f632b;
                l0.o oVar19 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar19.E()) {
                    oVar19.Q();
                } else {
                    oVar19.W(5004770);
                    Object objM13 = oVar19.M();
                    if (objM13 == l0.k.f26310a) {
                        objM13 = new lf.c(t0Var19, 25);
                        oVar19.i0(objM13);
                    }
                    oVar19.s(false);
                    of.f0.o((kg.a) objM13, null, false, null, null, null, null, lf.q.f27417v0, oVar19, 805306374, 510);
                }
                return vf.r.f34459a;
            case 19:
                l0.t0 t0Var20 = this.f632b;
                l0.o oVar20 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar20.E()) {
                    oVar20.Q();
                } else {
                    oVar20.W(5004770);
                    Object objM14 = oVar20.M();
                    if (objM14 == l0.k.f26310a) {
                        objM14 = new lf.c(t0Var20, i4);
                        oVar20.i0(objM14);
                    }
                    oVar20.s(false);
                    of.f0.o((kg.a) objM14, null, false, null, null, null, null, lf.q.K0, oVar20, 805306374, 510);
                }
                return vf.r.f34459a;
            case 20:
                l0.t0 t0Var21 = this.f632b;
                l0.o oVar21 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar21.E()) {
                    oVar21.Q();
                } else {
                    oVar21.W(5004770);
                    Object objM15 = oVar21.M();
                    if (objM15 == l0.k.f26310a) {
                        objM15 = new x3(t0Var21, 1);
                        oVar21.i0(objM15);
                    }
                    oVar21.s(false);
                    of.f0.o((kg.a) objM15, null, false, null, null, null, null, lf.q.f27383k1, oVar21, 805306374, 510);
                }
                return vf.r.f34459a;
            case 21:
                l0.t0 t0Var22 = this.f632b;
                l0.o oVar22 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar22.E()) {
                    oVar22.Q();
                } else {
                    oVar22.W(5004770);
                    Object objM16 = oVar22.M();
                    if (objM16 == l0.k.f26310a) {
                        objM16 = new x3(t0Var22, 9);
                        oVar22.i0(objM16);
                    }
                    oVar22.s(false);
                    of.f0.o((kg.a) objM16, null, false, null, null, null, null, lf.q.f27410s1, oVar22, 805306374, 510);
                }
                return vf.r.f34459a;
            case 22:
                l0.t0 t0Var23 = this.f632b;
                l0.o oVar23 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar23.E()) {
                    oVar23.Q();
                } else {
                    oVar23.W(5004770);
                    Object objM17 = oVar23.M();
                    if (objM17 == l0.k.f26310a) {
                        objM17 = new x3(t0Var23, 12);
                        oVar23.i0(objM17);
                    }
                    oVar23.s(false);
                    of.f0.o((kg.a) objM17, null, false, null, null, null, null, lf.q.X1, oVar23, 805306374, 510);
                }
                return vf.r.f34459a;
            case 23:
                return b(obj, obj2);
            case 24:
                return c(obj, obj2);
            case 25:
                return d(obj, obj2);
            case 26:
                return e(obj, obj2);
            case 27:
                return h(obj, obj2);
            case 28:
                return i(obj, obj2);
            default:
                l0.t0 t0Var24 = this.f632b;
                l0.o oVar24 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar24.E()) {
                    oVar24.Q();
                } else {
                    oVar24.W(5004770);
                    Object objM18 = oVar24.M();
                    if (objM18 == l0.k.f26310a) {
                        objM18 = new ze.e0(t0Var24, 1);
                        oVar24.i0(objM18);
                    }
                    oVar24.s(false);
                    of.f0.o((kg.a) objM18, null, false, null, null, null, null, ze.c.f37275x, oVar24, 805306374, 510);
                }
                return vf.r.f34459a;
        }
    }
}
