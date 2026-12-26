package d0;

import j0.c7;
import j0.d7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18982a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f18983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18984c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(long j, t0.a aVar) {
        super(2);
        this.f18983b = j;
        this.f18984c = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f18982a) {
            case 0:
                ((Number) obj2).intValue();
                x0.o oVar = (x0.o) this.f18984c;
                int iX = l0.p.X(385);
                g.a(this.f18983b, oVar, (l0.o) obj, iX);
                break;
            default:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    j0.t1.o(this.f18983b, d7.a((c7) oVar2.l(d7.f24060a), k0.g.f25289a), t0.f.b(oVar2, -1771489750, new j0.e((t0.a) this.f18984c, 3, (byte) 0)), oVar2, 384);
                }
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(long j, x0.o oVar, int i4) {
        super(2);
        this.f18983b = j;
        this.f18984c = oVar;
    }
}
