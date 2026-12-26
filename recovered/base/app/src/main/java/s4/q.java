package s4;

import cf.v;
import r4.a0;
import r4.x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ kg.c C;
    public final /* synthetic */ int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f31952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f31953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.c f31954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.c f31955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kg.c f31956f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(a0 a0Var, x xVar, kg.c cVar, kg.c cVar2, kg.c cVar3, kg.c cVar4, int i4, int i10) {
        super(2);
        this.f31951a = i10;
        switch (i10) {
            case 1:
                this.f31952b = a0Var;
                this.f31953c = xVar;
                this.f31954d = cVar;
                this.f31955e = cVar2;
                this.f31956f = cVar3;
                this.C = cVar4;
                this.D = i4;
                super(2);
                break;
            case 2:
                this.f31952b = a0Var;
                this.f31953c = xVar;
                this.f31954d = cVar;
                this.f31955e = cVar2;
                this.f31956f = cVar3;
                this.C = cVar4;
                this.D = i4;
                super(2);
                break;
            default:
                this.f31952b = a0Var;
                this.f31953c = xVar;
                this.f31954d = cVar;
                this.f31955e = cVar2;
                this.f31956f = cVar3;
                this.C = cVar4;
                this.D = i4;
                break;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f31951a) {
            case 0:
                ((Number) obj2).intValue();
                v.d(this.f31952b, this.f31953c, this.f31954d, this.f31955e, this.f31956f, this.C, (l0.o) obj, l0.p.X(this.D | 1));
                break;
            case 1:
                ((Number) obj2).intValue();
                v.d(this.f31952b, this.f31953c, this.f31954d, this.f31955e, this.f31956f, this.C, (l0.o) obj, l0.p.X(this.D | 1));
                break;
            default:
                ((Number) obj2).intValue();
                v.d(this.f31952b, this.f31953c, this.f31954d, this.f31955e, this.f31956f, this.C, (l0.o) obj, l0.p.X(this.D | 1));
                break;
        }
        return vf.r.f34459a;
    }
}
