package f0;

import cf.j5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.e f21247e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Object obj, Object obj2, kg.e eVar, int i4, int i10) {
        super(2);
        this.f21243a = i10;
        this.f21245c = obj;
        this.f21246d = obj2;
        this.f21247e = eVar;
        this.f21244b = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f21243a) {
            case 0:
                ((Number) obj2).intValue();
                y0.a((p) this.f21245c, (l) this.f21246d, (t0.a) this.f21247e, (l0.o) obj, l0.p.X(this.f21244b | 1));
                break;
            case 1:
                ((Number) obj2).intValue();
                q1.y0 y0Var = (q1.y0) this.f21245c;
                x0.o oVar = (x0.o) this.f21246d;
                int iX = l0.p.X(this.f21244b | 1);
                q1.v0.b(y0Var, oVar, this.f21247e, (l0.o) obj, iX);
                break;
            case 2:
                ((Number) obj2).intValue();
                j5.a((kg.a) this.f21245c, (q2.p) this.f21246d, (t0.a) this.f21247e, (l0.o) obj, l0.p.X(this.f21244b | 1));
                break;
            case 3:
                ((Number) obj2).intValue();
                t0.a aVar = (t0.a) this.f21247e;
                int iX2 = l0.p.X(this.f21244b) | 1;
                aVar.e(this.f21245c, this.f21246d, (l0.o) obj, iX2);
                break;
            case 4:
                ((Number) obj2).intValue();
                u0.g gVar = (u0.g) this.f21245c;
                t0.a aVar2 = (t0.a) this.f21247e;
                int iX3 = l0.p.X(this.f21244b | 1);
                gVar.e(this.f21246d, aVar2, (l0.o) obj, iX3);
                break;
            default:
                ((Number) obj2).intValue();
                z.f0 f0Var = (z.f0) this.f21245c;
                t0.a aVar3 = (t0.a) this.f21247e;
                int iX4 = l0.p.X(this.f21244b | 1);
                f0Var.e(this.f21246d, aVar3, (l0.o) obj, iX4);
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(t0.a aVar, Object obj, Object obj2, int i4) {
        super(2);
        this.f21243a = 3;
        this.f21247e = aVar;
        this.f21245c = obj;
        this.f21246d = obj2;
        this.f21244b = i4;
    }
}
