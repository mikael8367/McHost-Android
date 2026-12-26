package cf;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3477b;

    public d4(ArrayList arrayList, long j) {
        this.f3476a = arrayList;
        this.f3477b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d4)) {
            return false;
        }
        d4 d4Var = (d4) obj;
        return this.f3476a.equals(d4Var.f3476a) && this.f3477b == d4Var.f3477b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3477b) + (this.f3476a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaProof(requirements=");
        sb2.append(this.f3476a);
        sb2.append(", expandedBytes=");
        return s.f0.p(sb2, this.f3477b, ')');
    }
}
