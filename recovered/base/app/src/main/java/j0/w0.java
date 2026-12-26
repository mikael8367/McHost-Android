package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 extends cg.i implements kg.e {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24665a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t.b f24667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f24668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f24669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w.j f24670f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(t.b bVar, float f10, boolean z2, x0 x0Var, w.j jVar, ag.c cVar) {
        super(2, cVar);
        this.f24667c = bVar;
        this.f24668d = f10;
        this.f24669e = z2;
        this.C = x0Var;
        this.f24670f = jVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f24665a) {
            case 0:
                return new w0(this.f24667c, this.f24668d, this.f24669e, (x0) this.C, this.f24670f, cVar);
            default:
                return new w0(this.f24667c, this.f24668d, this.f24669e, this.f24670f, (l0.t0) this.C, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f24665a) {
            case 0:
                break;
        }
        return ((w0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        w.j bVar;
        switch (this.f24665a) {
            case 0:
                x0 x0Var = (x0) this.C;
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f24666b;
                if (i4 == 0) {
                    cf.n5.y(obj);
                    t.b bVar2 = this.f24667c;
                    float f10 = ((m2.e) bVar2.f32331e.getValue()).f28101a;
                    float f11 = this.f24668d;
                    if (!m2.e.a(f10, f11)) {
                        if (this.f24669e) {
                            float f12 = ((m2.e) bVar2.f32331e.getValue()).f28101a;
                            if (m2.e.a(f12, x0Var.f24702b)) {
                                bVar = new w.m(c1.c.f2936b);
                            } else if (m2.e.a(f12, x0Var.f24704d)) {
                                bVar = new w.h();
                            } else if (m2.e.a(f12, x0Var.f24703c)) {
                                bVar = new w.d();
                            } else {
                                bVar = m2.e.a(f12, x0Var.f24705e) ? new w.b() : null;
                            }
                            this.f24666b = 2;
                            if (z1.a(bVar2, f11, bVar, this.f24670f, this) == aVar) {
                                return aVar;
                            }
                        } else {
                            m2.e eVar = new m2.e(f11);
                            this.f24666b = 1;
                            if (bVar2.e(this, eVar) == aVar) {
                                return aVar;
                            }
                        }
                    }
                } else {
                    if (i4 != 1 && i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                l0.t0 t0Var = (l0.t0) this.C;
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f24666b;
                w.j jVar = this.f24670f;
                if (i10 == 0) {
                    cf.n5.y(obj);
                    t.b bVar3 = this.f24667c;
                    float f13 = ((m2.e) bVar3.f32331e.getValue()).f28101a;
                    float f14 = this.f24668d;
                    if (!m2.e.a(f13, f14)) {
                        if (this.f24669e) {
                            w.j jVar2 = (w.j) t0Var.getValue();
                            this.f24666b = 2;
                            if (z1.a(bVar3, f14, jVar2, jVar, this) == aVar2) {
                                return aVar2;
                            }
                        } else {
                            m2.e eVar2 = new m2.e(f14);
                            this.f24666b = 1;
                            if (bVar3.e(this, eVar2) == aVar2) {
                                return aVar2;
                            }
                        }
                    }
                    return vf.r.f34459a;
                }
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cf.n5.y(obj);
                t0Var.setValue(jVar);
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(t.b bVar, float f10, boolean z2, w.j jVar, l0.t0 t0Var, ag.c cVar) {
        super(2, cVar);
        this.f24667c = bVar;
        this.f24668d = f10;
        this.f24669e = z2;
        this.f24670f = jVar;
        this.C = t0Var;
    }
}
