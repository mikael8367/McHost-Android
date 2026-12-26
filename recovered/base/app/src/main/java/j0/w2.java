package j0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w2 extends kotlin.jvm.internal.n implements kg.c {
    public final /* synthetic */ q1.q0 C;
    public final /* synthetic */ q1.q0 D;
    public final /* synthetic */ q1.q0 E;
    public final /* synthetic */ int F;
    public final /* synthetic */ int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q1.j0 f24676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x.u0 f24677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m2.l f24678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1.q0 f24679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q1.q0 f24680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f24681f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(q1.j0 j0Var, x.u0 u0Var, m2.l lVar, q1.q0 q0Var, q1.q0 q0Var2, boolean z2, q1.q0 q0Var3, q1.q0 q0Var4, q1.q0 q0Var5, int i4, int i10) {
        super(1);
        this.f24676a = j0Var;
        this.f24677b = u0Var;
        this.f24678c = lVar;
        this.f24679d = q0Var;
        this.f24680e = q0Var2;
        this.f24681f = z2;
        this.C = q0Var3;
        this.D = q0Var4;
        this.E = q0Var5;
        this.F = i4;
        this.G = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int iC;
        int iC2;
        q1.p0 p0Var = (q1.p0) obj;
        x.u0 u0Var = this.f24677b;
        m2.l lVar = this.f24678c;
        float fE = androidx.compose.foundation.layout.a.e(u0Var, lVar);
        q1.j0 j0Var = this.f24676a;
        int iD0 = j0Var.d0(fE);
        int iD1 = j0Var.d0(androidx.compose.foundation.layout.a.d(u0Var, lVar));
        int iD2 = j0Var.d0(u0Var.f35253b);
        int i4 = this.F;
        boolean z2 = this.f24681f;
        q1.q0 q0Var = this.f24679d;
        if (q0Var != null) {
            if (z2) {
                iC2 = iD2;
            } else {
                iC2 = s.f0.c(1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (i4 - q0Var.f30209b) / 2.0f);
            }
            q1.p0.g(p0Var, q0Var, iD0, iC2);
        }
        q1.q0 q0Var2 = this.f24680e;
        if (q0Var2 != null) {
            int i10 = (this.G - iD1) - q0Var2.f30208a;
            if (z2) {
                iC = iD2;
            } else {
                iC = s.f0.c(1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (i4 - q0Var2.f30209b) / 2.0f);
            }
            q1.p0.g(p0Var, q0Var2, i10, iC);
        }
        float f10 = u6.f24628b;
        int i11 = iD0 + (q0Var != null ? q0Var.f30208a : 0);
        q1.q0 q0Var3 = this.E;
        q1.q0 q0Var4 = this.D;
        q1.q0 q0Var5 = this.C;
        if (!z2) {
            iD2 = s.f0.c(1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (i4 - (((q0Var5 != null ? q0Var5.f30209b : 0) + (q0Var4 != null ? q0Var4.f30209b : 0)) + (q0Var3 != null ? q0Var3.f30209b : 0))) / 2.0f);
        }
        if (q0Var4 != null) {
            q1.p0.g(p0Var, q0Var4, i11, iD2);
        }
        int i12 = iD2 + (q0Var4 != null ? q0Var4.f30209b : 0);
        if (q0Var5 != null) {
            q1.p0.g(p0Var, q0Var5, i11, i12);
        }
        int i13 = i12 + (q0Var5 != null ? q0Var5.f30209b : 0);
        if (q0Var3 != null) {
            q1.p0.g(p0Var, q0Var3, i11, i13);
        }
        return vf.r.f34459a;
    }
}
