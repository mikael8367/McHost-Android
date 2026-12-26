package u;

import cf.nj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.n implements kg.c {
    public final /* synthetic */ long C;
    public final /* synthetic */ f1.h D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f33115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d1.q f33116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f33117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f33118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f33119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f33120f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(boolean z2, d1.o0 o0Var, long j, float f10, float f11, long j10, long j11, f1.h hVar) {
        super(1);
        this.f33115a = z2;
        this.f33116b = o0Var;
        this.f33117c = j;
        this.f33118d = f10;
        this.f33119e = f11;
        this.f33120f = j10;
        this.C = j11;
        this.D = hVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        s1.h0 h0Var = (s1.h0) obj;
        h0Var.a();
        f1.b bVar = h0Var.f31833a;
        if (this.f33115a) {
            f1.d.Y(h0Var, this.f33116b, 0L, 0L, this.f33117c, null, 246);
        } else {
            long j = this.f33117c;
            float fB = c1.a.b(j);
            float f10 = this.f33118d;
            if (fB < f10) {
                float fD = c1.f.d(bVar.f());
                float f11 = this.f33119e;
                float fB2 = c1.f.b(bVar.f()) - f11;
                com.google.android.gms.internal.p000firebaseauthapi.f fVar = bVar.f21508b;
                long jI = fVar.i();
                fVar.h().g();
                d1.s sVarH = ((com.google.android.gms.internal.p000firebaseauthapi.f) ((r8.i) fVar.f16406b).f31512a).h();
                float f12 = this.f33119e;
                sVarH.n(f12, f12, fD - f11, fB2, 0);
                f1.d.Y(h0Var, this.f33116b, 0L, 0L, this.f33117c, null, 246);
                fVar.h().q();
                fVar.m(jI);
            } else {
                f1.d.Y(h0Var, this.f33116b, this.f33120f, this.C, nj.w(f10, j), this.D, 208);
            }
        }
        return vf.r.f34459a;
    }
}
