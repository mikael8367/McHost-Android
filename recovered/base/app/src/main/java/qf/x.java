package qf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f31104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f31105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f31106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f31107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f31108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f31109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f31110g;

    public x(List list, List list2, Integer num, long j, long j10, int i4, String summary) {
        kotlin.jvm.internal.m.f(summary, "summary");
        this.f31104a = list;
        this.f31105b = list2;
        this.f31106c = num;
        this.f31107d = j;
        this.f31108e = j10;
        this.f31109f = i4;
        this.f31110g = summary;
    }

    public final long a() {
        return this.f31108e;
    }

    public final List b() {
        return this.f31105b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return kotlin.jvm.internal.m.a(this.f31104a, xVar.f31104a) && kotlin.jvm.internal.m.a(this.f31105b, xVar.f31105b) && kotlin.jvm.internal.m.a(this.f31106c, xVar.f31106c) && this.f31107d == xVar.f31107d && this.f31108e == xVar.f31108e && this.f31109f == xVar.f31109f && kotlin.jvm.internal.m.a(this.f31110g, xVar.f31110g);
    }

    public final int hashCode() {
        int iE = com.google.android.recaptcha.internal.a.e(this.f31105b, this.f31104a.hashCode() * 31, 31);
        Integer num = this.f31106c;
        return this.f31110g.hashCode() + com.google.android.recaptcha.internal.a.u(this.f31109f, s.f0.g(s.f0.g((iE + (num == null ? 0 : num.hashCode())) * 31, this.f31107d, 31), this.f31108e, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CpuAffinityProfile(performanceCores=");
        sb2.append(this.f31104a);
        sb2.append(", efficiencyCores=");
        sb2.append(this.f31105b);
        sb2.append(", strongestCore=");
        sb2.append(this.f31106c);
        sb2.append(", affinityMask=");
        sb2.append(this.f31107d);
        sb2.append(", efficiencyAffinityMask=");
        sb2.append(this.f31108e);
        sb2.append(", activeProcessorCount=");
        sb2.append(this.f31109f);
        sb2.append(", summary=");
        return l.c.m(sb2, this.f31110g, ')');
    }
}
