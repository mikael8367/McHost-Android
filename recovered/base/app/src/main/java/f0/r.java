package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l2.h f21432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f21434c;

    public r(l2.h hVar, int i4, long j) {
        this.f21432a = hVar;
        this.f21433b = i4;
        this.f21434c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f21432a == rVar.f21432a && this.f21433b == rVar.f21433b && this.f21434c == rVar.f21434c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f21434c) + com.google.android.recaptcha.internal.a.u(this.f21433b, this.f21432a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AnchorInfo(direction=");
        sb2.append(this.f21432a);
        sb2.append(", offset=");
        sb2.append(this.f21433b);
        sb2.append(", selectableId=");
        return s.f0.p(sb2, this.f21434c, ')');
    }
}
