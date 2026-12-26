package ef;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t0 implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ Object G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21133a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f21135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f21136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f21138f;

    public /* synthetic */ t0(q1 q1Var, boolean z2, Long l10, boolean z8, List list, kg.c cVar, Long l11, Long l12, boolean z10, kg.c cVar2, int i4) {
        this.f21137e = q1Var;
        this.f21134b = z2;
        this.f21138f = l10;
        this.f21135c = z8;
        this.E = list;
        this.F = cVar;
        this.C = l11;
        this.D = l12;
        this.f21136d = z10;
        this.G = cVar2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f21133a) {
            case 0:
                ((Integer) obj2).getClass();
                int iX = l0.p.X(1);
                p1.r((q1) this.f21137e, this.f21134b, (Long) this.f21138f, this.f21135c, (List) this.E, (kg.c) this.F, (Long) this.C, (Long) this.D, this.f21136d, (kg.c) this.G, (l0.o) obj, iX);
                break;
            default:
                ((Integer) obj2).getClass();
                int iX2 = l0.p.X(196609);
                lf.x.i((xe.g) this.f21137e, (xe.i) this.f21138f, (String) this.C, this.f21134b, (kg.a) this.D, (kg.a) this.E, this.f21135c, (lf.a) this.F, this.f21136d, (String) this.G, (l0.o) obj, iX2);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ t0(xe.g gVar, xe.i iVar, String str, boolean z2, kg.a aVar, kg.a aVar2, boolean z8, lf.a aVar3, boolean z10, String str2, int i4) {
        this.f21137e = gVar;
        this.f21138f = iVar;
        this.C = str;
        this.f21134b = z2;
        this.D = aVar;
        this.E = aVar2;
        this.f21135c = z8;
        this.F = aVar3;
        this.f21136d = z10;
        this.G = str2;
    }
}
