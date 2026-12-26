package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xi f3251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f3255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3257h;

    public aj(String str, xi xiVar, String str2, String str3, String str4, Boolean bool, String str5, String str6) {
        this.f3250a = str;
        this.f3251b = xiVar;
        this.f3252c = str2;
        this.f3253d = str3;
        this.f3254e = str4;
        this.f3255f = bool;
        this.f3256g = str5;
        this.f3257h = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aj)) {
            return false;
        }
        aj ajVar = (aj) obj;
        return kotlin.jvm.internal.m.a(this.f3250a, ajVar.f3250a) && this.f3251b == ajVar.f3251b && kotlin.jvm.internal.m.a(this.f3252c, ajVar.f3252c) && kotlin.jvm.internal.m.a(this.f3253d, ajVar.f3253d) && kotlin.jvm.internal.m.a(this.f3254e, ajVar.f3254e) && kotlin.jvm.internal.m.a(this.f3255f, ajVar.f3255f) && kotlin.jvm.internal.m.a(this.f3256g, ajVar.f3256g) && kotlin.jvm.internal.m.a(this.f3257h, ajVar.f3257h);
    }

    public final int hashCode() {
        String str = this.f3250a;
        int iHashCode = (this.f3251b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        String str2 = this.f3252c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f3253d;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f3254e;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.f3255f;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.f3256g;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f3257h;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ServerPackCreatorVariables(minecraftVersion=");
        sb2.append(this.f3250a);
        sb2.append(", loader=");
        sb2.append(this.f3251b);
        sb2.append(", modloaderVersion=");
        sb2.append(this.f3252c);
        sb2.append(", recommendedJavaVersion=");
        sb2.append(this.f3253d);
        sb2.append(", fabricInstallerVersion=");
        sb2.append(this.f3254e);
        sb2.append(", useServerStarterJar=");
        sb2.append(this.f3255f);
        sb2.append(", serverStarterJarVersion=");
        sb2.append(this.f3256g);
        sb2.append(", javaArgs=");
        return l.c.m(sb2, this.f3257h, ')');
    }
}
