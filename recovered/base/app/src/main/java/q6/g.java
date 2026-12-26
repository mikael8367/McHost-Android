package q6;

import cf.t5;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f30362c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t5 f30363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t5 f30364b;

    static {
        b bVar = b.f30353h;
        f30362c = new g(bVar, bVar);
    }

    public g(t5 t5Var, t5 t5Var2) {
        this.f30363a = t5Var;
        this.f30364b = t5Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return m.a(this.f30363a, gVar.f30363a) && m.a(this.f30364b, gVar.f30364b);
    }

    public final int hashCode() {
        return this.f30364b.hashCode() + (this.f30363a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.f30363a + ", height=" + this.f30364b + ')';
    }
}
