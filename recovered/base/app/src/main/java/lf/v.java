package lf;

import android.content.Context;
import android.os.CancellationSignal;
import cf.ii;
import cf.nj;
import cf.pj;
import cf.rc;
import cf.th;
import cf.yj;
import com.fatfrog.mchost.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27636a;

    public /* synthetic */ v(int i4) {
        this.f27636a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0220  */
    /* JADX WARN: Code duplicated, block: B:146:0x027e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0308  */
    /* JADX WARN: Code duplicated, block: B:214:0x0392  */
    /* JADX WARN: Code duplicated, block: B:239:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:264:0x044e  */
    /* JADX WARN: Code duplicated, block: B:289:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:323:0x0536  */
    /* JADX WARN: Code duplicated, block: B:354:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00da  */
    /* JADX WARN: Code duplicated, block: B:412:0x067f  */
    /* JADX WARN: Code duplicated, block: B:450:0x075c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0164  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c2  */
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
        switch (this.f27636a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar.E()) {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_b4f57cd0cd);
                        } catch (Throwable th2) {
                            objI = cf.n5.i(th2);
                        }
                        str = (String) (objI instanceof vf.h ? null : objI);
                        if (str == null) {
                            str = "Move up";
                        }
                    } else {
                        str = "Move up";
                    }
                    j0.a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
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
                    h1.f fVarF = a.a.f1a;
                    if (fVarF == null) {
                        h1.e eVar = new h1.e("Filled.ArrowDropUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i4 = h1.i0.f23008a;
                        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new h1.o(7.0f, 14.0f));
                        arrayList.add(new h1.v(5.0f, -5.0f));
                        arrayList.add(new h1.v(5.0f, 5.0f));
                        fVarF = com.google.android.recaptcha.internal.a.f(arrayList, h1.k.f23016c, eVar, arrayList, o0Var);
                        a.a.f1a = fVarF;
                    }
                    of.f0.g(fVarF, null, null, 0L, oVar2, 48, 12);
                }
                return vf.r.f34459a;
            case 2:
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar3.E()) {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI2 = context2.getString(R.string.t_260ff8ae71);
                        } catch (Throwable th3) {
                            objI2 = cf.n5.i(th3);
                        }
                        str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str2 == null) {
                            str2 = "Move down";
                        }
                    } else {
                        str2 = "Move down";
                    }
                    j0.a7.b(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 0, 0, 131070);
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
                    of.f0.g(v6.a.g(), null, null, 0L, oVar4, 48, 12);
                }
                return vf.r.f34459a;
            case 4:
                l0.o oVar5 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar5.E()) {
                    oVar5.Q();
                }
                return vf.r.f34459a;
            case 5:
                l0.o oVar6 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar6.E()) {
                    oVar6.Q();
                }
                return vf.r.f34459a;
            case 6:
                l0.o oVar7 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar7.E()) {
                    oVar7.Q();
                }
                return vf.r.f34459a;
            case 7:
                l0.o oVar8 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar8.E()) {
                    h1.f fVarZ = cf.l3.z();
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI3 = context3.getString(R.string.t_77dfd2135f);
                        } catch (Throwable th4) {
                            objI3 = cf.n5.i(th4);
                        }
                        str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str3 == null) {
                            str3 = "Cancel";
                        }
                    } else {
                        str3 = "Cancel";
                    }
                    of.f0.g(fVarZ, str3, null, of.k.f28742t, oVar8, 3072, 4);
                    break;
                } else {
                    oVar8.Q();
                }
                return vf.r.f34459a;
            case 8:
                l0.o oVar9 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar9.E()) {
                    oVar9.Q();
                }
                return vf.r.f34459a;
            case 9:
                l0.o oVar10 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar10.E()) {
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI4 = context4.getString(R.string.win_start_title);
                        } catch (Throwable th5) {
                            objI4 = cf.n5.i(th5);
                        }
                        str4 = (String) (objI4 instanceof vf.h ? null : objI4);
                        if (str4 == null) {
                            str4 = "Play over the internet";
                        }
                    } else {
                        str4 = "Play over the internet";
                    }
                    j0.a7.b(str4, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar10, 196992, 0, 131034);
                    break;
                } else {
                    oVar10.Q();
                }
                return vf.r.f34459a;
            case 10:
                l0.o oVar11 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar11.E()) {
                    oVar11.Q();
                } else {
                    of.f0.g(ii.l(), null, null, of.k.f28729f, oVar11, 3120, 4);
                }
                return vf.r.f34459a;
            case 11:
                l0.o oVar12 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar12.E()) {
                    Context context5 = qf.c.f30553c;
                    if (context5 != null) {
                        try {
                            objI5 = context5.getString(R.string.web_title);
                        } catch (Throwable th6) {
                            objI5 = cf.n5.i(th6);
                        }
                        str5 = (String) (objI5 instanceof vf.h ? null : objI5);
                        if (str5 == null) {
                            str5 = "Control from the web";
                        }
                    } else {
                        str5 = "Control from the web";
                    }
                    j0.a7.b(str5, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar12, 0, 0, 131070);
                    break;
                } else {
                    oVar12.Q();
                }
                return vf.r.f34459a;
            case 12:
                l0.o oVar13 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar13.E()) {
                    Context context6 = qf.c.f30553c;
                    if (context6 != null) {
                        try {
                            objI6 = context6.getString(R.string.t_9bb78aa341);
                        } catch (Throwable th7) {
                            objI6 = cf.n5.i(th7);
                        }
                        str6 = (String) (objI6 instanceof vf.h ? null : objI6);
                        if (str6 == null) {
                            str6 = "Minecraft player name";
                        }
                    } else {
                        str6 = "Minecraft player name";
                    }
                    j0.a7.b(str6, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar13, 0, 0, 131070);
                    break;
                } else {
                    oVar13.Q();
                }
                return vf.r.f34459a;
            case 13:
                l0.o oVar14 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar14.E()) {
                    Context context7 = qf.c.f30553c;
                    if (context7 != null) {
                        try {
                            objI7 = context7.getString(R.string.t_0ea9b54e62);
                        } catch (Throwable th8) {
                            objI7 = cf.n5.i(th8);
                        }
                        str7 = (String) (objI7 instanceof vf.h ? null : objI7);
                        if (str7 == null) {
                            str7 = "Manage whitelist";
                        }
                    } else {
                        str7 = "Manage whitelist";
                    }
                    j0.a7.b(str7, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar14, 384, 0, 131066);
                    break;
                } else {
                    oVar14.Q();
                }
                return vf.r.f34459a;
            case 14:
                l0.o oVar15 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar15.E()) {
                    Context context8 = qf.c.f30553c;
                    if (context8 != null) {
                        try {
                            objI8 = context8.getString(R.string.t_8d89827316);
                        } catch (Throwable th9) {
                            objI8 = cf.n5.i(th9);
                        }
                        str8 = (String) (objI8 instanceof vf.h ? null : objI8);
                        if (str8 == null) {
                            str8 = "Selected plugins";
                        }
                    } else {
                        str8 = "Selected plugins";
                    }
                    j0.a7.b(str8, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar15, 0, 0, 131070);
                    break;
                } else {
                    oVar15.Q();
                }
                return vf.r.f34459a;
            case 15:
                l0.o oVar16 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar16.E()) {
                    oVar16.Q();
                } else {
                    of.f0.g(rc.n(), null, null, of.k.f28729f, oVar16, 3120, 4);
                }
                return vf.r.f34459a;
            case 16:
                l0.o oVar17 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar17.E()) {
                    Context context9 = qf.c.f30553c;
                    if (context9 != null) {
                        try {
                            objI9 = context9.getString(R.string.t_63f2f06558);
                        } catch (Throwable th10) {
                            objI9 = cf.n5.i(th10);
                        }
                        str9 = (String) (objI9 instanceof vf.h ? null : objI9);
                        if (str9 == null) {
                            str9 = "Restore as new server?";
                        }
                    } else {
                        str9 = "Restore as new server?";
                    }
                    j0.a7.b(str9, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar17, 0, 0, 131070);
                    break;
                } else {
                    oVar17.Q();
                }
                return vf.r.f34459a;
            case 17:
                l0.o oVar18 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar18.E()) {
                    oVar18.Q();
                } else {
                    of.f0.g(af.x2.j(), null, null, of.k.f28729f, oVar18, 3120, 4);
                }
                return vf.r.f34459a;
            case 18:
                l0.o oVar19 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar19.E()) {
                    Context context10 = qf.c.f30553c;
                    if (context10 != null) {
                        try {
                            objI10 = context10.getString(R.string.uh_restore_title);
                        } catch (Throwable th11) {
                            objI10 = cf.n5.i(th11);
                        }
                        str10 = (String) (objI10 instanceof vf.h ? null : objI10);
                        if (str10 == null) {
                            str10 = "Restore from a backup";
                        }
                    } else {
                        str10 = "Restore from a backup";
                    }
                    j0.a7.b(str10, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar19, 0, 0, 131070);
                    break;
                } else {
                    oVar19.Q();
                }
                return vf.r.f34459a;
            case 19:
                l0.o oVar20 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar20.E()) {
                    Context context11 = qf.c.f30553c;
                    if (context11 != null) {
                        try {
                            objI11 = context11.getString(R.string.t_58446a3626);
                        } catch (Throwable th12) {
                            objI11 = cf.n5.i(th12);
                        }
                        str11 = (String) (objI11 instanceof vf.h ? null : objI11);
                        if (str11 == null) {
                            str11 = "The saved recovery copy will be permanently deleted.";
                        }
                    } else {
                        str11 = "The saved recovery copy will be permanently deleted.";
                    }
                    j0.a7.b(str11, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar20, 0, 0, 131070);
                    break;
                } else {
                    oVar20.Q();
                }
                return vf.r.f34459a;
            case 20:
                l0.o oVar21 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar21.E()) {
                    Context context12 = qf.c.f30553c;
                    if (context12 != null) {
                        try {
                            objI12 = context12.getString(R.string.t_aaf26770fd);
                        } catch (Throwable th13) {
                            objI12 = cf.n5.i(th13);
                        }
                        str12 = (String) (objI12 instanceof vf.h ? null : objI12);
                        if (str12 == null) {
                            str12 = "Recovery checkpoints";
                        }
                    } else {
                        str12 = "Recovery checkpoints";
                    }
                    j0.a7.b(str12, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar21, 0, 0, 131070);
                    break;
                } else {
                    oVar21.Q();
                }
                return vf.r.f34459a;
            case 21:
                l0.o oVar22 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar22.E()) {
                    Context context13 = qf.c.f30553c;
                    if (context13 != null) {
                        try {
                            objI13 = context13.getString(R.string.t_695dfe406b);
                        } catch (Throwable th14) {
                            objI13 = cf.n5.i(th14);
                        }
                        str13 = (String) (objI13 instanceof vf.h ? null : objI13);
                        if (str13 == null) {
                            str13 = "Remove this checkpoint?";
                        }
                    } else {
                        str13 = "Remove this checkpoint?";
                    }
                    j0.a7.b(str13, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar22, 0, 0, 131070);
                    break;
                } else {
                    oVar22.Q();
                }
                return vf.r.f34459a;
            case 22:
                l0.o oVar23 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar23.E()) {
                    oVar23.Q();
                } else {
                    of.f0.g(nj.j(), null, null, of.k.f28729f, oVar23, 3120, 4);
                }
                return vf.r.f34459a;
            case 23:
                l0.o oVar24 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar24.E()) {
                    Context context14 = qf.c.f30553c;
                    if (context14 != null) {
                        try {
                            objI14 = context14.getString(R.string.t_7000fef2b3);
                        } catch (Throwable th15) {
                            objI14 = cf.n5.i(th15);
                        }
                        str14 = (String) (objI14 instanceof vf.h ? null : objI14);
                        if (str14 == null) {
                            str14 = "Saved backups";
                        }
                    } else {
                        str14 = "Saved backups";
                    }
                    j0.a7.b(str14, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar24, 0, 0, 131070);
                    break;
                } else {
                    oVar24.Q();
                }
                return vf.r.f34459a;
            case 24:
                u0.b listSaver = (u0.b) obj;
                yj yjVar = (yj) obj2;
                kotlin.jvm.internal.m.f(listSaver, "$this$listSaver");
                return yjVar == null ? wf.t.f35060a : th.F(yjVar.f5386a, yjVar.f5387b, yjVar.f5388c, Long.valueOf(yjVar.f5389d), Long.valueOf(yjVar.f5390e), yjVar.f5391f.name(), yjVar.f5392g);
            case 25:
                ((Integer) obj2).getClass();
                x.d0(l0.p.X(1), (l0.o) obj);
                break;
            case 26:
                ((Integer) obj2).getClass();
                x.a(l0.p.X(1), (l0.o) obj);
                break;
            case 27:
                ((Integer) obj2).getClass();
                x.a(l0.p.X(1), (l0.o) obj);
                break;
            case 28:
                ((Integer) obj2).getClass();
                x.t(l0.p.X(1), (l0.o) obj);
                break;
            default:
                kg.a f10 = (kg.a) obj2;
                kotlin.jvm.internal.m.f(f10, "f");
                int i10 = o3.b.f28530d;
                pj.i((CancellationSignal) obj, f10);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ v(int i4, int i10) {
        this.f27636a = i10;
    }
}
