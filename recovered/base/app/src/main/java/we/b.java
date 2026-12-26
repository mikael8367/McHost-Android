package we;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f34975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f34976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f34977g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f34978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f34979i;
    public final String j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f34980k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f34981l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f34982m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f34983n;

    public b(String serverId, String projectId, String versionId, String name, String fileName, String sha512, String metadata, String source, String projectSlug, String versionNumber, String installedFilePath, String minecraftVersion, String platform, long j) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        kotlin.jvm.internal.m.f(projectId, "projectId");
        kotlin.jvm.internal.m.f(versionId, "versionId");
        kotlin.jvm.internal.m.f(name, "name");
        kotlin.jvm.internal.m.f(fileName, "fileName");
        kotlin.jvm.internal.m.f(sha512, "sha512");
        kotlin.jvm.internal.m.f(metadata, "metadata");
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(projectSlug, "projectSlug");
        kotlin.jvm.internal.m.f(versionNumber, "versionNumber");
        kotlin.jvm.internal.m.f(installedFilePath, "installedFilePath");
        kotlin.jvm.internal.m.f(minecraftVersion, "minecraftVersion");
        kotlin.jvm.internal.m.f(platform, "platform");
        this.f34971a = serverId;
        this.f34972b = projectId;
        this.f34973c = versionId;
        this.f34974d = name;
        this.f34975e = fileName;
        this.f34976f = sha512;
        this.f34977g = metadata;
        this.f34978h = source;
        this.f34979i = projectSlug;
        this.j = versionNumber;
        this.f34980k = installedFilePath;
        this.f34981l = minecraftVersion;
        this.f34982m = platform;
        this.f34983n = j;
    }

    public final String a() {
        return this.f34974d;
    }

    public final String b() {
        return this.f34972b;
    }

    public final String c() {
        return this.f34978h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.m.a(this.f34971a, bVar.f34971a) && kotlin.jvm.internal.m.a(this.f34972b, bVar.f34972b) && kotlin.jvm.internal.m.a(this.f34973c, bVar.f34973c) && kotlin.jvm.internal.m.a(this.f34974d, bVar.f34974d) && kotlin.jvm.internal.m.a(this.f34975e, bVar.f34975e) && kotlin.jvm.internal.m.a(this.f34976f, bVar.f34976f) && kotlin.jvm.internal.m.a(this.f34977g, bVar.f34977g) && kotlin.jvm.internal.m.a(this.f34978h, bVar.f34978h) && kotlin.jvm.internal.m.a(this.f34979i, bVar.f34979i) && kotlin.jvm.internal.m.a(this.j, bVar.j) && kotlin.jvm.internal.m.a(this.f34980k, bVar.f34980k) && kotlin.jvm.internal.m.a(this.f34981l, bVar.f34981l) && kotlin.jvm.internal.m.a(this.f34982m, bVar.f34982m) && this.f34983n == bVar.f34983n;
    }

    public final int hashCode() {
        return Long.hashCode(this.f34983n) + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f34971a.hashCode() * 31, 31, this.f34972b), 31, this.f34973c), 31, this.f34974d), 31, this.f34975e), 31, this.f34976f), 31, this.f34977g), 31, this.f34978h), 31, this.f34979i), 31, this.j), 31, this.f34980k), 31, this.f34981l), 31, this.f34982m);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ManagedPlugin(serverId=");
        sb2.append(this.f34971a);
        sb2.append(", projectId=");
        sb2.append(this.f34972b);
        sb2.append(", versionId=");
        sb2.append(this.f34973c);
        sb2.append(", name=");
        sb2.append(this.f34974d);
        sb2.append(", fileName=");
        sb2.append(this.f34975e);
        sb2.append(", sha512=");
        sb2.append(this.f34976f);
        sb2.append(", metadata=");
        sb2.append(this.f34977g);
        sb2.append(", source=");
        sb2.append(this.f34978h);
        sb2.append(", projectSlug=");
        sb2.append(this.f34979i);
        sb2.append(", versionNumber=");
        sb2.append(this.j);
        sb2.append(", installedFilePath=");
        sb2.append(this.f34980k);
        sb2.append(", minecraftVersion=");
        sb2.append(this.f34981l);
        sb2.append(", platform=");
        sb2.append(this.f34982m);
        sb2.append(", installedAt=");
        return f0.p(sb2, this.f34983n, ')');
    }

    public /* synthetic */ b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, long j) {
        this(str, str2, str3, str4, str5, str6, str7, "MODRINTH", str8, str9, str10, str11, str12, j);
    }
}
