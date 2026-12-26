package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f26301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f26302b;

    public j0(Integer num, Object obj) {
        this.f26301a = num;
        this.f26302b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return this.f26301a.equals(j0Var.f26301a) && kotlin.jvm.internal.m.a(this.f26302b, j0Var.f26302b);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.f26301a.hashCode() * 31;
        Object obj = this.f26302b;
        if (obj instanceof Enum) {
            iHashCode = ((Enum) obj).ordinal();
        } else {
            iHashCode = obj != null ? obj.hashCode() : 0;
        }
        return iHashCode + iHashCode2;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f26301a + ", right=" + this.f26302b + ')';
    }
}
