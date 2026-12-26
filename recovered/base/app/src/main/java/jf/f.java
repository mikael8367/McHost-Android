package jf;

import lf.x;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xe.j f25026b;

    public /* synthetic */ f(xe.j jVar, int i4, int i10) {
        this.f25025a = i10;
        this.f25026b = jVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f25025a;
        l0.o oVar = (l0.o) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                a.d(this.f25026b, oVar, l0.p.X(1));
                break;
            default:
                x.t0(this.f25026b, oVar, l0.p.X(1));
                break;
        }
        return r.f34459a;
    }
}
