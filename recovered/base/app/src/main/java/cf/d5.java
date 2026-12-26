package cf;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w4 f3478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f3479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3482e;

    public d5(w4 w4Var, ArrayList arrayList, long j, int i4, boolean z2) {
        this.f3478a = w4Var;
        this.f3479b = arrayList;
        this.f3480c = j;
        this.f3481d = i4;
        this.f3482e = z2;
    }

    public final boolean a() {
        return this.f3482e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d5)) {
            return false;
        }
        d5 d5Var = (d5) obj;
        return this.f3478a.equals(d5Var.f3478a) && this.f3479b.equals(d5Var.f3479b) && this.f3480c == d5Var.f3480c && this.f3481d == d5Var.f3481d && this.f3482e == d5Var.f3482e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3482e) + com.google.android.recaptcha.internal.a.u(this.f3481d, s.f0.g((this.f3479b.hashCode() + (this.f3478a.hashCode() * 31)) * 31, this.f3480c, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Graph(proof=");
        sb2.append(this.f3478a);
        sb2.append(", libraries=");
        sb2.append(this.f3479b);
        sb2.append(", expandedBytes=");
        sb2.append(this.f3480c);
        sb2.append(", jars=");
        sb2.append(this.f3481d);
        sb2.append(", staticInventory=");
        return l.c.o(sb2, this.f3482e, ')');
    }
}
