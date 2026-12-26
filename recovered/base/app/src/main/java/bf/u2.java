package bf;

import android.content.Context;
import cf.n5;
import cf.pj;
import cf.sj;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.r5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u2 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2755b;

    public /* synthetic */ u2(int i4, boolean z2) {
        this.f2754a = i4;
        this.f2755b = z2;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0228  */
    /* JADX WARN: Code duplicated, block: B:137:0x0247  */
    /* JADX WARN: Code duplicated, block: B:257:0x0512  */
    /* JADX WARN: Code duplicated, block: B:272:0x0531  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:78:0x016c  */
    /* JADX WARN: Code duplicated, block: B:93:0x018b  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        Object objI;
        Object objI2;
        l0.o oVar;
        Object objI3;
        String str2;
        Object objI4;
        Object objI5;
        String str3;
        Object objI6;
        String str4;
        Object objI7;
        Object objI8;
        String str5;
        Object objI9;
        Object objI10;
        String str6;
        Object objI11;
        Object objI12;
        String str7 = "Install";
        String str8 = "Installed";
        switch (this.f2754a) {
            case 0:
                boolean z2 = this.f2755b;
                x.b1 TextButton = (x.b1) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
                if ((iIntValue & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    if (z2) {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI2 = context.getString(R.string.t_7635958a91);
                            } catch (Throwable th2) {
                                objI2 = n5.i(th2);
                            }
                            str = (String) (objI2 instanceof vf.h ? null : objI2);
                            if (str == null) {
                                str = "Create invitation";
                            }
                        } else {
                            str = "Create invitation";
                        }
                    } else {
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI = context2.getString(R.string.t_efc007a393);
                            } catch (Throwable th3) {
                                objI = n5.i(th3);
                            }
                            str = (String) (objI instanceof vf.h ? null : objI);
                            if (str == null) {
                                str = "Save";
                            }
                        } else {
                            str = "Save";
                        }
                    }
                    a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                }
                break;
            case 1:
                x0.l lVar = x0.l.f35300a;
                boolean z8 = this.f2755b;
                x.b1 Button = (x.b1) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button, "$this$Button");
                if ((iIntValue2 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    if (z8) {
                        oVar3.W(891201585);
                        of.f0.d(androidx.compose.foundation.layout.c.l(lVar, 18), d1.u.f19344b, 2, 0L, 0, oVar3, 438, 24);
                        oVar = oVar3;
                        oVar.s(false);
                    } else {
                        oVar = oVar3;
                        oVar.W(891205174);
                        h1.f fVarB = s5.r.f32036c;
                        if (fVarB == null) {
                            h1.e eVar = new h1.e("Filled.Login", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i4 = h1.i0.f23008a;
                            d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                            h1.g gVar = new h1.g(0);
                            gVar.j(11.0f, 7.0f);
                            gVar.h(9.6f, 8.4f);
                            gVar.i(2.6f, 2.6f);
                            gVar.f(2.0f);
                            gVar.o(2.0f);
                            gVar.g(10.2f);
                            gVar.i(-2.6f, 2.6f);
                            gVar.h(11.0f, 17.0f);
                            gVar.i(5.0f, -5.0f);
                            gVar.h(11.0f, 7.0f);
                            gVar.c();
                            gVar.j(20.0f, 19.0f);
                            gVar.g(-8.0f);
                            gVar.o(2.0f);
                            gVar.g(8.0f);
                            gVar.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
                            gVar.n(5.0f);
                            gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                            gVar.g(-8.0f);
                            gVar.o(2.0f);
                            gVar.g(8.0f);
                            gVar.n(19.0f);
                            gVar.c();
                            h1.e.a(eVar, gVar.f22978a, o0Var);
                            fVarB = eVar.b();
                            s5.r.f32036c = fVarB;
                        }
                        of.f0.g(fVarB, null, null, d1.u.f19344b, oVar, 3120, 4);
                        oVar.s(false);
                    }
                    we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, 8));
                    a7.b(gf.c3.o(z8), null, d1.u.f19344b, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 196992, 0, 131034);
                }
                break;
            case 2:
                boolean z10 = this.f2755b;
                x.b1 Button2 = (x.b1) obj;
                l0.o oVar4 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button2, "$this$Button");
                if ((iIntValue3 & 17) == 16 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    if (z10) {
                        Context context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI4 = context3.getString(R.string.t_7bb4405cdf);
                            } catch (Throwable th4) {
                                objI4 = n5.i(th4);
                            }
                            String str9 = (String) (objI4 instanceof vf.h ? null : objI4);
                            if (str9 != null) {
                                str8 = str9;
                            }
                        }
                        str2 = str8;
                    } else {
                        Context context4 = qf.c.f30553c;
                        if (context4 != null) {
                            try {
                                objI3 = context4.getString(R.string.t_fd6c3ebf7b);
                            } catch (Throwable th5) {
                                objI3 = n5.i(th5);
                            }
                            String str10 = (String) (objI3 instanceof vf.h ? null : objI3);
                            if (str10 != null) {
                                str7 = str10;
                            }
                        }
                        str2 = str7;
                    }
                    a7.b(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 0, 0, 131070);
                }
                break;
            case 3:
                boolean z11 = this.f2755b;
                x.b1 Button3 = (x.b1) obj;
                l0.o oVar5 = (l0.o) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button3, "$this$Button");
                if ((iIntValue4 & 17) == 16 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    if (z11) {
                        Context context5 = qf.c.f30553c;
                        if (context5 != null) {
                            try {
                                objI6 = context5.getString(R.string.t_7bb4405cdf);
                            } catch (Throwable th6) {
                                objI6 = n5.i(th6);
                            }
                            String str11 = (String) (objI6 instanceof vf.h ? null : objI6);
                            if (str11 != null) {
                                str8 = str11;
                            }
                        }
                        str3 = str8;
                    } else {
                        Context context6 = qf.c.f30553c;
                        if (context6 != null) {
                            try {
                                objI5 = context6.getString(R.string.t_fd6c3ebf7b);
                            } catch (Throwable th7) {
                                objI5 = n5.i(th7);
                            }
                            String str12 = (String) (objI5 instanceof vf.h ? null : objI5);
                            if (str12 != null) {
                                str7 = str12;
                            }
                        }
                        str3 = str7;
                    }
                    a7.b(str3, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar5, 0, 0, 131070);
                }
                break;
            case 4:
                boolean z12 = this.f2755b;
                x.b1 OutlinedButton = (x.b1) obj;
                l0.o oVar6 = (l0.o) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(OutlinedButton, "$this$OutlinedButton");
                if ((iIntValue5 & 17) == 16 && oVar6.E()) {
                    oVar6.Q();
                } else {
                    h1.f fVarP = z12 ? pj.p() : d9.a.h();
                    long j = of.k.f28748z;
                    x0.l lVar2 = x0.l.f35300a;
                    of.f0.g(fVarP, null, androidx.compose.foundation.layout.c.l(lVar2, 18), j, oVar6, 3504, 0);
                    we.c.c(oVar6, androidx.compose.foundation.layout.c.o(lVar2, 6));
                    if (z12) {
                        Context context7 = qf.c.f30553c;
                        if (context7 != null) {
                            try {
                                objI8 = context7.getString(R.string.t_d9e2de8b35);
                            } catch (Throwable th8) {
                                objI8 = n5.i(th8);
                            }
                            str4 = (String) (objI8 instanceof vf.h ? null : objI8);
                            if (str4 == null) {
                                str4 = "Hide cleanup list";
                            }
                        } else {
                            str4 = "Hide cleanup list";
                        }
                    } else {
                        Context context8 = qf.c.f30553c;
                        if (context8 != null) {
                            try {
                                objI7 = context8.getString(R.string.t_81eba1dac9);
                            } catch (Throwable th9) {
                                objI7 = n5.i(th9);
                            }
                            str4 = (String) (objI7 instanceof vf.h ? null : objI7);
                            if (str4 == null) {
                                str4 = "Show cleanup list";
                            }
                        } else {
                            str4 = "Show cleanup list";
                        }
                    }
                    a7.b(str4, null, j, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar6, 196992, 0, 131034);
                }
                break;
            case 5:
                boolean z13 = this.f2755b;
                x.b1 OutlinedButton2 = (x.b1) obj;
                l0.o oVar7 = (l0.o) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(OutlinedButton2, "$this$OutlinedButton");
                if ((iIntValue6 & 17) == 16 && oVar7.E()) {
                    oVar7.Q();
                } else {
                    h1.f fVarH = d9.a.h();
                    long j10 = of.k.f28748z;
                    x0.l lVar3 = x0.l.f35300a;
                    of.f0.g(fVarH, null, androidx.compose.foundation.layout.c.l(lVar3, 18), j10, oVar7, 3504, 0);
                    we.c.c(oVar7, androidx.compose.foundation.layout.c.o(lVar3, 6));
                    if (z13) {
                        Context context9 = qf.c.f30553c;
                        if (context9 != null) {
                            try {
                                objI10 = context9.getString(R.string.t_2cda36c95c);
                            } catch (Throwable th10) {
                                objI10 = n5.i(th10);
                            }
                            str5 = (String) (objI10 instanceof vf.h ? null : objI10);
                            if (str5 == null) {
                                str5 = "Deleting";
                            }
                        } else {
                            str5 = "Deleting";
                        }
                    } else {
                        Context context10 = qf.c.f30553c;
                        if (context10 != null) {
                            try {
                                objI9 = context10.getString(R.string.t_0abe576c9c);
                            } catch (Throwable th11) {
                                objI9 = n5.i(th11);
                            }
                            str5 = (String) (objI9 instanceof vf.h ? null : objI9);
                            if (str5 == null) {
                                str5 = "Delete old server";
                            }
                        } else {
                            str5 = "Delete old server";
                        }
                    }
                    a7.b(str5, null, j10, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, null, oVar7, 196992, 3120, 120794);
                }
                break;
            case 6:
                boolean z14 = this.f2755b;
                x.b1 TextButton2 = (x.b1) obj;
                l0.o oVar8 = (l0.o) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton2, "$this$TextButton");
                if ((iIntValue7 & 17) == 16 && oVar8.E()) {
                    oVar8.Q();
                } else {
                    if (z14) {
                        Context context11 = qf.c.f30553c;
                        if (context11 != null) {
                            try {
                                objI12 = context11.getString(R.string.t_90190b48d6);
                            } catch (Throwable th12) {
                                objI12 = n5.i(th12);
                            }
                            str6 = (String) (objI12 instanceof vf.h ? null : objI12);
                            if (str6 == null) {
                                str6 = "Restoring…";
                            }
                        } else {
                            str6 = "Restoring…";
                        }
                    } else {
                        Context context12 = qf.c.f30553c;
                        if (context12 != null) {
                            try {
                                objI11 = context12.getString(R.string.t_3cbe6d6b9a);
                            } catch (Throwable th13) {
                                objI11 = n5.i(th13);
                            }
                            str6 = (String) (objI11 instanceof vf.h ? null : objI11);
                            if (str6 == null) {
                                str6 = "Restore";
                            }
                        } else {
                            str6 = "Restore";
                        }
                    }
                    a7.b(str6, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar8, 0, 0, 131070);
                }
                break;
            default:
                boolean z15 = this.f2755b;
                r5 it = (r5) obj;
                l0.o oVar9 = (l0.o) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(it, "it");
                if ((iIntValue8 & 17) == 16 && oVar9.E()) {
                    oVar9.Q();
                } else {
                    x0.o oVarM = androidx.compose.foundation.layout.c.m(x0.l.f35300a, 20, 28);
                    oVar9.W(5004770);
                    boolean zH = oVar9.h(z15);
                    Object objM = oVar9.M();
                    if (zH || objM == l0.k.f26310a) {
                        objM = new ef.j1(3, z15);
                        oVar9.i0(objM);
                    }
                    oVar9.s(false);
                    sj.a(oVarM, (kg.c) objM, oVar9, 6);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
