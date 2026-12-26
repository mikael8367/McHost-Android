package j0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.n implements kg.c {
    public final /* synthetic */ int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q1.q0 f23908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f23909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f23910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1.q0 f23911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f23912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q1.q0 f23913f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(q1.q0 q0Var, int i4, int i10, q1.q0 q0Var2, int i11, q1.q0 q0Var3, int i12) {
        super(1);
        this.f23908a = q0Var;
        this.f23909b = i4;
        this.f23910c = i10;
        this.f23911d = q0Var2;
        this.f23912e = i11;
        this.f23913f = q0Var3;
        this.C = i12;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        q1.p0 p0Var = (q1.p0) obj;
        int i4 = this.f23910c;
        q1.q0 q0Var = this.f23908a;
        if (q0Var != null) {
            q1.p0.g(p0Var, q0Var, 0, s.f0.c(1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (i4 - this.f23909b) / 2.0f));
        }
        q1.q0 q0Var2 = this.f23911d;
        int i10 = this.f23912e;
        q1.p0.g(p0Var, q0Var2, i10, 0);
        q1.q0 q0Var3 = this.f23913f;
        if (q0Var3 != null) {
            q1.p0.g(p0Var, q0Var3, i10 + q0Var2.f30208a, s.f0.c(1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (i4 - this.C) / 2.0f));
        }
        return vf.r.f34459a;
    }
}
