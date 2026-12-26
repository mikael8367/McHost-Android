package j0;

import com.fatfrog.mchost.R;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e4 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ boolean C;
    public final /* synthetic */ a2.b0 D;
    public final /* synthetic */ d0.b1 E;
    public final /* synthetic */ d0.a1 F;
    public final /* synthetic */ boolean G;
    public final /* synthetic */ int H;
    public final /* synthetic */ int I;
    public final /* synthetic */ g2.d0 J;
    public final /* synthetic */ w.k K;
    public final /* synthetic */ kg.e L;
    public final /* synthetic */ kg.e M;
    public final /* synthetic */ kg.e N;
    public final /* synthetic */ kg.e O;
    public final /* synthetic */ kg.e P;
    public final /* synthetic */ d1.m0 Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kg.e f24079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f24080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f24081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m6 f24082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f24083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kg.c f24084f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(kg.e eVar, x0.o oVar, boolean z2, m6 m6Var, String str, kg.c cVar, boolean z8, a2.b0 b0Var, d0.b1 b1Var, d0.a1 a1Var, boolean z10, int i4, int i10, g2.d0 d0Var, w.k kVar, kg.e eVar2, kg.e eVar3, kg.e eVar4, kg.e eVar5, kg.e eVar6, d1.m0 m0Var) {
        super(2);
        this.f24079a = eVar;
        this.f24080b = oVar;
        this.f24081c = z2;
        this.f24082d = m6Var;
        this.f24083e = str;
        this.f24084f = cVar;
        this.C = z8;
        this.D = b0Var;
        this.E = b1Var;
        this.F = a1Var;
        this.G = z10;
        this.H = i4;
        this.I = i10;
        this.J = d0Var;
        this.K = kVar;
        this.L = eVar2;
        this.M = eVar3;
        this.N = eVar4;
        this.O = eVar5;
        this.P = eVar6;
        this.Q = m0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        l0.o oVar = (l0.o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            kg.e eVar = this.f24079a;
            x0.o oVarA = this.f24080b;
            if (eVar != null) {
                oVarA = androidx.compose.foundation.layout.a.n(y1.l.a(oVarA, true, r0.F), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i4.f24234b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
            }
            String strZ = t1.z(R.string.default_error_message, oVar);
            float f10 = u6.f24628b;
            boolean z2 = this.f24081c;
            if (z2) {
                oVarA = y1.l.a(oVarA, false, new f6.w(strZ, 5));
            }
            x0.o oVarA2 = androidx.compose.foundation.layout.c.a(oVarA, c4.f23997c, c4.f23996b);
            oVar.W(-1885422187);
            m6 m6Var = this.f24082d;
            l0.t0 t0VarR = l0.p.R(new d1.u(z2 ? m6Var.j : m6Var.f24377i), oVar);
            oVar.s(false);
            d1.o0 o0Var = new d1.o0(((d1.u) t0VarR.getValue()).f19351a);
            kg.e eVar2 = this.P;
            d1.m0 m0Var = this.Q;
            String str = this.f24083e;
            boolean z8 = this.C;
            boolean z10 = this.G;
            g2.d0 d0Var = this.J;
            w.k kVar = this.K;
            d0.z0.c(str, this.f24084f, oVarA2, z8, this.D, this.E, this.F, z10, this.H, this.I, d0Var, null, kVar, o0Var, t0.f.b(oVar, 1474611661, new d4(str, z8, z10, d0Var, kVar, this.f24081c, this.f24079a, this.L, this.M, this.N, this.O, eVar2, m6Var, m0Var)), oVar, 0, 196608, CodedOutputStream.DEFAULT_BUFFER_SIZE);
        }
        return vf.r.f34459a;
    }
}
