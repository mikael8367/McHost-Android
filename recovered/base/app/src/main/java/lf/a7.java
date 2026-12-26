package lf;

import cf.zk;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a7 implements kg.e {
    public final /* synthetic */ boolean C;
    public final /* synthetic */ boolean D;
    public final /* synthetic */ boolean E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f26687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.a f26688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.a f26689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f26690f;

    public /* synthetic */ a7(zk zkVar, boolean z2, boolean z8, String str, kg.c cVar, kg.a aVar, boolean z10, kg.a aVar2, int i4) {
        this.f26685a = 2;
        this.f26686b = zkVar;
        this.C = z2;
        this.D = z8;
        this.f26687c = str;
        this.f26690f = cVar;
        this.f26688d = aVar;
        this.E = z10;
        this.f26689e = aVar2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f26685a) {
            case 0:
                ((Integer) obj2).getClass();
                int iX = l0.p.X(1);
                x6.q((ze.k0) this.f26686b, (xe.i) this.f26687c, this.f26688d, this.f26689e, (x0.o) this.f26690f, this.C, this.D, this.E, (l0.o) obj, iX);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iX2 = l0.p.X(1);
                x6.q((ze.k0) this.f26686b, (xe.i) this.f26687c, this.f26688d, this.f26689e, (x0.o) this.f26690f, this.C, this.D, this.E, (l0.o) obj, iX2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iX3 = l0.p.X(196609);
                mf.a.b((zk) this.f26686b, this.C, this.D, (String) this.f26687c, (kg.c) this.f26690f, this.f26688d, this.E, this.f26689e, (l0.o) obj, iX3);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ a7(ze.k0 k0Var, xe.i iVar, kg.a aVar, kg.a aVar2, x0.o oVar, boolean z2, boolean z8, boolean z10, int i4, int i10) {
        this.f26685a = i10;
        this.f26686b = k0Var;
        this.f26687c = iVar;
        this.f26688d = aVar;
        this.f26689e = aVar2;
        this.f26690f = oVar;
        this.C = z2;
        this.D = z8;
        this.E = z10;
    }
}
