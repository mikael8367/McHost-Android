package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j2 implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f26309a;

    public j2(Object obj) {
        this.f26309a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j2) && kotlin.jvm.internal.m.a(this.f26309a, ((j2) obj).f26309a);
    }

    @Override // l0.h2
    public final Object getValue() {
        return this.f26309a;
    }

    public final int hashCode() {
        Object obj = this.f26309a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f26309a + ')';
    }
}
