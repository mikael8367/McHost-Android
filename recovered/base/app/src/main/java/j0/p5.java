package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p5 extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long f24466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24467c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p5(Object obj, ag.c cVar, int i4) {
        super(3, cVar);
        this.f24465a = i4;
        this.f24467c = obj;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f24465a) {
            case 0:
                long j = ((c1.c) obj2).f2940a;
                p5 p5Var = new p5((r5) this.f24467c, (ag.c) obj3, 0);
                p5Var.f24466b = j;
                vf.r rVar = vf.r.f34459a;
                p5Var.invokeSuspend(rVar);
                return rVar;
            default:
                long j10 = ((m2.p) obj2).f28128a;
                p5 p5Var2 = new p5((v.z0) this.f24467c, (ag.c) obj3, 1);
                p5Var2.f24466b = j10;
                vf.r rVar2 = vf.r.f34459a;
                p5Var2.invokeSuspend(rVar2);
                return rVar2;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f24465a;
        vf.r rVar = vf.r.f34459a;
        Object obj2 = this.f24467c;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                cf.n5.y(obj);
                long j = this.f24466b;
                r5 r5Var = (r5) obj2;
                r5Var.H.i((r5Var.C ? r5Var.f24531f.h() - c1.c.d(j) : c1.c.d(j)) - r5Var.G.h());
                break;
            default:
                bg.a aVar2 = bg.a.f2840a;
                cf.n5.y(obj);
                v.z0 z0Var = (v.z0) obj2;
                ug.e0.D(z0Var.M.c(), null, null, new f0.r0(z0Var, this.f24466b, null, 5), 3);
                break;
        }
        return rVar;
    }
}
