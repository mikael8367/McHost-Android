package androidx.compose.ui.graphics;

import b0.d;
import com.unity3d.services.UnityAdsConstants;
import d1.m0;
import d1.n0;
import d1.p0;
import d1.u;
import kotlin.jvm.internal.m;
import s.f0;
import s1.f;
import s1.s0;
import s1.w0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class GraphicsLayerElement extends s0 {
    public final boolean C;
    public final long D;
    public final long E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m0 f1196f;

    public GraphicsLayerElement(float f10, float f11, float f12, float f13, long j, m0 m0Var, boolean z2, long j10, long j11) {
        this.f1191a = f10;
        this.f1192b = f11;
        this.f1193c = f12;
        this.f1194d = f13;
        this.f1195e = j;
        this.f1196f = m0Var;
        this.C = z2;
        this.D = j10;
        this.E = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GraphicsLayerElement) {
            GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
            if (Float.compare(this.f1191a, graphicsLayerElement.f1191a) == 0 && Float.compare(this.f1192b, graphicsLayerElement.f1192b) == 0 && Float.compare(this.f1193c, graphicsLayerElement.f1193c) == 0 && Float.compare(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) == 0 && Float.compare(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) == 0 && Float.compare(this.f1194d, graphicsLayerElement.f1194d) == 0 && Float.compare(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) == 0 && Float.compare(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) == 0 && Float.compare(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) == 0 && Float.compare(8.0f, 8.0f) == 0) {
                long j = graphicsLayerElement.f1195e;
                int i4 = p0.f19339c;
                if (this.f1195e == j && m.a(this.f1196f, graphicsLayerElement.f1196f) && this.C == graphicsLayerElement.C && u.d(this.D, graphicsLayerElement.D) && u.d(this.E, graphicsLayerElement.E)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // s1.s0
    public final n f() {
        n0 n0Var = new n0();
        n0Var.J = this.f1191a;
        n0Var.K = this.f1192b;
        n0Var.L = this.f1193c;
        n0Var.M = this.f1194d;
        n0Var.N = 8.0f;
        n0Var.O = this.f1195e;
        n0Var.P = this.f1196f;
        n0Var.Q = this.C;
        n0Var.R = this.D;
        n0Var.S = this.E;
        n0Var.T = new d(n0Var, 4);
        return n0Var;
    }

    @Override // s1.s0
    public final int hashCode() {
        int iD = f0.d(8.0f, f0.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f0.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f0.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f0.d(this.f1194d, f0.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f0.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f0.d(this.f1193c, f0.d(this.f1192b, Float.hashCode(this.f1191a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i4 = p0.f19339c;
        int iF = f0.f((this.f1196f.hashCode() + f0.g(iD, this.f1195e, 31)) * 31, 961, this.C);
        int i10 = u.f19350h;
        return Integer.hashCode(0) + f0.g(f0.g(iF, this.D, 31), this.E, 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        n0 n0Var = (n0) nVar;
        n0Var.J = this.f1191a;
        n0Var.K = this.f1192b;
        n0Var.L = this.f1193c;
        n0Var.M = this.f1194d;
        n0Var.N = 8.0f;
        n0Var.O = this.f1195e;
        n0Var.P = this.f1196f;
        n0Var.Q = this.C;
        n0Var.R = this.D;
        n0Var.S = this.E;
        w0 w0Var = f.z(n0Var, 2).F;
        if (w0Var != null) {
            w0Var.W0(n0Var.T, true);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb2.append(this.f1191a);
        sb2.append(", scaleY=");
        sb2.append(this.f1192b);
        sb2.append(", alpha=");
        sb2.append(this.f1193c);
        sb2.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb2.append(this.f1194d);
        sb2.append(", rotationX=0.0, rotationY=0.0, rotationZ=0.0, cameraDistance=8.0, transformOrigin=");
        sb2.append((Object) p0.a(this.f1195e));
        sb2.append(", shape=");
        sb2.append(this.f1196f);
        sb2.append(", clip=");
        sb2.append(this.C);
        sb2.append(", renderEffect=null, ambientShadowColor=");
        f0.w(this.D, ", spotShadowColor=", sb2);
        sb2.append((Object) u.j(this.E));
        sb2.append(", compositingStrategy=CompositingStrategy(value=0))");
        return sb2.toString();
    }
}
