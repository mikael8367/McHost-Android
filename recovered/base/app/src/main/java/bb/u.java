package bb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f2277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f2278b;

    public u(Class cls, Class cls2) {
        this.f2277a = cls;
        this.f2278b = cls2;
    }

    public static u a(Class cls) {
        return new u(t.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        u uVar = (u) obj;
        if (this.f2278b.equals(uVar.f2278b)) {
            return this.f2277a.equals(uVar.f2277a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2277a.hashCode() + (this.f2278b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.f2278b;
        Class cls2 = this.f2277a;
        if (cls2 == t.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
