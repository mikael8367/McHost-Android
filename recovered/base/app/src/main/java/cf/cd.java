package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class cd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bd f3410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f3412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3413d;

    public cd(bd bdVar, long j, Long l10, String str, int i4) {
        j = (i4 & 2) != 0 ? 0L : j;
        l10 = (i4 & 4) != 0 ? null : l10;
        str = (i4 & 8) != 0 ? null : str;
        this.f3410a = bdVar;
        this.f3411b = j;
        this.f3412c = l10;
        this.f3413d = str;
    }

    public final Long a() {
        return this.f3412c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cd)) {
            return false;
        }
        cd cdVar = (cd) obj;
        return this.f3410a == cdVar.f3410a && this.f3411b == cdVar.f3411b && kotlin.jvm.internal.m.a(this.f3412c, cdVar.f3412c) && kotlin.jvm.internal.m.a(this.f3413d, cdVar.f3413d);
    }

    public final int hashCode() {
        int iG = s.f0.g(this.f3410a.hashCode() * 31, this.f3411b, 31);
        Long l10 = this.f3412c;
        int iHashCode = (iG + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.f3413d;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PaperInstallProgress(phase=");
        sb2.append(this.f3410a);
        sb2.append(", bytes=");
        sb2.append(this.f3411b);
        sb2.append(", total=");
        sb2.append(this.f3412c);
        sb2.append(", message=");
        return l.c.m(sb2, this.f3413d, ')');
    }
}
