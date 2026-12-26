package ze;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xe.g f37308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f37313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f37314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f37315h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f37316i;
    public final String j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f37317k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f37318l;

    public h(xe.g config, String str, String str2, String run, int i4, String str3, int i10, String str4, String str5, String str6, long j, String str7, int i11) {
        int i12 = (i11 & 16) != 0 ? -1 : i4;
        String frames = (i11 & 32) != 0 ? "" : str3;
        String str8 = (i11 & 128) != 0 ? null : str4;
        String str9 = (i11 & 256) != 0 ? null : str5;
        String str10 = (i11 & 512) != 0 ? null : str6;
        long j10 = (i11 & 1024) != 0 ? 0L : j;
        String str11 = (i11 & 2048) == 0 ? str7 : null;
        kotlin.jvm.internal.m.f(config, "config");
        kotlin.jvm.internal.m.f(run, "run");
        kotlin.jvm.internal.m.f(frames, "frames");
        this.f37308a = config;
        this.f37309b = str;
        this.f37310c = str2;
        this.f37311d = run;
        this.f37312e = i12;
        this.f37313f = frames;
        this.f37314g = i10;
        this.f37315h = str8;
        this.f37316i = str9;
        this.j = str10;
        this.f37317k = j10;
        this.f37318l = str11;
    }

    public final String a() {
        return this.f37309b;
    }

    public final xe.g b() {
        return this.f37308a;
    }

    public final long c() {
        return this.f37317k;
    }

    public final int d() {
        return this.f37312e;
    }

    public final String e() {
        return this.f37315h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.m.a(this.f37308a, hVar.f37308a) && kotlin.jvm.internal.m.a(this.f37309b, hVar.f37309b) && kotlin.jvm.internal.m.a(this.f37310c, hVar.f37310c) && kotlin.jvm.internal.m.a(this.f37311d, hVar.f37311d) && this.f37312e == hVar.f37312e && kotlin.jvm.internal.m.a(this.f37313f, hVar.f37313f) && this.f37314g == hVar.f37314g && kotlin.jvm.internal.m.a(this.f37315h, hVar.f37315h) && kotlin.jvm.internal.m.a(this.f37316i, hVar.f37316i) && kotlin.jvm.internal.m.a(this.j, hVar.j) && this.f37317k == hVar.f37317k && kotlin.jvm.internal.m.a(this.f37318l, hVar.f37318l);
    }

    public final String f() {
        return this.f37316i;
    }

    public final String g() {
        return this.f37318l;
    }

    public final int hashCode() {
        int iU = com.google.android.recaptcha.internal.a.u(this.f37314g, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.u(this.f37312e, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f37308a.hashCode() * 31, 31, this.f37309b), 31, this.f37310c), 31, this.f37311d), 31), 31, this.f37313f), 31);
        String str = this.f37315h;
        int iHashCode = (iU + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f37316i;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        int iG = s.f0.g((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, this.f37317k, 31);
        String str4 = this.f37318l;
        return iG + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DiagnosticEvent(config=");
        sb2.append(this.f37308a);
        sb2.append(", category=");
        sb2.append(this.f37309b);
        sb2.append(", phase=");
        sb2.append(this.f37310c);
        sb2.append(", run=");
        sb2.append(this.f37311d);
        sb2.append(", exit=");
        sb2.append(this.f37312e);
        sb2.append(", frames=");
        sb2.append(this.f37313f);
        sb2.append(", java=");
        sb2.append(this.f37314g);
        sb2.append(", project=");
        sb2.append(this.f37315h);
        sb2.append(", release=");
        sb2.append(this.f37316i);
        sb2.append(", component=");
        sb2.append(this.j);
        sb2.append(", durationMs=");
        sb2.append(this.f37317k);
        sb2.append(", stopReason=");
        return l.c.m(sb2, this.f37318l, ')');
    }
}
