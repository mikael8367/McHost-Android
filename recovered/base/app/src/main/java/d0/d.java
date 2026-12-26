package d0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f18999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f19001d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(float f10, Object obj, Object obj2, int i4) {
        super(1);
        this.f18998a = i4;
        this.f18999b = f10;
        this.f19000c = obj;
        this.f19001d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0023 A[PHI: r2
      0x0023: PHI (r2v25 float) = (r2v21 float), (r2v29 float) binds: [B:14:0x0038, B:7:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kg.c
    public final Object invoke(Object obj) {
        long jRound;
        float fFloatValue;
        switch (this.f18998a) {
            case 0:
                s1.h0 h0Var = (s1.h0) obj;
                h0Var.a();
                d1.f fVar = (d1.f) this.f19000c;
                d1.m mVar = (d1.m) this.f19001d;
                com.google.android.gms.internal.p000firebaseauthapi.f fVar2 = h0Var.f31833a.f21508b;
                long jI = fVar2.i();
                fVar2.h().g();
                r8.i iVar = (r8.i) fVar2.f16406b;
                iVar.m(this.f18999b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                long j = c1.c.f2936b;
                d1.s sVarH = ((com.google.android.gms.internal.p000firebaseauthapi.f) iVar.f31512a).h();
                sVarH.o(c1.c.d(j), c1.c.e(j));
                sVarH.p();
                sVarH.o(-c1.c.d(j), -c1.c.e(j));
                f1.d.J(h0Var, fVar, mVar);
                fVar2.h().q();
                fVar2.m(jI);
                return vf.r.f34459a;
            case 1:
                long jLongValue = ((Number) obj).longValue();
                v.b2 b2Var = (v.b2) this.f19000c;
                if (b2Var.f33675b == Long.MIN_VALUE) {
                    b2Var.f33675b = jLongValue;
                }
                float f10 = b2Var.f33678e;
                t.j jVar = new t.j(f10);
                float f11 = this.f18999b;
                t.j jVar2 = v.b2.f33673f;
                if (f11 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    jRound = b2Var.f33674a.c(new t.j(f10), jVar2, b2Var.f33676c);
                } else {
                    double d10 = (jLongValue - b2Var.f33675b) / f11;
                    if (Double.isNaN(d10)) {
                        throw new IllegalArgumentException("Cannot round NaN value.");
                    }
                    jRound = Math.round(d10);
                }
                long j10 = jRound;
                float f12 = ((t.j) b2Var.f33674a.d(j10, jVar, jVar2, b2Var.f33676c)).f32396a;
                b2Var.f33676c = (t.j) b2Var.f33674a.h(j10, jVar, jVar2, b2Var.f33676c);
                b2Var.f33675b = jLongValue;
                float f13 = b2Var.f33678e - f12;
                b2Var.f33678e = f12;
                ((kg.c) this.f19001d).invoke(Float.valueOf(f13));
                return vf.r.f34459a;
            default:
                t.g gVar = (t.g) obj;
                kotlin.jvm.internal.z zVar = (kotlin.jvm.internal.z) this.f19000c;
                float f14 = this.f18999b;
                float f15 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                if (f14 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    fFloatValue = ((Number) gVar.f32378e.getValue()).floatValue();
                    if (fFloatValue <= f14) {
                        f14 = fFloatValue;
                    }
                    f15 = f14;
                } else if (f14 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    fFloatValue = ((Number) gVar.f32378e.getValue()).floatValue();
                    if (fFloatValue >= f14) {
                        f14 = fFloatValue;
                    }
                    f15 = f14;
                }
                float f16 = f15 - zVar.f26134a;
                if (f16 != ((v.y0) this.f19001d).a(f16) || f15 != ((Number) gVar.f32378e.getValue()).floatValue()) {
                    gVar.a();
                }
                zVar.f26134a += f16;
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(v.b2 b2Var, float f10, kg.c cVar) {
        super(1);
        this.f18998a = 1;
        this.f19000c = b2Var;
        this.f18999b = f10;
        this.f19001d = cVar;
    }
}
