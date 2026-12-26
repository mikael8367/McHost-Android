package x;

import cf.nj;
import cf.th;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35240a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f35241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f35242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f35243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f35244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f35245f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Object obj, int i4, z.w wVar, t0.a aVar, int i10) {
        super(2);
        this.f35243d = obj;
        this.f35241b = i4;
        this.f35244e = wVar;
        this.f35245f = aVar;
        this.f35242c = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f35240a) {
            case 0:
                ((Number) obj2).intValue();
                ea.z.a((x0.o) this.f35243d, (x0.g) this.f35244e, (t0.a) this.f35245f, (l0.o) obj, l0.p.X(this.f35241b | 1), this.f35242c);
                break;
            case 1:
                ((Number) obj2).intValue();
                y.k kVar = (y.k) this.f35243d;
                th.a(kVar, this.f35244e, this.f35241b, this.f35245f, (l0.o) obj, l0.p.X(this.f35242c | 1));
                break;
            default:
                ((Number) obj2).intValue();
                z.w wVar = (z.w) this.f35244e;
                t0.a aVar = (t0.a) this.f35245f;
                nj.a(this.f35243d, this.f35241b, wVar, aVar, (l0.o) obj, l0.p.X(this.f35242c | 1));
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(x0.o oVar, x0.g gVar, t0.a aVar, int i4, int i10) {
        super(2);
        this.f35243d = oVar;
        this.f35244e = gVar;
        this.f35245f = aVar;
        this.f35241b = i4;
        this.f35242c = i10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(y.k kVar, Object obj, int i4, Object obj2, int i10) {
        super(2);
        this.f35243d = kVar;
        this.f35244e = obj;
        this.f35241b = i4;
        this.f35245f = obj2;
        this.f35242c = i10;
    }
}
