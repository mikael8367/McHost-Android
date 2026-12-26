package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f3248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3249d;

    public ai(int i4, String str, List list, long j) {
        this.f3246a = i4;
        this.f3247b = str;
        this.f3248c = list;
        this.f3249d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ai)) {
            return false;
        }
        ai aiVar = (ai) obj;
        return this.f3246a == aiVar.f3246a && this.f3247b.equals(aiVar.f3247b) && this.f3248c.equals(aiVar.f3248c) && this.f3249d == aiVar.f3249d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3249d) + com.google.android.recaptcha.internal.a.e(this.f3248c, com.google.android.recaptcha.internal.a.d(Integer.hashCode(this.f3246a) * 31, 31, this.f3247b), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Spec(major=");
        sb2.append(this.f3246a);
        sb2.append(", revision=");
        sb2.append(this.f3247b);
        sb2.append(", parts=");
        sb2.append(this.f3248c);
        sb2.append(", installedBytes=");
        return s.f0.p(sb2, this.f3249d, ')');
    }
}
