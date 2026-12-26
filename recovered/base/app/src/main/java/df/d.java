package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f19799b;

    public d(boolean z2, Integer num) {
        this.f19798a = z2;
        this.f19799b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f19798a == dVar.f19798a && kotlin.jvm.internal.m.a(this.f19799b, dVar.f19799b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f19798a) * 31;
        Integer num = this.f19799b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "AddResult(ok=" + this.f19798a + ", error=" + this.f19799b + ')';
    }
}
