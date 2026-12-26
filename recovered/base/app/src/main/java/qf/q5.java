package qf;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f30971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f30974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f30975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f30976f;

    public q5(long j, int i4, int i10, long j10, ArrayList arrayList, List list) {
        this.f30971a = j;
        this.f30972b = i4;
        this.f30973c = i10;
        this.f30974d = j10;
        this.f30975e = arrayList;
        this.f30976f = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q5)) {
            return false;
        }
        q5 q5Var = (q5) obj;
        return this.f30971a == q5Var.f30971a && this.f30972b == q5Var.f30972b && this.f30973c == q5Var.f30973c && this.f30974d == q5Var.f30974d && this.f30975e.equals(q5Var.f30975e) && this.f30976f.equals(q5Var.f30976f);
    }

    public final int hashCode() {
        return this.f30976f.hashCode() + ((this.f30975e.hashCode() + s.f0.g(com.google.android.recaptcha.internal.a.u(this.f30973c, com.google.android.recaptcha.internal.a.u(this.f30972b, Long.hashCode(this.f30971a) * 31, 31), 31), this.f30974d, 31)) * 31);
    }

    public final String toString() {
        return "Report(uptimeMs=" + this.f30971a + ", starts=" + this.f30972b + ", peak=" + this.f30973c + ", peakAt=" + this.f30974d + ", week=" + this.f30975e + ", players=" + this.f30976f + ')';
    }
}
