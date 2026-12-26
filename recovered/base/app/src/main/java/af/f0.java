package af;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f0 implements kg.a {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f532a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f537f;

    public /* synthetic */ f0(a3 a3Var, p3 p3Var, jf.i iVar, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, ug.c0 c0Var) {
        this.f537f = a3Var;
        this.C = p3Var;
        this.D = c0Var;
        this.f533b = t0Var;
        this.f534c = t0Var2;
        this.E = iVar;
        this.f535d = t0Var3;
        this.f536e = t0Var4;
    }

    @Override // kg.a
    public final Object invoke() {
        int i4 = this.f532a;
        vf.r rVar = vf.r.f34459a;
        Object obj = this.E;
        Object obj2 = this.D;
        Object obj3 = this.C;
        Object obj4 = this.f537f;
        switch (i4) {
            case 0:
                l0.t0 t0Var = this.f535d;
                l0.t0 t0Var2 = this.f536e;
                c.b((a3) obj4, (p3) obj3, (jf.i) obj, this.f533b, this.f534c, t0Var, t0Var2, (ug.c0) obj2);
                break;
            case 1:
                zg.d dVar = (zg.d) obj2;
                kg.a aVar = (kg.a) obj;
                l3 l3Var = new l3((kg.e) obj4, (c3) obj3, this.f533b, this.f534c, null, 0);
                Boolean bool = Boolean.TRUE;
                l0.t0 t0Var3 = this.f535d;
                t0Var3.setValue(bool);
                ug.e0.D(dVar, null, null, new k2(l3Var, aVar, this.f536e, t0Var3, (ag.c) null), 3);
                break;
            case 2:
                kg.a aVar2 = (kg.a) obj4;
                l0.t0 t0Var4 = (l0.t0) obj3;
                l0.x0 x0Var = (l0.x0) obj2;
                l0.t0 t0Var5 = (l0.t0) obj;
                Boolean bool2 = Boolean.FALSE;
                this.f533b.setValue(bool2);
                this.f534c.setValue(bool2);
                if (kotlin.jvm.internal.m.a((String) this.f535d.getValue(), "MODPACK")) {
                    l0.t0 t0Var6 = this.f536e;
                    if (!lf.u2.A(t0Var6)) {
                        lf.u2.P(aVar2, t0Var4, x0Var, t0Var6, t0Var5, false);
                    }
                }
                break;
            default:
                String str = (String) obj2;
                Boolean bool3 = Boolean.TRUE;
                l0.t0 t0Var7 = this.f533b;
                t0Var7.setValue(bool3);
                l0.t0 t0Var8 = this.f534c;
                t0Var8.setValue(null);
                l9.m mVarJ = s5.r.j((Context) obj4);
                cf.t3 t3Var = cf.t3.f4887a;
                mVarJ.d(cf.t3.g()).addOnSuccessListener(new b7.b(new v0((zg.d) obj3, t0Var7, t0Var8, str, (xe.g) obj, this.f535d, this.f536e), 20)).addOnFailureListener(new ad.b(7, str, t0Var7, t0Var8));
                break;
        }
        return rVar;
    }

    public /* synthetic */ f0(c3 c3Var, kg.a aVar, kg.e eVar, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, zg.d dVar) {
        this.f537f = eVar;
        this.C = c3Var;
        this.f533b = t0Var;
        this.f534c = t0Var2;
        this.D = dVar;
        this.f535d = t0Var3;
        this.E = aVar;
        this.f536e = t0Var4;
    }

    public /* synthetic */ f0(Context context, l0.t0 t0Var, l0.t0 t0Var2, zg.d dVar, String str, xe.g gVar, l0.t0 t0Var3, l0.t0 t0Var4) {
        this.f537f = context;
        this.f533b = t0Var;
        this.f534c = t0Var2;
        this.C = dVar;
        this.D = str;
        this.E = gVar;
        this.f535d = t0Var3;
        this.f536e = t0Var4;
    }

    public /* synthetic */ f0(l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, kg.a aVar, l0.t0 t0Var5, l0.x0 x0Var, l0.t0 t0Var6) {
        this.f533b = t0Var;
        this.f534c = t0Var2;
        this.f535d = t0Var3;
        this.f536e = t0Var4;
        this.f537f = aVar;
        this.C = t0Var5;
        this.D = x0Var;
        this.E = t0Var6;
    }
}
