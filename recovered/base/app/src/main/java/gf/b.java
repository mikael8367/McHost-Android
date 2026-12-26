package gf;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22302a;

    public /* synthetic */ b(int i4) {
        this.f22302a = i4;
    }

    private final Object b(Object obj, Object obj2, Object obj3) {
        x.b1 TextButton = (x.b1) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            a7.b("OK", null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 390, 0, 131066);
        }
        return vf.r.f34459a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        x.b1 Button = (x.b1) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        kotlin.jvm.internal.m.f(Button, "$this$Button");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            a7.b("OK", null, d1.u.f19344b, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 196998, 0, 131034);
        }
        return vf.r.f34459a;
    }

    private final Object d(Object obj, Object obj2, Object obj3) {
        x.b1 TextButton = (x.b1) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            a7.b("OK", null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 390, 0, 131066);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    private final Object e(Object obj, Object obj2, Object obj3) {
        String str;
        Object objI;
        x.b1 TextButton = (x.b1) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.t_2c7692e50e);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Read EULA";
                }
            } else {
                str = "Read EULA";
            }
            a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    private final Object h(Object obj, Object obj2, Object obj3) {
        String str;
        Object objI;
        x.b1 TextButton = (x.b1) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.eula_close);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Close";
                }
            } else {
                str = "Close";
            }
            a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:142:0x024e  */
    /* JADX WARN: Code duplicated, block: B:166:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:190:0x031d  */
    /* JADX WARN: Code duplicated, block: B:215:0x0387  */
    /* JADX WARN: Code duplicated, block: B:240:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:264:0x045a  */
    /* JADX WARN: Code duplicated, block: B:289:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:314:0x0530  */
    /* JADX WARN: Code duplicated, block: B:339:0x059b  */
    /* JADX WARN: Code duplicated, block: B:364:0x0606  */
    /* JADX WARN: Code duplicated, block: B:405:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:430:0x072d  */
    /* JADX WARN: Code duplicated, block: B:454:0x0795  */
    /* JADX WARN: Code duplicated, block: B:483:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:507:0x0940  */
    /* JADX WARN: Code duplicated, block: B:531:0x09a7  */
    /* JADX WARN: Code duplicated, block: B:556:0x0a11  */
    /* JADX WARN: Code duplicated, block: B:581:0x0a7c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:605:0x0aea  */
    /* JADX WARN: Code duplicated, block: B:83:0x014e  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        Object objI;
        String str;
        String str2;
        Object objI2;
        String str3;
        Object objI3;
        Object objI4;
        String str4;
        Object objI5;
        String str5;
        String str6;
        Object objI6;
        Object objI7;
        String str7;
        String str8;
        Object objI8;
        String str9;
        Object objI9;
        String str10;
        Object objI10;
        String str11;
        Object objI11;
        String str12;
        Object objI12;
        String str13;
        Object objI13;
        Object objI14;
        String str14;
        String str15;
        Object objI15;
        String str16;
        Object objI16;
        Object objI17;
        String str17;
        Object objI18;
        String str18;
        String str19;
        Object objI19;
        String str20;
        Object objI20;
        Object objI21;
        String str21;
        Object objI22;
        String str22;
        String str23;
        Object objI23;
        switch (this.f22302a) {
            case 0:
                x.b1 TextButton = (x.b1) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
                if ((iIntValue & 17) != 16 || !oVar.E()) {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.premium_nudge_later);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        String str24 = (String) (objI instanceof vf.h ? null : objI);
                        if (str24 == null) {
                            str = "Not now";
                        } else {
                            str = str24;
                        }
                    } else {
                        str = "Not now";
                    }
                    a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                    break;
                } else {
                    oVar.Q();
                }
                return vf.r.f34459a;
            case 1:
                x.b1 TextButton2 = (x.b1) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton2, "$this$TextButton");
                if ((iIntValue2 & 17) != 16 || !oVar2.E()) {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI2 = context2.getString(R.string.si_forgot);
                        } catch (Throwable th3) {
                            objI2 = n5.i(th3);
                        }
                        str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str2 == null) {
                            str2 = "Forgot password?";
                        }
                    } else {
                        str2 = "Forgot password?";
                    }
                    a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, new l2.i(3), 0L, 0, false, 0, 0, null, oVar2, 384, 0, 130554);
                    break;
                } else {
                    oVar2.Q();
                }
                return vf.r.f34459a;
            case 2:
                x.b1 TextButton3 = (x.b1) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton3, "$this$TextButton");
                if ((iIntValue3 & 17) != 16 || !oVar3.E()) {
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI3 = context3.getString(R.string.si_save);
                        } catch (Throwable th4) {
                            objI3 = n5.i(th4);
                        }
                        str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str3 == null) {
                            str3 = "Save";
                        }
                    } else {
                        str3 = "Save";
                    }
                    a7.b(str3, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 384, 0, 131066);
                    break;
                } else {
                    oVar3.Q();
                }
                return vf.r.f34459a;
            case 3:
                x.b1 TextButton4 = (x.b1) obj;
                l0.o oVar4 = (l0.o) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton4, "$this$TextButton");
                if ((iIntValue4 & 17) != 16 || !oVar4.E()) {
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI4 = context4.getString(R.string.t_77dfd2135f);
                        } catch (Throwable th5) {
                            objI4 = n5.i(th5);
                        }
                        String str25 = (String) (objI4 instanceof vf.h ? null : objI4);
                        if (str25 == null) {
                            str4 = "Cancel";
                        } else {
                            str4 = str25;
                        }
                    } else {
                        str4 = "Cancel";
                    }
                    a7.b(str4, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
                    break;
                } else {
                    oVar4.Q();
                }
                return vf.r.f34459a;
            case 4:
                x.b1 TextButton5 = (x.b1) obj;
                l0.o oVar5 = (l0.o) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton5, "$this$TextButton");
                if ((iIntValue5 & 17) != 16 || !oVar5.E()) {
                    Context context5 = qf.c.f30553c;
                    if (context5 != null) {
                        try {
                            objI5 = context5.getString(R.string.t_56e2f5d363);
                        } catch (Throwable th6) {
                            objI5 = n5.i(th6);
                        }
                        String str26 = (String) (objI5 instanceof vf.h ? null : objI5);
                        if (str26 == null) {
                            str5 = "Later";
                        } else {
                            str5 = str26;
                        }
                    } else {
                        str5 = "Later";
                    }
                    a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar5, 384, 0, 131066);
                    break;
                } else {
                    oVar5.Q();
                }
                return vf.r.f34459a;
            case 5:
                x.b1 OutlinedButton = (x.b1) obj;
                l0.o oVar6 = (l0.o) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(OutlinedButton, "$this$OutlinedButton");
                if ((iIntValue6 & 17) != 16 || !oVar6.E()) {
                    h1.f fVarB = we.c.f34985c;
                    if (fVarB == null) {
                        h1.e eVar = new h1.e("Filled.Email", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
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
                        gVar.j(20.0f, 8.0f);
                        gVar.i(-8.0f, 5.0f);
                        gVar.i(-8.0f, -5.0f);
                        gVar.h(4.0f, 6.0f);
                        gVar.i(8.0f, 5.0f);
                        gVar.i(8.0f, -5.0f);
                        gVar.o(2.0f);
                        gVar.c();
                        h1.e.a(eVar, gVar.f22978a, o0Var);
                        fVarB = eVar.b();
                        we.c.f34985c = fVarB;
                    }
                    h1.f fVar = fVarB;
                    long j = d1.u.f19345c;
                    of.f0.g(fVar, null, null, j, oVar6, 3120, 4);
                    we.c.c(oVar6, androidx.compose.foundation.layout.c.o(x0.l.f35300a, 8));
                    Context context6 = qf.c.f30553c;
                    if (context6 != null) {
                        try {
                            objI6 = context6.getString(R.string.si_email_button);
                        } catch (Throwable th7) {
                            objI6 = n5.i(th7);
                        }
                        str6 = (String) (objI6 instanceof vf.h ? null : objI6);
                        if (str6 == null) {
                            str6 = "Continue with e-mail";
                        }
                    } else {
                        str6 = "Continue with e-mail";
                    }
                    a7.b(str6, null, j, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar6, 196992, 0, 131034);
                    break;
                } else {
                    oVar6.Q();
                }
                return vf.r.f34459a;
            case 6:
                x.b1 TextButton6 = (x.b1) obj;
                l0.o oVar7 = (l0.o) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton6, "$this$TextButton");
                if ((iIntValue7 & 17) != 16 || !oVar7.E()) {
                    Context context7 = qf.c.f30553c;
                    if (context7 != null) {
                        try {
                            objI7 = context7.getString(R.string.premium_nudge_later);
                        } catch (Throwable th8) {
                            objI7 = n5.i(th8);
                        }
                        String str27 = (String) (objI7 instanceof vf.h ? null : objI7);
                        if (str27 == null) {
                            str7 = "Not now";
                        } else {
                            str7 = str27;
                        }
                    } else {
                        str7 = "Not now";
                    }
                    a7.b(str7, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 384, 0, 131066);
                    break;
                } else {
                    oVar7.Q();
                }
                return vf.r.f34459a;
            case 7:
                x.b1 TextButton7 = (x.b1) obj;
                l0.o oVar8 = (l0.o) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton7, "$this$TextButton");
                if ((iIntValue8 & 17) != 16 || !oVar8.E()) {
                    Context context8 = qf.c.f30553c;
                    if (context8 != null) {
                        try {
                            objI8 = context8.getString(R.string.fb_again);
                        } catch (Throwable th9) {
                            objI8 = n5.i(th9);
                        }
                        str8 = (String) (objI8 instanceof vf.h ? null : objI8);
                        if (str8 == null) {
                            str8 = "Open the email again";
                        }
                    } else {
                        str8 = "Open the email again";
                    }
                    a7.b(str8, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar8, 0, 0, 131070);
                    break;
                } else {
                    oVar8.Q();
                }
                return vf.r.f34459a;
            case 8:
                x.b1 Button = (x.b1) obj;
                l0.o oVar9 = (l0.o) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button, "$this$Button");
                if ((iIntValue9 & 17) != 16 || !oVar9.E()) {
                    Context context9 = qf.c.f30553c;
                    if (context9 != null) {
                        try {
                            objI9 = context9.getString(R.string.t_35fa6718c0);
                        } catch (Throwable th10) {
                            objI9 = n5.i(th10);
                        }
                        str9 = (String) (objI9 instanceof vf.h ? null : objI9);
                        if (str9 == null) {
                            str9 = "Continue to email";
                        }
                    } else {
                        str9 = "Continue to email";
                    }
                    a7.b(str9, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar9, 0, 0, 131070);
                    break;
                } else {
                    oVar9.Q();
                }
                return vf.r.f34459a;
            case 9:
                kg.a show = (kg.a) obj;
                l0.o oVar10 = (l0.o) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(show, "show");
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= oVar10.i(show) ? 4 : 2;
                }
                if ((iIntValue10 & 19) == 18 && oVar10.E()) {
                    oVar10.Q();
                } else {
                    j0.t1.i(show, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 48), false, null, null, hf.a.f23375a, oVar10, (iIntValue10 & 14) | 196656, 28);
                }
                return vf.r.f34459a;
            case 10:
                x.b1 TextButton8 = (x.b1) obj;
                l0.o oVar11 = (l0.o) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton8, "$this$TextButton");
                if ((iIntValue11 & 17) != 16 || !oVar11.E()) {
                    Context context10 = qf.c.f30553c;
                    if (context10 != null) {
                        try {
                            objI10 = context10.getString(R.string.t_df8a04eb5b);
                        } catch (Throwable th11) {
                            objI10 = n5.i(th11);
                        }
                        str10 = (String) (objI10 instanceof vf.h ? null : objI10);
                        if (str10 == null) {
                            str10 = "Copy email text";
                        }
                    } else {
                        str10 = "Copy email text";
                    }
                    a7.b(str10, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar11, 0, 0, 131070);
                    break;
                } else {
                    oVar11.Q();
                }
                return vf.r.f34459a;
            case 11:
                x.b1 Button2 = (x.b1) obj;
                l0.o oVar12 = (l0.o) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button2, "$this$Button");
                if ((iIntValue12 & 17) != 16 || !oVar12.E()) {
                    Context context11 = qf.c.f30553c;
                    if (context11 != null) {
                        try {
                            objI11 = context11.getString(R.string.fb_done);
                        } catch (Throwable th12) {
                            objI11 = n5.i(th12);
                        }
                        str11 = (String) (objI11 instanceof vf.h ? null : objI11);
                        if (str11 == null) {
                            str11 = "Done";
                        }
                    } else {
                        str11 = "Done";
                    }
                    a7.b(str11, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar12, 0, 0, 131070);
                    break;
                } else {
                    oVar12.Q();
                }
                return vf.r.f34459a;
            case 12:
                x.b1 TextButton9 = (x.b1) obj;
                l0.o oVar13 = (l0.o) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton9, "$this$TextButton");
                if ((iIntValue13 & 17) != 16 || !oVar13.E()) {
                    Context context12 = qf.c.f30553c;
                    if (context12 != null) {
                        try {
                            objI12 = context12.getString(R.string.t_2e02623966);
                        } catch (Throwable th13) {
                            objI12 = n5.i(th13);
                        }
                        str12 = (String) (objI12 instanceof vf.h ? null : objI12);
                        if (str12 == null) {
                            str12 = "Continue";
                        }
                    } else {
                        str12 = "Continue";
                    }
                    a7.b(str12, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar13, 0, 0, 131070);
                    break;
                } else {
                    oVar13.Q();
                }
                return vf.r.f34459a;
            case 13:
                x.b1 Button3 = (x.b1) obj;
                l0.o oVar14 = (l0.o) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button3, "$this$Button");
                if ((iIntValue14 & 17) != 16 || !oVar14.E()) {
                    Context context13 = qf.c.f30553c;
                    if (context13 != null) {
                        try {
                            objI13 = context13.getString(R.string.t_edc3bc40f8);
                        } catch (Throwable th14) {
                            objI13 = n5.i(th14);
                        }
                        str13 = (String) (objI13 instanceof vf.h ? null : objI13);
                        if (str13 == null) {
                            str13 = "Allow and start";
                        }
                    } else {
                        str13 = "Allow and start";
                    }
                    a7.b(str13, null, d1.u.f19344b, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar14, 196992, 0, 131034);
                    break;
                } else {
                    oVar14.Q();
                }
                return vf.r.f34459a;
            case 14:
                x.b1 TextButton10 = (x.b1) obj;
                l0.o oVar15 = (l0.o) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton10, "$this$TextButton");
                if ((iIntValue15 & 17) != 16 || !oVar15.E()) {
                    Context context14 = qf.c.f30553c;
                    if (context14 != null) {
                        try {
                            objI14 = context14.getString(R.string.t_77dfd2135f);
                        } catch (Throwable th15) {
                            objI14 = n5.i(th15);
                        }
                        String str28 = (String) (objI14 instanceof vf.h ? null : objI14);
                        if (str28 == null) {
                            str14 = "Cancel";
                        } else {
                            str14 = str28;
                        }
                    } else {
                        str14 = "Cancel";
                    }
                    a7.b(str14, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar15, 384, 0, 131066);
                    break;
                } else {
                    oVar15.Q();
                }
                return vf.r.f34459a;
            case 15:
                x.b1 TextButton11 = (x.b1) obj;
                l0.o oVar16 = (l0.o) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton11, "$this$TextButton");
                if ((iIntValue16 & 17) != 16 || !oVar16.E()) {
                    Context context15 = qf.c.f30553c;
                    if (context15 != null) {
                        try {
                            objI15 = context15.getString(R.string.t_48a79f0308);
                        } catch (Throwable th16) {
                            objI15 = n5.i(th16);
                        }
                        str15 = (String) (objI15 instanceof vf.h ? null : objI15);
                        if (str15 == null) {
                            str15 = "Invite code is not available right now. Tap to retry.";
                        }
                    } else {
                        str15 = "Invite code is not available right now. Tap to retry.";
                    }
                    a7.b(str15, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar16, 0, 0, 131070);
                    break;
                } else {
                    oVar16.Q();
                }
                return vf.r.f34459a;
            case 16:
                x.b1 Button4 = (x.b1) obj;
                l0.o oVar17 = (l0.o) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button4, "$this$Button");
                if ((iIntValue17 & 17) != 16 || !oVar17.E()) {
                    Context context16 = qf.c.f30553c;
                    if (context16 != null) {
                        try {
                            objI16 = context16.getString(R.string.t_25bbf47b5e);
                        } catch (Throwable th17) {
                            objI16 = n5.i(th17);
                        }
                        str16 = (String) (objI16 instanceof vf.h ? null : objI16);
                        if (str16 == null) {
                            str16 = "SHARE INVITE LINK";
                        }
                    } else {
                        str16 = "SHARE INVITE LINK";
                    }
                    a7.b(str16, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar17, 0, 0, 131070);
                    break;
                } else {
                    oVar17.Q();
                }
                return vf.r.f34459a;
            case 17:
                x.b1 TextButton12 = (x.b1) obj;
                l0.o oVar18 = (l0.o) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton12, "$this$TextButton");
                if ((iIntValue18 & 17) != 16 || !oVar18.E()) {
                    Context context17 = qf.c.f30553c;
                    if (context17 != null) {
                        try {
                            objI17 = context17.getString(R.string.t_77dfd2135f);
                        } catch (Throwable th18) {
                            objI17 = n5.i(th18);
                        }
                        String str29 = (String) (objI17 instanceof vf.h ? null : objI17);
                        if (str29 == null) {
                            str17 = "Cancel";
                        } else {
                            str17 = str29;
                        }
                    } else {
                        str17 = "Cancel";
                    }
                    a7.b(str17, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar18, 0, 0, 131070);
                    break;
                } else {
                    oVar18.Q();
                }
                return vf.r.f34459a;
            case 18:
                x.b1 TextButton13 = (x.b1) obj;
                l0.o oVar19 = (l0.o) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton13, "$this$TextButton");
                if ((iIntValue19 & 17) != 16 || !oVar19.E()) {
                    Context context18 = qf.c.f30553c;
                    if (context18 != null) {
                        try {
                            objI18 = context18.getString(R.string.t_bbfa773e5a);
                        } catch (Throwable th19) {
                            objI18 = n5.i(th19);
                        }
                        String str30 = (String) (objI18 instanceof vf.h ? null : objI18);
                        if (str30 == null) {
                            str18 = "Close";
                        } else {
                            str18 = str30;
                        }
                    } else {
                        str18 = "Close";
                    }
                    a7.b(str18, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar19, 384, 0, 131066);
                    break;
                } else {
                    oVar19.Q();
                }
                return vf.r.f34459a;
            case 19:
                x.b1 OutlinedButton2 = (x.b1) obj;
                l0.o oVar20 = (l0.o) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(OutlinedButton2, "$this$OutlinedButton");
                if ((iIntValue20 & 17) != 16 || !oVar20.E()) {
                    Context context19 = qf.c.f30553c;
                    if (context19 != null) {
                        try {
                            objI19 = context19.getString(R.string.t_a28b023371);
                        } catch (Throwable th20) {
                            objI19 = n5.i(th20);
                        }
                        str19 = (String) (objI19 instanceof vf.h ? null : objI19);
                        if (str19 == null) {
                            str19 = "Switch account";
                        }
                    } else {
                        str19 = "Switch account";
                    }
                    a7.b(str19, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar20, 0, 0, 131070);
                    break;
                } else {
                    oVar20.Q();
                }
                return vf.r.f34459a;
            case 20:
                x.b1 OutlinedButton3 = (x.b1) obj;
                l0.o oVar21 = (l0.o) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(OutlinedButton3, "$this$OutlinedButton");
                if ((iIntValue21 & 17) != 16 || !oVar21.E()) {
                    Context context20 = qf.c.f30553c;
                    if (context20 != null) {
                        try {
                            objI20 = context20.getString(R.string.t_dc1649a16c);
                        } catch (Throwable th21) {
                            objI20 = n5.i(th21);
                        }
                        str20 = (String) (objI20 instanceof vf.h ? null : objI20);
                        if (str20 == null) {
                            str20 = "Sign out";
                        }
                    } else {
                        str20 = "Sign out";
                    }
                    a7.b(str20, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar21, 0, 0, 131070);
                    break;
                } else {
                    oVar21.Q();
                }
                return vf.r.f34459a;
            case 21:
                x.t CollapsibleProfileSection = (x.t) obj;
                l0.o oVar22 = (l0.o) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(CollapsibleProfileSection, "$this$CollapsibleProfileSection");
                if ((iIntValue22 & 17) == 16 && oVar22.E()) {
                    oVar22.Q();
                } else {
                    ff.g.b(0, oVar22);
                }
                return vf.r.f34459a;
            case 22:
                x.b1 Button5 = (x.b1) obj;
                l0.o oVar23 = (l0.o) obj2;
                int iIntValue23 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button5, "$this$Button");
                if ((iIntValue23 & 17) != 16 || !oVar23.E()) {
                    Context context21 = qf.c.f30553c;
                    if (context21 != null) {
                        try {
                            objI21 = context21.getString(R.string.t_bbfa773e5a);
                        } catch (Throwable th22) {
                            objI21 = n5.i(th22);
                        }
                        String str31 = (String) (objI21 instanceof vf.h ? null : objI21);
                        if (str31 == null) {
                            str21 = "Close";
                        } else {
                            str21 = str31;
                        }
                    } else {
                        str21 = "Close";
                    }
                    a7.b(str21, null, d1.u.f19344b, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar23, 196992, 0, 131034);
                    break;
                } else {
                    oVar23.Q();
                }
                return vf.r.f34459a;
            case 23:
                x.b1 TextButton14 = (x.b1) obj;
                l0.o oVar24 = (l0.o) obj2;
                int iIntValue24 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton14, "$this$TextButton");
                if ((iIntValue24 & 17) != 16 || !oVar24.E()) {
                    Context context22 = qf.c.f30553c;
                    if (context22 != null) {
                        try {
                            objI22 = context22.getString(R.string.t_56e2f5d363);
                        } catch (Throwable th23) {
                            objI22 = n5.i(th23);
                        }
                        String str32 = (String) (objI22 instanceof vf.h ? null : objI22);
                        if (str32 == null) {
                            str22 = "Later";
                        } else {
                            str22 = str32;
                        }
                    } else {
                        str22 = "Later";
                    }
                    a7.b(str22, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar24, 384, 0, 131066);
                    break;
                } else {
                    oVar24.Q();
                }
                return vf.r.f34459a;
            case 24:
                return b(obj, obj2, obj3);
            case 25:
                return c(obj, obj2, obj3);
            case 26:
                return d(obj, obj2, obj3);
            case 27:
                return e(obj, obj2, obj3);
            case 28:
                return h(obj, obj2, obj3);
            default:
                x.b1 TextButton15 = (x.b1) obj;
                l0.o oVar25 = (l0.o) obj2;
                int iIntValue25 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton15, "$this$TextButton");
                if ((iIntValue25 & 17) != 16 || !oVar25.E()) {
                    Context context23 = qf.c.f30553c;
                    if (context23 != null) {
                        try {
                            objI23 = context23.getString(R.string.eula_withdraw);
                        } catch (Throwable th24) {
                            objI23 = n5.i(th24);
                        }
                        str23 = (String) (objI23 instanceof vf.h ? null : objI23);
                        if (str23 == null) {
                            str23 = "Withdraw consent";
                        }
                    } else {
                        str23 = "Withdraw consent";
                    }
                    a7.b(str23, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar25, 384, 0, 131066);
                    break;
                } else {
                    oVar25.Q();
                }
                return vf.r.f34459a;
        }
    }
}
