package lf;

import cf.cc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g1 implements kg.a {
    public final /* synthetic */ l0.t0 C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.e f26958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gf.l f26959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gf.z f26960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f26961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cc f26962f;

    public /* synthetic */ g1(kg.e eVar, gf.l lVar, gf.z zVar, String str, cc ccVar, l0.t0 t0Var, int i4) {
        this.f26957a = i4;
        this.f26958b = eVar;
        this.f26959c = lVar;
        this.f26960d = zVar;
        this.f26961e = str;
        this.f26962f = ccVar;
        this.C = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f26957a) {
            case 0:
                kg.e eVar = this.f26958b;
                l0.t0 t0Var = this.C;
                if (eVar != null) {
                    eVar.invoke(0, Boolean.valueOf(x.U(t0Var)));
                } else {
                    String packTitle = this.f26962f.f3398b;
                    String wizardName = this.f26961e;
                    kotlin.jvm.internal.m.f(wizardName, "wizardName");
                    kotlin.jvm.internal.m.f(packTitle, "packTitle");
                    String string = sg.k.V0(wizardName).toString();
                    if (sg.k.s0(string)) {
                        string = sg.k.V0(packTitle).toString();
                    }
                    String strT0 = sg.k.T0(60, string);
                    if (sg.k.s0(strT0)) {
                        strT0 = "Modpack";
                    }
                    boolean zU = x.U(t0Var);
                    gf.l lVar = this.f26959c;
                    lVar.f(this.f26960d, strT0, 0, zU, lVar.f22546n, lVar.f22547o, lVar.f22548p);
                }
                break;
            default:
                kg.e eVar2 = this.f26958b;
                l0.t0 t0Var2 = this.C;
                if (eVar2 != null) {
                    eVar2.invoke(0, Boolean.valueOf(x.U(t0Var2)));
                } else {
                    String packTitle2 = this.f26962f.f3398b;
                    String wizardName2 = this.f26961e;
                    kotlin.jvm.internal.m.f(wizardName2, "wizardName");
                    kotlin.jvm.internal.m.f(packTitle2, "packTitle");
                    String string2 = sg.k.V0(wizardName2).toString();
                    if (sg.k.s0(string2)) {
                        string2 = sg.k.V0(packTitle2).toString();
                    }
                    String strT1 = sg.k.T0(60, string2);
                    if (sg.k.s0(strT1)) {
                        strT1 = "Modpack";
                    }
                    boolean zU2 = x.U(t0Var2);
                    gf.l lVar2 = this.f26959c;
                    lVar2.f(this.f26960d, strT1, 0, zU2, lVar2.f22546n, lVar2.f22547o, lVar2.f22548p);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
