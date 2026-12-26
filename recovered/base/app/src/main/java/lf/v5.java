package lf;

import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v5 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27665a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f27666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f27667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27668d;

    public /* synthetic */ v5(boolean z2, l0.t0 t0Var, boolean z8) {
        this.f27666b = z2;
        this.f27668d = t0Var;
        this.f27667c = z8;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        l0.o oVar;
        switch (this.f27665a) {
            case 0:
                l0.t0 t0Var = (l0.t0) this.f27668d;
                x.b1 SettingsRow = (x.b1) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(SettingsRow, "$this$SettingsRow");
                if ((iIntValue & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    boolean z2 = this.f27666b;
                    if (z2) {
                        oVar = oVar2;
                        oVar.W(1321247256);
                    } else {
                        oVar2.W(1321134819);
                        h1.f fVarH = z7.e0.h();
                        oVar = oVar2;
                        long j = of.k.A;
                        x0.l lVar = x0.l.f35300a;
                        of.f0.g(fVarH, null, androidx.compose.foundation.layout.c.l(lVar, 18), j, oVar, 3504, 0);
                        we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, 8));
                    }
                    oVar.s(false);
                    boolean z8 = true;
                    if (!z2 || !((Boolean) t0Var.getValue()).booleanValue()) {
                        z8 = false;
                    }
                    oVar.W(5004770);
                    boolean zG = oVar.g(t0Var);
                    Object objM = oVar.M();
                    if (zG || objM == l0.k.f26310a) {
                        objM = new g2(t0Var, 13);
                        oVar.i0(objM);
                    }
                    kg.c cVar = (kg.c) objM;
                    oVar.s(false);
                    g6.c(z8, cVar, z2 && !this.f27667c, null, oVar, 0, 8);
                }
                break;
            default:
                kg.c cVar2 = (kg.c) this.f27668d;
                x.t WizardEngineCard = (x.t) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(WizardEngineCard, "$this$WizardEngineCard");
                if ((iIntValue2 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    String strF = qf.c.f(R.string.t_e84361dbc2, "Custom server JAR");
                    String strF2 = qf.c.f(R.string.uh_custom_desc, "For advanced users: your own server file.");
                    h1.f fVarF = ea.z.f();
                    String strF3 = qf.c.f(R.string.rd_advanced, "Advanced");
                    oVar3.W(5004770);
                    boolean zG2 = oVar3.g(cVar2);
                    Object objM2 = oVar3.M();
                    if (zG2 || objM2 == l0.k.f26310a) {
                        objM2 = new bf.b0(cVar2, 16);
                        oVar3.i0(objM2);
                    }
                    oVar3.s(false);
                    x6.x(strF, strF2, fVarF, this.f27666b, this.f27667c, true, true, strF3, null, null, null, (kg.a) objM2, oVar3, 1769472, 0, 1792);
                }
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ v5(boolean z2, boolean z8, kg.c cVar) {
        this.f27666b = z2;
        this.f27667c = z8;
        this.f27668d = cVar;
    }
}
