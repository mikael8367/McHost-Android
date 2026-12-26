package l2;

import d1.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f26502a;

    public c(long j) {
        this.f26502a = j;
        if (j == u.f19349g) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
        }
    }

    @Override // l2.o
    public final float a() {
        return u.e(this.f26502a);
    }

    @Override // l2.o
    public final long b() {
        return this.f26502a;
    }

    @Override // l2.o
    public final d1.q c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && u.d(this.f26502a, ((c) obj).f26502a);
    }

    public final int hashCode() {
        int i4 = u.f19350h;
        return Long.hashCode(this.f26502a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) u.j(this.f26502a)) + ')';
    }
}
