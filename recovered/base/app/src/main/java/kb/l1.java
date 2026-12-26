package kb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l1 extends p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f25710a;

    public l1(List list) {
        this.f25710a = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p2)) {
            return false;
        }
        return this.f25710a.equals(((l1) ((p2) obj)).f25710a);
    }

    public final int hashCode() {
        return this.f25710a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f25710a + "}";
    }
}
