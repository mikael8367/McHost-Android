package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4796a;

    public s0(List list) {
        this.f4796a = list;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    public final List a() {
        return this.f4796a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s0) && this.f4796a.equals(((s0) obj).f4796a);
    }

    public final int hashCode() {
        return this.f4796a.hashCode();
    }

    public final String toString() {
        return "Result(moved=" + this.f4796a + ')';
    }
}
