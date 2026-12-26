package f0;

import j0.u3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21298a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21301d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(x0.o oVar, a2.a aVar, boolean z2, int i4) {
        super(2);
        this.f21300c = oVar;
        this.f21301d = aVar;
        this.f21299b = z2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f21298a) {
            case 0:
                ((Number) obj2).intValue();
                x0.o oVar = (x0.o) this.f21300c;
                a2.a aVar = (a2.a) this.f21301d;
                int iX = l0.p.X(1);
                y0.e(oVar, aVar, this.f21299b, (l0.o) obj, iX);
                return vf.r.f34459a;
            case 1:
                ((Number) obj2).intValue();
                l2.h hVar = (l2.h) this.f21300c;
                k1 k1Var = (k1) this.f21301d;
                int iX2 = l0.p.X(519);
                y0.g(this.f21299b, hVar, k1Var, (l0.o) obj, iX2);
                return vf.r.f34459a;
            case 2:
                float fFloatValue = ((Number) obj).floatValue();
                float fFloatValue2 = ((Number) obj2).floatValue();
                ug.e0.D((zg.d) this.f21300c, null, null, new u.k1(this.f21299b, (u.n1) this.f21301d, fFloatValue2, fFloatValue, null), 3);
                return Boolean.TRUE;
            default:
                float fFloatValue3 = ((Number) obj).floatValue();
                float fFloatValue4 = ((Number) obj2).floatValue();
                if (this.f21299b) {
                    fFloatValue3 = fFloatValue4;
                }
                ug.e0.D((zg.d) this.f21300c, null, null, new u3((y.d) this.f21301d, fFloatValue3, null, 1), 3);
                return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(zg.d dVar, boolean z2, u.n1 n1Var) {
        super(2);
        this.f21300c = dVar;
        this.f21299b = z2;
        this.f21301d = n1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(boolean z2, l2.h hVar, k1 k1Var, int i4) {
        super(2);
        this.f21299b = z2;
        this.f21300c = hVar;
        this.f21301d = k1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(boolean z2, zg.d dVar, y.d dVar2) {
        super(2);
        this.f21299b = z2;
        this.f21300c = dVar;
        this.f21301d = dVar2;
    }
}
