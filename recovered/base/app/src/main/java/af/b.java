package af;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.j5;
import cf.n5;
import cf.x5;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f424a;

    public /* synthetic */ b(int i4) {
        this.f424a = i4;
    }

    private final Object b(Object obj, Object obj2, Object obj3) {
        y.c item = (y.c) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        kotlin.jvm.internal.m.f(item, "$this$item");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            float f10 = 16;
            of.l.c(null, null, new x.u0(f10, f10, f10, f10), bf.a.E, oVar, 3456, 3);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0142  */
    /* JADX WARN: Code duplicated, block: B:63:0x019e  */
    private final Object c(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        String str2;
        Object objI;
        Object objI2;
        x.t BlockCard = (x.t) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        kotlin.jvm.internal.m.f(BlockCard, "$this$BlockCard");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            x0.f fVar = x0.b.F;
            oVar.W(693286680);
            x0.l lVar = x0.l.f35300a;
            q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar);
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
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarA, hVar, oVar);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                l.c.r(i4, oVar, i4, hVar3);
            }
            aVarH.invoke(new l0.r1(oVar), oVar, 0);
            oVar.W(2058660585);
            of.l.e(j5.q(), of.k.f28737o, of.k.f28738p, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, oVar, 432, 24);
            we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, 12));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            oVar.W(-483455358);
            q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar);
            oVar.W(-1323940314);
            int i10 = oVar.P;
            l0.e1 e1VarO2 = oVar.o();
            t0.a aVarH2 = q1.v0.h(layoutWeightElement);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA2, hVar, oVar);
            l0.p.V(e1VarO2, hVar2, oVar);
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                l.c.r(i10, oVar, i10, hVar3);
            }
            l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI2 = context.getString(R.string.t_e47df28853);
                } catch (Throwable th2) {
                    objI2 = n5.i(th2);
                }
                if (objI2 instanceof vf.h) {
                    objI2 = null;
                }
                str = (String) objI2;
                if (str == null) {
                    str = "No shared servers yet";
                }
            } else {
                str = "No shared servers yet";
            }
            a7.b(str, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24015i, oVar, 384, 0, 65530);
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI = context2.getString(R.string.t_7710a152a8);
                } catch (Throwable th3) {
                    objI = n5.i(th3);
                }
                str2 = (String) (objI instanceof vf.h ? null : objI);
                if (str2 == null) {
                    str2 = "Enter an invite code or scan a QR code.";
                }
            } else {
                str2 = "Enter an invite code or scan a QR code.";
            }
            a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
            l.c.w(oVar, false, true, false, false);
            l.c.w(oVar, false, true, false, false);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    private final Object d(Object obj, Object obj2, Object obj3) {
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
                    objI = context.getString(R.string.t_e9b450d14b);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Done";
                }
            } else {
                str = "Done";
            }
            a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:144:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:168:0x0250  */
    /* JADX WARN: Code duplicated, block: B:192:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:216:0x0320  */
    /* JADX WARN: Code duplicated, block: B:240:0x0388  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:264:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:288:0x0458  */
    /* JADX WARN: Code duplicated, block: B:312:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:336:0x0528  */
    /* JADX WARN: Code duplicated, block: B:360:0x0590  */
    /* JADX WARN: Code duplicated, block: B:384:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:408:0x0660  */
    /* JADX WARN: Code duplicated, block: B:432:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:456:0x0730  */
    /* JADX WARN: Code duplicated, block: B:480:0x0798  */
    /* JADX WARN: Code duplicated, block: B:504:0x0800  */
    /* JADX WARN: Code duplicated, block: B:528:0x0868  */
    /* JADX WARN: Code duplicated, block: B:52:0x00be  */
    /* JADX WARN: Code duplicated, block: B:552:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:576:0x0938  */
    /* JADX WARN: Code duplicated, block: B:600:0x09a0  */
    /* JADX WARN: Code duplicated, block: B:624:0x0a08  */
    /* JADX WARN: Code duplicated, block: B:648:0x0a70  */
    /* JADX WARN: Code duplicated, block: B:74:0x0107  */
    /* JADX WARN: Code duplicated, block: B:98:0x0153  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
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
        String str14;
        Object objI14;
        String str15;
        Object objI15;
        String str16;
        Object objI16;
        String str17;
        Object objI17;
        String str18;
        Object objI18;
        String str19;
        Object objI19;
        String str20;
        Object objI20;
        String str21;
        Object objI21;
        String str22;
        Object objI22;
        String str23;
        Object objI23;
        String str24;
        Object objI24;
        String str25;
        Object objI25;
        String str26;
        Object objI26;
        String str27;
        Object objI27;
        switch (this.f424a) {
            case 0:
                x.b1 TextButton = (x.b1) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
                if ((iIntValue & 17) != 16 || !oVar.E()) {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_5ed4f4c1d1);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str = (String) objI;
                        if (str == null) {
                            str = "Show on map";
                        }
                    } else {
                        str = "Show on map";
                    }
                    a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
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
                            objI2 = context2.getString(R.string.t_77dfd2135f);
                        } catch (Throwable th3) {
                            objI2 = n5.i(th3);
                        }
                        if (objI2 instanceof vf.h) {
                            objI2 = null;
                        }
                        str2 = (String) objI2;
                        if (str2 == null) {
                            str2 = "Cancel";
                        }
                    } else {
                        str2 = "Cancel";
                    }
                    a7.b(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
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
                            objI3 = context3.getString(R.string.t_535b62c177);
                        } catch (Throwable th4) {
                            objI3 = n5.i(th4);
                        }
                        if (objI3 instanceof vf.h) {
                            objI3 = null;
                        }
                        str3 = (String) objI3;
                        if (str3 == null) {
                            str3 = "Delete map data";
                        }
                    } else {
                        str3 = "Delete map data";
                    }
                    a7.b(str3, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 0, 0, 131070);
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
                            objI4 = context4.getString(R.string.t_535b62c177);
                        } catch (Throwable th5) {
                            objI4 = n5.i(th5);
                        }
                        if (objI4 instanceof vf.h) {
                            objI4 = null;
                        }
                        str4 = (String) objI4;
                        if (str4 == null) {
                            str4 = "Delete map data";
                        }
                    } else {
                        str4 = "Delete map data";
                    }
                    a7.b(str4, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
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
                            objI5 = context5.getString(R.string.t_77dfd2135f);
                        } catch (Throwable th6) {
                            objI5 = n5.i(th6);
                        }
                        if (objI5 instanceof vf.h) {
                            objI5 = null;
                        }
                        str5 = (String) objI5;
                        if (str5 == null) {
                            str5 = "Cancel";
                        }
                    } else {
                        str5 = "Cancel";
                    }
                    a7.b(str5, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar5, 0, 0, 131070);
                    break;
                } else {
                    oVar5.Q();
                }
                return vf.r.f34459a;
            case 5:
                x.b1 TextButton6 = (x.b1) obj;
                l0.o oVar6 = (l0.o) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton6, "$this$TextButton");
                if ((iIntValue6 & 17) != 16 || !oVar6.E()) {
                    Context context6 = qf.c.f30553c;
                    if (context6 != null) {
                        try {
                            objI6 = context6.getString(R.string.t_efc007a393);
                        } catch (Throwable th7) {
                            objI6 = n5.i(th7);
                        }
                        if (objI6 instanceof vf.h) {
                            objI6 = null;
                        }
                        str6 = (String) objI6;
                        if (str6 == null) {
                            str6 = "Save";
                        }
                    } else {
                        str6 = "Save";
                    }
                    a7.b(str6, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar6, 0, 0, 131070);
                    break;
                } else {
                    oVar6.Q();
                }
                return vf.r.f34459a;
            case 6:
                x.b1 TextButton7 = (x.b1) obj;
                l0.o oVar7 = (l0.o) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton7, "$this$TextButton");
                if ((iIntValue7 & 17) != 16 || !oVar7.E()) {
                    Context context7 = qf.c.f30553c;
                    if (context7 != null) {
                        try {
                            objI7 = context7.getString(R.string.t_77dfd2135f);
                        } catch (Throwable th8) {
                            objI7 = n5.i(th8);
                        }
                        if (objI7 instanceof vf.h) {
                            objI7 = null;
                        }
                        str7 = (String) objI7;
                        if (str7 == null) {
                            str7 = "Cancel";
                        }
                    } else {
                        str7 = "Cancel";
                    }
                    a7.b(str7, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 0, 0, 131070);
                    break;
                } else {
                    oVar7.Q();
                }
                return vf.r.f34459a;
            case 7:
                x.b1 TextButton8 = (x.b1) obj;
                l0.o oVar8 = (l0.o) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton8, "$this$TextButton");
                if ((iIntValue8 & 17) != 16 || !oVar8.E()) {
                    Context context8 = qf.c.f30553c;
                    if (context8 != null) {
                        try {
                            objI8 = context8.getString(R.string.t_2303581699);
                        } catch (Throwable th9) {
                            objI8 = n5.i(th9);
                        }
                        if (objI8 instanceof vf.h) {
                            objI8 = null;
                        }
                        str8 = (String) objI8;
                        if (str8 == null) {
                            str8 = "Delete place";
                        }
                    } else {
                        str8 = "Delete place";
                    }
                    a7.b(str8, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar8, 384, 0, 131066);
                    break;
                } else {
                    oVar8.Q();
                }
                return vf.r.f34459a;
            case 8:
                x.b1 TextButton9 = (x.b1) obj;
                l0.o oVar9 = (l0.o) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton9, "$this$TextButton");
                if ((iIntValue9 & 17) != 16 || !oVar9.E()) {
                    Context context9 = qf.c.f30553c;
                    if (context9 != null) {
                        try {
                            objI9 = context9.getString(R.string.t_37a460a1de);
                        } catch (Throwable th10) {
                            objI9 = n5.i(th10);
                        }
                        if (objI9 instanceof vf.h) {
                            objI9 = null;
                        }
                        str9 = (String) objI9;
                        if (str9 == null) {
                            str9 = "Add server";
                        }
                    } else {
                        str9 = "Add server";
                    }
                    a7.b(str9, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar9, 0, 0, 131070);
                    break;
                } else {
                    oVar9.Q();
                }
                return vf.r.f34459a;
            case 9:
                x.b1 TextButton10 = (x.b1) obj;
                l0.o oVar10 = (l0.o) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton10, "$this$TextButton");
                if ((iIntValue10 & 17) != 16 || !oVar10.E()) {
                    Context context10 = qf.c.f30553c;
                    if (context10 != null) {
                        try {
                            objI10 = context10.getString(R.string.t_b59cf9ed55);
                        } catch (Throwable th11) {
                            objI10 = n5.i(th11);
                        }
                        if (objI10 instanceof vf.h) {
                            objI10 = null;
                        }
                        str10 = (String) objI10;
                        if (str10 == null) {
                            str10 = "Decline";
                        }
                    } else {
                        str10 = "Decline";
                    }
                    a7.b(str10, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar10, 0, 0, 131070);
                    break;
                } else {
                    oVar10.Q();
                }
                return vf.r.f34459a;
            case 10:
                x.b1 TextButton11 = (x.b1) obj;
                l0.o oVar11 = (l0.o) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton11, "$this$TextButton");
                if ((iIntValue11 & 17) != 16 || !oVar11.E()) {
                    Context context11 = qf.c.f30553c;
                    if (context11 != null) {
                        try {
                            objI11 = context11.getString(R.string.hr_leave);
                        } catch (Throwable th12) {
                            objI11 = n5.i(th12);
                        }
                        if (objI11 instanceof vf.h) {
                            objI11 = null;
                        }
                        str11 = (String) objI11;
                        if (str11 == null) {
                            str11 = "Remove";
                        }
                    } else {
                        str11 = "Remove";
                    }
                    a7.b(str11, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar11, 384, 0, 131066);
                    break;
                } else {
                    oVar11.Q();
                }
                return vf.r.f34459a;
            case 11:
                x.b1 TextButton12 = (x.b1) obj;
                l0.o oVar12 = (l0.o) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton12, "$this$TextButton");
                if ((iIntValue12 & 17) != 16 || !oVar12.E()) {
                    Context context12 = qf.c.f30553c;
                    if (context12 != null) {
                        try {
                            objI12 = context12.getString(R.string.t_77dfd2135f);
                        } catch (Throwable th13) {
                            objI12 = n5.i(th13);
                        }
                        if (objI12 instanceof vf.h) {
                            objI12 = null;
                        }
                        str12 = (String) objI12;
                        if (str12 == null) {
                            str12 = "Cancel";
                        }
                    } else {
                        str12 = "Cancel";
                    }
                    a7.b(str12, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar12, 0, 0, 131070);
                    break;
                } else {
                    oVar12.Q();
                }
                return vf.r.f34459a;
            case 12:
                x.b1 TextButton13 = (x.b1) obj;
                l0.o oVar13 = (l0.o) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton13, "$this$TextButton");
                if ((iIntValue13 & 17) != 16 || !oVar13.E()) {
                    Context context13 = qf.c.f30553c;
                    if (context13 != null) {
                        try {
                            objI13 = context13.getString(R.string.hr_leave_button);
                        } catch (Throwable th14) {
                            objI13 = n5.i(th14);
                        }
                        if (objI13 instanceof vf.h) {
                            objI13 = null;
                        }
                        str13 = (String) objI13;
                        if (str13 == null) {
                            str13 = "Remove from my list";
                        }
                    } else {
                        str13 = "Remove from my list";
                    }
                    a7.b(str13, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar13, 384, 0, 131066);
                    break;
                } else {
                    oVar13.Q();
                }
                return vf.r.f34459a;
            case 13:
                x.b1 TextButton14 = (x.b1) obj;
                l0.o oVar14 = (l0.o) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton14, "$this$TextButton");
                if ((iIntValue14 & 17) != 16 || !oVar14.E()) {
                    Context context14 = qf.c.f30553c;
                    if (context14 != null) {
                        try {
                            objI14 = context14.getString(R.string.t_2e02623966);
                        } catch (Throwable th15) {
                            objI14 = n5.i(th15);
                        }
                        if (objI14 instanceof vf.h) {
                            objI14 = null;
                        }
                        str14 = (String) objI14;
                        if (str14 == null) {
                            str14 = "Continue";
                        }
                    } else {
                        str14 = "Continue";
                    }
                    a7.b(str14, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar14, 0, 0, 131070);
                    break;
                } else {
                    oVar14.Q();
                }
                return vf.r.f34459a;
            case 14:
                x.b1 TextButton15 = (x.b1) obj;
                l0.o oVar15 = (l0.o) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton15, "$this$TextButton");
                if ((iIntValue15 & 17) != 16 || !oVar15.E()) {
                    Context context15 = qf.c.f30553c;
                    if (context15 != null) {
                        try {
                            objI15 = context15.getString(R.string.t_77dfd2135f);
                        } catch (Throwable th16) {
                            objI15 = n5.i(th16);
                        }
                        if (objI15 instanceof vf.h) {
                            objI15 = null;
                        }
                        str15 = (String) objI15;
                        if (str15 == null) {
                            str15 = "Cancel";
                        }
                    } else {
                        str15 = "Cancel";
                    }
                    a7.b(str15, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar15, 0, 0, 131070);
                    break;
                } else {
                    oVar15.Q();
                }
                return vf.r.f34459a;
            case 15:
                x.b1 TextButton16 = (x.b1) obj;
                l0.o oVar16 = (l0.o) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton16, "$this$TextButton");
                if ((iIntValue16 & 17) != 16 || !oVar16.E()) {
                    Context context16 = qf.c.f30553c;
                    if (context16 != null) {
                        try {
                            objI16 = context16.getString(R.string.hr_ask_yes);
                        } catch (Throwable th17) {
                            objI16 = n5.i(th17);
                        }
                        if (objI16 instanceof vf.h) {
                            objI16 = null;
                        }
                        str16 = (String) objI16;
                        if (str16 == null) {
                            str16 = "Allow notices";
                        }
                    } else {
                        str16 = "Allow notices";
                    }
                    a7.b(str16, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar16, 0, 0, 131070);
                    break;
                } else {
                    oVar16.Q();
                }
                return vf.r.f34459a;
            case 16:
                x.b1 TextButton17 = (x.b1) obj;
                l0.o oVar17 = (l0.o) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton17, "$this$TextButton");
                if ((iIntValue17 & 17) != 16 || !oVar17.E()) {
                    Context context17 = qf.c.f30553c;
                    if (context17 != null) {
                        try {
                            objI17 = context17.getString(R.string.t_56e2f5d363);
                        } catch (Throwable th18) {
                            objI17 = n5.i(th18);
                        }
                        if (objI17 instanceof vf.h) {
                            objI17 = null;
                        }
                        str17 = (String) objI17;
                        if (str17 == null) {
                            str17 = "Later";
                        }
                    } else {
                        str17 = "Later";
                    }
                    a7.b(str17, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar17, 0, 0, 131070);
                    break;
                } else {
                    oVar17.Q();
                }
                return vf.r.f34459a;
            case 17:
                x.b1 TextButton18 = (x.b1) obj;
                l0.o oVar18 = (l0.o) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton18, "$this$TextButton");
                if ((iIntValue18 & 17) != 16 || !oVar18.E()) {
                    Context context18 = qf.c.f30553c;
                    if (context18 != null) {
                        try {
                            objI18 = context18.getString(R.string.t_7635958a91);
                        } catch (Throwable th19) {
                            objI18 = n5.i(th19);
                        }
                        if (objI18 instanceof vf.h) {
                            objI18 = null;
                        }
                        str18 = (String) objI18;
                        if (str18 == null) {
                            str18 = "Create invitation";
                        }
                    } else {
                        str18 = "Create invitation";
                    }
                    a7.b(str18, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar18, 0, 0, 131070);
                    break;
                } else {
                    oVar18.Q();
                }
                return vf.r.f34459a;
            case 18:
                x.b1 TextButton19 = (x.b1) obj;
                l0.o oVar19 = (l0.o) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton19, "$this$TextButton");
                if ((iIntValue19 & 17) != 16 || !oVar19.E()) {
                    Context context19 = qf.c.f30553c;
                    if (context19 != null) {
                        try {
                            objI19 = context19.getString(R.string.t_e9b450d14b);
                        } catch (Throwable th20) {
                            objI19 = n5.i(th20);
                        }
                        if (objI19 instanceof vf.h) {
                            objI19 = null;
                        }
                        str19 = (String) objI19;
                        if (str19 == null) {
                            str19 = "Done";
                        }
                    } else {
                        str19 = "Done";
                    }
                    a7.b(str19, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar19, 0, 0, 131070);
                    break;
                } else {
                    oVar19.Q();
                }
                return vf.r.f34459a;
            case 19:
                x.b1 TextButton20 = (x.b1) obj;
                l0.o oVar20 = (l0.o) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton20, "$this$TextButton");
                if ((iIntValue20 & 17) != 16 || !oVar20.E()) {
                    Context context20 = qf.c.f30553c;
                    if (context20 != null) {
                        try {
                            objI20 = context20.getString(R.string.hr_manage);
                        } catch (Throwable th21) {
                            objI20 = n5.i(th21);
                        }
                        if (objI20 instanceof vf.h) {
                            objI20 = null;
                        }
                        str20 = (String) objI20;
                        if (str20 == null) {
                            str20 = "Manage players";
                        }
                    } else {
                        str20 = "Manage players";
                    }
                    a7.b(str20, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar20, 0, 0, 131070);
                    break;
                } else {
                    oVar20.Q();
                }
                return vf.r.f34459a;
            case 20:
                x.b1 TextButton21 = (x.b1) obj;
                l0.o oVar21 = (l0.o) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton21, "$this$TextButton");
                if ((iIntValue21 & 17) != 16 || !oVar21.E()) {
                    Context context21 = qf.c.f30553c;
                    if (context21 != null) {
                        try {
                            objI21 = context21.getString(R.string.t_9f5cd8a2e8);
                        } catch (Throwable th22) {
                            objI21 = n5.i(th22);
                        }
                        if (objI21 instanceof vf.h) {
                            objI21 = null;
                        }
                        str21 = (String) objI21;
                        if (str21 == null) {
                            str21 = "Retry";
                        }
                    } else {
                        str21 = "Retry";
                    }
                    a7.b(str21, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar21, 384, 0, 131066);
                    break;
                } else {
                    oVar21.Q();
                }
                return vf.r.f34459a;
            case 21:
                y.c item = (y.c) obj;
                l0.o oVar22 = (l0.o) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue22 & 17) != 16 || !oVar22.E()) {
                    Context context22 = qf.c.f30553c;
                    if (context22 != null) {
                        try {
                            objI22 = context22.getString(R.string.t_f3202fc1d3);
                        } catch (Throwable th23) {
                            objI22 = n5.i(th23);
                        }
                        if (objI22 instanceof vf.h) {
                            objI22 = null;
                        }
                        str22 = (String) objI22;
                        if (str22 == null) {
                            str22 = "Only you have access";
                        }
                    } else {
                        str22 = "Only you have access";
                    }
                    of.l.f(str22, x5.j(), of.k.f28743u, of.k.f28725b, null, null, oVar22, 3456, 48);
                    break;
                } else {
                    oVar22.Q();
                }
                return vf.r.f34459a;
            case 22:
                y.c item2 = (y.c) obj;
                l0.o oVar23 = (l0.o) obj2;
                int iIntValue23 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item2, "$this$item");
                if ((iIntValue23 & 17) != 16 || !oVar23.E()) {
                    Context context23 = qf.c.f30553c;
                    if (context23 != null) {
                        try {
                            objI23 = context23.getString(R.string.t_656e12c3c5);
                        } catch (Throwable th24) {
                            objI23 = n5.i(th24);
                        }
                        if (objI23 instanceof vf.h) {
                            objI23 = null;
                        }
                        str23 = (String) objI23;
                        if (str23 == null) {
                            str23 = "Active invitations";
                        }
                    } else {
                        str23 = "Active invitations";
                    }
                    bf.a.k(str23, oVar23, 0);
                    break;
                } else {
                    oVar23.Q();
                }
                return vf.r.f34459a;
            case 23:
                y.c item3 = (y.c) obj;
                l0.o oVar24 = (l0.o) obj2;
                int iIntValue24 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item3, "$this$item");
                if ((iIntValue24 & 17) != 16 || !oVar24.E()) {
                    Context context24 = qf.c.f30553c;
                    if (context24 != null) {
                        try {
                            objI24 = context24.getString(R.string.t_d05cdbe472);
                        } catch (Throwable th25) {
                            objI24 = n5.i(th25);
                        }
                        if (objI24 instanceof vf.h) {
                            objI24 = null;
                        }
                        str24 = (String) objI24;
                        if (str24 == null) {
                            str24 = "No active invitations";
                        }
                    } else {
                        str24 = "No active invitations";
                    }
                    of.l.f(str24, v6.a.j(), of.k.f28743u, of.k.f28725b, null, null, oVar24, 3456, 48);
                    break;
                } else {
                    oVar24.Q();
                }
                return vf.r.f34459a;
            case 24:
                y.c item4 = (y.c) obj;
                l0.o oVar25 = (l0.o) obj2;
                int iIntValue25 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item4, "$this$item");
                if ((iIntValue25 & 17) != 16 || !oVar25.E()) {
                    Context context25 = qf.c.f30553c;
                    if (context25 != null) {
                        try {
                            objI25 = context25.getString(R.string.t_267332e1af);
                        } catch (Throwable th26) {
                            objI25 = n5.i(th26);
                        }
                        if (objI25 instanceof vf.h) {
                            objI25 = null;
                        }
                        str25 = (String) objI25;
                        if (str25 == null) {
                            str25 = "My servers";
                        }
                    } else {
                        str25 = "My servers";
                    }
                    bf.a.k(str25, oVar25, 0);
                    break;
                } else {
                    oVar25.Q();
                }
                return vf.r.f34459a;
            case 25:
                y.c item5 = (y.c) obj;
                l0.o oVar26 = (l0.o) obj2;
                int iIntValue26 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item5, "$this$item");
                if ((iIntValue26 & 17) != 16 || !oVar26.E()) {
                    Context context26 = qf.c.f30553c;
                    if (context26 != null) {
                        try {
                            objI26 = context26.getString(R.string.t_f40ca84f04);
                        } catch (Throwable th27) {
                            objI26 = n5.i(th27);
                        }
                        if (objI26 instanceof vf.h) {
                            objI26 = null;
                        }
                        str26 = (String) objI26;
                        if (str26 == null) {
                            str26 = "Shared with me";
                        }
                    } else {
                        str26 = "Shared with me";
                    }
                    bf.a.k(str26, oVar26, 0);
                    break;
                } else {
                    oVar26.Q();
                }
                return vf.r.f34459a;
            case 26:
                return c(obj, obj2, obj3);
            case 27:
                return b(obj, obj2, obj3);
            case 28:
                return d(obj, obj2, obj3);
            default:
                x.b1 TextButton22 = (x.b1) obj;
                l0.o oVar27 = (l0.o) obj2;
                int iIntValue27 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton22, "$this$TextButton");
                if ((iIntValue27 & 17) != 16 || !oVar27.E()) {
                    Context context27 = qf.c.f30553c;
                    if (context27 != null) {
                        try {
                            objI27 = context27.getString(R.string.hr_share_invite);
                        } catch (Throwable th28) {
                            objI27 = n5.i(th28);
                        }
                        if (objI27 instanceof vf.h) {
                            objI27 = null;
                        }
                        str27 = (String) objI27;
                        if (str27 == null) {
                            str27 = "Share invitation";
                        }
                    } else {
                        str27 = "Share invitation";
                    }
                    a7.b(str27, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar27, 0, 0, 131070);
                    break;
                } else {
                    oVar27.Q();
                }
                return vf.r.f34459a;
        }
    }
}
