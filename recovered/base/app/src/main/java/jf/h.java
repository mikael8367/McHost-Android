package jf;

import lf.x;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25029a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f25030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f25031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f25032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f25033e;

    public /* synthetic */ h(kg.a aVar, x0.o oVar, int i4, int i10) {
        this.f25033e = aVar;
        this.f25030b = oVar;
        this.f25031c = i4;
        this.f25032d = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f25029a) {
            case 0:
                ((Integer) obj2).getClass();
                int iX = l0.p.X(this.f25031c | 1);
                a.b(this.f25030b, (Float) this.f25033e, (l0.o) obj, iX, this.f25032d);
                break;
            default:
                ((Integer) obj2).getClass();
                int iX2 = l0.p.X(this.f25031c | 1);
                x.p0((kg.a) this.f25033e, this.f25030b, (l0.o) obj, iX2, this.f25032d);
                break;
        }
        return r.f34459a;
    }

    public /* synthetic */ h(x0.o oVar, Float f10, int i4, int i10) {
        this.f25030b = oVar;
        this.f25033e = f10;
        this.f25031c = i4;
        this.f25032d = i10;
    }
}
