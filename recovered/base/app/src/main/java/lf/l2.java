package lf;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l2 extends cg.i implements kg.e {
    public final /* synthetic */ l0.t0 C;
    public final /* synthetic */ l0.t0 D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27147a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f27151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f27152f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(l0.t0 t0Var, Context context, l0.h2 h2Var, l0.w0 w0Var, l0.w0 w0Var2, l0.t0 t0Var2, l0.w0 w0Var3, ag.c cVar) {
        super(2, cVar);
        this.f27148b = t0Var;
        this.f27150d = context;
        this.f27151e = h2Var;
        this.f27152f = w0Var;
        this.C = w0Var2;
        this.f27149c = t0Var2;
        this.D = w0Var3;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f27147a) {
            case 0:
                return new l2(this.f27148b, (Context) this.f27150d, (l0.h2) this.f27151e, (l0.w0) this.f27152f, (l0.w0) this.C, this.f27149c, (l0.w0) this.D, cVar);
            default:
                return new l2((zg.d) this.f27150d, this.f27148b, this.f27149c, (gf.z) this.f27151e, (String) this.f27152f, this.C, this.D, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f27147a) {
            case 0:
                l2 l2Var = (l2) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                l2Var.invokeSuspend(rVar);
                return rVar;
            default:
                l2 l2Var2 = (l2) create(c0Var, cVar);
                vf.r rVar2 = vf.r.f34459a;
                l2Var2.invokeSuspend(rVar2);
                return rVar2;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f27147a;
        vf.r rVar = vf.r.f34459a;
        Object obj2 = this.f27152f;
        Object obj3 = this.f27151e;
        Object obj4 = this.f27150d;
        switch (i4) {
            case 0:
                l0.w0 w0Var = (l0.w0) obj2;
                l0.h2 h2Var = (l0.h2) obj3;
                bg.a aVar = bg.a.f2840a;
                cf.n5.y(obj);
                l0.t0 t0Var = this.f27148b;
                if (!((Boolean) t0Var.getValue()).booleanValue()) {
                    qf.k5 k5VarK = qf.t.k((Context) obj4);
                    int i10 = k5VarK.f30783a;
                    int i11 = u2.f(h2Var) ? 10 : 5;
                    if (i10 > i11) {
                        i10 = i11;
                    }
                    w0Var.i(i10);
                    l0.w0 w0Var2 = (l0.w0) this.C;
                    int i12 = k5VarK.f30784b;
                    int i13 = ((Boolean) h2Var.getValue()).booleanValue() ? 8 : 4;
                    if (i12 > i13) {
                        i12 = i13;
                    }
                    int iH = (int) w0Var.h();
                    if (i12 > iH) {
                        i12 = iH;
                    }
                    w0Var2.i(i12);
                    if (!((Boolean) this.f27149c.getValue()).booleanValue()) {
                        l0.w0 w0Var3 = (l0.w0) this.D;
                        boolean zBooleanValue = ((Boolean) h2Var.getValue()).booleanValue();
                        xe.f fVar = xe.f.f35949a;
                        w0Var3.i(xe.f.d(zBooleanValue));
                    }
                    t0Var.setValue(Boolean.TRUE);
                }
                break;
            default:
                bg.a aVar2 = bg.a.f2840a;
                cf.n5.y(obj);
                x6.f((zg.d) obj4, this.f27148b, this.f27149c, (gf.z) obj3, (String) obj2, this.C, this.D, new r7(1, null));
                break;
        }
        return rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(zg.d dVar, l0.t0 t0Var, l0.t0 t0Var2, gf.z zVar, String str, l0.t0 t0Var3, l0.t0 t0Var4, ag.c cVar) {
        super(2, cVar);
        this.f27150d = dVar;
        this.f27148b = t0Var;
        this.f27149c = t0Var2;
        this.f27151e = zVar;
        this.f27152f = str;
        this.C = t0Var3;
        this.D = t0Var4;
    }
}
