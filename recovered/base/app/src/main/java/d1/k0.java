package d1;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class k0 extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Shader f19327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f19328b = c1.f.f2955c;

    @Override // d1.q
    public final void a(float f10, long j, g gVar) {
        Shader shaderB = this.f19327a;
        if (shaderB == null || !c1.f.a(this.f19328b, j)) {
            if (c1.f.e(j)) {
                shaderB = null;
                this.f19327a = null;
                this.f19328b = c1.f.f2955c;
            } else {
                shaderB = b(j);
                this.f19327a = shaderB;
                this.f19328b = j;
            }
        }
        long jC = h0.c(((Paint) gVar.f19306c).getColor());
        long j10 = u.f19344b;
        if (!u.d(jC, j10)) {
            gVar.s(j10);
        }
        if (!kotlin.jvm.internal.m.a((Shader) gVar.f19307d, shaderB)) {
            gVar.w(shaderB);
        }
        if (((Paint) gVar.f19306c).getAlpha() / 255.0f == f10) {
            return;
        }
        gVar.q(f10);
    }

    public abstract Shader b(long j);
}
