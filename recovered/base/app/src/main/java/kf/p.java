package kf;

import gf.l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ kg.e D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26027a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f26028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f26029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f26030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f26031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f26032f;

    public /* synthetic */ p(gf.z zVar, String str, kg.a aVar, kg.a aVar2, gf.l lVar, kg.e eVar, int i4) {
        this.f26030d = zVar;
        this.f26028b = str;
        this.f26031e = aVar;
        this.f26032f = aVar2;
        this.C = lVar;
        this.D = eVar;
        this.f26029c = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f26027a) {
            case 0:
                ((Integer) obj2).getClass();
                int iX = l0.p.X(196993);
                h0.c((r4.a0) this.f26030d, (l2) this.f26031e, (s0) this.f26032f, this.f26028b, (String) this.C, (t0.a) this.D, (l0.o) obj, iX, this.f26029c);
                break;
            default:
                ((Integer) obj2).getClass();
                lf.x.T((gf.z) this.f26030d, this.f26028b, (kg.a) this.f26031e, (kg.a) this.f26032f, (gf.l) this.C, this.D, (l0.o) obj, l0.p.X(this.f26029c | 1));
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ p(r4.a0 a0Var, l2 l2Var, s0 s0Var, String str, String str2, t0.a aVar, int i4, int i10) {
        this.f26030d = a0Var;
        this.f26031e = l2Var;
        this.f26032f = s0Var;
        this.f26028b = str;
        this.C = str2;
        this.D = aVar;
        this.f26029c = i10;
    }
}
