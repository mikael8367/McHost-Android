package q9;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends s implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparator f30389a;

    public d(Comparator comparator) {
        comparator.getClass();
        this.f30389a = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f30389a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            return this.f30389a.equals(((d) obj).f30389a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f30389a.hashCode();
    }

    public final String toString() {
        return this.f30389a.toString();
    }
}
