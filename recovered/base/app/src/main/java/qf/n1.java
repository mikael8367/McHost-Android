package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n1 extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30840b;

    public n1(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        this.f30840b = name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n1) && kotlin.jvm.internal.m.a(this.f30840b, ((n1) obj).f30840b);
    }

    public final int hashCode() {
        return this.f30840b.hashCode();
    }

    public final String toString() {
        return l.c.m(new StringBuilder("Leave(name="), this.f30840b, ')');
    }
}
