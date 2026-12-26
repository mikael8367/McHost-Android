package ef;

import java.util.ArrayList;
import qf.d3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l1 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21021a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x0.o f21023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f21024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vf.a f21026f;

    public /* synthetic */ l1(ArrayList arrayList, int i4, kg.c cVar, x0.o oVar, boolean z2, int i10) {
        this.f21025e = arrayList;
        this.f21022b = i4;
        this.f21026f = cVar;
        this.f21023c = oVar;
        this.f21024d = z2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f21021a) {
            case 0:
                ((Integer) obj2).getClass();
                int iX = l0.p.X(1);
                p1.i((d3) this.f21025e, this.f21024d, this.f21022b, this.f21023c, (kg.a) this.f21026f, (l0.o) obj, iX);
                break;
            default:
                ((Integer) obj2).getClass();
                int iX2 = l0.p.X(3073);
                of.l.d((ArrayList) this.f21025e, this.f21022b, (kg.c) this.f21026f, this.f21023c, this.f21024d, (l0.o) obj, iX2);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ l1(d3 d3Var, boolean z2, int i4, x0.o oVar, kg.a aVar, int i10) {
        this.f21025e = d3Var;
        this.f21024d = z2;
        this.f21022b = i4;
        this.f21023c = oVar;
        this.f21026f = aVar;
    }
}
