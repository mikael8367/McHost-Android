package gf;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p1 extends cg.i implements kg.c {
    public final /* synthetic */ boolean C;
    public final /* synthetic */ boolean D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f22694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f22695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f22697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f22698f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(l2 l2Var, String str, boolean z2, boolean z8, boolean z10, boolean z11, boolean z12, ag.c cVar) {
        super(1, cVar);
        this.f22694b = l2Var;
        this.f22695c = str;
        this.f22696d = z2;
        this.f22697e = z8;
        this.f22698f = z10;
        this.C = z11;
        this.D = z12;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new p1(this.f22694b, this.f22695c, this.f22696d, this.f22697e, this.f22698f, this.C, this.D, cVar);
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        return ((p1) create((ag.c) obj)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f22693a;
        if (i4 == 0) {
            n5.y(obj);
            boolean z2 = this.f22697e && !this.f22698f;
            this.f22693a = 1;
            if (l2.b(this.f22694b, this.f22695c, this.f22696d, z2, this.C, this.f22698f, this.D, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return vf.r.f34459a;
    }
}
