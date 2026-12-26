package kb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f25541c;

    public a1(String str, int i4, List list) {
        this.f25539a = str;
        this.f25540b = i4;
        this.f25541c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h2) {
            a1 a1Var = (a1) ((h2) obj);
            if (this.f25539a.equals(a1Var.f25539a) && this.f25540b == a1Var.f25540b && this.f25541c.equals(a1Var.f25541c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f25539a.hashCode() ^ 1000003) * 1000003) ^ this.f25540b) * 1000003) ^ this.f25541c.hashCode();
    }

    public final String toString() {
        return "Thread{name=" + this.f25539a + ", importance=" + this.f25540b + ", frames=" + this.f25541c + "}";
    }
}
