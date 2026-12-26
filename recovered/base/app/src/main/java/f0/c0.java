package f0;

import j0.a5;
import j0.c7;
import j0.i3;
import j0.t1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0.a f21265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f21266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f21268f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(Object obj, Object obj2, Object obj3, t0.a aVar, int i4, int i10) {
        super(2);
        this.f21263a = i10;
        this.f21264b = obj;
        this.f21267e = obj2;
        this.f21268f = obj3;
        this.f21265c = aVar;
        this.f21266d = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f21263a) {
            case 0:
                ((Number) obj2).intValue();
                x0.o oVar = (x0.o) this.f21264b;
                s sVar = (s) this.f21267e;
                kg.c cVar = (kg.c) this.f21268f;
                y0.b(oVar, sVar, cVar, this.f21265c, (l0.o) obj, l0.p.X(this.f21266d | 1));
                break;
            case 1:
                ((Number) obj2).intValue();
                kg.a aVar = (kg.a) this.f21267e;
                x0.o oVar2 = (x0.o) this.f21264b;
                q2.p pVar = (q2.p) this.f21268f;
                j0.w.b(aVar, oVar2, pVar, this.f21265c, (l0.o) obj, l0.p.X(this.f21266d | 1));
                break;
            case 2:
                ((Number) obj2).intValue();
                j0.i1 i1Var = (j0.i1) this.f21264b;
                a5 a5Var = (a5) this.f21267e;
                c7 c7Var = (c7) this.f21268f;
                t1.j(i1Var, a5Var, c7Var, this.f21265c, (l0.o) obj, l0.p.X(this.f21266d | 1));
                break;
            case 3:
                ((Number) obj2).intValue();
                i3 i3Var = (i3) this.f21264b;
                kg.a aVar2 = (kg.a) this.f21267e;
                x.h1 h1Var = (x.h1) this.f21268f;
                t1.l(i3Var, aVar2, h1Var, this.f21265c, (l0.o) obj, l0.p.X(this.f21266d | 1));
                break;
            case 4:
                ((Number) obj2).intValue();
                t.y0 y0Var = (t.y0) this.f21264b;
                s.c0 c0Var = (s.c0) this.f21267e;
                s.d0 d0Var = (s.d0) this.f21268f;
                androidx.compose.animation.a.c(y0Var, c0Var, d0Var, this.f21265c, (l0.o) obj, l0.p.X(this.f21266d | 1));
                break;
            default:
                ((Number) obj2).intValue();
                this.f21265c.d(this.f21264b, this.f21267e, this.f21268f, (l0.o) obj, l0.p.X(this.f21266d) | 1);
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(kg.a aVar, x0.o oVar, q2.p pVar, t0.a aVar2, int i4) {
        super(2);
        this.f21263a = 1;
        this.f21267e = aVar;
        this.f21264b = oVar;
        this.f21268f = pVar;
        this.f21265c = aVar2;
        this.f21266d = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(t.y0 y0Var, s.c0 c0Var, s.d0 d0Var, t0.a aVar, int i4) {
        super(2);
        this.f21263a = 4;
        this.f21264b = y0Var;
        this.f21267e = c0Var;
        this.f21268f = d0Var;
        this.f21265c = aVar;
        this.f21266d = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(t0.a aVar, Object obj, Object obj2, Object obj3, int i4) {
        super(2);
        this.f21263a = 5;
        this.f21265c = aVar;
        this.f21264b = obj;
        this.f21267e = obj2;
        this.f21268f = obj3;
        this.f21266d = i4;
    }
}
