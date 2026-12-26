package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends cg.i implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26949a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f26950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f26951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f26952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f26953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f26954f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ve.f fVar, String str, String str2, String str3, String str4, boolean z2, ag.c cVar) {
        super(2, cVar);
        this.f26954f = fVar;
        this.C = str;
        this.f26951c = str2;
        this.f26952d = str3;
        this.D = str4;
        this.f26950b = z2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f26949a) {
            case 0:
                return new g(this.f26950b, (j) this.f26953e, (xe.g) this.f26954f, (kg.a) this.C, (l0.t0) this.f26951c, (l0.x0) this.D, (l0.t0) this.f26952d, cVar);
            case 1:
                return new g(this.f26950b, (l0.t0) this.f26951c, (l0.t0) this.f26952d, (l0.t0) this.f26953e, (l0.t0) this.f26954f, (l0.t0) this.C, (l0.t0) this.D, cVar);
            default:
                g gVar = new g((ve.f) this.f26954f, (String) this.C, (String) this.f26951c, (String) this.f26952d, (String) this.D, this.f26950b, cVar);
                gVar.f26953e = obj;
                return gVar;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f26949a) {
            case 0:
                g gVar = (g) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar = vf.r.f34459a;
                gVar.invokeSuspend(rVar);
                return rVar;
            case 1:
                g gVar2 = (g) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar2 = vf.r.f34459a;
                gVar2.invokeSuspend(rVar2);
                return rVar2;
            default:
                g gVar3 = (g) create((a4.c) obj, (ag.c) obj2);
                vf.r rVar3 = vf.r.f34459a;
                gVar3.invokeSuspend(rVar3);
                return rVar3;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f26949a;
        vf.r rVar = vf.r.f34459a;
        boolean z2 = this.f26950b;
        Object obj2 = this.D;
        Object obj3 = this.f26952d;
        Object obj4 = this.f26951c;
        Object obj5 = this.C;
        Object obj6 = this.f26954f;
        switch (i4) {
            case 0:
                l0.t0 t0Var = (l0.t0) obj3;
                bg.a aVar = bg.a.f2840a;
                cf.n5.y(obj);
                l0.t0 t0Var2 = (l0.t0) obj4;
                Boolean bool = (Boolean) t0Var2.getValue();
                l0.x0 x0Var = (l0.x0) obj2;
                if (x0Var.h() == 1 && z2 && bool != null) {
                    x0Var.i(2);
                    ((j) this.f26953e).b(((xe.g) obj6).f35954a, bool.booleanValue());
                } else if (x0Var.h() == 2 && !((h) t0Var.getValue()).f26982c && (Boolean.valueOf(((h) t0Var.getValue()).f26981b).equals(bool) || ((h) t0Var.getValue()).f26984e != null)) {
                    x0Var.i(3);
                    ((kg.a) obj5).invoke();
                } else if (x0Var.h() == 3 && !z2) {
                    x0Var.i(0);
                    t0Var2.setValue(null);
                }
                break;
            case 1:
                l0.t0 t0Var3 = (l0.t0) obj5;
                l0.t0 t0Var4 = (l0.t0) obj6;
                l0.t0 t0Var5 = (l0.t0) obj3;
                l0.t0 t0Var6 = (l0.t0) this.f26953e;
                bg.a aVar2 = bg.a.f2840a;
                cf.n5.y(obj);
                u0.m mVar = u2.f27580a;
                String str = (String) ((l0.t0) obj4).getValue();
                if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode == 72432886) {
                        if (str.equals("LIGHT") && z2) {
                            u2.D(t0Var5, true);
                            u2.F(t0Var6, false);
                            u2.B(t0Var4, false);
                            t0Var3.setValue(Boolean.FALSE);
                        }
                    } else if (iHashCode == 486432582) {
                        if (str.equals("BEDROCK")) {
                            u2.F(t0Var6, true);
                            u2.D(t0Var5, false);
                            u2.B(t0Var4, false);
                            t0Var3.setValue(Boolean.FALSE);
                        }
                    } else if (iHashCode == 1945256955 && str.equals("MODPACK")) {
                        ((l0.t0) obj2).setValue(Boolean.TRUE);
                    }
                }
                break;
            default:
                a4.c cVar = (a4.c) this.f26953e;
                bg.a aVar3 = bg.a.f2840a;
                cf.n5.y(obj);
                ve.f fVar = (ve.f) obj6;
                a4.f fVar2 = fVar.f34347c;
                a4.f fVar3 = fVar.f34355l;
                cVar.e(fVar2, "GOOGLE_FREE");
                cVar.e(fVar.f34348d, (String) obj5);
                cVar.e(fVar.f34349e, (String) obj4);
                cVar.e(fVar.f34350f, (String) obj3);
                cVar.e(fVar.f34351g, (String) obj2);
                a4.f fVar4 = fVar.j;
                Integer num = (Integer) cVar.c(fVar4);
                cVar.f(fVar4, new Integer(Math.max(num != null ? num.intValue() : 50, 70)));
                if (z2 || kotlin.jvm.internal.m.a(cVar.c(fVar3), Boolean.TRUE)) {
                    cVar.e(fVar3, Boolean.TRUE);
                }
                break;
        }
        return rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(boolean z2, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5, l0.t0 t0Var6, ag.c cVar) {
        super(2, cVar);
        this.f26950b = z2;
        this.f26951c = t0Var;
        this.f26952d = t0Var2;
        this.f26953e = t0Var3;
        this.f26954f = t0Var4;
        this.C = t0Var5;
        this.D = t0Var6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(boolean z2, j jVar, xe.g gVar, kg.a aVar, l0.t0 t0Var, l0.x0 x0Var, l0.t0 t0Var2, ag.c cVar) {
        super(2, cVar);
        this.f26950b = z2;
        this.f26953e = jVar;
        this.f26954f = gVar;
        this.C = aVar;
        this.f26951c = t0Var;
        this.D = x0Var;
        this.f26952d = t0Var2;
    }
}
