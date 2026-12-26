package f6;

import j0.x2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f21623f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i4, int i10) {
        super(2);
        this.f21618a = i10;
        this.f21620c = obj;
        this.f21621d = obj2;
        this.f21622e = obj3;
        this.f21623f = obj4;
        this.C = obj5;
        this.f21619b = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f21618a) {
            case 0:
                ((Number) obj2).intValue();
                n.c((x0.o) this.f21620c, (l) this.f21621d, (String) this.f21622e, (x0.g) this.f21623f, (q1.j) this.C, (l0.o) obj, l0.p.X(this.f21619b | 1));
                break;
            case 1:
                ((Number) obj2).intValue();
                x2.b((kg.e) this.f21620c, (kg.e) this.f21621d, (t0.a) this.f21622e, (kg.e) this.f21623f, (kg.e) this.C, (l0.o) obj, l0.p.X(this.f21619b | 1));
                break;
            default:
                ((Number) obj2).intValue();
                t0.a aVar = (t0.a) this.f21620c;
                aVar.c(this.f21621d, this.f21622e, this.f21623f, this.C, (l0.o) obj, l0.p.X(this.f21619b) | 1);
                break;
        }
        return vf.r.f34459a;
    }
}
