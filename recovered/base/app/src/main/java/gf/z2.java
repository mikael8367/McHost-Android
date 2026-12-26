package gf;

import lf.t3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z2 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f22901b;

    public /* synthetic */ z2(int i4, int i10, x0.o oVar) {
        this.f22900a = i10;
        this.f22901b = oVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f22900a;
        l0.o oVar = (l0.o) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                c3.j(this.f22901b, oVar, l0.p.X(1));
                break;
            case 1:
                lf.x.H0(this.f22901b, oVar, l0.p.X(1));
                break;
            default:
                t3.a(this.f22901b, oVar, l0.p.X(1));
                break;
        }
        return vf.r.f34459a;
    }
}
