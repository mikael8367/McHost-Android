package gd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final f Companion = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f22248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Double f22249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f22250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f22251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f22252e;

    public /* synthetic */ g(int i4, Boolean bool, Double d10, Integer num, Integer num2, Long l10) {
        if (31 != (i4 & 31)) {
            jh.k.a(i4, 31, e.f22247a.i());
            throw null;
        }
        this.f22248a = bool;
        this.f22249b = d10;
        this.f22250c = num;
        this.f22251d = num2;
        this.f22252e = l10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.m.a(this.f22248a, gVar.f22248a) && kotlin.jvm.internal.m.a(this.f22249b, gVar.f22249b) && kotlin.jvm.internal.m.a(this.f22250c, gVar.f22250c) && kotlin.jvm.internal.m.a(this.f22251d, gVar.f22251d) && kotlin.jvm.internal.m.a(this.f22252e, gVar.f22252e);
    }

    public final int hashCode() {
        Boolean bool = this.f22248a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d10 = this.f22249b;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        Integer num = this.f22250c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f22251d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l10 = this.f22252e;
        return iHashCode4 + (l10 != null ? l10.hashCode() : 0);
    }

    public final String toString() {
        return "SessionConfigs(sessionsEnabled=" + this.f22248a + ", sessionSamplingRate=" + this.f22249b + ", sessionTimeoutSeconds=" + this.f22250c + ", cacheDurationSeconds=" + this.f22251d + ", cacheUpdatedTimeSeconds=" + this.f22252e + ')';
    }

    public g(Boolean bool, Double d10, Integer num, Integer num2, Long l10) {
        this.f22248a = bool;
        this.f22249b = d10;
        this.f22250c = num;
        this.f22251d = num2;
        this.f22252e = l10;
    }
}
