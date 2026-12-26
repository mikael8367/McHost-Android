package ef;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import gf.c3;
import j0.a7;
import j0.c7;
import j0.d7;
import lf.q6;
import lf.z4;
import qf.h3;
import qf.j3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b1 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f20918b;

    public /* synthetic */ b1(l0.t0 t0Var, int i4) {
        this.f20917a = i4;
        this.f20918b = t0Var;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0319  */
    /* JADX WARN: Code duplicated, block: B:160:0x0338  */
    /* JADX WARN: Code duplicated, block: B:200:0x0423  */
    /* JADX WARN: Code duplicated, block: B:231:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:263:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:315:0x072c  */
    /* JADX WARN: Code duplicated, block: B:329:0x074a  */
    /* JADX WARN: Code duplicated, block: B:354:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:369:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:400:0x086d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0125  */
    /* JADX WARN: Code duplicated, block: B:78:0x019c  */
    /* JADX WARN: Code duplicated, block: B:93:0x01bb  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        Object objI;
        String str2;
        Object objI2;
        Object objI3;
        String str3;
        Object objI4;
        Object objI5;
        String strO;
        Object objI6;
        Object obj4;
        String str4;
        Object objI7;
        Object objI8;
        String str5;
        Object objI9;
        Object objI10;
        String str6;
        Object objI11;
        Object objI12;
        String str7;
        Object objI13;
        switch (this.f20917a) {
            case 0:
                l0.t0 t0Var = this.f20918b;
                x.b1 TextButton = (x.b1) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
                if ((iIntValue & 6) == 0) {
                    iIntValue |= oVar.g(TextButton) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && oVar.E()) {
                    oVar.Q();
                } else {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.c109u_compare);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str = (String) objI;
                        if (str == null) {
                            str = "Compare Free and Premium";
                        }
                    } else {
                        str = "Compare Free and Premium";
                    }
                    String str8 = str;
                    x0.o oVarB = TextButton.b(1.0f, true);
                    long j = of.k.A;
                    a7.b(str8, oVarB, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24015i, oVar, 384, 0, 65528);
                    of.f0.g(p1.s(t0Var) ? s5.r.k() : v6.a.h(), null, null, j, oVar, 3120, 4);
                }
                break;
            case 1:
                l0.t0 t0Var2 = this.f20918b;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f((x.b1) obj, "$this$TextButton");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    if (((Boolean) t0Var2.getValue()).booleanValue()) {
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI3 = context2.getString(R.string.si_have_account);
                            } catch (Throwable th3) {
                                objI3 = n5.i(th3);
                            }
                            str2 = (String) (objI3 instanceof vf.h ? null : objI3);
                            if (str2 == null) {
                                str2 = "I already have an account";
                            }
                        } else {
                            str2 = "I already have an account";
                        }
                    } else {
                        Context context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI2 = context3.getString(R.string.si_new_account);
                            } catch (Throwable th4) {
                                objI2 = n5.i(th4);
                            }
                            str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                            if (str2 == null) {
                                str2 = "New here? Create an account";
                            }
                        } else {
                            str2 = "New here? Create an account";
                        }
                    }
                    a7.b(str2, null, of.k.f28729f, 0L, null, null, 0L, new l2.i(3), 0L, 0, false, 0, 0, null, oVar2, 384, 0, 130554);
                }
                break;
            case 2:
                l0.t0 t0Var3 = this.f20918b;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f((x.b1) obj, "$this$TextButton");
                if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    if (((Boolean) t0Var3.getValue()).booleanValue()) {
                        Context context4 = qf.c.f30553c;
                        if (context4 != null) {
                            try {
                                objI5 = context4.getString(R.string.t_e9f47dc1df);
                            } catch (Throwable th5) {
                                objI5 = n5.i(th5);
                            }
                            str3 = (String) (objI5 instanceof vf.h ? null : objI5);
                            if (str3 == null) {
                                str3 = "History · show last minute";
                            }
                        } else {
                            str3 = "History · show last minute";
                        }
                    } else {
                        Context context5 = qf.c.f30553c;
                        if (context5 != null) {
                            try {
                                objI4 = context5.getString(R.string.t_ae0a9ac22b);
                            } catch (Throwable th6) {
                                objI4 = n5.i(th6);
                            }
                            str3 = (String) (objI4 instanceof vf.h ? null : objI4);
                            if (str3 == null) {
                                str3 = "History · show last 30 min";
                            }
                        } else {
                            str3 = "History · show last 30 min";
                        }
                    }
                    a7.b(str3, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24020o, oVar3, 0, 0, 65534);
                }
                break;
            case 3:
                l0.t0 t0Var4 = this.f20918b;
                x.b1 Button = (x.b1) obj;
                l0.o oVar4 = (l0.o) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button, "$this$Button");
                if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    if (((Boolean) t0Var4.getValue()).booleanValue()) {
                        oVar4.W(-1210645518);
                        x0.l lVar = x0.l.f35300a;
                        of.f0.d(androidx.compose.foundation.layout.c.l(lVar, 16), d1.u.f19344b, 2, 0L, 0, oVar4, 438, 24);
                        we.c.c(oVar4, androidx.compose.foundation.layout.c.o(lVar, 8));
                        oVar4.s(false);
                    } else {
                        oVar4.W(-1210431215);
                        oVar4.s(false);
                    }
                    a7.b(c3.o(((Boolean) t0Var4.getValue()).booleanValue()), null, d1.u.f19344b, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 196992, 0, 131034);
                }
                break;
            case 4:
                l0.t0 t0Var5 = this.f20918b;
                x.b1 Button2 = (x.b1) obj;
                l0.o oVar5 = (l0.o) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button2, "$this$Button");
                if ((iIntValue5 & 17) == 16 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    a7.b("OK", null, ((j3) t0Var5.getValue()) instanceof h3 ? d1.u.f19344b : of.k.f28742t, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar5, 196614, 0, 131034);
                }
                break;
            case 5:
                l0.t0 t0Var6 = this.f20918b;
                x.b1 Button3 = (x.b1) obj;
                l0.o oVar6 = (l0.o) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button3, "$this$Button");
                if ((iIntValue6 & 17) == 16 && oVar6.E()) {
                    oVar6.Q();
                } else {
                    if (((Boolean) t0Var6.getValue()).booleanValue()) {
                        oVar6.W(611416713);
                        x0.l lVar2 = x0.l.f35300a;
                        of.f0.d(androidx.compose.foundation.layout.c.l(lVar2, 16), d1.u.f19344b, 2, 0L, 0, oVar6, 438, 24);
                        we.c.c(oVar6, androidx.compose.foundation.layout.c.o(lVar2, 8));
                        oVar6.s(false);
                    } else {
                        oVar6.W(611631016);
                        oVar6.s(false);
                    }
                    if (((Boolean) t0Var6.getValue()).booleanValue()) {
                        strO = c3.o(true);
                    } else {
                        Context context6 = qf.c.f30553c;
                        if (context6 != null) {
                            try {
                                objI6 = context6.getString(R.string.t_042c862e44);
                            } catch (Throwable th7) {
                                objI6 = n5.i(th7);
                            }
                            if (objI6 instanceof vf.h) {
                                objI6 = null;
                            }
                            strO = (String) objI6;
                            if (strO == null) {
                                strO = "Try again";
                            }
                        } else {
                            strO = "Try again";
                        }
                    }
                    a7.b(strO, null, d1.u.f19344b, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar6, 196992, 0, 131034);
                }
                break;
            case 6:
                l0.t0 t0Var7 = this.f20918b;
                kg.e innerTextField = (kg.e) obj;
                l0.o oVar7 = (l0.o) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(innerTextField, "innerTextField");
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= oVar7.i(innerTextField) ? 4 : 2;
                }
                int i4 = iIntValue7;
                if ((i4 & 19) == 18 && oVar7.E()) {
                    oVar7.Q();
                } else {
                    if (((String) t0Var7.getValue()).length() == 0) {
                        oVar7.W(-1833959459);
                        Context context7 = qf.c.f30553c;
                        if (context7 != null) {
                            try {
                                objI7 = context7.getString(R.string.t_49d4b68478);
                            } catch (Throwable th8) {
                                objI7 = n5.i(th8);
                            }
                            if (objI7 instanceof vf.h) {
                                objI7 = null;
                            }
                            str4 = (String) objI7;
                            if (str4 == null) {
                                str4 = "Start typing...";
                            }
                        } else {
                            str4 = "Start typing...";
                        }
                        a7.b(str4, null, of.k.f28744v, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 384, 0, 131066);
                        l0.o oVar8 = oVar7;
                        oVar8.s(false);
                        obj4 = oVar8;
                    } else {
                        oVar7.W(-1833809543);
                        oVar7.s(false);
                        obj4 = oVar7;
                    }
                    innerTextField.invoke(obj4, Integer.valueOf(i4 & 14));
                }
                break;
            case 7:
                l0.t0 t0Var8 = this.f20918b;
                x.b1 OutlinedButton = (x.b1) obj;
                l0.o oVar9 = (l0.o) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(OutlinedButton, "$this$OutlinedButton");
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= oVar9.g(OutlinedButton) ? 4 : 2;
                }
                if ((iIntValue8 & 19) == 18 && oVar9.E()) {
                    oVar9.Q();
                } else {
                    String str9 = (String) t0Var8.getValue();
                    if (sg.k.s0(str9)) {
                        Context context8 = qf.c.f30553c;
                        if (context8 != null) {
                            try {
                                objI8 = context8.getString(R.string.t_8b648f0968);
                            } catch (Throwable th9) {
                                objI8 = n5.i(th9);
                            }
                            if (objI8 instanceof vf.h) {
                                objI8 = null;
                            }
                            str9 = (String) objI8;
                            if (str9 == null) {
                                str9 = "— select version";
                            }
                        } else {
                            str9 = "— select version";
                        }
                    }
                    a7.b("Minecraft ".concat(str9), OutlinedButton.b(1.0f, true), q6.f27456a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar9, 384, 0, 131064);
                    of.f0.g(v6.a.g(), null, null, 0L, oVar9, 48, 12);
                }
                break;
            case 8:
                l0.t0 t0Var9 = this.f20918b;
                y.c item = (y.c) obj;
                l0.o oVar10 = (l0.o) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue9 & 17) == 16 && oVar10.E()) {
                    oVar10.Q();
                } else {
                    a7.b(qf.c.b(new Object[]{Integer.valueOf(((gf.m) t0Var9.getValue()).f22651w.size())}, R.string.cf_installed, "From CurseForge (%1$s)"), null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar10, 384, 0, 131066);
                }
                break;
            case 9:
                l0.t0 t0Var10 = this.f20918b;
                l0.o oVar11 = (l0.o) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f((x.b1) obj, "$this$TextButton");
                if ((iIntValue10 & 17) == 16 && oVar11.E()) {
                    oVar11.Q();
                } else {
                    if (((gf.m) t0Var10.getValue()).f22646r) {
                        Context context9 = qf.c.f30553c;
                        if (context9 != null) {
                            try {
                                objI10 = context9.getString(R.string.t_820d6004b0);
                            } catch (Throwable th10) {
                                objI10 = n5.i(th10);
                            }
                            str5 = (String) (objI10 instanceof vf.h ? null : objI10);
                            if (str5 == null) {
                                str5 = "Checking…";
                            }
                        } else {
                            str5 = "Checking…";
                        }
                    } else {
                        Context context10 = qf.c.f30553c;
                        if (context10 != null) {
                            try {
                                objI9 = context10.getString(R.string.t_736b9062b3);
                            } catch (Throwable th11) {
                                objI9 = n5.i(th11);
                            }
                            str5 = (String) (objI9 instanceof vf.h ? null : objI9);
                            if (str5 == null) {
                                str5 = "Check for updates";
                            }
                        } else {
                            str5 = "Check for updates";
                        }
                    }
                    a7.b(str5, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar11, 0, 0, 131070);
                }
                break;
            case 10:
                l0.t0 t0Var11 = this.f20918b;
                x.b1 Button4 = (x.b1) obj;
                l0.o oVar12 = (l0.o) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button4, "$this$Button");
                if ((iIntValue11 & 17) == 16 && oVar12.E()) {
                    oVar12.Q();
                } else {
                    if (((Boolean) t0Var11.getValue()).booleanValue()) {
                        oVar12.W(-1768129336);
                        x0.l lVar3 = x0.l.f35300a;
                        of.f0.d(androidx.compose.foundation.layout.c.l(lVar3, 16), of.k.f28724a, 2, 0L, 0, oVar12, 438, 24);
                        we.c.c(oVar12, androidx.compose.foundation.layout.c.o(lVar3, 8));
                        oVar12.s(false);
                    } else {
                        oVar12.W(-1767923682);
                        oVar12.s(false);
                    }
                    a7.b(c3.o(((Boolean) t0Var11.getValue()).booleanValue()), null, of.k.f28724a, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar12, 196992, 0, 131034);
                }
                break;
            case 11:
                l0.t0 t0Var12 = this.f20918b;
                x.b1 SettingsRow = (x.b1) obj;
                l0.o oVar13 = (l0.o) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(SettingsRow, "$this$SettingsRow");
                if ((iIntValue12 & 17) == 16 && oVar13.E()) {
                    oVar13.Q();
                } else {
                    of.f0.g(((Boolean) t0Var12.getValue()).booleanValue() ? s5.r.k() : v6.a.h(), null, null, of.k.f28744v, oVar13, 3120, 4);
                }
                break;
            case 12:
                l0.t0 t0Var13 = this.f20918b;
                l0.o oVar14 = (l0.o) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f((x.b1) obj, "$this$TextButton");
                if ((iIntValue13 & 17) == 16 && oVar14.E()) {
                    oVar14.Q();
                } else {
                    if (((Boolean) t0Var13.getValue()).booleanValue()) {
                        Context context11 = qf.c.f30553c;
                        if (context11 != null) {
                            try {
                                objI12 = context11.getString(R.string.t_56a2285c5b);
                            } catch (Throwable th12) {
                                objI12 = n5.i(th12);
                            }
                            str6 = (String) (objI12 instanceof vf.h ? null : objI12);
                            if (str6 == null) {
                                str6 = "Saving…";
                            }
                        } else {
                            str6 = "Saving…";
                        }
                    } else {
                        Context context12 = qf.c.f30553c;
                        if (context12 != null) {
                            try {
                                objI11 = context12.getString(R.string.t_efc007a393);
                            } catch (Throwable th13) {
                                objI11 = n5.i(th13);
                            }
                            str6 = (String) (objI11 instanceof vf.h ? null : objI11);
                            if (str6 == null) {
                                str6 = "Save";
                            }
                        } else {
                            str6 = "Save";
                        }
                    }
                    a7.b(str6, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar14, 0, 0, 131070);
                }
                break;
            case 13:
                l0.t0 t0Var14 = this.f20918b;
                l0.o oVar15 = (l0.o) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f((x.b1) obj, "$this$TextButton");
                if ((iIntValue14 & 17) == 16 && oVar15.E()) {
                    oVar15.Q();
                } else {
                    of.f0.g(((Boolean) t0Var14.getValue()).booleanValue() ? s5.r.k() : v6.a.h(), null, null, 0L, oVar15, 48, 12);
                    Context context13 = qf.c.f30553c;
                    if (context13 != null) {
                        try {
                            objI13 = context13.getString(R.string.t_9a886da602);
                        } catch (Throwable th14) {
                            objI13 = n5.i(th14);
                        }
                        if (objI13 instanceof vf.h) {
                            objI13 = null;
                        }
                        str7 = (String) objI13;
                        if (str7 == null) {
                            str7 = "Exact report preview";
                        }
                    } else {
                        str7 = "Exact report preview";
                    }
                    a7.b(str7, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar15, 0, 0, 131070);
                }
                break;
            case 14:
                l0.t0 t0Var15 = this.f20918b;
                y.c item2 = (y.c) obj;
                l0.o oVar16 = (l0.o) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item2, "$this$item");
                if ((iIntValue15 & 17) == 16 && oVar16.E()) {
                    oVar16.Q();
                } else {
                    oVar16.W(5004770);
                    Object objM = oVar16.M();
                    if (objM == l0.k.f26310a) {
                        objM = new ze.e0(t0Var15, 0);
                        oVar16.i0(objM);
                    }
                    oVar16.s(false);
                    of.f0.j((kg.a) objM, androidx.compose.foundation.layout.c.f1153a, false, null, null, null, null, null, ze.c.f37263l, oVar16, 805306422, 508);
                }
                break;
            default:
                l0.t0 t0Var16 = this.f20918b;
                y.c item3 = (y.c) obj;
                l0.o oVar17 = (l0.o) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item3, "$this$item");
                if ((iIntValue16 & 17) == 16 && oVar17.E()) {
                    oVar17.Q();
                } else {
                    oVar17.W(5004770);
                    Object objM2 = oVar17.M();
                    if (objM2 == l0.k.f26310a) {
                        objM2 = new z4(t0Var16, 22);
                        oVar17.i0(objM2);
                    }
                    oVar17.s(false);
                    of.f0.o((kg.a) objM2, null, false, null, null, null, null, ze.c.f37266o, oVar17, 805306374, 510);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
