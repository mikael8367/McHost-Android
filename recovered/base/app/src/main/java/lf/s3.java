package lf;

import cf.wd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s3 implements kg.e {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27511a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f27512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f27513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f27514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f27515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f27516f;

    public /* synthetic */ s3(wd wdVar, x0.o oVar, String str, String str2, int i4, int i10) {
        this.f27515e = wdVar;
        this.f27512b = oVar;
        this.f27516f = str;
        this.C = str2;
        this.f27513c = i4;
        this.f27514d = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f27511a) {
            case 0:
                ((Integer) obj2).getClass();
                t3.b((wd) this.f27515e, this.f27512b, (String) this.f27516f, (String) this.C, (l0.o) obj, l0.p.X(this.f27513c | 1), this.f27514d);
                break;
            default:
                ((Integer) obj2).getClass();
                of.l.c(this.f27512b, (d1.u) this.f27515e, (x.u0) this.f27516f, (t0.a) this.C, (l0.o) obj, l0.p.X(this.f27513c | 1), this.f27514d);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ s3(x0.o oVar, d1.u uVar, x.u0 u0Var, t0.a aVar, int i4, int i10) {
        this.f27512b = oVar;
        this.f27515e = uVar;
        this.f27516f = u0Var;
        this.C = aVar;
        this.f27513c = i4;
        this.f27514d = i10;
    }
}
