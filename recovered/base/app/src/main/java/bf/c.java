package bf;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.n5;
import cf.nj;
import cf.x5;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2356a;

    public /* synthetic */ c(int i4) {
        this.f2356a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00d6  */
    private final Object b(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        Object objI;
        y.c item = (y.c) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        kotlin.jvm.internal.m.f(item, "$this$item");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            x0.l lVar = x0.l.f35300a;
            x0.o oVarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f1153a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
            x0.f fVar = x0.b.F;
            x.d dVar = x.i.f35174a;
            x.f fVar2 = new x.f(10);
            oVar.W(693286680);
            q1.h0 h0VarA = x.a1.a(fVar2, fVar, oVar);
            oVar.W(-1323940314);
            int i4 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarN);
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
            aVarH.invoke(new l0.r1(oVar), oVar, 0);
            oVar.W(2058660585);
            of.f0.g(cf.e1.v(), null, androidx.compose.foundation.layout.c.l(lVar, 22), of.k.f28729f, oVar, 3504, 0);
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.shop2_trust);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "You pay safely through Google Play. A subscription can be cancelled any time.";
                }
            } else {
                str = "You pay safely through Google Play. A subscription can be cancelled any time.";
            }
            String str2 = str;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            a7.b(str2, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 384, 0, 65528);
            l.c.w(oVar, false, true, false, false);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    private final Object c(Object obj, Object obj2, Object obj3) {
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
                    objI = context.getString(R.string.trial_manage);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Manage or cancel in Google Play › Subscriptions";
                }
            } else {
                str = "Manage or cancel in Google Play › Subscriptions";
            }
            a7.b(str, null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24019n, oVar, 384, 0, 65530);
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
                    objI = context.getString(R.string.t_bb54db510a);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Accept";
                }
            } else {
                str = "Accept";
            }
            a7.b(str, null, d1.h0.d(4279592384L), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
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
                    objI = context.getString(R.string.t_b59cf9ed55);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Decline";
                }
            } else {
                str = "Decline";
            }
            a7.b(str, null, d1.h0.d(4279592384L), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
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
                    objI = context.getString(R.string.t_7ceacdcaab);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Privacy policy";
                }
            } else {
                str = "Privacy policy";
            }
            a7.b(str, null, d1.h0.d(4279592384L), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    private final Object i(Object obj, Object obj2, Object obj3) {
        String str;
        Object objI;
        x.b1 OutlinedButton = (x.b1) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        kotlin.jvm.internal.m.f(OutlinedButton, "$this$OutlinedButton");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.premium_nudge_later);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Not now";
                }
            } else {
                str = "Not now";
            }
            a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 196992, 0, 131034);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:137:0x0213  */
    /* JADX WARN: Code duplicated, block: B:151:0x0231  */
    /* JADX WARN: Code duplicated, block: B:176:0x0279  */
    /* JADX WARN: Code duplicated, block: B:223:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:239:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:270:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:295:0x0836  */
    /* JADX WARN: Code duplicated, block: B:320:0x08c3  */
    /* JADX WARN: Code duplicated, block: B:345:0x092c  */
    /* JADX WARN: Code duplicated, block: B:370:0x0993  */
    /* JADX WARN: Code duplicated, block: B:398:0x0ae8  */
    /* JADX WARN: Code duplicated, block: B:423:0x0b30  */
    /* JADX WARN: Code duplicated, block: B:448:0x0b99  */
    /* JADX WARN: Code duplicated, block: B:473:0x0c02  */
    /* JADX WARN: Code duplicated, block: B:498:0x0c6b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0141  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ae  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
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
        String str12;
        Object objI11;
        Object objI12;
        String str13;
        Object objI13;
        String str14;
        String str15;
        Object objI14;
        Object objI15;
        String str16;
        String str17;
        Object objI16;
        Object objI17;
        String str18;
        Object objI18;
        String str19;
        Object objI19;
        switch (this.f2356a) {
            case 0:
                x.b1 TextButton = (x.b1) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
                if ((iIntValue & 17) != 16 || !oVar.E()) {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_aa0129eb17);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        str = (String) (objI instanceof vf.h ? null : objI);
                        if (str == null) {
                            str = "Revoke invitation";
                        }
                    } else {
                        str = "Revoke invitation";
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
                            objI2 = context2.getString(R.string.t_37a460a1de);
                        } catch (Throwable th3) {
                            objI2 = n5.i(th3);
                        }
                        str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str2 == null) {
                            str2 = "Add server";
                        }
                    } else {
                        str2 = "Add server";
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
                            objI3 = context3.getString(R.string.t_b59cf9ed55);
                        } catch (Throwable th4) {
                            objI3 = n5.i(th4);
                        }
                        str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str3 == null) {
                            str3 = "Decline";
                        }
                    } else {
                        str3 = "Decline";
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
                            objI4 = context4.getString(R.string.t_77dfd2135f);
                        } catch (Throwable th5) {
                            objI4 = n5.i(th5);
                        }
                        str4 = (String) (objI4 instanceof vf.h ? null : objI4);
                        if (str4 == null) {
                            str4 = "Cancel";
                        }
                    } else {
                        str4 = "Cancel";
                    }
                    a7.b(str4, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 0, 0, 131070);
                    break;
                } else {
                    oVar4.Q();
                }
                return vf.r.f34459a;
            case 4:
                y.c item = (y.c) obj;
                l0.o oVar5 = (l0.o) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue5 & 17) != 16 || !oVar5.E()) {
                    Context context5 = qf.c.f30553c;
                    if (context5 != null) {
                        try {
                            objI5 = context5.getString(R.string.t_f6a2fe72fc);
                        } catch (Throwable th6) {
                            objI5 = n5.i(th6);
                        }
                        str5 = (String) (objI5 instanceof vf.h ? null : objI5);
                        if (str5 == null) {
                            str5 = "People with access";
                        }
                    } else {
                        str5 = "People with access";
                    }
                    a.k(str5, oVar5, 0);
                    break;
                } else {
                    oVar5.Q();
                }
                return vf.r.f34459a;
            case 5:
                Log.w("McHostPrefetch", "Download retry " + ((Integer) obj).intValue() + " at " + ((Long) obj2).longValue() + " bytes: " + ((IOException) obj3));
                break;
            case 6:
                Log.w("McHostPaper", "Paper download retry " + ((Integer) obj).intValue() + " at " + ((Long) obj2).longValue() + " bytes: " + ((IOException) obj3));
                break;
            case 7:
                ((Integer) obj).intValue();
                ((Long) obj2).longValue();
                kotlin.jvm.internal.m.f((IOException) obj3, "<unused var>");
                break;
            case 8:
                int iIntValue6 = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                IOException error = (IOException) obj3;
                kotlin.jvm.internal.m.f(error, "error");
                Log.w("McHostJava", "Java download retry " + iIntValue6 + " at " + jLongValue + " bytes: " + error);
                break;
            case 9:
                int iIntValue7 = ((Integer) obj).intValue();
                long jLongValue2 = ((Long) obj2).longValue();
                IOException error2 = (IOException) obj3;
                kotlin.jvm.internal.m.f(error2, "error");
                Log.w("McHostPaper", "Vanilla jar retry " + iIntValue7 + " at " + jLongValue2 + " bytes: " + error2);
                break;
            case 10:
                x.b1 Button = (x.b1) obj;
                l0.o oVar6 = (l0.o) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button, "$this$Button");
                if ((iIntValue8 & 17) != 16 || !oVar6.E()) {
                    Context context6 = qf.c.f30553c;
                    if (context6 != null) {
                        try {
                            objI6 = context6.getString(R.string.gift_send);
                        } catch (Throwable th7) {
                            objI6 = n5.i(th7);
                        }
                        str6 = (String) (objI6 instanceof vf.h ? null : objI6);
                        if (str6 == null) {
                            str6 = "Send to a friend";
                        }
                    } else {
                        str6 = "Send to a friend";
                    }
                    a7.b(str6, null, 0L, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar6, 196608, 0, 131038);
                    break;
                } else {
                    oVar6.Q();
                }
                return vf.r.f34459a;
            case 11:
                x.b1 TextButton5 = (x.b1) obj;
                l0.o oVar7 = (l0.o) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton5, "$this$TextButton");
                if ((iIntValue9 & 17) != 16 || !oVar7.E()) {
                    Context context7 = qf.c.f30553c;
                    if (context7 != null) {
                        try {
                            objI7 = context7.getString(R.string.gift_close);
                        } catch (Throwable th8) {
                            objI7 = n5.i(th8);
                        }
                        String str20 = (String) (objI7 instanceof vf.h ? null : objI7);
                        if (str20 == null) {
                            str7 = "Close";
                        } else {
                            str7 = str20;
                        }
                    } else {
                        str7 = "Close";
                    }
                    a7.b(str7, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 384, 0, 131066);
                    break;
                } else {
                    oVar7.Q();
                }
                return vf.r.f34459a;
            case 12:
                x.b1 OutlinedButton = (x.b1) obj;
                l0.o oVar8 = (l0.o) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(OutlinedButton, "$this$OutlinedButton");
                if ((iIntValue10 & 17) != 16 || !oVar8.E()) {
                    h1.f fVarI = nj.i();
                    long j = d1.u.f19345c;
                    x0.l lVar = x0.l.f35300a;
                    of.f0.g(fVarI, null, androidx.compose.foundation.layout.c.l(lVar, 18), j, oVar8, 3504, 0);
                    we.c.c(oVar8, androidx.compose.foundation.layout.c.o(lVar, 8));
                    Context context8 = qf.c.f30553c;
                    if (context8 != null) {
                        try {
                            objI8 = context8.getString(R.string.gift_copy);
                        } catch (Throwable th9) {
                            objI8 = n5.i(th9);
                        }
                        str8 = (String) (objI8 instanceof vf.h ? null : objI8);
                        if (str8 == null) {
                            str8 = "Copy code";
                        }
                    } else {
                        str8 = "Copy code";
                    }
                    a7.b(str8, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar8, 384, 0, 131066);
                    break;
                } else {
                    oVar8.Q();
                }
                return vf.r.f34459a;
            case 13:
                x.b1 TextButton6 = (x.b1) obj;
                l0.o oVar9 = (l0.o) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton6, "$this$TextButton");
                if ((iIntValue11 & 17) != 16 || !oVar9.E()) {
                    Context context9 = qf.c.f30553c;
                    if (context9 != null) {
                        try {
                            objI9 = context9.getString(R.string.t_bbfa773e5a);
                        } catch (Throwable th10) {
                            objI9 = n5.i(th10);
                        }
                        String str21 = (String) (objI9 instanceof vf.h ? null : objI9);
                        if (str21 == null) {
                            str9 = "Close";
                        } else {
                            str9 = str21;
                        }
                    } else {
                        str9 = "Close";
                    }
                    a7.b(str9, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar9, 384, 0, 131066);
                    break;
                } else {
                    oVar9.Q();
                }
                return vf.r.f34459a;
            case 14:
                x.b1 TextButton7 = (x.b1) obj;
                l0.o oVar10 = (l0.o) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton7, "$this$TextButton");
                if ((iIntValue12 & 17) != 16 || !oVar10.E()) {
                    Context context10 = qf.c.f30553c;
                    if (context10 != null) {
                        try {
                            objI10 = context10.getString(R.string.t_62a0278d02);
                        } catch (Throwable th11) {
                            objI10 = n5.i(th11);
                        }
                        str10 = (String) (objI10 instanceof vf.h ? null : objI10);
                        if (str10 == null) {
                            str10 = "Retry prices";
                        }
                    } else {
                        str10 = "Retry prices";
                    }
                    a7.b(str10, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar10, 0, 0, 131070);
                    break;
                } else {
                    oVar10.Q();
                }
                return vf.r.f34459a;
            case 15:
                y.c item2 = (y.c) obj;
                l0.o oVar11 = (l0.o) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item2, "$this$item");
                if ((iIntValue13 & 17) != 16 || !oVar11.E()) {
                    x0.f fVar = x0.b.F;
                    oVar11.W(693286680);
                    x0.l lVar2 = x0.l.f35300a;
                    q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar11);
                    oVar11.W(-1323940314);
                    int i4 = oVar11.P;
                    l0.e1 e1VarO = oVar11.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(lVar2);
                    oVar11.Z();
                    if (oVar11.O) {
                        oVar11.n(iVar);
                    } else {
                        oVar11.l0();
                    }
                    s1.h hVar = s1.j.f31847f;
                    l0.p.V(h0VarA, hVar, oVar11);
                    s1.h hVar2 = s1.j.f31846e;
                    l0.p.V(e1VarO, hVar2, oVar11);
                    s1.h hVar3 = s1.j.f31848g;
                    if (oVar11.O || !kotlin.jvm.internal.m.a(oVar11.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar11, i4, hVar3);
                    }
                    l.c.v(oVar11, aVarH, oVar11, 0, 2058660585);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    oVar11.W(-483455358);
                    q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar11);
                    oVar11.W(-1323940314);
                    int i10 = oVar11.P;
                    l0.e1 e1VarO2 = oVar11.o();
                    t0.a aVarH2 = q1.v0.h(layoutWeightElement);
                    oVar11.Z();
                    if (oVar11.O) {
                        oVar11.n(iVar);
                    } else {
                        oVar11.l0();
                    }
                    l0.p.V(h0VarA2, hVar, oVar11);
                    l0.p.V(e1VarO2, hVar2, oVar11);
                    if (oVar11.O || !kotlin.jvm.internal.m.a(oVar11.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar11, i10, hVar3);
                    }
                    l.c.v(oVar11, aVarH2, oVar11, 0, 2058660585);
                    Context context11 = qf.c.f30553c;
                    if (context11 != null) {
                        try {
                            objI12 = context11.getString(R.string.t_55de887092);
                        } catch (Throwable th12) {
                            objI12 = n5.i(th12);
                        }
                        if (objI12 instanceof vf.h) {
                            objI12 = null;
                        }
                        str11 = (String) objI12;
                        if (str11 == null) {
                            str11 = "Shop";
                        }
                    } else {
                        str11 = "Shop";
                    }
                    a7.b(str11, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar11.l(d7.f24060a)).f24011e, oVar11, 384, 0, 65530);
                    Context context12 = qf.c.f30553c;
                    if (context12 != null) {
                        try {
                            objI11 = context12.getString(R.string.t_d75dfb2a0a);
                        } catch (Throwable th13) {
                            objI11 = n5.i(th13);
                        }
                        str12 = (String) (objI11 instanceof vf.h ? null : objI11);
                        if (str12 == null) {
                            str12 = "Make more time for your worlds";
                        }
                    } else {
                        str12 = "Make more time for your worlds";
                    }
                    a7.b(str12, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar11.l(d7.f24060a)).f24016k, oVar11, 384, 0, 65530);
                    l.c.w(oVar11, false, true, false, false);
                    h1.f fVarB = x5.f5246e;
                    if (fVarB == null) {
                        h1.e eVar = new h1.e("Filled.Storefront", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i11 = h1.i0.f23008a;
                        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                        h1.g gVar = new h1.g(0);
                        gVar.j(21.9f, 8.89f);
                        gVar.i(-1.05f, -4.37f);
                        gVar.e(-0.22f, -0.9f, -1.0f, -1.52f, -1.91f, -1.52f);
                        gVar.f(5.05f);
                        gVar.d(4.15f, 3.0f, 3.36f, 3.63f, 3.15f, 4.52f);
                        gVar.h(2.1f, 8.89f);
                        gVar.e(-0.24f, 1.02f, -0.02f, 2.06f, 0.62f, 2.88f);
                        gVar.d(2.8f, 11.88f, 2.91f, 11.96f, 3.0f, 12.06f);
                        gVar.n(19.0f);
                        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        gVar.g(14.0f);
                        gVar.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
                        gVar.o(-6.94f);
                        gVar.e(0.09f, -0.09f, 0.2f, -0.18f, 0.28f, -0.28f);
                        gVar.d(21.92f, 10.96f, 22.15f, 9.91f, 21.9f, 8.89f);
                        gVar.c();
                        gVar.j(18.91f, 4.99f);
                        gVar.i(1.05f, 4.37f);
                        gVar.e(0.1f, 0.42f, 0.01f, 0.84f, -0.25f, 1.17f);
                        gVar.d(19.57f, 10.71f, 19.27f, 11.0f, 18.77f, 11.0f);
                        gVar.e(-0.61f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.14f, -0.49f, -1.21f, -1.14f);
                        gVar.h(16.98f, 5.0f);
                        gVar.h(18.91f, 4.99f);
                        gVar.c();
                        gVar.j(13.0f, 5.0f);
                        gVar.g(1.96f);
                        gVar.i(0.54f, 4.52f);
                        gVar.e(0.05f, 0.39f, -0.07f, 0.78f, -0.33f, 1.07f);
                        gVar.d(14.95f, 10.85f, 14.63f, 11.0f, 14.22f, 11.0f);
                        gVar.d(13.55f, 11.0f, 13.0f, 10.41f, 13.0f, 9.69f);
                        gVar.n(5.0f);
                        gVar.c();
                        gVar.j(8.49f, 9.52f);
                        gVar.h(9.04f, 5.0f);
                        gVar.f(11.0f);
                        gVar.o(4.69f);
                        gVar.d(11.0f, 10.41f, 10.45f, 11.0f, 9.71f, 11.0f);
                        gVar.e(-0.34f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.65f, -0.15f, -0.89f, -0.41f);
                        gVar.d(8.57f, 10.3f, 8.45f, 9.91f, 8.49f, 9.52f);
                        gVar.c();
                        gVar.j(4.04f, 9.36f);
                        gVar.h(5.05f, 5.0f);
                        gVar.g(1.97f);
                        gVar.h(6.44f, 9.86f);
                        gVar.d(6.36f, 10.51f, 5.84f, 11.0f, 5.23f, 11.0f);
                        gVar.e(-0.49f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.8f, -0.29f, -0.93f, -0.47f);
                        gVar.d(4.03f, 10.21f, 3.94f, 9.78f, 4.04f, 9.36f);
                        gVar.c();
                        gVar.j(5.0f, 19.0f);
                        gVar.o(-6.03f);
                        gVar.d(5.08f, 12.98f, 5.15f, 13.0f, 5.23f, 13.0f);
                        gVar.e(0.87f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.66f, -0.36f, 2.24f, -0.95f);
                        gVar.e(0.6f, 0.6f, 1.4f, 0.95f, 2.31f, 0.95f);
                        gVar.e(0.87f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.65f, -0.36f, 2.23f, -0.93f);
                        gVar.e(0.59f, 0.57f, 1.39f, 0.93f, 2.29f, 0.93f);
                        gVar.e(0.84f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.64f, -0.35f, 2.24f, -0.95f);
                        gVar.e(0.58f, 0.59f, 1.37f, 0.95f, 2.24f, 0.95f);
                        gVar.e(0.08f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.15f, -0.02f, 0.23f, -0.03f);
                        gVar.n(19.0f);
                        gVar.f(5.0f);
                        gVar.c();
                        h1.e.a(eVar, gVar.f22978a, o0Var);
                        fVarB = eVar.b();
                        x5.f5246e = fVarB;
                    }
                    of.l.e(fVarB, of.k.f28729f, of.k.f28732i, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, oVar11, 432, 24);
                    l.c.w(oVar11, false, true, false, false);
                    break;
                } else {
                    oVar11.Q();
                }
                return vf.r.f34459a;
            case 16:
                x.b1 TextButton8 = (x.b1) obj;
                l0.o oVar12 = (l0.o) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton8, "$this$TextButton");
                if ((iIntValue14 & 17) != 16 || !oVar12.E()) {
                    Context context13 = qf.c.f30553c;
                    if (context13 != null) {
                        try {
                            objI13 = context13.getString(R.string.trial_manage);
                        } catch (Throwable th14) {
                            objI13 = n5.i(th14);
                        }
                        str13 = (String) (objI13 instanceof vf.h ? null : objI13);
                        if (str13 == null) {
                            str13 = "Manage or cancel in Google Play › Subscriptions";
                        }
                    } else {
                        str13 = "Manage or cancel in Google Play › Subscriptions";
                    }
                    a7.b(str13, null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar12.l(d7.f24060a)).f24019n, oVar12, 384, 0, 65530);
                    break;
                } else {
                    oVar12.Q();
                }
                return vf.r.f34459a;
            case 17:
                y.c item3 = (y.c) obj;
                l0.o oVar13 = (l0.o) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item3, "$this$item");
                if ((iIntValue15 & 17) != 16 || !oVar13.E()) {
                    Context context14 = qf.c.f30553c;
                    if (context14 != null) {
                        try {
                            objI15 = context14.getString(R.string.shop2_once);
                        } catch (Throwable th15) {
                            objI15 = n5.i(th15);
                        }
                        if (objI15 instanceof vf.h) {
                            objI15 = null;
                        }
                        str14 = (String) objI15;
                        if (str14 == null) {
                            str14 = "One-time purchases";
                        }
                    } else {
                        str14 = "One-time purchases";
                    }
                    String str22 = str14;
                    Context context15 = qf.c.f30553c;
                    if (context15 != null) {
                        try {
                            objI14 = context15.getString(R.string.shop_week_text);
                        } catch (Throwable th16) {
                            objI14 = n5.i(th16);
                        }
                        str15 = (String) (objI14 instanceof vf.h ? null : objI14);
                        if (str15 == null) {
                            str15 = "One-time payment, no subscription";
                        }
                    } else {
                        str15 = "One-time payment, no subscription";
                    }
                    ef.p1.w(str22, str15, oVar13, 0);
                    break;
                } else {
                    oVar13.Q();
                }
                return vf.r.f34459a;
            case 18:
                y.c item4 = (y.c) obj;
                l0.o oVar14 = (l0.o) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item4, "$this$item");
                if ((iIntValue16 & 17) != 16 || !oVar14.E()) {
                    Context context16 = qf.c.f30553c;
                    if (context16 != null) {
                        try {
                            objI17 = context16.getString(R.string.gift_section_title);
                        } catch (Throwable th17) {
                            objI17 = n5.i(th17);
                        }
                        if (objI17 instanceof vf.h) {
                            objI17 = null;
                        }
                        str16 = (String) objI17;
                        if (str16 == null) {
                            str16 = "Premium as a gift";
                        }
                    } else {
                        str16 = "Premium as a gift";
                    }
                    String str23 = str16;
                    Context context17 = qf.c.f30553c;
                    if (context17 != null) {
                        try {
                            objI16 = context17.getString(R.string.gift_section_subtitle);
                        } catch (Throwable th18) {
                            objI16 = n5.i(th18);
                        }
                        str17 = (String) (objI16 instanceof vf.h ? null : objI16);
                        if (str17 == null) {
                            str17 = "For a friend you play with";
                        }
                    } else {
                        str17 = "For a friend you play with";
                    }
                    ef.p1.w(str23, str17, oVar14, 0);
                    break;
                } else {
                    oVar14.Q();
                }
                return vf.r.f34459a;
            case 19:
                return b(obj, obj2, obj3);
            case 20:
                x.b1 TextButton9 = (x.b1) obj;
                l0.o oVar15 = (l0.o) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton9, "$this$TextButton");
                if ((iIntValue17 & 17) != 16 || !oVar15.E()) {
                    Context context18 = qf.c.f30553c;
                    if (context18 != null) {
                        try {
                            objI18 = context18.getString(R.string.t_56e3badc4e);
                        } catch (Throwable th19) {
                            objI18 = n5.i(th19);
                        }
                        str18 = (String) (objI18 instanceof vf.h ? null : objI18);
                        if (str18 == null) {
                            str18 = "Refresh";
                        }
                    } else {
                        str18 = "Refresh";
                    }
                    a7.b(str18, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar15, 384, 0, 131066);
                    break;
                } else {
                    oVar15.Q();
                }
                return vf.r.f34459a;
            case 21:
                y.c item5 = (y.c) obj;
                l0.o oVar16 = (l0.o) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item5, "$this$item");
                if ((iIntValue18 & 17) == 16 && oVar16.E()) {
                    oVar16.Q();
                } else {
                    of.f0.h(androidx.compose.foundation.layout.c.f1153a, of.k.f28729f, of.k.f28727d, 0, oVar16, 438, 8);
                }
                return vf.r.f34459a;
            case 22:
                s.p AnimatedVisibility = (s.p) obj;
                ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(AnimatedVisibility, "$this$AnimatedVisibility");
                ef.p1.j(0, (l0.o) obj2);
                break;
            case 23:
                s.p AnimatedVisibility2 = (s.p) obj;
                ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(AnimatedVisibility2, "$this$AnimatedVisibility");
                ef.p1.k(0, (l0.o) obj2);
                break;
            case 24:
                return c(obj, obj2, obj3);
            case 25:
                return d(obj, obj2, obj3);
            case 26:
                return e(obj, obj2, obj3);
            case 27:
                return h(obj, obj2, obj3);
            case 28:
                return i(obj, obj2, obj3);
            default:
                x.b1 Button2 = (x.b1) obj;
                l0.o oVar17 = (l0.o) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button2, "$this$Button");
                if ((iIntValue19 & 17) != 16 || !oVar17.E()) {
                    Context context19 = qf.c.f30553c;
                    if (context19 != null) {
                        try {
                            objI19 = context19.getString(R.string.premium_nudge_try);
                        } catch (Throwable th20) {
                            objI19 = n5.i(th20);
                        }
                        str19 = (String) (objI19 instanceof vf.h ? null : objI19);
                        if (str19 == null) {
                            str19 = "See Premium";
                        }
                    } else {
                        str19 = "See Premium";
                    }
                    a7.b(str19, null, 0L, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar17, 196608, 0, 131038);
                    break;
                } else {
                    oVar17.Q();
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }
}
