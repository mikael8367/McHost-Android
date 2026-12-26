package r5;

import java.util.HashSet;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f31442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e0 f31443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f31444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f31445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f31446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f31447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f31448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f31449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f31450i;
    public final d0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f31451k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f31452l;

    public f0(UUID uuid, e0 e0Var, HashSet hashSet, i outputData, i progress, int i4, int i10, e eVar, long j, d0 d0Var, long j10, int i11) {
        kotlin.jvm.internal.m.f(outputData, "outputData");
        kotlin.jvm.internal.m.f(progress, "progress");
        this.f31442a = uuid;
        this.f31443b = e0Var;
        this.f31444c = hashSet;
        this.f31445d = outputData;
        this.f31446e = progress;
        this.f31447f = i4;
        this.f31448g = i10;
        this.f31449h = eVar;
        this.f31450i = j;
        this.j = d0Var;
        this.f31451k = j10;
        this.f31452l = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !f0.class.equals(obj.getClass())) {
            return false;
        }
        f0 f0Var = (f0) obj;
        if (this.f31447f == f0Var.f31447f && this.f31448g == f0Var.f31448g && this.f31442a.equals(f0Var.f31442a) && this.f31443b == f0Var.f31443b && kotlin.jvm.internal.m.a(this.f31445d, f0Var.f31445d) && this.f31449h.equals(f0Var.f31449h) && this.f31450i == f0Var.f31450i && kotlin.jvm.internal.m.a(this.j, f0Var.j) && this.f31451k == f0Var.f31451k && this.f31452l == f0Var.f31452l && this.f31444c.equals(f0Var.f31444c)) {
            return kotlin.jvm.internal.m.a(this.f31446e, f0Var.f31446e);
        }
        return false;
    }

    public final int hashCode() {
        int iG = s.f0.g((this.f31449h.hashCode() + ((((((this.f31446e.hashCode() + ((this.f31444c.hashCode() + ((this.f31445d.hashCode() + ((this.f31443b.hashCode() + (this.f31442a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + this.f31447f) * 31) + this.f31448g) * 31)) * 31, this.f31450i, 31);
        d0 d0Var = this.j;
        return Integer.hashCode(this.f31452l) + s.f0.g((iG + (d0Var != null ? d0Var.hashCode() : 0)) * 31, this.f31451k, 31);
    }

    public final String toString() {
        return "WorkInfo{id='" + this.f31442a + "', state=" + this.f31443b + ", outputData=" + this.f31445d + ", tags=" + this.f31444c + ", progress=" + this.f31446e + ", runAttemptCount=" + this.f31447f + ", generation=" + this.f31448g + ", constraints=" + this.f31449h + ", initialDelayMillis=" + this.f31450i + ", periodicityInfo=" + this.j + ", nextScheduleTimeMillis=" + this.f31451k + "}, stopReason=" + this.f31452l;
    }
}
