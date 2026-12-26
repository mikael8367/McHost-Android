package af;

import lf.x6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e0 implements kg.a {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f508a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f513f;

    public /* synthetic */ e0(o3 o3Var, ug.c0 c0Var, l0.t0 t0Var, l0.t0 t0Var2, jf.i iVar, l0.t0 t0Var3, l0.t0 t0Var4) {
        this.f513f = o3Var;
        this.C = c0Var;
        this.f509b = t0Var;
        this.f510c = t0Var2;
        this.D = iVar;
        this.f511d = t0Var3;
        this.f512e = t0Var4;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f508a) {
            case 0:
                o3 o3Var = (o3) this.f513f;
                c.s((ug.c0) this.C, this.f509b, this.f510c, (jf.i) this.D, o3Var.f733c, o3Var.f735e);
                this.f511d.setValue(o3Var.f731a);
                this.f512e.setValue(null);
                break;
            case 1:
                kg.a aVar = (kg.a) this.f513f;
                l0.x0 x0Var = (l0.x0) this.C;
                l0.t0 t0Var = (l0.t0) this.D;
                this.f509b.setValue(Boolean.FALSE);
                gf.l lVar = (gf.l) this.f510c.getValue();
                if (lVar != null) {
                    lVar.d();
                }
                lf.u2.P(aVar, this.f511d, x0Var, this.f512e, t0Var, false);
                break;
            case 2:
                kg.a aVar2 = (kg.a) this.f513f;
                kg.a aVar3 = (kg.a) this.C;
                l0.x0 x0Var2 = (l0.x0) this.D;
                aVar2.invoke();
                lf.u2.w(this.f509b, false);
                lf.u2.P(aVar3, this.f510c, x0Var2, this.f511d, this.f512e, true);
                break;
            default:
                gf.z zVar = (gf.z) this.f513f;
                String str = (String) this.C;
                x6.f((zg.d) this.D, this.f509b, this.f510c, zVar, str, this.f511d, this.f512e, new gf.i0(zVar, str, (ag.c) null));
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ e0(gf.z zVar, String str, zg.d dVar, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4) {
        this.f513f = zVar;
        this.C = str;
        this.D = dVar;
        this.f509b = t0Var;
        this.f510c = t0Var2;
        this.f511d = t0Var3;
        this.f512e = t0Var4;
    }

    public /* synthetic */ e0(kg.a aVar, l0.t0 t0Var, kg.a aVar2, l0.t0 t0Var2, l0.x0 x0Var, l0.t0 t0Var3, l0.t0 t0Var4) {
        this.f513f = aVar;
        this.f509b = t0Var;
        this.C = aVar2;
        this.f510c = t0Var2;
        this.D = x0Var;
        this.f511d = t0Var3;
        this.f512e = t0Var4;
    }

    public /* synthetic */ e0(l0.t0 t0Var, l0.t0 t0Var2, kg.a aVar, l0.t0 t0Var3, l0.x0 x0Var, l0.t0 t0Var4, l0.t0 t0Var5) {
        this.f509b = t0Var;
        this.f510c = t0Var2;
        this.f513f = aVar;
        this.f511d = t0Var3;
        this.C = x0Var;
        this.f512e = t0Var4;
        this.D = t0Var5;
    }
}
