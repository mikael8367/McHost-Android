package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f3270b;

    public b2(String str, List list) {
        this.f3269a = str;
        this.f3270b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) obj;
        return kotlin.jvm.internal.m.a(this.f3269a, b2Var.f3269a) && kotlin.jvm.internal.m.a(this.f3270b, b2Var.f3270b);
    }

    public final int hashCode() {
        return this.f3270b.hashCode() + (this.f3269a.hashCode() * 31);
    }

    public final String toString() {
        return "Target(minecraft=" + this.f3269a + ", loaders=" + this.f3270b + ')';
    }
}
