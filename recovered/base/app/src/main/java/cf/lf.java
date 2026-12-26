package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class lf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dc f4262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v8 f4263b;

    public lf(dc release, v8 v8Var) {
        kotlin.jvm.internal.m.f(release, "release");
        this.f4262a = release;
        this.f4263b = v8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lf)) {
            return false;
        }
        lf lfVar = (lf) obj;
        return kotlin.jvm.internal.m.a(this.f4262a, lfVar.f4262a) && kotlin.jvm.internal.m.a(this.f4263b, lfVar.f4263b);
    }

    public final int hashCode() {
        return this.f4263b.hashCode() + (this.f4262a.hashCode() * 31);
    }

    public final String toString() {
        return "ResolvedModpackPackage(release=" + this.f4262a + ", payload=" + this.f4263b + ')';
    }
}
