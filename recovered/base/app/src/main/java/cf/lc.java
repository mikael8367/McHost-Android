package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class lc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4251c;

    public lc(String resultSha256, int i4, String originalBackup) {
        kotlin.jvm.internal.m.f(resultSha256, "resultSha256");
        kotlin.jvm.internal.m.f(originalBackup, "originalBackup");
        this.f4249a = resultSha256;
        this.f4250b = i4;
        this.f4251c = originalBackup;
    }

    public final int a() {
        return this.f4250b;
    }

    public final String b() {
        return this.f4251c;
    }

    public final String c() {
        return this.f4249a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lc)) {
            return false;
        }
        lc lcVar = (lc) obj;
        return kotlin.jvm.internal.m.a(this.f4249a, lcVar.f4249a) && this.f4250b == lcVar.f4250b && kotlin.jvm.internal.m.a(this.f4251c, lcVar.f4251c);
    }

    public final int hashCode() {
        return this.f4251c.hashCode() + s.f0.f(com.google.android.recaptcha.internal.a.u(this.f4250b, com.google.android.recaptcha.internal.a.d(-1287147062, 31, this.f4249a), 31), 31, true);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Evidence(recipe=reviewed-optional-apotheosis-module-conditions, originalSha256=de4a9bd3270abd9f9fa8af179a496bfd87469b8c36d65149eae05c00e4f48c32, resultSha256=");
        sb2.append(this.f4249a);
        sb2.append(", changedResources=");
        sb2.append(this.f4250b);
        sb2.append(", otherEntriesUnchanged=true, originalBackup=");
        return l.c.m(sb2, this.f4251c, ')');
    }
}
