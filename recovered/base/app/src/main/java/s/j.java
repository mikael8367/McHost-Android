package s;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements x0.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f31724a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f31724a == ((j) obj).f31724a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f31724a);
    }

    public final String toString() {
        return l.c.o(new StringBuilder("ChildData(isTarget="), this.f31724a, ')');
    }
}
