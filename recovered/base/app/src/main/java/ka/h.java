package ka;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f25515a;

    public h(Object obj) {
        this.f25515a = obj;
    }

    @Override // ka.f
    public final Object a() {
        return this.f25515a;
    }

    @Override // ka.f
    public final boolean b() {
        return true;
    }

    @Override // ka.f
    public final Object c() {
        return this.f25515a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f25515a.equals(((h) obj).f25515a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f25515a.hashCode() + 1502476572;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f25515a);
        return a4.a.h("Optional.of(", strValueOf, strValueOf.length() + 13, ")");
    }
}
