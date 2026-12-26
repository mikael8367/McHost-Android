package ef;

import lf.u2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f1 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f20957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f20958c;

    public /* synthetic */ f1(String str, int i4, int i10, String str2) {
        this.f20956a = i10;
        this.f20957b = str;
        this.f20958c = str2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        int i4 = this.f20956a;
        l0.o oVar = (l0.o) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                p1.w(this.f20957b, this.f20958c, oVar, l0.p.X(1));
                break;
            default:
                u2.a(this.f20957b, this.f20958c, oVar, l0.p.X(1));
                break;
        }
        return vf.r.f34459a;
    }
}
