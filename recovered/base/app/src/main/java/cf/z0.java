package cf;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a1 f5399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5400b;

    public z0(a1 a1Var, ArrayList arrayList) {
        this.f5399a = a1Var;
        this.f5400b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return this.f5399a == z0Var.f5399a && this.f5400b.equals(z0Var.f5400b);
    }

    public final int hashCode() {
        return this.f5400b.hashCode() + (this.f5399a.hashCode() * 31);
    }

    public final String toString() {
        return "CompatibilityResult(status=" + this.f5399a + ", issues=" + this.f5400b + ')';
    }
}
