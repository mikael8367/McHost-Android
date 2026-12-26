package cf;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class li {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4273b;

    public li(ArrayList arrayList, long j) {
        this.f4272a = arrayList;
        this.f4273b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof li)) {
            return false;
        }
        li liVar = (li) obj;
        return this.f4272a.equals(liVar.f4272a) && this.f4273b == liVar.f4273b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4273b) + (this.f4272a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Snapshot(plugins=");
        sb2.append(this.f4272a);
        sb2.append(", bytes=");
        return s.f0.p(sb2, this.f4273b, ')');
    }
}
