package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f26131a;

    public s(Class jClass) {
        m.f(jClass, "jClass");
        this.f26131a = jClass;
    }

    @Override // kotlin.jvm.internal.e
    public final Class a() {
        return this.f26131a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s) {
            return m.a(this.f26131a, ((s) obj).f26131a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f26131a.hashCode();
    }

    public final String toString() {
        return this.f26131a.toString() + " (Kotlin reflection is not available)";
    }
}
