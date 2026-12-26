package df;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f19899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19900b;

    public h1(List list, List list2) {
        this.f19899a = list;
        this.f19900b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return this.f19899a.equals(h1Var.f19899a) && this.f19900b.equals(h1Var.f19900b);
    }

    public final int hashCode() {
        return this.f19900b.hashCode() + (this.f19899a.hashCode() * 31);
    }

    public final String toString() {
        return "SanitizedJvmArgs(args=" + this.f19899a + ", removedArgs=" + this.f19900b + ')';
    }
}
