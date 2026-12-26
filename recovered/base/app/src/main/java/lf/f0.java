package lf;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.ke;
import cf.le;
import cf.rc;
import cf.th;
import cf.xd;
import com.fatfrog.mchost.R;
import java.io.File;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f0 implements kg.f {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26900a = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f26901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f26902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f26903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f26904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f26905f;

    public /* synthetic */ f0(le leVar, ke keVar, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4) {
        this.f26903d = leVar;
        this.f26904e = keVar;
        this.f26901b = t0Var;
        this.f26902c = t0Var2;
        this.f26905f = t0Var3;
        this.C = t0Var4;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        l0.t0 t0Var;
        int i4 = this.f26900a;
        x0.l lVar = x0.l.f35300a;
        l0.t0 t0Var2 = this.f26902c;
        l0.t0 t0Var3 = this.f26901b;
        vf.r rVar = vf.r.f34459a;
        l0.o0 o0Var = l0.k.f26310a;
        Object obj4 = this.C;
        Object obj5 = this.f26905f;
        Object obj6 = this.f26904e;
        Object obj7 = this.f26903d;
        switch (i4) {
            case 0:
                zg.d dVar = (zg.d) obj7;
                gf.i iVar = (gf.i) obj6;
                File file = (File) obj5;
                j0.y5 y5Var = (j0.y5) obj4;
                x.b1 CenterAlignedTopAppBar = (x.b1) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(CenterAlignedTopAppBar, "$this$CenterAlignedTopAppBar");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                } else {
                    l0.t0 t0Var4 = this.f26901b;
                    if (((Boolean) t0Var4.getValue()).booleanValue()) {
                        oVar.W(1582996722);
                        of.f0.d(androidx.compose.foundation.layout.c.l(lVar, 24), of.k.f28729f, 2, 0L, 0, oVar, 438, 24);
                        we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, 16));
                        oVar.s(false);
                    } else {
                        oVar.W(1583235112);
                        oVar.W(-1224400529);
                        boolean zI = oVar.i(dVar) | oVar.i(iVar) | oVar.i(file);
                        Object objM = oVar.M();
                        if (zI || objM == o0Var) {
                            af.k0 k0Var = new af.k0(iVar, y5Var, file, t0Var4, this.f26902c, dVar);
                            oVar.i0(k0Var);
                            objM = k0Var;
                        }
                        oVar.s(false);
                        j0.t1.i((kg.a) objM, null, false, null, null, q.f27405r, oVar, 196608, 30);
                        oVar.s(false);
                    }
                }
                return rVar;
            case 1:
                l0.t0 t0Var5 = (l0.t0) obj7;
                l0.t0 t0Var6 = (l0.t0) obj6;
                l0.t0 t0Var7 = (l0.t0) obj5;
                l0.t0 t0Var8 = (l0.t0) obj4;
                x.t ServerWizardSection = (x.t) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(ServerWizardSection, "$this$ServerWizardSection");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    String strF = qf.c.f(R.string.t_4dde7c88fa, "Online mode");
                    String strF2 = ((Boolean) t0Var3.getValue()).booleanValue() ? qf.c.f(R.string.t_84354f6360, "Only verified Minecraft accounts can join") : qf.c.f(R.string.t_6f571a9b0d, "Allows offline joins; use only with trusted players");
                    boolean zBooleanValue = ((Boolean) t0Var3.getValue()).booleanValue();
                    oVar2.W(5004770);
                    boolean zG = oVar2.g(t0Var3);
                    Object objM2 = oVar2.M();
                    if (zG || objM2 == o0Var) {
                        objM2 = new af.z(t0Var3, 24);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    u2.V(strF, strF2, zBooleanValue, (kg.c) objM2, cf.e1.v(), false, oVar2, 0, 32);
                    if (((Boolean) t0Var8.getValue()).booleanValue()) {
                        oVar2.W(1719224150);
                        String strF3 = qf.c.f(R.string.wiz_bedrock_q, "Will friends on Bedrock play too?");
                        String strF4 = qf.c.f(R.string.wiz_bedrock_hint, "Minecraft on phone, tablet or Windows. The server then takes about half a minute longer to start. You can change it anytime in the server settings.");
                        boolean zBooleanValue2 = ((Boolean) t0Var2.getValue()).booleanValue();
                        oVar2.W(5004770);
                        boolean zG2 = oVar2.g(t0Var2);
                        Object objM3 = oVar2.M();
                        if (zG2 || objM3 == o0Var) {
                            objM3 = new af.z(t0Var2, 25);
                            oVar2.i0(objM3);
                        }
                        oVar2.s(false);
                        u2.V(strF3, strF4, zBooleanValue2, (kg.c) objM3, rc.q(), false, oVar2, 0, 32);
                        oVar2.s(false);
                    } else {
                        oVar2.W(1756888870);
                        oVar2.s(false);
                    }
                    boolean zG3 = u2.g(t0Var5);
                    oVar2.W(5004770);
                    boolean zG4 = oVar2.g(t0Var5);
                    Object objM4 = oVar2.M();
                    if (zG4 || objM4 == o0Var) {
                        objM4 = new af.z(t0Var5, 26);
                        oVar2.i0(objM4);
                    }
                    kg.c cVar = (kg.c) objM4;
                    oVar2.s(false);
                    List list = (List) t0Var6.getValue();
                    oVar2.W(5004770);
                    boolean zG5 = oVar2.g(t0Var6);
                    Object objM5 = oVar2.M();
                    if (zG5 || objM5 == o0Var) {
                        objM5 = new af.z(t0Var6, 27);
                        oVar2.i0(objM5);
                    }
                    kg.c cVar2 = (kg.c) objM5;
                    oVar2.s(false);
                    String str = (String) t0Var7.getValue();
                    oVar2.W(5004770);
                    boolean zG6 = oVar2.g(t0Var7);
                    Object objM6 = oVar2.M();
                    if (zG6 || objM6 == o0Var) {
                        objM6 = new af.z(t0Var7, 28);
                        oVar2.i0(objM6);
                    }
                    oVar2.s(false);
                    x6.t(zG3, cVar, list, cVar2, str, (kg.c) objM6, ((Boolean) t0Var3.getValue()).booleanValue(), false, false, true, oVar2, 905969664, 128);
                }
                return rVar;
            case 2:
                xe.g gVar = (xe.g) obj7;
                Context c10 = (Context) obj6;
                String str2 = (String) obj5;
                l0.t0 t0Var9 = (l0.t0) obj4;
                x.t ExtrasPanel = (x.t) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(ExtrasPanel, "$this$ExtrasPanel");
                if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    x0.f fVar = x0.b.F;
                    oVar3.W(693286680);
                    q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar3);
                    oVar3.W(-1323940314);
                    int i10 = oVar3.P;
                    l0.e1 e1VarO = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(lVar);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar2);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar3);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar3);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar3, i10, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar3), oVar3, 2058660585);
                    String strF5 = qf.c.f(R.string.pst_drive_text, "Copy automatic backups to your Google Drive, so the world is safe even if the phone is lost.");
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    long j = of.k.f28743u;
                    l0.i2 i2Var = j0.d7.f24060a;
                    j0.a7.b(strF5, layoutWeightElement, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar3.l(i2Var)).f24017l, oVar3, 384, 0, 65528);
                    l0.t0 t0Var10 = this.f26901b;
                    boolean zBooleanValue3 = ((Boolean) t0Var10.getValue()).booleanValue();
                    oVar3.W(-1224400529);
                    boolean zI2 = oVar3.i(c10) | oVar3.g(str2);
                    Object objM7 = oVar3.M();
                    if (zI2 || objM7 == o0Var) {
                        t0Var = t0Var10;
                        objM7 = new w3(c10, t0Var, str2, this.f26902c, t0Var9);
                        oVar3.i0(objM7);
                    } else {
                        t0Var = t0Var10;
                    }
                    oVar3.s(false);
                    of.f0.n(zBooleanValue3, (kg.c) objM7, null, false, null, null, oVar3, 0, 124);
                    l.c.w(oVar3, false, true, false, false);
                    j0.a7.b(qf.c.c(R.plurals.n_drive_copies, 3, "Keeps the last %1$d copies per server (Premium: %2$d).", 3, 10), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar3.l(i2Var)).f24017l, oVar3, 384, 0, 65530);
                    String str3 = (String) t0Var9.getValue();
                    if (str3 == null) {
                        oVar3.W(-1423899483);
                    } else {
                        oVar3.W(-1423899482);
                        j0.a7.b(str3, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar3.l(i2Var)).f24017l, oVar3, 384, 0, 65530);
                    }
                    oVar3.s(false);
                    if (((Boolean) t0Var.getValue()).booleanValue()) {
                        oVar3.W(-1423664099);
                        boolean zBooleanValue4 = ((Boolean) t0Var.getValue()).booleanValue();
                        String str4 = (String) t0Var9.getValue();
                        oVar3.W(-1633490746);
                        boolean zH = oVar3.h(zBooleanValue4) | oVar3.g(str4);
                        Object objM8 = oVar3.M();
                        if (zH || objM8 == o0Var) {
                            cf.t3 t3Var = cf.t3.f4887a;
                            kotlin.jvm.internal.m.f(c10, "c");
                            objM8 = Long.valueOf(c10.getSharedPreferences("drive_backup", 0).getLong("last", 0L));
                            oVar3.i0(objM8);
                        }
                        long jLongValue = ((Number) objM8).longValue();
                        oVar3.s(false);
                        j0.a7.b(jLongValue > 0 ? qf.c.b(new Object[]{DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM, FormatStyle.SHORT).format(Instant.ofEpochMilli(jLongValue).atZone(ZoneId.systemDefault()))}, R.string.drive_last, "Last copy on Google Drive: %1$s") : qf.c.f(R.string.drive_none, "Nothing uploaded yet. The first copy goes up after the next automatic backup, on Wi-Fi."), null, jLongValue > 0 ? of.k.f28729f : j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar3.l(i2Var)).f24017l, oVar3, 0, 0, 65530);
                        x.q(gVar, oVar3, 0);
                        oVar3.s(false);
                    } else {
                        oVar3.W(-1422963530);
                        oVar3.s(false);
                    }
                }
                return rVar;
            default:
                le leVar = (le) obj7;
                ke keVar = (ke) obj6;
                l0.t0 t0Var11 = (l0.t0) obj5;
                l0.t0 t0Var12 = (l0.t0) obj4;
                x.t CatalogFilterSheet = (x.t) obj;
                l0.o oVar4 = (l0.o) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(CatalogFilterSheet, "$this$CatalogFilterSheet");
                if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    String strF6 = qf.c.f(R.string.fl_sort_by, "Sort by");
                    List listR = v6.a.r(leVar, (String) t0Var12.getValue());
                    oVar4.W(1849434622);
                    Object objM9 = oVar4.M();
                    if (objM9 == o0Var) {
                        objM9 = new e4(7);
                        oVar4.i0(objM9);
                    }
                    kg.c cVar3 = (kg.c) objM9;
                    oVar4.s(false);
                    oVar4.W(5004770);
                    boolean zG7 = oVar4.g(t0Var3);
                    Object objM10 = oVar4.M();
                    if (zG7 || objM10 == o0Var) {
                        objM10 = new g2(t0Var3, 20);
                        oVar4.i0(objM10);
                    }
                    kg.c cVar4 = (kg.c) objM10;
                    oVar4.s(false);
                    x.y(strF6, listR, keVar, cVar3, cVar4, qf.c.b(new Object[]{leVar == le.f4260c ? "CurseForge" : "Modrinth"}, R.string.fl_data, "Popularity and downloads: %1$s"), oVar4, 3072, 0);
                    String strF7 = qf.c.f(R.string.fl_show, "Show");
                    List listF = th.F(le.f4258a, le.f4259b);
                    oVar4.W(1849434622);
                    Object objM11 = oVar4.M();
                    if (objM11 == o0Var) {
                        objM11 = new e4(8);
                        oVar4.i0(objM11);
                    }
                    kg.c cVar5 = (kg.c) objM11;
                    oVar4.s(false);
                    oVar4.W(5004770);
                    boolean zG8 = oVar4.g(t0Var2);
                    Object objM12 = oVar4.M();
                    if (zG8 || objM12 == o0Var) {
                        objM12 = new g2(t0Var2, 21);
                        oVar4.i0(objM12);
                    }
                    oVar4.s(false);
                    x.y(strF7, listF, leVar, cVar5, (kg.c) objM12, qf.c.f(R.string.fl_verified_note, "Verified: McHost has run it on a real phone."), oVar4, 3120, 0);
                    String strF8 = qf.c.f(R.string.fl_category, "Category");
                    ArrayList arrayListC = v6.a.c(leVar);
                    xd xdVar = (xd) t0Var11.getValue();
                    oVar4.W(1849434622);
                    Object objM13 = oVar4.M();
                    if (objM13 == o0Var) {
                        objM13 = new e4(9);
                        oVar4.i0(objM13);
                    }
                    kg.c cVar6 = (kg.c) objM13;
                    oVar4.s(false);
                    oVar4.W(5004770);
                    boolean zG9 = oVar4.g(t0Var11);
                    Object objM14 = oVar4.M();
                    if (zG9 || objM14 == o0Var) {
                        objM14 = new g2(t0Var11, 22);
                        oVar4.i0(objM14);
                    }
                    oVar4.s(false);
                    x.y(strF8, arrayListC, xdVar, cVar6, (kg.c) objM14, null, oVar4, 3072, 32);
                }
                return rVar;
        }
    }

    public /* synthetic */ f0(gf.i iVar, j0.y5 y5Var, File file, l0.t0 t0Var, l0.t0 t0Var2, zg.d dVar) {
        this.f26903d = dVar;
        this.f26904e = iVar;
        this.f26905f = file;
        this.f26901b = t0Var;
        this.C = y5Var;
        this.f26902c = t0Var2;
    }

    public /* synthetic */ f0(l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5, l0.t0 t0Var6) {
        this.f26901b = t0Var;
        this.f26902c = t0Var2;
        this.f26903d = t0Var3;
        this.f26904e = t0Var4;
        this.f26905f = t0Var5;
        this.C = t0Var6;
    }

    public /* synthetic */ f0(xe.g gVar, Context context, String str, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3) {
        this.f26903d = gVar;
        this.f26904e = context;
        this.f26905f = str;
        this.f26901b = t0Var;
        this.f26902c = t0Var2;
        this.C = t0Var3;
    }
}
