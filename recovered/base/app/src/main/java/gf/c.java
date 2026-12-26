package gf;

import android.content.Context;
import cf.j5;
import cf.n5;
import cf.pc;
import cf.rc;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22330a;

    public /* synthetic */ c(int i4) {
        this.f22330a = i4;
    }

    private final Object b(Object obj, Object obj2) {
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            of.f0.g(v6.a.k(), null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 32), of.k.f28729f, oVar, 3504, 0);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    private final Object c(Object obj, Object obj2) {
        String str;
        Object objI;
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.eula_settings_title);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Minecraft EULA";
                }
            } else {
                str = "Minecraft EULA";
            }
            a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    private final Object d(Object obj, Object obj2) {
        String str;
        Object objI;
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.bc_title);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Bedrock connection";
                }
            } else {
                str = "Bedrock connection";
            }
            a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    private final Object e(Object obj, Object obj2) {
        String str;
        Object objI;
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.bc_confirm);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "The server has to restart for this change. Players are disconnected for a moment.";
                }
            } else {
                str = "The server has to restart for this change. Players are disconnected for a moment.";
            }
            a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x019d  */
    /* JADX WARN: Code duplicated, block: B:136:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:161:0x0259  */
    /* JADX WARN: Code duplicated, block: B:186:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:220:0x0347  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:294:0x0580  */
    /* JADX WARN: Code duplicated, block: B:310:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:335:0x063c  */
    /* JADX WARN: Code duplicated, block: B:360:0x069a  */
    /* JADX WARN: Code duplicated, block: B:385:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:439:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:468:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:511:0x0a8d  */
    /* JADX WARN: Code duplicated, block: B:545:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:86:0x013f  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        String str;
        Object objI;
        String str2;
        Object objI2;
        String str3;
        Object objI3;
        String str4;
        Object objI4;
        String str5;
        Object objI5;
        String str6;
        Object objI6;
        String str7;
        Object objI7;
        String str8;
        String str9;
        Object objI8;
        Object objI9;
        String str10;
        Object objI10;
        String str11;
        Object objI11;
        String str12;
        Object objI12;
        String str13;
        Object objI13;
        String str14;
        Object objI14;
        String str15;
        Object objI15;
        String str16;
        Object objI16;
        String str17;
        Object objI17;
        switch (this.f22330a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar.E()) {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.si_email);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        str = (String) (objI instanceof vf.h ? null : objI);
                        if (str == null) {
                            str = "E-mail";
                        }
                    } else {
                        str = "E-mail";
                    }
                    a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                    break;
                } else {
                    oVar.Q();
                }
                return vf.r.f34459a;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    a7.b(qf.c.b(new Object[]{8}, R.string.si_password_hint, "At least %1$d characters."), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                }
                return vf.r.f34459a;
            case 2:
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar3.E()) {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI2 = context2.getString(R.string.si_password);
                        } catch (Throwable th3) {
                            objI2 = n5.i(th3);
                        }
                        str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str2 == null) {
                            str2 = "Password";
                        }
                    } else {
                        str2 = "Password";
                    }
                    a7.b(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 0, 0, 131070);
                    break;
                } else {
                    oVar3.Q();
                }
                return vf.r.f34459a;
            case 3:
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    of.f0.g(j5.r(), null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 32), of.k.A, oVar4, 3504, 0);
                }
                return vf.r.f34459a;
            case 4:
                l0.o oVar5 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    of.f0.g(j5.r(), null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 32), of.k.A, oVar5, 3504, 0);
                }
                return vf.r.f34459a;
            case 5:
                l0.o oVar6 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar6.E()) {
                    h1.f fVarB = a.a.f3c;
                    if (fVarB == null) {
                        h1.e eVar = new h1.e("Filled.MailOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i4 = h1.i0.f23008a;
                        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                        h1.g gVar = new h1.g(0);
                        gVar.j(20.0f, 4.0f);
                        gVar.h(4.0f, 4.0f);
                        gVar.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.99f, 0.9f, -1.99f, 2.0f);
                        gVar.h(2.0f, 18.0f);
                        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        gVar.g(16.0f);
                        gVar.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
                        gVar.h(22.0f, 6.0f);
                        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        gVar.c();
                        gVar.j(20.0f, 18.0f);
                        gVar.h(4.0f, 18.0f);
                        gVar.h(4.0f, 8.0f);
                        gVar.i(8.0f, 5.0f);
                        gVar.i(8.0f, -5.0f);
                        gVar.o(10.0f);
                        gVar.c();
                        gVar.j(12.0f, 11.0f);
                        gVar.h(4.0f, 6.0f);
                        gVar.g(16.0f);
                        gVar.i(-8.0f, 5.0f);
                        gVar.c();
                        h1.e.a(eVar, gVar.f22978a, o0Var);
                        fVarB = eVar.b();
                        a.a.f3c = fVarB;
                    }
                    h1.f fVar = fVarB;
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI3 = context3.getString(R.string.t_0253dc1ce5);
                        } catch (Throwable th4) {
                            objI3 = n5.i(th4);
                        }
                        str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str3 == null) {
                            str3 = "Report a bug or suggest a feature";
                        }
                    } else {
                        str3 = "Report a bug or suggest a feature";
                    }
                    of.f0.g(fVar, str3, null, of.k.f28729f, oVar6, 3072, 4);
                    break;
                } else {
                    oVar6.Q();
                }
                return vf.r.f34459a;
            case 6:
                l0.o oVar7 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar7.E()) {
                    h1.f fVarH = pc.h();
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI4 = context4.getString(R.string.t_a074db0ace);
                        } catch (Throwable th5) {
                            objI4 = n5.i(th5);
                        }
                        str4 = (String) (objI4 instanceof vf.h ? null : objI4);
                        if (str4 == null) {
                            str4 = "Close feedback";
                        }
                    } else {
                        str4 = "Close feedback";
                    }
                    of.f0.g(fVarH, str4, null, 0L, oVar7, 0, 12);
                    break;
                } else {
                    oVar7.Q();
                }
                return vf.r.f34459a;
            case 7:
                l0.o oVar8 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar8.E()) {
                    oVar8.Q();
                } else {
                    x0.l lVar = x0.l.f35300a;
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(lVar, 16);
                    x.d dVar = x.i.f35174a;
                    x.f fVar2 = new x.f(12);
                    oVar8.W(693286680);
                    q1.h0 h0VarA = x.a1.a(fVar2, x0.b.E, oVar8);
                    oVar8.W(-1323940314);
                    int i10 = oVar8.P;
                    l0.e1 e1VarO = oVar8.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarJ);
                    oVar8.Z();
                    if (oVar8.O) {
                        oVar8.n(iVar);
                    } else {
                        oVar8.l0();
                    }
                    s1.h hVar = s1.j.f31847f;
                    l0.p.V(h0VarA, hVar, oVar8);
                    s1.h hVar2 = s1.j.f31846e;
                    l0.p.V(e1VarO, hVar2, oVar8);
                    s1.h hVar3 = s1.j.f31848g;
                    if (oVar8.O || !kotlin.jvm.internal.m.a(oVar8.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar8, i10, hVar3);
                    }
                    aVarH.invoke(new l0.r1(oVar8), oVar8, 0);
                    oVar8.W(2058660585);
                    h1.f fVarR = j5.r();
                    long j = of.k.A;
                    of.f0.g(fVarR, null, null, j, oVar8, 3120, 4);
                    oVar8.W(-483455358);
                    q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar8);
                    oVar8.W(-1323940314);
                    int i11 = oVar8.P;
                    l0.e1 e1VarO2 = oVar8.o();
                    t0.a aVarH2 = q1.v0.h(lVar);
                    oVar8.Z();
                    if (oVar8.O) {
                        oVar8.n(iVar);
                    } else {
                        oVar8.l0();
                    }
                    l0.p.V(h0VarA2, hVar, oVar8);
                    l0.p.V(e1VarO2, hVar2, oVar8);
                    if (oVar8.O || !kotlin.jvm.internal.m.a(oVar8.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar8, i11, hVar3);
                    }
                    l.c.v(oVar8, aVarH2, oVar8, 0, 2058660585);
                    String strF = qf.c.f(R.string.t_7aabf0d82f, "Earn One Month of Premium");
                    l0.i2 i2Var = d7.f24060a;
                    a7.b(strF, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar8.l(i2Var)).f24015i, oVar8, 384, 0, 65530);
                    a7.b(qf.c.f(R.string.t_f0236c8e13, "Help improve McHost. Report a bug we fix or suggest a useful feature we add and receive one month of Premium for free."), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar8.l(i2Var)).f24017l, oVar8, 0, 0, 65534);
                    a7.b(qf.c.f(R.string.fb_reward_how, "The reward is for a report that leads to a fix or to a new feature. We check each report and write back by e-mail. Describe what you did and what happened, so we can find it."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar8.l(i2Var)).f24017l, oVar8, 384, 0, 65530);
                    l.c.w(oVar8, false, true, false, false);
                    l.c.w(oVar8, false, true, false, false);
                }
                return vf.r.f34459a;
            case 8:
                l0.o oVar9 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar9.E()) {
                    Context context5 = qf.c.f30553c;
                    if (context5 != null) {
                        try {
                            objI5 = context5.getString(R.string.t_5a7ee5acc8);
                        } catch (Throwable th6) {
                            objI5 = n5.i(th6);
                        }
                        str5 = (String) (objI5 instanceof vf.h ? null : objI5);
                        if (str5 == null) {
                            str5 = "Bug report";
                        }
                    } else {
                        str5 = "Bug report";
                    }
                    a7.b(str5, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar9, 0, 0, 131070);
                    break;
                } else {
                    oVar9.Q();
                }
                return vf.r.f34459a;
            case 9:
                l0.o oVar10 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar10.E()) {
                    Context context6 = qf.c.f30553c;
                    if (context6 != null) {
                        try {
                            objI6 = context6.getString(R.string.t_ad1cf72f42);
                        } catch (Throwable th7) {
                            objI6 = n5.i(th7);
                        }
                        str6 = (String) (objI6 instanceof vf.h ? null : objI6);
                        if (str6 == null) {
                            str6 = "Feature idea";
                        }
                    } else {
                        str6 = "Feature idea";
                    }
                    a7.b(str6, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar10, 0, 0, 131070);
                    break;
                } else {
                    oVar10.Q();
                }
                return vf.r.f34459a;
            case 10:
                l0.o oVar11 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar11.E()) {
                    Context context7 = qf.c.f30553c;
                    if (context7 != null) {
                        try {
                            objI7 = context7.getString(R.string.t_8d183dbdce);
                        } catch (Throwable th8) {
                            objI7 = n5.i(th8);
                        }
                        str7 = (String) (objI7 instanceof vf.h ? null : objI7);
                        if (str7 == null) {
                            str7 = "Subject";
                        }
                    } else {
                        str7 = "Subject";
                    }
                    a7.b(str7, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar11, 0, 0, 131070);
                    break;
                } else {
                    oVar11.Q();
                }
                return vf.r.f34459a;
            case 11:
                l0.o oVar12 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar12.E()) {
                    oVar12.W(-483455358);
                    x0.l lVar2 = x0.l.f35300a;
                    q1.h0 h0VarA3 = x.s.a(x.i.f35176c, x0.b.H, oVar12);
                    oVar12.W(-1323940314);
                    int i12 = oVar12.P;
                    l0.e1 e1VarO3 = oVar12.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH3 = q1.v0.h(lVar2);
                    oVar12.Z();
                    if (oVar12.O) {
                        oVar12.n(iVar2);
                    } else {
                        oVar12.l0();
                    }
                    l0.p.V(h0VarA3, s1.j.f31847f, oVar12);
                    l0.p.V(e1VarO3, s1.j.f31846e, oVar12);
                    s1.h hVar4 = s1.j.f31848g;
                    if (oVar12.O || !kotlin.jvm.internal.m.a(oVar12.M(), Integer.valueOf(i12))) {
                        l.c.r(i12, oVar12, i12, hVar4);
                    }
                    l.c.s(0, aVarH3, new l0.r1(oVar12), oVar12, 2058660585);
                    Context context8 = qf.c.f30553c;
                    if (context8 != null) {
                        try {
                            objI9 = context8.getString(R.string.t_f3c1d49dce);
                        } catch (Throwable th9) {
                            objI9 = n5.i(th9);
                        }
                        if (objI9 instanceof vf.h) {
                            objI9 = null;
                        }
                        str8 = (String) objI9;
                        if (str8 == null) {
                            str8 = "Earn 1 month of Premium";
                        }
                    } else {
                        str8 = "Earn 1 month of Premium";
                    }
                    a7.b(str8, null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar12, 384, 0, 131066);
                    Context context9 = qf.c.f30553c;
                    if (context9 != null) {
                        try {
                            objI8 = context9.getString(R.string.t_a0b1453be4);
                        } catch (Throwable th10) {
                            objI8 = n5.i(th10);
                        }
                        str9 = (String) (objI8 instanceof vf.h ? null : objI8);
                        if (str9 == null) {
                            str9 = "Report a bug we fix or suggest a feature we add.";
                        }
                    } else {
                        str9 = "Report a bug we fix or suggest a feature we add.";
                    }
                    a7.b(str9, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar12.l(d7.f24060a)).f24017l, oVar12, 0, 0, 65534);
                    l.c.w(oVar12, false, true, false, false);
                    break;
                } else {
                    oVar12.Q();
                }
                return vf.r.f34459a;
            case 12:
                IOException exception = (IOException) obj2;
                kotlin.jvm.internal.m.f((File) obj, "<unused var>");
                kotlin.jvm.internal.m.f(exception, "exception");
                throw exception;
            case 13:
                l0.o oVar13 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar13.E()) {
                    oVar13.Q();
                } else {
                    x0.l lVar3 = x0.l.f35300a;
                    x0.o oVarJ2 = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.c.f1153a, 16);
                    x.d dVar2 = x.i.f35174a;
                    float f10 = 12;
                    x.f fVar3 = new x.f(f10);
                    oVar13.W(693286680);
                    q1.h0 h0VarA4 = x.a1.a(fVar3, x0.b.E, oVar13);
                    oVar13.W(-1323940314);
                    int i13 = oVar13.P;
                    l0.e1 e1VarO4 = oVar13.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar3 = s1.j.f31843b;
                    t0.a aVarH4 = q1.v0.h(oVarJ2);
                    oVar13.Z();
                    if (oVar13.O) {
                        oVar13.n(iVar3);
                    } else {
                        oVar13.l0();
                    }
                    s1.h hVar5 = s1.j.f31847f;
                    l0.p.V(h0VarA4, hVar5, oVar13);
                    s1.h hVar6 = s1.j.f31846e;
                    l0.p.V(e1VarO4, hVar6, oVar13);
                    s1.h hVar7 = s1.j.f31848g;
                    if (oVar13.O || !kotlin.jvm.internal.m.a(oVar13.M(), Integer.valueOf(i13))) {
                        l.c.r(i13, oVar13, i13, hVar7);
                    }
                    l.c.v(oVar13, aVarH4, oVar13, 0, 2058660585);
                    float f11 = 10;
                    x0.o oVarD = androidx.room.p0.d(androidx.compose.foundation.layout.c.l(lVar3, 44), of.h0.a(f11));
                    long j10 = of.k.f28727d;
                    x.n.a(androidx.compose.foundation.a.b(oVarD, j10, d1.h0.f19312a), oVar13, 0);
                    x.f fVar4 = new x.f(f11);
                    oVar13.W(-483455358);
                    q1.h0 h0VarA5 = x.s.a(fVar4, x0.b.H, oVar13);
                    oVar13.W(-1323940314);
                    int i14 = oVar13.P;
                    l0.e1 e1VarO5 = oVar13.o();
                    t0.a aVarH5 = q1.v0.h(lVar3);
                    oVar13.Z();
                    if (oVar13.O) {
                        oVar13.n(iVar3);
                    } else {
                        oVar13.l0();
                    }
                    l0.p.V(h0VarA5, hVar5, oVar13);
                    l0.p.V(e1VarO5, hVar6, oVar13);
                    if (oVar13.O || !kotlin.jvm.internal.m.a(oVar13.M(), Integer.valueOf(i14))) {
                        l.c.r(i14, oVar13, i14, hVar7);
                    }
                    l.c.v(oVar13, aVarH5, oVar13, 0, 2058660585);
                    x0.o oVarG = androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.c.o(lVar3, 140), f10);
                    float f12 = 4;
                    x.n.a(androidx.compose.foundation.a.b(oVarG, j10, of.h0.a(f12)), oVar13, 0);
                    x.n.a(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.c.o(lVar3, 100), f11), j10, of.h0.a(f12)), oVar13, 0);
                    oVar13.s(false);
                    oVar13.s(true);
                    l.c.w(oVar13, false, false, false, true);
                    oVar13.s(false);
                    oVar13.s(false);
                }
                return vf.r.f34459a;
            case 14:
                ((Integer) obj2).getClass();
                jf.a.c(l0.p.X(1), (l0.o) obj);
                break;
            case 15:
                l0.o oVar14 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar14.E()) {
                    oVar14.Q();
                } else {
                    af.c.a(null, oVar14, 0);
                }
                return vf.r.f34459a;
            case 16:
                l0.o oVar15 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar15.E()) {
                    Context context10 = qf.c.f30553c;
                    if (context10 != null) {
                        try {
                            objI10 = context10.getString(R.string.t_9c0ff2d0a3);
                        } catch (Throwable th11) {
                            objI10 = n5.i(th11);
                        }
                        str10 = (String) (objI10 instanceof vf.h ? null : objI10);
                        if (str10 == null) {
                            str10 = "Ad is not ready";
                        }
                    } else {
                        str10 = "Ad is not ready";
                    }
                    a7.b(str10, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar15, 384, 0, 131066);
                    break;
                } else {
                    oVar15.Q();
                }
                return vf.r.f34459a;
            case 17:
                l0.o oVar16 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar16.E()) {
                    oVar16.Q();
                } else {
                    of.f0.g(rc.m(), null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 32), of.k.f28729f, oVar16, 3504, 0);
                }
                return vf.r.f34459a;
            case 18:
                l0.o oVar17 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar17.E()) {
                    Context context11 = qf.c.f30553c;
                    if (context11 != null) {
                        try {
                            objI11 = context11.getString(R.string.t_623db9f72a);
                        } catch (Throwable th12) {
                            objI11 = n5.i(th12);
                        }
                        str11 = (String) (objI11 instanceof vf.h ? null : objI11);
                        if (str11 == null) {
                            str11 = "Allow Paper/Purpur setup download?";
                        }
                    } else {
                        str11 = "Allow Paper/Purpur setup download?";
                    }
                    a7.b(str11, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar17, 384, 0, 131066);
                    break;
                } else {
                    oVar17.Q();
                }
                return vf.r.f34459a;
            case 19:
                l0.o oVar18 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar18.E()) {
                    Context context12 = qf.c.f30553c;
                    if (context12 != null) {
                        try {
                            objI12 = context12.getString(R.string.t_eab2b8ffd9);
                        } catch (Throwable th13) {
                            objI12 = n5.i(th13);
                        }
                        str12 = (String) (objI12 instanceof vf.h ? null : objI12);
                        if (str12 == null) {
                            str12 = "A running server will stop safely. Your worlds stay on this device.";
                        }
                    } else {
                        str12 = "A running server will stop safely. Your worlds stay on this device.";
                    }
                    a7.b(str12, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar18, 0, 0, 131070);
                    break;
                } else {
                    oVar18.Q();
                }
                return vf.r.f34459a;
            case 20:
                l0.o oVar19 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar19.E()) {
                    Context context13 = qf.c.f30553c;
                    if (context13 != null) {
                        try {
                            objI13 = context13.getString(R.string.t_99c335728e);
                        } catch (Throwable th14) {
                            objI13 = n5.i(th14);
                        }
                        str13 = (String) (objI13 instanceof vf.h ? null : objI13);
                        if (str13 == null) {
                            str13 = "Promo code or friend's code";
                        }
                    } else {
                        str13 = "Promo code or friend's code";
                    }
                    a7.b(str13, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar19, 0, 0, 131070);
                    break;
                } else {
                    oVar19.Q();
                }
                return vf.r.f34459a;
            case 21:
                l0.o oVar20 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar20.E()) {
                    Context context14 = qf.c.f30553c;
                    if (context14 != null) {
                        try {
                            objI14 = context14.getString(R.string.t_44c242032b);
                        } catch (Throwable th15) {
                            objI14 = n5.i(th15);
                        }
                        str14 = (String) (objI14 instanceof vf.h ? null : objI14);
                        if (str14 == null) {
                            str14 = "Google sign-in failed";
                        }
                    } else {
                        str14 = "Google sign-in failed";
                    }
                    a7.b(str14, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar20, 384, 0, 131066);
                    break;
                } else {
                    oVar20.Q();
                }
                return vf.r.f34459a;
            case 22:
                l0.o oVar21 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar21.E()) {
                    Context context15 = qf.c.f30553c;
                    if (context15 != null) {
                        try {
                            objI15 = context15.getString(R.string.si_required_title);
                        } catch (Throwable th16) {
                            objI15 = n5.i(th16);
                        }
                        str15 = (String) (objI15 instanceof vf.h ? null : objI15);
                        if (str15 == null) {
                            str15 = "Account required";
                        }
                    } else {
                        str15 = "Account required";
                    }
                    a7.b(str15, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar21, 384, 0, 131066);
                    break;
                } else {
                    oVar21.Q();
                }
                return vf.r.f34459a;
            case 23:
                l0.o oVar22 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar22.E()) {
                    Context context16 = qf.c.f30553c;
                    if (context16 != null) {
                        try {
                            objI16 = context16.getString(R.string.si_required_text);
                        } catch (Throwable th17) {
                            objI16 = n5.i(th17);
                        }
                        str16 = (String) (objI16 instanceof vf.h ? null : objI16);
                        if (str16 == null) {
                            str16 = "Public servers and ad time need a free McHost account. This helps prevent abuse, fake devices and overloaded relays.";
                        }
                    } else {
                        str16 = "Public servers and ad time need a free McHost account. This helps prevent abuse, fake devices and overloaded relays.";
                    }
                    a7.b(str16, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar22, 384, 0, 131066);
                    break;
                } else {
                    oVar22.Q();
                }
                return vf.r.f34459a;
            case 24:
                return b(obj, obj2);
            case 25:
                return c(obj, obj2);
            case 26:
                ((Integer) obj2).getClass();
                kf.i0.a(l0.p.X(1), (l0.o) obj);
                break;
            case 27:
                return d(obj, obj2);
            case 28:
                return e(obj, obj2);
            default:
                l0.o oVar23 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar23.E()) {
                    Context context17 = qf.c.f30553c;
                    if (context17 != null) {
                        try {
                            objI17 = context17.getString(R.string.bed109_title);
                        } catch (Throwable th18) {
                            objI17 = n5.i(th18);
                        }
                        str17 = (String) (objI17 instanceof vf.h ? null : objI17);
                        if (str17 == null) {
                            str17 = "Players on Bedrock (phone, tablet, Windows)";
                        }
                    } else {
                        str17 = "Players on Bedrock (phone, tablet, Windows)";
                    }
                    a7.b(str17, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar23, 0, 0, 131070);
                    break;
                } else {
                    oVar23.Q();
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ c(int i4, int i10) {
        this.f22330a = i10;
    }
}
