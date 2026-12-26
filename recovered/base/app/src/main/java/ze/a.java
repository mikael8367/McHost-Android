package ze;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f37239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f37240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f37241g;

    public a(int i4, int i10, int i11, String str, long j, long j10, long j11) {
        this.f37235a = i4;
        this.f37236b = i10;
        this.f37237c = i11;
        this.f37238d = str;
        this.f37239e = j;
        this.f37240f = j10;
        this.f37241g = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f37235a == aVar.f37235a && this.f37236b == aVar.f37236b && this.f37237c == aVar.f37237c && kotlin.jvm.internal.m.a(this.f37238d, aVar.f37238d) && this.f37239e == aVar.f37239e && this.f37240f == aVar.f37240f && this.f37241g == aVar.f37241g;
    }

    public final int hashCode() {
        int iU = com.google.android.recaptcha.internal.a.u(this.f37237c, com.google.android.recaptcha.internal.a.u(this.f37236b, Integer.hashCode(this.f37235a) * 31, 31), 31);
        String str = this.f37238d;
        return Long.hashCode(this.f37241g) + s.f0.g(s.f0.g((iU + (str == null ? 0 : str.hashCode())) * 31, this.f37239e, 31), this.f37240f, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Exit(reason=");
        sb2.append(this.f37235a);
        sb2.append(", importance=");
        sb2.append(this.f37236b);
        sb2.append(", status=");
        sb2.append(this.f37237c);
        sb2.append(", description=");
        sb2.append(this.f37238d);
        sb2.append(", pssKb=");
        sb2.append(this.f37239e);
        sb2.append(", rssKb=");
        sb2.append(this.f37240f);
        sb2.append(", at=");
        return s.f0.p(sb2, this.f37241g, ')');
    }
}
