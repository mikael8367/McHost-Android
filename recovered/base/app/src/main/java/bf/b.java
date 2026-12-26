package bf;

import android.content.Context;
import android.system.Os;
import android.system.OsConstants;
import cf.hj;
import cf.j5;
import cf.n5;
import cf.nj;
import com.fatfrog.mchost.R;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.core.network.domain.CleanupDirectory;
import j0.a7;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2344a;

    public /* synthetic */ b(int i4) {
        this.f2344a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x026a  */
    /* JADX WARN: Code duplicated, block: B:148:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:186:0x036a  */
    /* JADX WARN: Code duplicated, block: B:226:0x043a  */
    /* JADX WARN: Code duplicated, block: B:251:0x0498  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:285:0x0526  */
    /* JADX WARN: Code duplicated, block: B:310:0x0572  */
    /* JADX WARN: Code duplicated, block: B:357:0x0672  */
    /* JADX WARN: Code duplicated, block: B:391:0x0750  */
    /* JADX WARN: Code duplicated, block: B:425:0x082e  */
    /* JADX WARN: Code duplicated, block: B:459:0x0917  */
    /* JADX WARN: Code duplicated, block: B:483:0x0959  */
    /* JADX WARN: Code duplicated, block: B:508:0x09b7  */
    /* JADX WARN: Code duplicated, block: B:533:0x0a15  */
    /* JADX WARN: Code duplicated, block: B:558:0x0a77  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:84:0x015a  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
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
        String str11;
        Object objI10;
        Object objI11;
        String str12;
        Object objI12;
        String str13;
        Object objI13;
        String str14;
        Object objI14;
        Integer num = null;
        Object obj3 = null;
        Object obj4 = null;
        Object obj5 = null;
        switch (this.f2344a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar.E()) {
                    h1.f fVarZ = cf.l3.z();
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_b52b36b726);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        str = (String) (objI instanceof vf.h ? null : objI);
                        if (str == null) {
                            str = "Back";
                        }
                    } else {
                        str = "Back";
                    }
                    of.f0.g(fVarZ, str, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 22), of.k.f28729f, oVar, 3456, 0);
                    break;
                } else {
                    oVar.Q();
                }
                return vf.r.f34459a;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar2.E()) {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI2 = context2.getString(R.string.t_67b1d50981);
                        } catch (Throwable th3) {
                            objI2 = n5.i(th3);
                        }
                        str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str2 == null) {
                            str2 = "Minecraft command";
                        }
                    } else {
                        str2 = "Minecraft command";
                    }
                    a7.b(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                    break;
                } else {
                    oVar2.Q();
                }
                return vf.r.f34459a;
            case 2:
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar3.E()) {
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI3 = context3.getString(R.string.t_a2c27c5dfa);
                        } catch (Throwable th4) {
                            objI3 = n5.i(th4);
                        }
                        str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str3 == null) {
                            str3 = "Invite code or link";
                        }
                    } else {
                        str3 = "Invite code or link";
                    }
                    a7.b(str3, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 0, 0, 131070);
                    break;
                } else {
                    oVar3.Q();
                }
                return vf.r.f34459a;
            case 3:
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar4.E()) {
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI4 = context4.getString(R.string.t_24e9d02a76);
                        } catch (Throwable th5) {
                            objI4 = n5.i(th5);
                        }
                        str4 = (String) (objI4 instanceof vf.h ? null : objI4);
                        if (str4 == null) {
                            str4 = "Share access";
                        }
                    } else {
                        str4 = "Share access";
                    }
                    a7.b(str4, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 0, 0, 131070);
                    break;
                } else {
                    oVar4.Q();
                }
                return vf.r.f34459a;
            case 4:
                String str15 = (String) obj;
                String str16 = (String) obj2;
                kotlin.jvm.internal.m.c(str15);
                List listG0 = sg.k.G0(str15, new char[]{'.'}, 6);
                ArrayList arrayList = new ArrayList(wf.n.T(listG0, 10));
                Iterator it = listG0.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
                }
                kotlin.jvm.internal.m.c(str16);
                List listG1 = sg.k.G0(str16, new char[]{'.'}, 6);
                ArrayList arrayList2 = new ArrayList(wf.n.T(listG1, 10));
                Iterator it2 = listG1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
                }
                pg.g gVarL = cf.l3.L(0, Math.max(arrayList.size(), arrayList2.size()));
                ArrayList arrayList3 = new ArrayList(wf.n.T(gVarL, 10));
                pg.f it3 = gVarL.iterator();
                while (it3.f29952c) {
                    int iNextInt = it3.nextInt();
                    arrayList3.add(Integer.valueOf(kotlin.jvm.internal.m.g(((Number) ((iNextInt < 0 || iNextInt >= arrayList2.size()) ? 0 : arrayList2.get(iNextInt))).intValue(), ((Number) ((iNextInt < 0 || iNextInt >= arrayList.size()) ? 0 : arrayList.get(iNextInt))).intValue())));
                }
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj6 = arrayList3.get(i4);
                    i4++;
                    if (((Number) obj6).intValue() != 0) {
                        obj5 = obj6;
                        Integer num2 = (Integer) obj5;
                        return Integer.valueOf(num2 != null ? num2.intValue() : 0);
                    }
                }
                Integer num3 = (Integer) obj5;
                return Integer.valueOf(num3 != null ? num3.intValue() : 0);
            case 5:
                String str17 = (String) obj;
                String str18 = (String) obj2;
                kotlin.jvm.internal.m.c(str17);
                List listG2 = sg.k.G0(str17, new char[]{'.'}, 6);
                ArrayList arrayList4 = new ArrayList(wf.n.T(listG2, 10));
                Iterator it4 = listG2.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(Integer.valueOf(Integer.parseInt((String) it4.next())));
                }
                kotlin.jvm.internal.m.c(str18);
                List listG3 = sg.k.G0(str18, new char[]{'.'}, 6);
                ArrayList arrayList5 = new ArrayList(wf.n.T(listG3, 10));
                Iterator it5 = listG3.iterator();
                while (it5.hasNext()) {
                    arrayList5.add(Integer.valueOf(Integer.parseInt((String) it5.next())));
                }
                pg.g gVar = new pg.g(0, 2, 1);
                ArrayList arrayList6 = new ArrayList(wf.n.T(gVar, 10));
                pg.f it6 = gVar.iterator();
                while (it6.f29952c) {
                    int iNextInt2 = it6.nextInt();
                    arrayList6.add(Integer.valueOf(kotlin.jvm.internal.m.g(((Number) ((iNextInt2 < 0 || iNextInt2 >= arrayList5.size()) ? 0 : arrayList5.get(iNextInt2))).intValue(), ((Number) ((iNextInt2 < 0 || iNextInt2 >= arrayList4.size()) ? 0 : arrayList4.get(iNextInt2))).intValue())));
                }
                int size2 = arrayList6.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj7 = arrayList6.get(i10);
                    i10++;
                    if (((Number) obj7).intValue() != 0) {
                        obj4 = obj7;
                        Integer num4 = (Integer) obj4;
                        return Integer.valueOf(num4 != null ? num4.intValue() : 0);
                    }
                }
                Integer num5 = (Integer) obj4;
                return Integer.valueOf(num5 != null ? num5.intValue() : 0);
            case 6:
                String str19 = (String) obj;
                String str20 = (String) obj2;
                kotlin.jvm.internal.m.c(str19);
                List listG4 = sg.k.G0(str19, new char[]{'.'}, 6);
                ArrayList arrayList7 = new ArrayList(wf.n.T(listG4, 10));
                Iterator it7 = listG4.iterator();
                while (it7.hasNext()) {
                    arrayList7.add(Integer.valueOf(Integer.parseInt((String) it7.next())));
                }
                kotlin.jvm.internal.m.c(str20);
                List listG5 = sg.k.G0(str20, new char[]{'.'}, 6);
                ArrayList arrayList8 = new ArrayList(wf.n.T(listG5, 10));
                Iterator it8 = listG5.iterator();
                while (it8.hasNext()) {
                    arrayList8.add(Integer.valueOf(Integer.parseInt((String) it8.next())));
                }
                pg.g gVar2 = new pg.g(0, 2, 1);
                ArrayList arrayList9 = new ArrayList(wf.n.T(gVar2, 10));
                pg.f it9 = gVar2.iterator();
                while (it9.f29952c) {
                    int iNextInt3 = it9.nextInt();
                    arrayList9.add(Integer.valueOf(kotlin.jvm.internal.m.g(((Number) ((iNextInt3 < 0 || iNextInt3 >= arrayList8.size()) ? 0 : arrayList8.get(iNextInt3))).intValue(), ((Number) ((iNextInt3 < 0 || iNextInt3 >= arrayList7.size()) ? 0 : arrayList7.get(iNextInt3))).intValue())));
                }
                int size3 = arrayList9.size();
                int i11 = 0;
                while (i11 < size3) {
                    Object obj8 = arrayList9.get(i11);
                    i11++;
                    if (((Number) obj8).intValue() != 0) {
                        obj3 = obj8;
                        Integer num6 = (Integer) obj3;
                        return Integer.valueOf(num6 != null ? num6.intValue() : 0);
                    }
                }
                Integer num7 = (Integer) obj3;
                return Integer.valueOf(num7 != null ? num7.intValue() : 0);
            case 7:
                String str21 = (String) obj;
                String str22 = (String) obj2;
                kotlin.jvm.internal.m.c(str21);
                List listG6 = sg.k.G0(str21, new char[]{'.'}, 6);
                ArrayList arrayList10 = new ArrayList(wf.n.T(listG6, 10));
                Iterator it10 = listG6.iterator();
                while (it10.hasNext()) {
                    arrayList10.add(Integer.valueOf(Integer.parseInt((String) it10.next())));
                }
                kotlin.jvm.internal.m.c(str22);
                List listG7 = sg.k.G0(str22, new char[]{'.'}, 6);
                ArrayList arrayList11 = new ArrayList(wf.n.T(listG7, 10));
                Iterator it11 = listG7.iterator();
                while (it11.hasNext()) {
                    arrayList11.add(Integer.valueOf(Integer.parseInt((String) it11.next())));
                }
                pg.f it12 = cf.l3.L(0, Math.max(arrayList10.size(), arrayList11.size())).iterator();
                while (it12.f29952c) {
                    int iNextInt4 = it12.nextInt();
                    int iG = kotlin.jvm.internal.m.g(((Number) ((iNextInt4 < 0 || iNextInt4 >= arrayList11.size()) ? 0 : arrayList11.get(iNextInt4))).intValue(), ((Number) ((iNextInt4 < 0 || iNextInt4 >= arrayList10.size()) ? 0 : arrayList10.get(iNextInt4))).intValue());
                    Integer numValueOf = Integer.valueOf(iG);
                    if (iG == 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        num = numValueOf;
                        return Integer.valueOf(num != null ? num.intValue() : 0);
                    }
                }
                return Integer.valueOf(num != null ? num.intValue() : 0);
            case 8:
                return CleanupDirectory.invoke$lambda$3((vf.g) obj, (File) obj2);
            case 9:
                try {
                    Os.kill(((Integer) obj).intValue(), ((Boolean) obj2).booleanValue() ? OsConstants.SIGKILL : OsConstants.SIGTERM);
                    break;
                } catch (Throwable th6) {
                    n5.i(th6);
                }
                return vf.r.f34459a;
            case 10:
                l0.o oVar5 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar5.E()) {
                    h1.f fVarI = nj.i();
                    Context context5 = qf.c.f30553c;
                    if (context5 != null) {
                        try {
                            objI5 = context5.getString(R.string.gift_copy);
                        } catch (Throwable th7) {
                            objI5 = n5.i(th7);
                        }
                        str5 = (String) (objI5 instanceof vf.h ? null : objI5);
                        if (str5 == null) {
                            str5 = "Copy code";
                        }
                    } else {
                        str5 = "Copy code";
                    }
                    of.f0.g(fVarI, str5, null, of.k.f28729f, oVar5, 3072, 4);
                    break;
                } else {
                    oVar5.Q();
                }
                return vf.r.f34459a;
            case 11:
                l0.o oVar6 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar6.E()) {
                    h1.f fVarJ = cf.c1.j();
                    Context context6 = qf.c.f30553c;
                    if (context6 != null) {
                        try {
                            objI6 = context6.getString(R.string.gift_send);
                        } catch (Throwable th8) {
                            objI6 = n5.i(th8);
                        }
                        str6 = (String) (objI6 instanceof vf.h ? null : objI6);
                        if (str6 == null) {
                            str6 = "Send to a friend";
                        }
                    } else {
                        str6 = "Send to a friend";
                    }
                    of.f0.g(fVarJ, str6, null, of.k.f28729f, oVar6, 3072, 4);
                    break;
                } else {
                    oVar6.Q();
                }
                return vf.r.f34459a;
            case 12:
                l0.o oVar7 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar7.E()) {
                    oVar7.Q();
                } else {
                    of.f0.g(cf.j3.l(), null, null, of.k.f28729f, oVar7, 3120, 4);
                }
                return vf.r.f34459a;
            case 13:
                l0.o oVar8 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar8.E()) {
                    Context context7 = qf.c.f30553c;
                    if (context7 != null) {
                        try {
                            objI7 = context7.getString(R.string.gift_ready_title);
                        } catch (Throwable th9) {
                            objI7 = n5.i(th9);
                        }
                        str7 = (String) (objI7 instanceof vf.h ? null : objI7);
                        if (str7 == null) {
                            str7 = "Your gift is ready";
                        }
                    } else {
                        str7 = "Your gift is ready";
                    }
                    a7.b(str7, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar8, 384, 0, 131066);
                    break;
                } else {
                    oVar8.Q();
                }
                return vf.r.f34459a;
            case 14:
                l0.o oVar9 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar9.E()) {
                    Context context8 = qf.c.f30553c;
                    if (context8 != null) {
                        try {
                            objI8 = context8.getString(R.string.shop_address_hint);
                        } catch (Throwable th10) {
                            objI8 = n5.i(th10);
                        }
                        str8 = (String) (objI8 instanceof vf.h ? null : objI8);
                        if (str8 == null) {
                            str8 = MediationMetaData.KEY_NAME;
                        }
                    } else {
                        str8 = MediationMetaData.KEY_NAME;
                    }
                    a7.b(str8, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar9, 0, 0, 131070);
                    break;
                } else {
                    oVar9.Q();
                }
                return vf.r.f34459a;
            case 15:
                ((Integer) obj2).getClass();
                ef.p1.k(l0.p.X(1), (l0.o) obj);
                return vf.r.f34459a;
            case 16:
                ((Integer) obj2).getClass();
                ef.p1.j(l0.p.X(1), (l0.o) obj);
                return vf.r.f34459a;
            case 17:
                ((Integer) obj2).getClass();
                ef.p1.m(l0.p.X(1), (l0.o) obj);
                return vf.r.f34459a;
            case 18:
                l0.o oVar10 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar10.E()) {
                    oVar10.Q();
                } else {
                    of.f0.g(hj.j(), null, null, d1.h0.d(4279592384L), oVar10, 3120, 4);
                }
                return vf.r.f34459a;
            case 19:
                l0.o oVar11 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar11.E()) {
                    Context context9 = qf.c.f30553c;
                    if (context9 != null) {
                        try {
                            objI9 = context9.getString(R.string.t_cd970b4885);
                        } catch (Throwable th11) {
                            objI9 = n5.i(th11);
                        }
                        str9 = (String) (objI9 instanceof vf.h ? null : objI9);
                        if (str9 == null) {
                            str9 = "Help improve McHost?";
                        }
                    } else {
                        str9 = "Help improve McHost?";
                    }
                    a7.b(str9, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar11, 0, 0, 131070);
                    break;
                } else {
                    oVar11.Q();
                }
                return vf.r.f34459a;
            case 20:
                ((Integer) obj2).getClass();
                ff.g.b(l0.p.X(1), (l0.o) obj);
                return vf.r.f34459a;
            case 21:
                ((Integer) obj2).getClass();
                ff.g.c(l0.p.X(1), (l0.o) obj);
                return vf.r.f34459a;
            case 22:
                l0.o oVar12 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar12.E()) {
                    oVar12.Q();
                } else {
                    of.f0.g(j5.r(), null, null, of.k.A, oVar12, 3120, 4);
                }
                return vf.r.f34459a;
            case 23:
                l0.o oVar13 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar13.E()) {
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(8);
                    oVar13.W(-483455358);
                    x0.l lVar = x0.l.f35300a;
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar13);
                    oVar13.W(-1323940314);
                    int i12 = oVar13.P;
                    l0.e1 e1VarO = oVar13.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(lVar);
                    oVar13.Z();
                    if (oVar13.O) {
                        oVar13.n(iVar);
                    } else {
                        oVar13.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar13);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar13);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar13.O || !kotlin.jvm.internal.m.a(oVar13.M(), Integer.valueOf(i12))) {
                        l.c.r(i12, oVar13, i12, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar13), oVar13, 2058660585);
                    Context context10 = qf.c.f30553c;
                    if (context10 != null) {
                        try {
                            objI11 = context10.getString(R.string.shop_week_terms);
                        } catch (Throwable th12) {
                            objI11 = n5.i(th12);
                        }
                        boolean z2 = objI11 instanceof vf.h;
                        Object obj9 = objI11;
                        if (z2) {
                            obj9 = null;
                        }
                        str10 = (String) obj9;
                        if (str10 == null) {
                            str10 = "7 days · one-time payment · does not renew";
                        }
                    } else {
                        str10 = "7 days · one-time payment · does not renew";
                    }
                    a7.b(str10, null, of.k.A, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar13, 196992, 0, 131034);
                    Context context11 = qf.c.f30553c;
                    if (context11 != null) {
                        try {
                            objI10 = context11.getString(R.string.win_week_offer_text);
                        } catch (Throwable th13) {
                            objI10 = n5.i(th13);
                        }
                        str11 = (String) (objI10 instanceof vf.h ? null : objI10);
                        if (str11 == null) {
                            str11 = "No ads and no time limit for a week. Then everything goes back to normal.";
                        }
                    } else {
                        str11 = "No ads and no time limit for a week. Then everything goes back to normal.";
                    }
                    a7.b(str11, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar13, 384, 0, 131066);
                    l.c.w(oVar13, false, true, false, false);
                    break;
                } else {
                    oVar13.Q();
                }
                return vf.r.f34459a;
            case 24:
                l0.o oVar14 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar14.E()) {
                    oVar14.Q();
                } else {
                    of.f0.g(j5.r(), null, null, of.k.A, oVar14, 3120, 4);
                }
                return vf.r.f34459a;
            case 25:
                l0.o oVar15 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar15.E()) {
                    oVar15.Q();
                }
                return vf.r.f34459a;
            case 26:
                l0.o oVar16 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar16.E()) {
                    Context context12 = qf.c.f30553c;
                    if (context12 != null) {
                        try {
                            objI12 = context12.getString(R.string.si_set_password);
                        } catch (Throwable th14) {
                            objI12 = n5.i(th14);
                        }
                        str12 = (String) (objI12 instanceof vf.h ? null : objI12);
                        if (str12 == null) {
                            str12 = "Set password";
                        }
                    } else {
                        str12 = "Set password";
                    }
                    a7.b(str12, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar16, 196992, 0, 131034);
                    break;
                } else {
                    oVar16.Q();
                }
                return vf.r.f34459a;
            case 27:
                l0.o oVar17 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar17.E()) {
                    Context context13 = qf.c.f30553c;
                    if (context13 != null) {
                        try {
                            objI13 = context13.getString(R.string.si_password);
                        } catch (Throwable th15) {
                            objI13 = n5.i(th15);
                        }
                        str13 = (String) (objI13 instanceof vf.h ? null : objI13);
                        if (str13 == null) {
                            str13 = "Password";
                        }
                    } else {
                        str13 = "Password";
                    }
                    a7.b(str13, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar17, 0, 0, 131070);
                    break;
                } else {
                    oVar17.Q();
                }
                return vf.r.f34459a;
            case 28:
                l0.o oVar18 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar18.E()) {
                    oVar18.Q();
                } else {
                    a7.b(qf.c.b(new Object[]{8}, R.string.si_password_hint, "At least %1$d characters."), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar18, 0, 0, 131070);
                }
                return vf.r.f34459a;
            default:
                l0.o oVar19 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar19.E()) {
                    Context context14 = qf.c.f30553c;
                    if (context14 != null) {
                        try {
                            objI14 = context14.getString(R.string.si_title);
                        } catch (Throwable th16) {
                            objI14 = n5.i(th16);
                        }
                        str14 = (String) (objI14 instanceof vf.h ? null : objI14);
                        if (str14 == null) {
                            str14 = "Sign in to McHost";
                        }
                    } else {
                        str14 = "Sign in to McHost";
                    }
                    a7.b(str14, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar19, 196992, 0, 131034);
                    break;
                } else {
                    oVar19.Q();
                }
                return vf.r.f34459a;
        }
    }

    public /* synthetic */ b(int i4, int i10) {
        this.f2344a = i10;
    }

    public /* synthetic */ b(ug.c0 c0Var) {
        this.f2344a = 9;
    }
}
