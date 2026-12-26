package l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f26530c = new r(2, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f26531d = new r(1, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f26533b;

    public r(int i4, boolean z2) {
        this.f26532a = i4;
        this.f26533b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f26532a == rVar.f26532a && this.f26533b == rVar.f26533b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f26533b) + (Integer.hashCode(this.f26532a) * 31);
    }

    public final String toString() {
        if (equals(f26530c)) {
            return "TextMotion.Static";
        }
        return equals(f26531d) ? "TextMotion.Animated" : "Invalid";
    }
}
