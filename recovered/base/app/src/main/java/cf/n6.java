package cf;

import com.google.protobuf.CodedOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u8 f4396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f4400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f4402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4404i;
    public final q7 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f4405k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f4406l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f4407m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Long f4408n;

    public n6(u8 source, String displayName, String releaseName, long j, a hash, String str, String str2, String str3, String str4, q7 q7Var, String str5, Integer num, Integer num2, Long l10) {
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(displayName, "displayName");
        kotlin.jvm.internal.m.f(releaseName, "releaseName");
        kotlin.jvm.internal.m.f(hash, "hash");
        this.f4396a = source;
        this.f4397b = displayName;
        this.f4398c = releaseName;
        this.f4399d = j;
        this.f4400e = hash;
        this.f4401f = str;
        this.f4402g = str2;
        this.f4403h = str3;
        this.f4404i = str4;
        this.j = q7Var;
        this.f4405k = str5;
        this.f4406l = num;
        this.f4407m = num2;
        this.f4408n = l10;
    }

    public static n6 a(n6 n6Var, String str, q7 q7Var, String str2, Long l10, int i4) {
        u8 source = n6Var.f4396a;
        String displayName = n6Var.f4397b;
        String releaseName = n6Var.f4398c;
        long j = n6Var.f4399d;
        a hash = n6Var.f4400e;
        String str3 = n6Var.f4401f;
        String str4 = n6Var.f4402g;
        String str5 = n6Var.f4403h;
        String str6 = (i4 & 256) != 0 ? n6Var.f4404i : str;
        q7 q7Var2 = (i4 & 512) != 0 ? n6Var.j : q7Var;
        String str7 = (i4 & 1024) != 0 ? n6Var.f4405k : str2;
        Integer num = n6Var.f4406l;
        q7 q7Var3 = q7Var2;
        String str8 = str7;
        Integer num2 = n6Var.f4407m;
        Long l11 = (i4 & 8192) != 0 ? n6Var.f4408n : l10;
        n6Var.getClass();
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(displayName, "displayName");
        kotlin.jvm.internal.m.f(releaseName, "releaseName");
        kotlin.jvm.internal.m.f(hash, "hash");
        return new n6(source, displayName, releaseName, j, hash, str3, str4, str5, str6, q7Var3, str8, num, num2, l11);
    }

    public final a b() {
        return this.f4400e;
    }

    public final Integer c() {
        return this.f4406l;
    }

    public final u8 d() {
        return this.f4396a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n6)) {
            return false;
        }
        n6 n6Var = (n6) obj;
        return this.f4396a == n6Var.f4396a && kotlin.jvm.internal.m.a(this.f4397b, n6Var.f4397b) && kotlin.jvm.internal.m.a(this.f4398c, n6Var.f4398c) && this.f4399d == n6Var.f4399d && kotlin.jvm.internal.m.a(this.f4400e, n6Var.f4400e) && kotlin.jvm.internal.m.a(this.f4401f, n6Var.f4401f) && kotlin.jvm.internal.m.a(this.f4402g, n6Var.f4402g) && kotlin.jvm.internal.m.a(this.f4403h, n6Var.f4403h) && kotlin.jvm.internal.m.a(this.f4404i, n6Var.f4404i) && this.j == n6Var.j && kotlin.jvm.internal.m.a(this.f4405k, n6Var.f4405k) && kotlin.jvm.internal.m.a(this.f4406l, n6Var.f4406l) && kotlin.jvm.internal.m.a(this.f4407m, n6Var.f4407m) && kotlin.jvm.internal.m.a(this.f4408n, n6Var.f4408n);
    }

    public final int hashCode() {
        int iHashCode = (this.f4400e.hashCode() + s.f0.g(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f4396a.hashCode() * 31, 31, this.f4397b), 31, this.f4398c), this.f4399d, 31)) * 31;
        String str = this.f4401f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f4402g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f4403h;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f4404i;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        q7 q7Var = this.j;
        int iHashCode6 = (iHashCode5 + (q7Var == null ? 0 : q7Var.hashCode())) * 31;
        String str5 = this.f4405k;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.f4406l;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f4407m;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l10 = this.f4408n;
        return iHashCode9 + (l10 != null ? l10.hashCode() : 0);
    }

    public final String toString() {
        return "ModpackDescriptor(source=" + this.f4396a + ", displayName=" + this.f4397b + ", releaseName=" + this.f4398c + ", archiveBytes=" + this.f4399d + ", hash=" + this.f4400e + ", projectId=" + this.f4401f + ", releaseId=" + this.f4402g + ", serverPackId=" + this.f4403h + ", minecraft=" + this.f4404i + ", loader=" + this.j + ", loaderVersion=" + this.f4405k + ", recommendedRamMb=" + this.f4406l + ", fileCount=" + this.f4407m + ", estimatedStorage=" + this.f4408n + ')';
    }

    public /* synthetic */ n6(u8 u8Var, String str, String str2, long j, a aVar, String str3, String str4, String str5, String str6, q7 q7Var, String str7, Integer num, Integer num2, Long l10, int i4) {
        this(u8Var, str, str2, j, aVar, (i4 & 32) != 0 ? null : str3, (i4 & 64) != 0 ? null : str4, (i4 & 128) != 0 ? null : str5, (i4 & 256) != 0 ? null : str6, (i4 & 512) != 0 ? null : q7Var, (i4 & 1024) != 0 ? null : str7, (i4 & 2048) != 0 ? null : num, (i4 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? null : num2, (i4 & 8192) != 0 ? null : l10);
    }
}
