package lf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g7 implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26974a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f26975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f26976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f26977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f26978e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f26979f;

    public /* synthetic */ g7(boolean z2, List list, kg.c cVar, String str, kg.c cVar2, boolean z8, int i4) {
        this.f26975b = z2;
        this.f26978e = list;
        this.f26979f = cVar;
        this.D = str;
        this.C = cVar2;
        this.f26976c = z8;
        this.f26977d = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f26974a) {
            case 0:
                ((Integer) obj2).intValue();
                x6.u(this.f26975b, (List) this.f26978e, (kg.c) this.f26979f, (String) this.D, (kg.c) this.C, this.f26976c, (l0.o) obj, l0.p.X(this.f26977d | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                int iX = l0.p.X(1);
                of.f0.k(this.f26975b, (kg.a) this.f26978e, (x0.o) this.f26979f, this.f26976c, (j0.m4) this.C, (w.k) this.D, (l0.o) obj, iX, this.f26977d);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ g7(boolean z2, kg.a aVar, x0.o oVar, boolean z8, j0.m4 m4Var, w.k kVar, int i4, int i10) {
        this.f26975b = z2;
        this.f26978e = aVar;
        this.f26979f = oVar;
        this.f26976c = z8;
        this.C = m4Var;
        this.D = kVar;
        this.f26977d = i10;
    }
}
