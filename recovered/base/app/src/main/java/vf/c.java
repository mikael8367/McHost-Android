package vf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f34440b = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34441a = 131861;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        c other = (c) obj;
        kotlin.jvm.internal.m.f(other, "other");
        return this.f34441a - other.f34441a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        c cVar = obj instanceof c ? (c) obj : null;
        return cVar != null && this.f34441a == cVar.f34441a;
    }

    public final int hashCode() {
        return this.f34441a;
    }

    public final String toString() {
        return "2.3.21";
    }
}
