package kf;

import gf.l2;
import lf.x6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f26065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.a f26066c;

    public /* synthetic */ w(l2 l2Var, kg.a aVar, int i4, int i10) {
        this.f26064a = i10;
        this.f26065b = l2Var;
        this.f26066c = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f26064a;
        l0.o oVar = (l0.o) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                h0.t(this.f26065b, this.f26066c, oVar, l0.p.X(1));
                break;
            default:
                x6.r(this.f26065b, this.f26066c, oVar, l0.p.X(49));
                break;
        }
        return vf.r.f34459a;
    }
}
