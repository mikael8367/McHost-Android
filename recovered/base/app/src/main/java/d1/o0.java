package d1;

import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19337a;

    public o0(long j) {
        this.f19337a = j;
    }

    @Override // d1.q
    public final void a(float f10, long j, g gVar) {
        gVar.q(1.0f);
        long jC = this.f19337a;
        if (f10 != 1.0f) {
            jC = u.c(u.e(jC) * f10, jC);
        }
        gVar.s(jC);
        if (((Shader) gVar.f19307d) != null) {
            gVar.w(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o0) {
            return u.d(this.f19337a, ((o0) obj).f19337a);
        }
        return false;
    }

    public final int hashCode() {
        int i4 = u.f19350h;
        return Long.hashCode(this.f19337a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) u.j(this.f19337a)) + ')';
    }
}
