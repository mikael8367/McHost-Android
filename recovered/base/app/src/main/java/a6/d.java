package a6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f190b;

    public d(String str, Long l10) {
        this.f189a = str;
        this.f190b = l10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.m.a(this.f189a, dVar.f189a) && kotlin.jvm.internal.m.a(this.f190b, dVar.f190b);
    }

    public final int hashCode() {
        int iHashCode = this.f189a.hashCode() * 31;
        Long l10 = this.f190b;
        return iHashCode + (l10 == null ? 0 : l10.hashCode());
    }

    public final String toString() {
        return "Preference(key=" + this.f189a + ", value=" + this.f190b + ')';
    }
}
