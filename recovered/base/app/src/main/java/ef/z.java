package ef;

import gf.c3;
import gf.l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21215d;

    public /* synthetic */ z(int i4, kg.a aVar, kg.c cVar) {
        this.f21212a = 2;
        this.f21214c = cVar;
        this.f21215d = aVar;
        this.f21213b = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f21212a) {
            case 0:
                ((Integer) obj2).intValue();
                h0.f((q1) this.f21214c, (kg.a) this.f21215d, (l0.o) obj, l0.p.X(this.f21213b | 1));
                break;
            case 1:
                ((Integer) obj2).intValue();
                c3.i((l2) this.f21214c, (String) this.f21215d, (l0.o) obj, l0.p.X(this.f21213b | 1));
                break;
            case 2:
                kg.c cVar = (kg.c) this.f21214c;
                ((Integer) obj2).getClass();
                c3.l(l0.p.X(this.f21213b | 1), (kg.a) this.f21215d, cVar, (l0.o) obj);
                break;
            default:
                ((Integer) obj2).getClass();
                kf.h0.s((kf.k0) this.f21214c, (kg.a) this.f21215d, (l0.o) obj, l0.p.X(this.f21213b | 1));
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ z(Object obj, int i4, int i10, Object obj2) {
        this.f21212a = i10;
        this.f21214c = obj;
        this.f21215d = obj2;
        this.f21213b = i4;
    }
}
