package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class dc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qj f3520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f3524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f3525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3528i;
    public final z j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f3529k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f3530l;

    public /* synthetic */ dc(qj qjVar, String str, String str2, String str3, List list, List list2, String str4, String str5, String str6, z zVar, String str7, int i4) {
        this(qjVar, str, str2, str3, list, list2, str4, str5, str6, zVar, false, (i4 & 2048) != 0 ? null : str7);
    }

    public static dc a(dc dcVar, List list, List list2, boolean z2, int i4) {
        qj source = dcVar.f3520a;
        String id2 = dcVar.f3521b;
        String name = dcVar.f3522c;
        String version = dcVar.f3523d;
        if ((i4 & 16) != 0) {
            list = dcVar.f3524e;
        }
        List minecraftVersions = list;
        if ((i4 & 32) != 0) {
            list2 = dcVar.f3525f;
        }
        List loaders = list2;
        String type = dcVar.f3526g;
        String published = dcVar.f3527h;
        String environment = dcVar.f3528i;
        z file = dcVar.j;
        String str = dcVar.f3530l;
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(id2, "id");
        kotlin.jvm.internal.m.f(name, "name");
        kotlin.jvm.internal.m.f(version, "version");
        kotlin.jvm.internal.m.f(minecraftVersions, "minecraftVersions");
        kotlin.jvm.internal.m.f(loaders, "loaders");
        kotlin.jvm.internal.m.f(type, "type");
        kotlin.jvm.internal.m.f(published, "published");
        kotlin.jvm.internal.m.f(environment, "environment");
        kotlin.jvm.internal.m.f(file, "file");
        return new dc(source, id2, name, version, minecraftVersions, loaders, type, published, environment, file, z2, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dc)) {
            return false;
        }
        dc dcVar = (dc) obj;
        return kotlin.jvm.internal.m.a(this.f3520a, dcVar.f3520a) && kotlin.jvm.internal.m.a(this.f3521b, dcVar.f3521b) && kotlin.jvm.internal.m.a(this.f3522c, dcVar.f3522c) && kotlin.jvm.internal.m.a(this.f3523d, dcVar.f3523d) && kotlin.jvm.internal.m.a(this.f3524e, dcVar.f3524e) && kotlin.jvm.internal.m.a(this.f3525f, dcVar.f3525f) && kotlin.jvm.internal.m.a(this.f3526g, dcVar.f3526g) && kotlin.jvm.internal.m.a(this.f3527h, dcVar.f3527h) && kotlin.jvm.internal.m.a(this.f3528i, dcVar.f3528i) && kotlin.jvm.internal.m.a(this.j, dcVar.j) && this.f3529k == dcVar.f3529k && kotlin.jvm.internal.m.a(this.f3530l, dcVar.f3530l);
    }

    public final int hashCode() {
        int iF = s.f0.f((this.j.hashCode() + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.e(this.f3525f, com.google.android.recaptcha.internal.a.e(this.f3524e, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f3520a.hashCode() * 31, 31, this.f3521b), 31, this.f3522c), 31, this.f3523d), 31), 31), 31, this.f3526g), 31, this.f3527h), 31, this.f3528i)) * 31, 31, this.f3529k);
        String str = this.f3530l;
        return iF + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NormalizedModpackRelease(source=");
        sb2.append(this.f3520a);
        sb2.append(", id=");
        sb2.append(this.f3521b);
        sb2.append(", name=");
        sb2.append(this.f3522c);
        sb2.append(", version=");
        sb2.append(this.f3523d);
        sb2.append(", minecraftVersions=");
        sb2.append(this.f3524e);
        sb2.append(", loaders=");
        sb2.append(this.f3525f);
        sb2.append(", type=");
        sb2.append(this.f3526g);
        sb2.append(", published=");
        sb2.append(this.f3527h);
        sb2.append(", environment=");
        sb2.append(this.f3528i);
        sb2.append(", file=");
        sb2.append(this.j);
        sb2.append(", preflightCompatible=");
        sb2.append(this.f3529k);
        sb2.append(", serverPackId=");
        return l.c.m(sb2, this.f3530l, ')');
    }

    public dc(qj source, String id2, String name, String version, List list, List list2, String str, String str2, String str3, z zVar, boolean z2, String str4) {
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(id2, "id");
        kotlin.jvm.internal.m.f(name, "name");
        kotlin.jvm.internal.m.f(version, "version");
        this.f3520a = source;
        this.f3521b = id2;
        this.f3522c = name;
        this.f3523d = version;
        this.f3524e = list;
        this.f3525f = list2;
        this.f3526g = str;
        this.f3527h = str2;
        this.f3528i = str3;
        this.j = zVar;
        this.f3529k = z2;
        this.f3530l = str4;
    }
}
