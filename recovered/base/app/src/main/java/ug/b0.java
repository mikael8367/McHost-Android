package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 extends ag.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h1 f33515b = new h1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33516a;

    public b0(String str) {
        super(f33515b);
        this.f33516a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b0) && kotlin.jvm.internal.m.a(this.f33516a, ((b0) obj).f33516a);
    }

    public final int hashCode() {
        return this.f33516a.hashCode();
    }

    public final String toString() {
        return l.c.m(new StringBuilder("CoroutineName("), this.f33516a, ')');
    }
}
