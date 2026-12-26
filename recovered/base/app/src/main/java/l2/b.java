package l2;

import d1.k0;
import d1.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0 f26500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f26501b;

    public b(k0 k0Var, float f10) {
        this.f26500a = k0Var;
        this.f26501b = f10;
    }

    @Override // l2.o
    public final float a() {
        return this.f26501b;
    }

    @Override // l2.o
    public final long b() {
        int i4 = u.f19350h;
        return u.f19349g;
    }

    @Override // l2.o
    public final d1.q c() {
        return this.f26500a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.m.a(this.f26500a, bVar.f26500a) && Float.compare(this.f26501b, bVar.f26501b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f26501b) + (this.f26500a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BrushStyle(value=");
        sb2.append(this.f26500a);
        sb2.append(", alpha=");
        return l.c.k(sb2, this.f26501b, ')');
    }
}
