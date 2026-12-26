package ef;

import android.content.Context;
import cf.ii;
import cf.n5;
import cf.rc;
import com.fatfrog.mchost.R;
import j0.a7;
import j0.c7;
import j0.d7;
import lf.q6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k0 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f21011b;

    public /* synthetic */ k0(String str, int i4) {
        this.f21010a = i4;
        this.f21011b = str;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:166:0x0432  */
    /* JADX WARN: Code duplicated, block: B:181:0x0451  */
    /* JADX WARN: Code duplicated, block: B:92:0x0285  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        Object objI;
        Object objI2;
        String str2;
        Object objI3;
        Object objI4;
        switch (this.f21010a) {
            case 0:
                String str3 = this.f21011b;
                y.c item = (y.c) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                } else {
                    a7.b(str3, null, p1.M(str3), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24016k, oVar, 0, 0, 65530);
                }
                break;
            case 1:
                String str4 = this.f21011b;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f((x.b1) obj, "$this$OutlinedButton");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    a7.b(str4, null, 0L, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 196608, 0, 131038);
                }
                break;
            case 2:
                String str5 = this.f21011b;
                x.b1 Button = (x.b1) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button, "$this$Button");
                if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    a7.b(qf.c.b(new Object[]{str5}, R.string.win_week_offer_buy, "Buy 7 days for %1$s"), null, 0L, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 196608, 0, 131038);
                }
                break;
            case 3:
                String str6 = this.f21011b;
                x.b1 TextButton = (x.b1) obj;
                l0.o oVar4 = (l0.o) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
                if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    a7.b(str6, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
                }
                break;
            case 4:
                String str7 = this.f21011b;
                l0.o oVar5 = (l0.o) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f((x.b1) obj, "<this>");
                if ((iIntValue5 & 17) == 16 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    h1.f fVarQ = ii.q();
                    x0.l lVar = x0.l.f35300a;
                    of.f0.g(fVarQ, null, androidx.compose.foundation.layout.c.l(lVar, 18), 0L, oVar5, 432, 8);
                    we.c.c(oVar5, androidx.compose.foundation.layout.c.o(lVar, 6));
                    a7.b(str7, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, oVar5, 0, 3456, 118782);
                }
                break;
            case 5:
                String str8 = this.f21011b;
                y.c item2 = (y.c) obj;
                l0.o oVar6 = (l0.o) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item2, "$this$item");
                if ((iIntValue6 & 17) == 16 && oVar6.E()) {
                    oVar6.Q();
                } else {
                    a7.b(str8, null, ((j0.i1) oVar6.l(j0.k1.f24278a)).f24222w, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar6, 0, 0, 131066);
                }
                break;
            case 6:
                String str9 = this.f21011b;
                y.c item3 = (y.c) obj;
                l0.o oVar7 = (l0.o) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item3, "$this$item");
                if ((iIntValue7 & 17) == 16 && oVar7.E()) {
                    oVar7.Q();
                } else {
                    if (str9 != null) {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI2 = context.getString(R.string.cf_no_server_pack);
                            } catch (Throwable th2) {
                                objI2 = n5.i(th2);
                            }
                            str = (String) (objI2 instanceof vf.h ? null : objI2);
                            if (str == null) {
                                str = "This modpack has no official server pack. McHost installs only server packs published by the author.";
                            }
                        } else {
                            str = "This modpack has no official server pack. McHost installs only server packs published by the author.";
                        }
                    } else {
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI = context2.getString(R.string.t_81e0e69aca);
                            } catch (Throwable th3) {
                                objI = n5.i(th3);
                            }
                            str = (String) (objI instanceof vf.h ? null : objI);
                            if (str == null) {
                                str = "No stable .mrpack releases match this device's supported loader and Java versions.";
                            }
                        } else {
                            str = "No stable .mrpack releases match this device's supported loader and Java versions.";
                        }
                    }
                    a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 0, 0, 131070);
                }
                break;
            case 7:
                String str10 = this.f21011b;
                y.c item4 = (y.c) obj;
                l0.o oVar8 = (l0.o) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item4, "$this$item");
                if ((iIntValue8 & 17) == 16 && oVar8.E()) {
                    oVar8.Q();
                } else {
                    of.l.f(str10, rc.q(), of.k.f28748z, of.k.f28741s, t1.f0.A(x0.l.f35300a, "pack_too_weak"), ((c7) oVar8.l(d7.f24060a)).f24015i, oVar8, 28032, 0);
                }
                break;
            case 8:
                String str11 = this.f21011b;
                x.b1 TextButton2 = (x.b1) obj;
                l0.o oVar9 = (l0.o) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton2, "$this$TextButton");
                if ((iIntValue9 & 17) == 16 && oVar9.E()) {
                    oVar9.Q();
                } else {
                    a7.b(qf.c.b(new Object[]{str11}, R.string.rp_disable_retry, "Switch off %1$s and try again"), null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar9, 384, 0, 131066);
                }
                break;
            case 9:
                String str12 = this.f21011b;
                x.b1 OutlinedButton = (x.b1) obj;
                l0.o oVar10 = (l0.o) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(OutlinedButton, "$this$OutlinedButton");
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= oVar10.g(OutlinedButton) ? 4 : 2;
                }
                if ((iIntValue10 & 19) == 18 && oVar10.E()) {
                    oVar10.Q();
                } else {
                    String strN0 = lf.x.N0(str12);
                    long j = q6.f27456a;
                    a7.b(strN0, OutlinedButton.b(1.0f, true), j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar10.l(d7.f24060a)).f24017l, oVar10, 384, 0, 65528);
                    of.f0.g(v6.a.g(), null, null, j, oVar10, 3120, 4);
                }
                break;
            case 10:
                String str13 = this.f21011b;
                x.b1 TextButton3 = (x.b1) obj;
                l0.o oVar11 = (l0.o) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton3, "$this$TextButton");
                if ((iIntValue11 & 17) == 16 && oVar11.E()) {
                    oVar11.Q();
                } else {
                    if (str13 != null) {
                        Context context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI4 = context3.getString(R.string.t_b52b36b726);
                            } catch (Throwable th4) {
                                objI4 = n5.i(th4);
                            }
                            str2 = (String) (objI4 instanceof vf.h ? null : objI4);
                            if (str2 == null) {
                                str2 = "Back";
                            }
                        } else {
                            str2 = "Back";
                        }
                    } else {
                        Context context4 = qf.c.f30553c;
                        if (context4 != null) {
                            try {
                                objI3 = context4.getString(R.string.t_bbfa773e5a);
                            } catch (Throwable th5) {
                                objI3 = n5.i(th5);
                            }
                            str2 = (String) (objI3 instanceof vf.h ? null : objI3);
                            if (str2 == null) {
                                str2 = "Close";
                            }
                        } else {
                            str2 = "Close";
                        }
                    }
                    a7.b(str2, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar11, 384, 0, 131066);
                }
                break;
            case 11:
                String str14 = this.f21011b;
                y.c item5 = (y.c) obj;
                l0.o oVar12 = (l0.o) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item5, "$this$item");
                if ((iIntValue12 & 17) == 16 && oVar12.E()) {
                    oVar12.Q();
                } else {
                    a7.b(str14, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar12, 384, 0, 131066);
                }
                break;
            case 12:
                String str15 = this.f21011b;
                y.c item6 = (y.c) obj;
                l0.o oVar13 = (l0.o) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item6, "$this$item");
                if ((iIntValue13 & 17) == 16 && oVar13.E()) {
                    oVar13.Q();
                } else {
                    a7.b(str15, null, sg.r.Y(str15, "Enabled", false) ? of.k.f28729f : of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar13.l(d7.f24060a)).f24017l, oVar13, 0, 0, 65530);
                }
                break;
            case 13:
                String str16 = this.f21011b;
                y.c item7 = (y.c) obj;
                l0.o oVar14 = (l0.o) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item7, "$this$item");
                if ((iIntValue14 & 17) == 16 && oVar14.E()) {
                    oVar14.Q();
                } else {
                    a7.b(str16, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar14.l(d7.f24060a)).f24017l, oVar14, 384, 0, 65530);
                }
                break;
            case 14:
                String str17 = this.f21011b;
                y.c item8 = (y.c) obj;
                l0.o oVar15 = (l0.o) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item8, "$this$item");
                if ((iIntValue15 & 17) == 16 && oVar15.E()) {
                    oVar15.Q();
                } else {
                    a7.b(str17, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar15, 384, 0, 131066);
                }
                break;
            case 15:
                String str18 = this.f21011b;
                y.c item9 = (y.c) obj;
                l0.o oVar16 = (l0.o) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item9, "$this$item");
                if ((iIntValue16 & 17) == 16 && oVar16.E()) {
                    oVar16.Q();
                } else {
                    a7.b(qf.c.b(new Object[]{str18}, R.string.cf_no_release, "No stable release for Minecraft %1$s on CurseForge."), null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar16, 384, 0, 131066);
                }
                break;
            case 16:
                String str19 = this.f21011b;
                x.b1 TextButton4 = (x.b1) obj;
                l0.o oVar17 = (l0.o) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton4, "$this$TextButton");
                if ((iIntValue17 & 17) == 16 && oVar17.E()) {
                    oVar17.Q();
                } else {
                    a7.b(str19, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar17, 384, 0, 131066);
                }
                break;
            default:
                String str20 = this.f21011b;
                y.c item10 = (y.c) obj;
                l0.o oVar18 = (l0.o) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item10, "$this$item");
                if ((iIntValue18 & 17) == 16 && oVar18.E()) {
                    oVar18.Q();
                } else {
                    a7.b(str20, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar18, 384, 0, 131066);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
