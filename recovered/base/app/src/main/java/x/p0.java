package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p0 implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h1 f35238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35239b;

    public p0(h1 h1Var, int i4) {
        this.f35238a = h1Var;
        this.f35239b = i4;
    }

    @Override // x.h1
    public final int a(m2.b bVar, m2.l lVar) {
        if (((lVar == m2.l.f28118a ? 8 : 2) & this.f35239b) != 0) {
            return this.f35238a.a(bVar, lVar);
        }
        return 0;
    }

    @Override // x.h1
    public final int b(m2.b bVar, m2.l lVar) {
        if (((lVar == m2.l.f28118a ? 4 : 1) & this.f35239b) != 0) {
            return this.f35238a.b(bVar, lVar);
        }
        return 0;
    }

    @Override // x.h1
    public final int c(m2.b bVar) {
        if ((this.f35239b & 32) != 0) {
            return this.f35238a.c(bVar);
        }
        return 0;
    }

    @Override // x.h1
    public final int d(m2.b bVar) {
        if ((this.f35239b & 16) != 0) {
            return this.f35238a.d(bVar);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return kotlin.jvm.internal.m.a(this.f35238a, p0Var.f35238a) && this.f35239b == p0Var.f35239b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f35239b) + (this.f35238a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(this.f35238a);
        sb2.append(" only ");
        StringBuilder sb3 = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb4 = new StringBuilder();
        int i4 = this.f35239b;
        int i10 = s5.r.f32038e;
        if ((i4 & i10) == i10) {
            s5.r.q("Start", sb4);
        }
        int i11 = s5.r.f32040g;
        if ((i4 & i11) == i11) {
            s5.r.q("Left", sb4);
        }
        if ((i4 & 16) == 16) {
            s5.r.q("Top", sb4);
        }
        int i12 = s5.r.f32039f;
        if ((i4 & i12) == i12) {
            s5.r.q("End", sb4);
        }
        int i13 = s5.r.f32041h;
        if ((i4 & i13) == i13) {
            s5.r.q("Right", sb4);
        }
        if ((i4 & 32) == 32) {
            s5.r.q("Bottom", sb4);
        }
        String string = sb4.toString();
        kotlin.jvm.internal.m.e(string, "StringBuilder().apply(builderAction).toString()");
        sb3.append(string);
        sb3.append(')');
        sb2.append((Object) sb3.toString());
        sb2.append(')');
        return sb2.toString();
    }
}
