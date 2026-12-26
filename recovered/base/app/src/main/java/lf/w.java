package lf;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27677a;

    public /* synthetic */ w(int i4) {
        this.f27677a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    private final Object b(Object obj, Object obj2, Object obj3) {
        String str;
        Object objI;
        y.c item = (y.c) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        kotlin.jvm.internal.m.f(item, "$this$item");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.uh_restore_none);
                } catch (Throwable th2) {
                    objI = cf.n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "There is no backup on this phone yet. McHost saves the world of a Paper server by itself while you play.";
                }
            } else {
                str = "There is no backup on this phone yet. McHost saves the world of a Paper server by itself while you play.";
            }
            j0.a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    private final Object c(Object obj, Object obj2, Object obj3) {
        String str;
        Object objI;
        y.c item = (y.c) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        kotlin.jvm.internal.m.f(item, "$this$item");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.uh_restore_pick);
                } catch (Throwable th2) {
                    objI = cf.n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Choose the server whose backup you want to restore. A new server is created; the original stays as it is.";
                }
            } else {
                str = "Choose the server whose backup you want to restore. A new server is created; the original stays as it is.";
            }
            j0.a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    private final Object d(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        Object objI;
        x.b1 OutlinedButton = (x.b1) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        kotlin.jvm.internal.m.f(OutlinedButton, "$this$OutlinedButton");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            of.f0.g(androidx.datastore.preferences.protobuf.l1.f(), null, null, 0L, oVar, 48, 12);
            we.c.c(oVar, androidx.compose.foundation.layout.c.o(x0.l.f35300a, 8));
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.t_4800b4d713);
                } catch (Throwable th2) {
                    objI = cf.n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Save checkpoint";
                }
            } else {
                str = "Save checkpoint";
            }
            j0.a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    private final Object e(Object obj, Object obj2, Object obj3) {
        String str;
        Object objI;
        y.c item = (y.c) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        kotlin.jvm.internal.m.f(item, "$this$item");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.t_0cd8841d06);
                } catch (Throwable th2) {
                    objI = cf.n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "No checkpoints yet";
                }
            } else {
                str = "No checkpoints yet";
            }
            j0.a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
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
                    objI = context.getString(R.string.t_1b63156b75);
                } catch (Throwable th2) {
                    objI = cf.n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Restore copy";
                }
            } else {
                str = "Restore copy";
            }
            j0.a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    private final Object i(Object obj, Object obj2, Object obj3) {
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
                    objI = context.getString(R.string.t_e963907dac);
                } catch (Throwable th2) {
                    objI = cf.n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Remove";
                }
            } else {
                str = "Remove";
            }
            j0.a7.b(str, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0288  */
    /* JADX WARN: Code duplicated, block: B:146:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:170:0x0356  */
    /* JADX WARN: Code duplicated, block: B:194:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:219:0x0423  */
    /* JADX WARN: Code duplicated, block: B:244:0x048d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:268:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:301:0x058c  */
    /* JADX WARN: Code duplicated, block: B:326:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:350:0x065d  */
    /* JADX WARN: Code duplicated, block: B:375:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:400:0x0731  */
    /* JADX WARN: Code duplicated, block: B:424:0x0798  */
    /* JADX WARN: Code duplicated, block: B:448:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:472:0x0862  */
    /* JADX WARN: Code duplicated, block: B:497:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:522:0x0954  */
    /* JADX WARN: Code duplicated, block: B:555:0x0a4a  */
    /* JADX WARN: Code duplicated, block: B:571:0x0aa2  */
    /* JADX WARN: Code duplicated, block: B:69:0x011f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0184  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        String str2;
        Object objI;
        Object objI2;
        String str3;
        Object objI3;
        String str4;
        Object objI4;
        Object objI5;
        String str5;
        Object objI6;
        String str6;
        Object objI7;
        String str7;
        String str8;
        Object objI8;
        String str9;
        Object objI9;
        Object objI10;
        String str10;
        String str11;
        Object objI11;
        Object objI12;
        String str12;
        Object objI13;
        String str13;
        String str14;
        Object objI14;
        String str15;
        Object objI15;
        Object objI16;
        String str16;
        Object objI17;
        String str17;
        Object objI18;
        String str18;
        String str19;
        Object objI19;
        Object objI20;
        String str20;
        Object objI21;
        String str21;
        Object objI22;
        String str22;
        switch (this.f27677a) {
            case 0:
                x.b1 SettingsRow = (x.b1) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(SettingsRow, "$this$SettingsRow");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                } else {
                    of.f0.g(cf.n5.l(), null, null, of.k.f28744v, oVar, 3120, 4);
                }
                return vf.r.f34459a;
            case 1:
                x.t BlockCard = (x.t) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(BlockCard, "$this$BlockCard");
                if ((iIntValue2 & 17) != 16 || !oVar2.E()) {
                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                    x0.e eVar = x0.b.I;
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(10);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA = x.s.a(fVar, eVar, oVar2);
                    oVar2.W(-1323940314);
                    int i4 = oVar2.P;
                    l0.e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(fillElement);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar2, i4, hVar);
                    }
                    aVarH.invoke(new l0.r1(oVar2), oVar2, 0);
                    oVar2.W(2058660585);
                    of.l.e(cf.n5.m(), of.k.f28729f, of.k.f28732i, null, 64, oVar2, 25008, 8);
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI2 = context.getString(R.string.sst_empty_title);
                        } catch (Throwable th2) {
                            objI2 = cf.n5.i(th2);
                        }
                        if (objI2 instanceof vf.h) {
                            objI2 = null;
                        }
                        str = (String) objI2;
                        if (str == null) {
                            str = "Nobody has played yet";
                        }
                    } else {
                        str = "Nobody has played yet";
                    }
                    j0.a7.b(str, null, of.k.f28742t, 0L, f2.s.D, null, 0L, new l2.i(3), 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24014h, oVar2, 196992, 0, 64986);
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI = context2.getString(R.string.sst_empty_text);
                        } catch (Throwable th3) {
                            objI = cf.n5.i(th3);
                        }
                        str2 = (String) (objI instanceof vf.h ? null : objI);
                        if (str2 == null) {
                            str2 = "Start the server and invite friends. Play time, records and the player ranking appear here after the first game.";
                        }
                    } else {
                        str2 = "Start the server and invite friends. Play time, records and the player ranking appear here after the first game.";
                    }
                    j0.a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, new l2.i(3), 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24016k, oVar2, 384, 0, 65018);
                    l.c.w(oVar2, false, true, false, false);
                    break;
                } else {
                    oVar2.Q();
                }
                return vf.r.f34459a;
            case 2:
                x.b1 TextButton = (x.b1) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
                if ((iIntValue3 & 17) != 16 || !oVar3.E()) {
                    h1.f fVarC = cf.l3.C();
                    x0.l lVar = x0.l.f35300a;
                    of.f0.g(fVarC, null, androidx.compose.foundation.layout.c.l(lVar, 16), 0L, oVar3, 432, 8);
                    we.c.c(oVar3, androidx.compose.foundation.layout.c.o(lVar, 4));
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI3 = context3.getString(R.string.eula_read_full);
                        } catch (Throwable th4) {
                            objI3 = cf.n5.i(th4);
                        }
                        str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str3 == null) {
                            str3 = "Read the Minecraft EULA";
                        }
                    } else {
                        str3 = "Read the Minecraft EULA";
                    }
                    j0.a7.b(str3, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 0, 0, 131070);
                    break;
                } else {
                    oVar3.Q();
                }
                return vf.r.f34459a;
            case 3:
                x.b1 TextButton2 = (x.b1) obj;
                l0.o oVar4 = (l0.o) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton2, "$this$TextButton");
                if ((iIntValue4 & 17) != 16 || !oVar4.E()) {
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI4 = context4.getString(R.string.uh_start_more);
                        } catch (Throwable th5) {
                            objI4 = cf.n5.i(th5);
                        }
                        str4 = (String) (objI4 instanceof vf.h ? null : objI4);
                        if (str4 == null) {
                            str4 = "More options";
                        }
                    } else {
                        str4 = "More options";
                    }
                    j0.a7.b(str4, null, q6.f27456a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
                    break;
                } else {
                    oVar4.Q();
                }
                return vf.r.f34459a;
            case 4:
                x.b1 TextButton3 = (x.b1) obj;
                l0.o oVar5 = (l0.o) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton3, "$this$TextButton");
                if ((iIntValue5 & 17) != 16 || !oVar5.E()) {
                    Context context5 = qf.c.f30553c;
                    if (context5 != null) {
                        try {
                            objI5 = context5.getString(R.string.t_bbfa773e5a);
                        } catch (Throwable th6) {
                            objI5 = cf.n5.i(th6);
                        }
                        String str23 = (String) (objI5 instanceof vf.h ? null : objI5);
                        if (str23 == null) {
                            str5 = "Close";
                        } else {
                            str5 = str23;
                        }
                    } else {
                        str5 = "Close";
                    }
                    j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar5, 384, 0, 131066);
                    break;
                } else {
                    oVar5.Q();
                }
                return vf.r.f34459a;
            case 5:
                x.b1 TextButton4 = (x.b1) obj;
                l0.o oVar6 = (l0.o) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton4, "$this$TextButton");
                if ((iIntValue6 & 17) != 16 || !oVar6.E()) {
                    Context context6 = qf.c.f30553c;
                    if (context6 != null) {
                        try {
                            objI6 = context6.getString(R.string.t_bbfa773e5a);
                        } catch (Throwable th7) {
                            objI6 = cf.n5.i(th7);
                        }
                        String str24 = (String) (objI6 instanceof vf.h ? null : objI6);
                        if (str24 == null) {
                            str6 = "Close";
                        } else {
                            str6 = str24;
                        }
                    } else {
                        str6 = "Close";
                    }
                    j0.a7.b(str6, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar6, 384, 0, 131066);
                    break;
                } else {
                    oVar6.Q();
                }
                return vf.r.f34459a;
            case 6:
                x.b1 TextButton5 = (x.b1) obj;
                l0.o oVar7 = (l0.o) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton5, "$this$TextButton");
                if ((iIntValue7 & 17) != 16 || !oVar7.E()) {
                    Context context7 = qf.c.f30553c;
                    if (context7 != null) {
                        try {
                            objI7 = context7.getString(R.string.t_bbfa773e5a);
                        } catch (Throwable th8) {
                            objI7 = cf.n5.i(th8);
                        }
                        String str25 = (String) (objI7 instanceof vf.h ? null : objI7);
                        if (str25 == null) {
                            str7 = "Close";
                        } else {
                            str7 = str25;
                        }
                    } else {
                        str7 = "Close";
                    }
                    j0.a7.b(str7, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 384, 0, 131066);
                    break;
                } else {
                    oVar7.Q();
                }
                return vf.r.f34459a;
            case 7:
                x.b1 TextButton6 = (x.b1) obj;
                l0.o oVar8 = (l0.o) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton6, "$this$TextButton");
                if ((iIntValue8 & 17) != 16 || !oVar8.E()) {
                    Context context8 = qf.c.f30553c;
                    if (context8 != null) {
                        try {
                            objI8 = context8.getString(R.string.web_copy);
                        } catch (Throwable th9) {
                            objI8 = cf.n5.i(th9);
                        }
                        str8 = (String) (objI8 instanceof vf.h ? null : objI8);
                        if (str8 == null) {
                            str8 = "Copy link";
                        }
                    } else {
                        str8 = "Copy link";
                    }
                    j0.a7.b(str8, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar8, 384, 0, 131066);
                    break;
                } else {
                    oVar8.Q();
                }
                return vf.r.f34459a;
            case 8:
                x.b1 OutlinedButton = (x.b1) obj;
                l0.o oVar9 = (l0.o) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(OutlinedButton, "$this$OutlinedButton");
                if ((iIntValue9 & 17) != 16 || !oVar9.E()) {
                    Context context9 = qf.c.f30553c;
                    if (context9 != null) {
                        try {
                            objI9 = context9.getString(R.string.t_4711bc0367);
                        } catch (Throwable th10) {
                            objI9 = cf.n5.i(th10);
                        }
                        str9 = (String) (objI9 instanceof vf.h ? null : objI9);
                        if (str9 == null) {
                            str9 = "Manage Players";
                        }
                    } else {
                        str9 = "Manage Players";
                    }
                    j0.a7.b(str9, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar9, 0, 0, 131070);
                    break;
                } else {
                    oVar9.Q();
                }
                return vf.r.f34459a;
            case 9:
                x.b1 Button = (x.b1) obj;
                l0.o oVar10 = (l0.o) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button, "$this$Button");
                if ((iIntValue10 & 17) != 16 || !oVar10.E()) {
                    Context context10 = qf.c.f30553c;
                    if (context10 != null) {
                        try {
                            objI10 = context10.getString(R.string.t_e9b450d14b);
                        } catch (Throwable th11) {
                            objI10 = cf.n5.i(th11);
                        }
                        String str26 = (String) (objI10 instanceof vf.h ? null : objI10);
                        if (str26 == null) {
                            str10 = "Done";
                        } else {
                            str10 = str26;
                        }
                    } else {
                        str10 = "Done";
                    }
                    j0.a7.b(str10, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar10, 0, 0, 131070);
                    break;
                } else {
                    oVar10.Q();
                }
                return vf.r.f34459a;
            case 10:
                x.b1 TextButton7 = (x.b1) obj;
                l0.o oVar11 = (l0.o) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton7, "$this$TextButton");
                if ((iIntValue11 & 17) != 16 || !oVar11.E()) {
                    Context context11 = qf.c.f30553c;
                    if (context11 != null) {
                        try {
                            objI11 = context11.getString(R.string.t_6c65851c8e);
                        } catch (Throwable th12) {
                            objI11 = cf.n5.i(th12);
                        }
                        str11 = (String) (objI11 instanceof vf.h ? null : objI11);
                        if (str11 == null) {
                            str11 = "Add player";
                        }
                    } else {
                        str11 = "Add player";
                    }
                    j0.a7.b(str11, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar11, 0, 0, 131070);
                    break;
                } else {
                    oVar11.Q();
                }
                return vf.r.f34459a;
            case 11:
                x.b1 TextButton8 = (x.b1) obj;
                l0.o oVar12 = (l0.o) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton8, "$this$TextButton");
                if ((iIntValue12 & 17) != 16 || !oVar12.E()) {
                    Context context12 = qf.c.f30553c;
                    if (context12 != null) {
                        try {
                            objI12 = context12.getString(R.string.t_e963907dac);
                        } catch (Throwable th13) {
                            objI12 = cf.n5.i(th13);
                        }
                        String str27 = (String) (objI12 instanceof vf.h ? null : objI12);
                        if (str27 == null) {
                            str12 = "Remove";
                        } else {
                            str12 = str27;
                        }
                    } else {
                        str12 = "Remove";
                    }
                    j0.a7.b(str12, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar12, 0, 0, 131070);
                    break;
                } else {
                    oVar12.Q();
                }
                return vf.r.f34459a;
            case 12:
                x.b1 SettingsRow2 = (x.b1) obj;
                l0.o oVar13 = (l0.o) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(SettingsRow2, "$this$SettingsRow");
                if ((iIntValue13 & 17) == 16 && oVar13.E()) {
                    oVar13.Q();
                } else {
                    of.f0.g(cf.n5.l(), null, null, of.k.f28744v, oVar13, 3120, 4);
                }
                return vf.r.f34459a;
            case 13:
                x.b1 TextButton9 = (x.b1) obj;
                l0.o oVar14 = (l0.o) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton9, "$this$TextButton");
                if ((iIntValue14 & 17) != 16 || !oVar14.E()) {
                    Context context13 = qf.c.f30553c;
                    if (context13 != null) {
                        try {
                            objI13 = context13.getString(R.string.t_77dfd2135f);
                        } catch (Throwable th14) {
                            objI13 = cf.n5.i(th14);
                        }
                        String str28 = (String) (objI13 instanceof vf.h ? null : objI13);
                        if (str28 == null) {
                            str13 = "Cancel";
                        } else {
                            str13 = str28;
                        }
                    } else {
                        str13 = "Cancel";
                    }
                    j0.a7.b(str13, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar14, 0, 0, 131070);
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
                            objI14 = context14.getString(R.string.t_9f5cd8a2e8);
                        } catch (Throwable th15) {
                            objI14 = cf.n5.i(th15);
                        }
                        str14 = (String) (objI14 instanceof vf.h ? null : objI14);
                        if (str14 == null) {
                            str14 = "Retry";
                        }
                    } else {
                        str14 = "Retry";
                    }
                    j0.a7.b(str14, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar15, 0, 0, 131070);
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
                            objI15 = context15.getString(R.string.t_9f57a8cbac);
                        } catch (Throwable th16) {
                            objI15 = cf.n5.i(th16);
                        }
                        str15 = (String) (objI15 instanceof vf.h ? null : objI15);
                        if (str15 == null) {
                            str15 = "Show all plugins";
                        }
                    } else {
                        str15 = "Show all plugins";
                    }
                    j0.a7.b(str15, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar16, 0, 0, 131070);
                    break;
                } else {
                    oVar16.Q();
                }
                return vf.r.f34459a;
            case 16:
                x.b1 TextButton12 = (x.b1) obj;
                l0.o oVar17 = (l0.o) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton12, "$this$TextButton");
                if ((iIntValue17 & 17) != 16 || !oVar17.E()) {
                    Context context16 = qf.c.f30553c;
                    if (context16 != null) {
                        try {
                            objI16 = context16.getString(R.string.t_e9b450d14b);
                        } catch (Throwable th17) {
                            objI16 = cf.n5.i(th17);
                        }
                        String str29 = (String) (objI16 instanceof vf.h ? null : objI16);
                        if (str29 == null) {
                            str16 = "Done";
                        } else {
                            str16 = str29;
                        }
                    } else {
                        str16 = "Done";
                    }
                    j0.a7.b(str16, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar17, 0, 0, 131070);
                    break;
                } else {
                    oVar17.Q();
                }
                return vf.r.f34459a;
            case 17:
                x.b1 TextButton13 = (x.b1) obj;
                l0.o oVar18 = (l0.o) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton13, "$this$TextButton");
                if ((iIntValue18 & 17) != 16 || !oVar18.E()) {
                    Context context17 = qf.c.f30553c;
                    if (context17 != null) {
                        try {
                            objI17 = context17.getString(R.string.t_e963907dac);
                        } catch (Throwable th18) {
                            objI17 = cf.n5.i(th18);
                        }
                        String str30 = (String) (objI17 instanceof vf.h ? null : objI17);
                        if (str30 == null) {
                            str17 = "Remove";
                        } else {
                            str17 = str30;
                        }
                    } else {
                        str17 = "Remove";
                    }
                    j0.a7.b(str17, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar18, 0, 0, 131070);
                    break;
                } else {
                    oVar18.Q();
                }
                return vf.r.f34459a;
            case 18:
                x.b1 TextButton14 = (x.b1) obj;
                l0.o oVar19 = (l0.o) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton14, "$this$TextButton");
                if ((iIntValue19 & 17) != 16 || !oVar19.E()) {
                    Context context18 = qf.c.f30553c;
                    if (context18 != null) {
                        try {
                            objI18 = context18.getString(R.string.t_e9b450d14b);
                        } catch (Throwable th19) {
                            objI18 = cf.n5.i(th19);
                        }
                        String str31 = (String) (objI18 instanceof vf.h ? null : objI18);
                        if (str31 == null) {
                            str18 = "Done";
                        } else {
                            str18 = str31;
                        }
                    } else {
                        str18 = "Done";
                    }
                    j0.a7.b(str18, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar19, 0, 0, 131070);
                    break;
                } else {
                    oVar19.Q();
                }
                return vf.r.f34459a;
            case 19:
                x.b1 TextButton15 = (x.b1) obj;
                l0.o oVar20 = (l0.o) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton15, "$this$TextButton");
                if ((iIntValue20 & 17) != 16 || !oVar20.E()) {
                    h1.f fVarB = cf.v.f5043b;
                    if (fVarB == null) {
                        h1.e eVar2 = new h1.e("Filled.FileDownload", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i10 = h1.i0.f23008a;
                        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                        h1.g gVar = new h1.g(0);
                        gVar.j(19.0f, 9.0f);
                        gVar.g(-4.0f);
                        gVar.n(3.0f);
                        gVar.f(9.0f);
                        gVar.o(6.0f);
                        gVar.f(5.0f);
                        gVar.i(7.0f, 7.0f);
                        gVar.i(7.0f, -7.0f);
                        gVar.c();
                        gVar.j(5.0f, 18.0f);
                        gVar.o(2.0f);
                        gVar.g(14.0f);
                        gVar.o(-2.0f);
                        gVar.f(5.0f);
                        gVar.c();
                        h1.e.a(eVar2, gVar.f22978a, o0Var);
                        fVarB = eVar2.b();
                        cf.v.f5043b = fVarB;
                    }
                    h1.f fVar2 = fVarB;
                    x0.l lVar2 = x0.l.f35300a;
                    of.f0.g(fVar2, null, androidx.compose.foundation.layout.c.l(lVar2, 18), 0L, oVar20, 432, 8);
                    we.c.c(oVar20, androidx.compose.foundation.layout.c.o(lVar2, 8));
                    Context context19 = qf.c.f30553c;
                    if (context19 != null) {
                        try {
                            objI19 = context19.getString(R.string.t_70d8fceb9c);
                        } catch (Throwable th20) {
                            objI19 = cf.n5.i(th20);
                        }
                        str19 = (String) (objI19 instanceof vf.h ? null : objI19);
                        if (str19 == null) {
                            str19 = "Export world";
                        }
                    } else {
                        str19 = "Export world";
                    }
                    j0.a7.b(str19, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar20, 0, 0, 131070);
                    break;
                } else {
                    oVar20.Q();
                }
                return vf.r.f34459a;
            case 20:
                x.b1 TextButton16 = (x.b1) obj;
                l0.o oVar21 = (l0.o) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton16, "$this$TextButton");
                if ((iIntValue21 & 17) != 16 || !oVar21.E()) {
                    Context context20 = qf.c.f30553c;
                    if (context20 != null) {
                        try {
                            objI20 = context20.getString(R.string.t_77dfd2135f);
                        } catch (Throwable th21) {
                            objI20 = cf.n5.i(th21);
                        }
                        String str32 = (String) (objI20 instanceof vf.h ? null : objI20);
                        if (str32 == null) {
                            str20 = "Cancel";
                        } else {
                            str20 = str32;
                        }
                    } else {
                        str20 = "Cancel";
                    }
                    j0.a7.b(str20, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar21, 0, 0, 131070);
                    break;
                } else {
                    oVar21.Q();
                }
                return vf.r.f34459a;
            case 21:
                x.b1 TextButton17 = (x.b1) obj;
                l0.o oVar22 = (l0.o) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton17, "$this$TextButton");
                if ((iIntValue22 & 17) != 16 || !oVar22.E()) {
                    Context context21 = qf.c.f30553c;
                    if (context21 != null) {
                        try {
                            objI21 = context21.getString(R.string.t_bbfa773e5a);
                        } catch (Throwable th22) {
                            objI21 = cf.n5.i(th22);
                        }
                        String str33 = (String) (objI21 instanceof vf.h ? null : objI21);
                        if (str33 == null) {
                            str21 = "Close";
                        } else {
                            str21 = str33;
                        }
                    } else {
                        str21 = "Close";
                    }
                    j0.a7.b(str21, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar22, 0, 0, 131070);
                    break;
                } else {
                    oVar22.Q();
                }
                return vf.r.f34459a;
            case 22:
                y.c item = (y.c) obj;
                l0.o oVar23 = (l0.o) obj2;
                int iIntValue23 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue23 & 17) == 16 && oVar23.E()) {
                    oVar23.Q();
                } else {
                    of.f0.d(androidx.compose.foundation.layout.c.l(x0.l.f35300a, 24), 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0L, 0, oVar23, 6, 30);
                }
                return vf.r.f34459a;
            case 23:
                return b(obj, obj2, obj3);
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
                x.b1 TextButton18 = (x.b1) obj;
                l0.o oVar24 = (l0.o) obj2;
                int iIntValue24 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton18, "$this$TextButton");
                if ((iIntValue24 & 17) != 16 || !oVar24.E()) {
                    Context context22 = qf.c.f30553c;
                    if (context22 != null) {
                        try {
                            objI22 = context22.getString(R.string.t_e963907dac);
                        } catch (Throwable th23) {
                            objI22 = cf.n5.i(th23);
                        }
                        String str34 = (String) (objI22 instanceof vf.h ? null : objI22);
                        if (str34 == null) {
                            str22 = "Remove";
                        } else {
                            str22 = str34;
                        }
                    } else {
                        str22 = "Remove";
                    }
                    j0.a7.b(str22, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar24, 384, 0, 131066);
                    break;
                } else {
                    oVar24.Q();
                }
                return vf.r.f34459a;
        }
    }
}
