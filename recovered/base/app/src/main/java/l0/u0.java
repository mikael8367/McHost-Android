package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26436a;

    public u0(String str) {
        this.f26436a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u0) && kotlin.jvm.internal.m.a(this.f26436a, ((u0) obj).f26436a);
    }

    public final int hashCode() {
        return this.f26436a.hashCode();
    }

    public final String toString() {
        return l.c.m(new StringBuilder("OpaqueKey(key="), this.f26436a, ')');
    }
}
