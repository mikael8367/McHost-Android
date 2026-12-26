package c7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f3044a;

    public q(Integer num) {
        this.f3044a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        Integer num = this.f3044a;
        q qVar = (q) ((c0) obj);
        if (num == null) {
            return qVar.f3044a == null;
        }
        return num.equals(qVar.f3044a);
    }

    public final int hashCode() {
        Integer num = this.f3044a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f3044a + "}";
    }
}
