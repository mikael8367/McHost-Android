package d1;

import af.x1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends x0.n implements s1.y {
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public long O;
    public m0 P;
    public boolean Q;
    public long R;
    public long S;
    public b0.d T;

    @Override // s1.y
    public final q1.i0 e(q1.j0 j0Var, q1.g0 g0Var, long j) {
        q1.q0 q0VarB = g0Var.B(j);
        return j0Var.E(q0VarB.f30208a, q0VarB.f30209b, wf.u.f35061a, new x1(12, q0VarB, this));
    }

    @Override // x0.n
    public final boolean p0() {
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb2.append(this.J);
        sb2.append(", scaleY=");
        sb2.append(this.K);
        sb2.append(", alpha = ");
        sb2.append(this.L);
        sb2.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb2.append(this.M);
        sb2.append(", rotationX=0.0, rotationY=0.0, rotationZ=0.0, cameraDistance=");
        sb2.append(this.N);
        sb2.append(", transformOrigin=");
        sb2.append((Object) p0.a(this.O));
        sb2.append(", shape=");
        sb2.append(this.P);
        sb2.append(", clip=");
        sb2.append(this.Q);
        sb2.append(", renderEffect=null, ambientShadowColor=");
        s.f0.w(this.R, ", spotShadowColor=", sb2);
        sb2.append((Object) u.j(this.S));
        sb2.append(", compositingStrategy=CompositingStrategy(value=0))");
        return sb2.toString();
    }
}
