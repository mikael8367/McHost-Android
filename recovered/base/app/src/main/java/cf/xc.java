package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class xc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f5281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5283h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f5284i;

    public /* synthetic */ xc(String str, int i4, String str2, String str3, String str4, Long l10, int i10) {
        this(str, i4, str2, str3, str4, l10, i10, null, null);
    }

    public final String a() {
        String str = this.f5283h;
        if (str == null || !str.equals("purpur")) {
            str = null;
        }
        return str != null ? "purpur" : "paper";
    }

    public final int b() {
        return this.f5282g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xc)) {
            return false;
        }
        xc xcVar = (xc) obj;
        return kotlin.jvm.internal.m.a(this.f5276a, xcVar.f5276a) && this.f5277b == xcVar.f5277b && kotlin.jvm.internal.m.a(this.f5278c, xcVar.f5278c) && kotlin.jvm.internal.m.a(this.f5279d, xcVar.f5279d) && kotlin.jvm.internal.m.a(this.f5280e, xcVar.f5280e) && kotlin.jvm.internal.m.a(this.f5281f, xcVar.f5281f) && this.f5282g == xcVar.f5282g && kotlin.jvm.internal.m.a(this.f5283h, xcVar.f5283h) && kotlin.jvm.internal.m.a(this.f5284i, xcVar.f5284i);
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.u(this.f5277b, this.f5276a.hashCode() * 31, 31), 31, this.f5278c), 31, this.f5279d);
        String str = this.f5280e;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        Long l10 = this.f5281f;
        int iU = com.google.android.recaptcha.internal.a.u(this.f5282g, (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31, 31);
        String str2 = this.f5283h;
        int iHashCode2 = (iU + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f5284i;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PaperDownload(minecraftVersion=");
        sb2.append(this.f5276a);
        sb2.append(", build=");
        sb2.append(this.f5277b);
        sb2.append(", url=");
        sb2.append(this.f5278c);
        sb2.append(", fileName=");
        sb2.append(this.f5279d);
        sb2.append(", sha256=");
        sb2.append(this.f5280e);
        sb2.append(", size=");
        sb2.append(this.f5281f);
        sb2.append(", javaVersion=");
        sb2.append(this.f5282g);
        sb2.append(", fork=");
        sb2.append(this.f5283h);
        sb2.append(", md5=");
        return l.c.m(sb2, this.f5284i, ')');
    }

    public xc(String minecraftVersion, int i4, String str, String fileName, String str2, Long l10, int i10, String str3, String str4) {
        kotlin.jvm.internal.m.f(minecraftVersion, "minecraftVersion");
        kotlin.jvm.internal.m.f(fileName, "fileName");
        this.f5276a = minecraftVersion;
        this.f5277b = i4;
        this.f5278c = str;
        this.f5279d = fileName;
        this.f5280e = str2;
        this.f5281f = l10;
        this.f5282g = i10;
        this.f5283h = str3;
        this.f5284i = str4;
    }
}
