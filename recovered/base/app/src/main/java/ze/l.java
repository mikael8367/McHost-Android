package ze;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f37350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f37352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f37353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f37354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f37355i;
    public final int j;

    public l(String id2, String owner, String server, long j, String fingerprint, String category, String payload, String excerpt, String state, int i4) {
        kotlin.jvm.internal.m.f(id2, "id");
        kotlin.jvm.internal.m.f(owner, "owner");
        kotlin.jvm.internal.m.f(server, "server");
        kotlin.jvm.internal.m.f(fingerprint, "fingerprint");
        kotlin.jvm.internal.m.f(category, "category");
        kotlin.jvm.internal.m.f(payload, "payload");
        kotlin.jvm.internal.m.f(excerpt, "excerpt");
        kotlin.jvm.internal.m.f(state, "state");
        this.f37347a = id2;
        this.f37348b = owner;
        this.f37349c = server;
        this.f37350d = j;
        this.f37351e = fingerprint;
        this.f37352f = category;
        this.f37353g = payload;
        this.f37354h = excerpt;
        this.f37355i = state;
        this.j = i4;
    }

    public static l a(l lVar, String str, String str2, int i4, int i10) {
        String id2 = lVar.f37347a;
        String owner = lVar.f37348b;
        String server = lVar.f37349c;
        long j = lVar.f37350d;
        String fingerprint = lVar.f37351e;
        String category = lVar.f37352f;
        String payload = (i10 & 64) != 0 ? lVar.f37353g : str;
        String excerpt = (i10 & 128) != 0 ? lVar.f37354h : "";
        String state = (i10 & 256) != 0 ? lVar.f37355i : str2;
        int i11 = (i10 & 512) != 0 ? lVar.j : i4;
        kotlin.jvm.internal.m.f(id2, "id");
        kotlin.jvm.internal.m.f(owner, "owner");
        kotlin.jvm.internal.m.f(server, "server");
        kotlin.jvm.internal.m.f(fingerprint, "fingerprint");
        kotlin.jvm.internal.m.f(category, "category");
        kotlin.jvm.internal.m.f(payload, "payload");
        kotlin.jvm.internal.m.f(excerpt, "excerpt");
        kotlin.jvm.internal.m.f(state, "state");
        return new l(id2, owner, server, j, fingerprint, category, payload, excerpt, state, i11);
    }

    public final String b() {
        return this.f37352f;
    }

    public final String c() {
        return this.f37355i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.m.a(this.f37347a, lVar.f37347a) && kotlin.jvm.internal.m.a(this.f37348b, lVar.f37348b) && kotlin.jvm.internal.m.a(this.f37349c, lVar.f37349c) && this.f37350d == lVar.f37350d && kotlin.jvm.internal.m.a(this.f37351e, lVar.f37351e) && kotlin.jvm.internal.m.a(this.f37352f, lVar.f37352f) && kotlin.jvm.internal.m.a(this.f37353g, lVar.f37353g) && kotlin.jvm.internal.m.a(this.f37354h, lVar.f37354h) && kotlin.jvm.internal.m.a(this.f37355i, lVar.f37355i) && this.j == lVar.j;
    }

    public final int hashCode() {
        return Integer.hashCode(this.j) + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(s.f0.g(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f37347a.hashCode() * 31, 31, this.f37348b), 31, this.f37349c), this.f37350d, 31), 31, this.f37351e), 31, this.f37352f), 31, this.f37353g), 31, this.f37354h), 31, this.f37355i);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DiagnosticIncident(id=");
        sb2.append(this.f37347a);
        sb2.append(", owner=");
        sb2.append(this.f37348b);
        sb2.append(", server=");
        sb2.append(this.f37349c);
        sb2.append(", created=");
        sb2.append(this.f37350d);
        sb2.append(", fingerprint=");
        sb2.append(this.f37351e);
        sb2.append(", category=");
        sb2.append(this.f37352f);
        sb2.append(", payload=");
        sb2.append(this.f37353g);
        sb2.append(", excerpt=");
        sb2.append(this.f37354h);
        sb2.append(", state=");
        sb2.append(this.f37355i);
        sb2.append(", attempts=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.j, ')');
    }

    public /* synthetic */ l(String str, String str2, String str3, long j, String str4, String str5, String str6, String str7, String str8) {
        this(str, str2, str3, j, str4, str5, str6, str7, str8, 0);
    }
}
