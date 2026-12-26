package cf;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f5144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f5148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5149h;

    public w2(long j, long j10, Long l10, boolean z2, boolean z8, long j11, Map map, String str) {
        this.f5142a = j;
        this.f5143b = j10;
        this.f5144c = l10;
        this.f5145d = z2;
        this.f5146e = z8;
        this.f5147f = j11;
        this.f5148g = map;
        this.f5149h = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w2)) {
            return false;
        }
        w2 w2Var = (w2) obj;
        return this.f5142a == w2Var.f5142a && this.f5143b == w2Var.f5143b && kotlin.jvm.internal.m.a(this.f5144c, w2Var.f5144c) && this.f5145d == w2Var.f5145d && this.f5146e == w2Var.f5146e && this.f5147f == w2Var.f5147f && kotlin.jvm.internal.m.a(this.f5148g, w2Var.f5148g) && kotlin.jvm.internal.m.a(this.f5149h, w2Var.f5149h);
    }

    public final int hashCode() {
        int iG = s.f0.g(Long.hashCode(this.f5142a) * 31, this.f5143b, 31);
        Long l10 = this.f5144c;
        int iC = l.c.c(s.f0.g(s.f0.f(s.f0.f((iG + (l10 == null ? 0 : l10.hashCode())) * 31, 31, this.f5145d), 31, this.f5146e), this.f5147f, 31), 31, this.f5148g);
        String str = this.f5149h;
        return iC + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CurseForgePackFile(projectId=");
        sb2.append(this.f5142a);
        sb2.append(", id=");
        sb2.append(this.f5143b);
        sb2.append(", serverPackId=");
        sb2.append(this.f5144c);
        sb2.append(", isServerPack=");
        sb2.append(this.f5145d);
        sb2.append(", available=");
        sb2.append(this.f5146e);
        sb2.append(", length=");
        sb2.append(this.f5147f);
        sb2.append(", hashes=");
        sb2.append(this.f5148g);
        sb2.append(", url=");
        return l.c.m(sb2, this.f5149h, ')');
    }
}
