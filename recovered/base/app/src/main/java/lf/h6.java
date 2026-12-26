package lf;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qf.q5 f27008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f27009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f27010c;

    public h6(qf.q5 q5Var, Map map, long j) {
        this.f27008a = q5Var;
        this.f27009b = map;
        this.f27010c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h6)) {
            return false;
        }
        h6 h6Var = (h6) obj;
        return kotlin.jvm.internal.m.a(this.f27008a, h6Var.f27008a) && kotlin.jvm.internal.m.a(this.f27009b, h6Var.f27009b) && this.f27010c == h6Var.f27010c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f27010c) + l.c.c(this.f27008a.hashCode() * 31, 31, this.f27009b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ServerStatsData(report=");
        sb2.append(this.f27008a);
        sb2.append(", game=");
        sb2.append(this.f27009b);
        sb2.append(", now=");
        return s.f0.p(sb2, this.f27010c, ')');
    }
}
