package lf;

import cf.th;
import cf.u8;
import com.fatfrog.mchost.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t0 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f27536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27538d;

    public /* synthetic */ t0(int i4, Object obj, l0.t0 t0Var, boolean z2) {
        this.f27535a = i4;
        this.f27536b = z2;
        this.f27537c = t0Var;
        this.f27538d = obj;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        l0.o oVar;
        int i4 = this.f27535a;
        l0.o0 o0Var = l0.k.f26310a;
        vf.r rVar = vf.r.f34459a;
        Object obj4 = this.f27538d;
        Object obj5 = this.f27537c;
        boolean z2 = this.f27536b;
        switch (i4) {
            case 0:
                l0.t0 t0Var = (l0.t0) obj5;
                gf.l lVar = (gf.l) obj4;
                boolean z8 = lVar.f22539f;
                x.t CatalogFilterSheet = (x.t) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(CatalogFilterSheet, "$this$CatalogFilterSheet");
                if ((iIntValue & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    if (z2) {
                        oVar = oVar2;
                        oVar.W(-768964955);
                        oVar.s(false);
                    } else {
                        oVar2.W(-1964478263);
                        String strF = qf.c.f(R.string.fl_sort_by, "Sort by");
                        dg.b bVar = cf.d0.f3467c;
                        cf.d0 d0Var = ((gf.j) t0Var.getValue()).f22489a.f3341d;
                        oVar2.W(5004770);
                        boolean zG = oVar2.g(t0Var);
                        Object objM = oVar2.M();
                        if (zG || objM == o0Var) {
                            objM = new af.z(t0Var, 20);
                            oVar2.i0(objM);
                        }
                        kg.c cVar = (kg.c) objM;
                        oVar2.s(false);
                        oVar2.W(-1633490746);
                        boolean zI = oVar2.i(lVar) | oVar2.g(t0Var);
                        Object objM2 = oVar2.M();
                        if (zI || objM2 == o0Var) {
                            objM2 = new c1(lVar, t0Var, 0);
                            oVar2.i0(objM2);
                        }
                        kg.c cVar2 = (kg.c) objM2;
                        oVar2.s(false);
                        List list = cf.l6.f4209a;
                        u8 u8Var = ((gf.j) t0Var.getValue()).f22490b;
                        int i10 = u8Var == null ? -1 : cf.k6.f4126a[u8Var.ordinal()];
                        x.y(strF, bVar, d0Var, cVar, cVar2, qf.c.b(new Object[]{i10 != 1 ? i10 != 2 ? qf.c.f(R.string.rz_both_sources, "Modrinth + CurseForge") : "Modrinth" : "CurseForge"}, R.string.fl_data, "Popularity and downloads: %1$s"), oVar2, 0, 0);
                        oVar = oVar2;
                        oVar.s(false);
                    }
                    String strF2 = qf.c.f(R.string.fl_show, "Show");
                    List listF = th.F(null, u8.f4992b);
                    u8 u8Var2 = u8.f4991a;
                    if (!z8) {
                        u8Var2 = null;
                    }
                    List listE = wf.t.f35060a;
                    ArrayList arrayListA0 = wf.m.A0(u8Var2 != null ? th.E(u8Var2) : listE, listF);
                    u8 u8Var3 = ((gf.j) t0Var.getValue()).f22490b;
                    oVar.W(5004770);
                    Object objM3 = oVar.M();
                    if (objM3 == o0Var) {
                        objM3 = new kf.e0(5);
                        oVar.i0(objM3);
                    }
                    kg.c cVar3 = (kg.c) objM3;
                    oVar.s(false);
                    oVar.W(-1633490746);
                    boolean zI2 = oVar.i(lVar) | oVar.g(t0Var);
                    Object objM4 = oVar.M();
                    if (zI2 || objM4 == o0Var) {
                        objM4 = new c1(lVar, t0Var, 1);
                        oVar.i0(objM4);
                    }
                    kg.c cVar4 = (kg.c) objM4;
                    oVar.s(false);
                    x.y(strF2, arrayListA0, u8Var3, cVar3, cVar4, z8 ? qf.c.f(R.string.rz_packs_all_tested, "Modrinth: tested by McHost · CurseForge: official server packs") : qf.c.f(R.string.t_2b925652fe, "Modrinth · Tested server releases"), oVar, 3072, 0);
                    if (((gf.j) t0Var.getValue()).f22502o.isEmpty()) {
                        oVar.W(-767491835);
                        oVar.s(false);
                    } else {
                        oVar.W(-1964432572);
                        String strF3 = qf.c.f(R.string.fl_mc_version, "Minecraft version");
                        List listE2 = th.E(null);
                        String str = ((gf.j) t0Var.getValue()).f22489a.f3342e;
                        if (str != null) {
                            listE = th.E(str);
                        }
                        ArrayList arrayListA1 = wf.m.A0(wf.m.f0(wf.m.A0(((gf.j) t0Var.getValue()).f22502o, listE)), listE2);
                        String str2 = ((gf.j) t0Var.getValue()).f22489a.f3342e;
                        oVar.W(1849434622);
                        Object objM5 = oVar.M();
                        if (objM5 == o0Var) {
                            objM5 = new kf.e0(6);
                            oVar.i0(objM5);
                        }
                        kg.c cVar5 = (kg.c) objM5;
                        oVar.s(false);
                        oVar.W(-1633490746);
                        boolean zI3 = oVar.i(lVar) | oVar.g(t0Var);
                        Object objM6 = oVar.M();
                        if (zI3 || objM6 == o0Var) {
                            objM6 = new c1(lVar, t0Var, 2);
                            oVar.i0(objM6);
                        }
                        oVar.s(false);
                        x.y(strF3, arrayListA1, str2, cVar5, (kg.c) objM6, null, oVar, 3072, 32);
                        oVar.s(false);
                    }
                    String strF4 = qf.c.f(R.string.fl_loader, "Loader");
                    ArrayList arrayListA2 = wf.m.A0(cf.l6.f4209a, th.E(null));
                    String str3 = ((gf.j) t0Var.getValue()).f22489a.f3343f;
                    oVar.W(1849434622);
                    Object objM7 = oVar.M();
                    if (objM7 == o0Var) {
                        objM7 = new kf.e0(7);
                        oVar.i0(objM7);
                    }
                    kg.c cVar6 = (kg.c) objM7;
                    oVar.s(false);
                    oVar.W(-1633490746);
                    boolean zI4 = oVar.i(lVar) | oVar.g(t0Var);
                    Object objM8 = oVar.M();
                    if (zI4 || objM8 == o0Var) {
                        objM8 = new c1(lVar, t0Var, 3);
                        oVar.i0(objM8);
                    }
                    oVar.s(false);
                    x.y(strF4, arrayListA2, str3, cVar6, (kg.c) objM8, null, oVar, 3072, 32);
                }
                break;
            case 1:
                cf.l0 l0Var = (cf.l0) obj5;
                String str4 = (String) obj4;
                y.c item = (y.c) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue2 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    cf.k0 k0Var = l0Var.f4186a;
                    if (sg.k.s0(k0Var.f4098e)) {
                        oVar3.W(2041638940);
                    } else {
                        oVar3.W(1589879230);
                        j0.a7.b(k0Var.f4098e, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 0, 0, 131070);
                    }
                    oVar3.s(false);
                    j0.a7.b(qf.c.b(new Object[]{k0Var.f4099f, Long.valueOf(k0Var.f4102i)}, R.string.t_d58e0a7036, "By %1$s · %2$s downloads"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 0, 0, 131070);
                    j0.a7.b(z2 ? qf.c.b(new Object[]{str4}, R.string.pur_target, "Target: Purpur %1$s") : qf.c.b(new Object[]{str4}, R.string.t_3bbcd6783d, "Target: Paper %1$s"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 0, 0, 131070);
                }
                break;
            default:
                l0.t0 t0Var2 = (l0.t0) obj5;
                xe.g gVar = (xe.g) obj4;
                x.t SettingsSection = (x.t) obj;
                l0.o oVar4 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(SettingsSection, "$this$SettingsSection");
                if ((iIntValue3 & 17) == 16 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    String str5 = (String) t0Var2.getValue();
                    boolean z10 = !z2;
                    oVar4.W(5004770);
                    boolean zG2 = oVar4.g(t0Var2);
                    Object objM9 = oVar4.M();
                    if (zG2 || objM9 == o0Var) {
                        objM9 = new g2(t0Var2, 10);
                        oVar4.i0(objM9);
                    }
                    oVar4.s(false);
                    g6.a(str5, z10, (kg.c) objM9, oVar4, 0);
                    g6.h(t0.f.b(oVar4, -893064614, new af.q0(gVar, 4)), oVar4, 6);
                    we.c.c(oVar4, androidx.compose.foundation.layout.c.g(x0.l.f35300a, 4));
                }
                break;
        }
        return rVar;
    }

    public /* synthetic */ t0(cf.l0 l0Var, boolean z2, String str) {
        this.f27535a = 1;
        this.f27537c = l0Var;
        this.f27536b = z2;
        this.f27538d = str;
    }
}
