package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class fi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3724g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3725h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f3726i;
    public final int j;

    public fi(String str, String str2, String str3, String str4, int i4, int i10, boolean z2, String str5, long j, int i11) {
        this.f3718a = str;
        this.f3719b = str2;
        this.f3720c = str3;
        this.f3721d = str4;
        this.f3722e = i4;
        this.f3723f = i10;
        this.f3724g = z2;
        this.f3725h = str5;
        this.f3726i = j;
        this.j = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fi)) {
            return false;
        }
        fi fiVar = (fi) obj;
        return kotlin.jvm.internal.m.a(this.f3718a, fiVar.f3718a) && kotlin.jvm.internal.m.a(this.f3719b, fiVar.f3719b) && kotlin.jvm.internal.m.a(this.f3720c, fiVar.f3720c) && kotlin.jvm.internal.m.a(this.f3721d, fiVar.f3721d) && this.f3722e == fiVar.f3722e && this.f3723f == fiVar.f3723f && this.f3724g == fiVar.f3724g && kotlin.jvm.internal.m.a(this.f3725h, fiVar.f3725h) && this.f3726i == fiVar.f3726i && this.j == fiVar.j;
    }

    public final int hashCode() {
        return Integer.hashCode(this.j) + s.f0.g(com.google.android.recaptcha.internal.a.d(s.f0.f(com.google.android.recaptcha.internal.a.u(this.f3723f, com.google.android.recaptcha.internal.a.u(this.f3722e, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f3718a.hashCode() * 31, 31, this.f3719b), 31, this.f3720c), 31, this.f3721d), 31), 31), 31, this.f3724g), 31, this.f3725h), this.f3726i, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Record(project=");
        sb2.append(this.f3718a);
        sb2.append(", version=");
        sb2.append(this.f3719b);
        sb2.append(", sha512=");
        sb2.append(this.f3720c);
        sb2.append(", minecraft=");
        sb2.append(this.f3721d);
        sb2.append(", paperBuild=");
        sb2.append(this.f3722e);
        sb2.append(", java=");
        sb2.append(this.f3723f);
        sb2.append(", loadedAndRestarted=");
        sb2.append(this.f3724g);
        sb2.append(", abi=");
        sb2.append(this.f3725h);
        sb2.append(", pageSize=");
        sb2.append(this.f3726i);
        sb2.append(", androidApi=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.j, ')');
    }
}
