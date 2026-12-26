package cf;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f3300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f3301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3302c;

    public bb(LinkedHashSet linkedHashSet, Set set, boolean z2) {
        this.f3300a = linkedHashSet;
        this.f3301b = set;
        this.f3302c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bb)) {
            return false;
        }
        bb bbVar = (bb) obj;
        return this.f3300a.equals(bbVar.f3300a) && this.f3301b.equals(bbVar.f3301b) && this.f3302c == bbVar.f3302c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3302c) + ((this.f3301b.hashCode() + (this.f3300a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Info(ids=");
        sb2.append(this.f3300a);
        sb2.append(", required=");
        sb2.append(this.f3301b);
        sb2.append(", clientSideOnly=");
        return l.c.o(sb2, this.f3302c, ')');
    }
}
