package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f3805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3806h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final wd f3807i;
    public final String j;

    public ge(String id2, String slug, String name, String str, String str2, String str3, long j, String str4, wd compatibility, String str5) {
        kotlin.jvm.internal.m.f(id2, "id");
        kotlin.jvm.internal.m.f(slug, "slug");
        kotlin.jvm.internal.m.f(name, "name");
        kotlin.jvm.internal.m.f(compatibility, "compatibility");
        this.f3799a = id2;
        this.f3800b = slug;
        this.f3801c = name;
        this.f3802d = str;
        this.f3803e = str2;
        this.f3804f = str3;
        this.f3805g = j;
        this.f3806h = str4;
        this.f3807i = compatibility;
        this.j = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ge)) {
            return false;
        }
        ge geVar = (ge) obj;
        return kotlin.jvm.internal.m.a(this.f3799a, geVar.f3799a) && kotlin.jvm.internal.m.a(this.f3800b, geVar.f3800b) && kotlin.jvm.internal.m.a(this.f3801c, geVar.f3801c) && kotlin.jvm.internal.m.a(this.f3802d, geVar.f3802d) && kotlin.jvm.internal.m.a(this.f3803e, geVar.f3803e) && kotlin.jvm.internal.m.a(this.f3804f, geVar.f3804f) && this.f3805g == geVar.f3805g && kotlin.jvm.internal.m.a(this.f3806h, geVar.f3806h) && this.f3807i == geVar.f3807i && kotlin.jvm.internal.m.a(this.j, geVar.j);
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f3799a.hashCode() * 31, 31, this.f3800b), 31, this.f3801c), 31, this.f3802d), 31, this.f3803e);
        String str = this.f3804f;
        int iHashCode = (this.f3807i.hashCode() + com.google.android.recaptcha.internal.a.d(s.f0.g((iD + (str == null ? 0 : str.hashCode())) * 31, this.f3805g, 31), 31, this.f3806h)) * 31;
        String str2 = this.j;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PluginHit(id=");
        sb2.append(this.f3799a);
        sb2.append(", slug=");
        sb2.append(this.f3800b);
        sb2.append(", name=");
        sb2.append(this.f3801c);
        sb2.append(", description=");
        sb2.append(this.f3802d);
        sb2.append(", author=");
        sb2.append(this.f3803e);
        sb2.append(", icon=");
        sb2.append(this.f3804f);
        sb2.append(", downloads=");
        sb2.append(this.f3805g);
        sb2.append(", clientSide=");
        sb2.append(this.f3806h);
        sb2.append(", compatibility=");
        sb2.append(this.f3807i);
        sb2.append(", workedOn=");
        return l.c.m(sb2, this.j, ')');
    }
}
