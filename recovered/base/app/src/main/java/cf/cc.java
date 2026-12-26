package cf;

import com.google.protobuf.CodedOutputStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class cc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f3402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f3403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f3404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f3405i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f3406k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f3407l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f3408m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f3409n;

    public /* synthetic */ cc(String str, String str2, String str3, String str4, String str5, List list, List list2, List list3, Map map, String str6, boolean z2, String str7, String str8, int i4) {
        this(str, str2, str3, str4, str5, list, list2, list3, map, (i4 & 512) == 0, (i4 & 1024) != 0 ? null : str6, (i4 & 2048) != 0 ? true : z2, (i4 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? null : str7, (i4 & 8192) != 0 ? null : str8);
    }

    public static cc a(cc ccVar, String str, List list, List list2, List list3, LinkedHashMap linkedHashMap, boolean z2, int i4) {
        String internalCatalogId = (i4 & 1) != 0 ? ccVar.f3397a : str;
        String title = ccVar.f3398b;
        String summary = ccVar.f3399c;
        String str2 = ccVar.f3400d;
        String author = ccVar.f3401e;
        List sources = (i4 & 32) != 0 ? ccVar.f3402f : list;
        List minecraftVersions = (i4 & 64) != 0 ? ccVar.f3403g : list2;
        List loaders = (i4 & 128) != 0 ? ccVar.f3404h : list3;
        Map downloads = (i4 & 256) != 0 ? ccVar.f3405i : linkedHashMap;
        boolean z8 = (i4 & 512) != 0 ? ccVar.j : z2;
        String str3 = ccVar.f3406k;
        boolean z10 = ccVar.f3407l;
        String str4 = ccVar.f3408m;
        String str5 = ccVar.f3409n;
        ccVar.getClass();
        kotlin.jvm.internal.m.f(internalCatalogId, "internalCatalogId");
        kotlin.jvm.internal.m.f(title, "title");
        kotlin.jvm.internal.m.f(summary, "summary");
        kotlin.jvm.internal.m.f(author, "author");
        kotlin.jvm.internal.m.f(sources, "sources");
        kotlin.jvm.internal.m.f(minecraftVersions, "minecraftVersions");
        kotlin.jvm.internal.m.f(loaders, "loaders");
        kotlin.jvm.internal.m.f(downloads, "downloads");
        return new cc(internalCatalogId, title, summary, str2, author, sources, minecraftVersions, loaders, downloads, z8, str3, z10, str4, str5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cc)) {
            return false;
        }
        cc ccVar = (cc) obj;
        return kotlin.jvm.internal.m.a(this.f3397a, ccVar.f3397a) && kotlin.jvm.internal.m.a(this.f3398b, ccVar.f3398b) && kotlin.jvm.internal.m.a(this.f3399c, ccVar.f3399c) && kotlin.jvm.internal.m.a(this.f3400d, ccVar.f3400d) && kotlin.jvm.internal.m.a(this.f3401e, ccVar.f3401e) && kotlin.jvm.internal.m.a(this.f3402f, ccVar.f3402f) && kotlin.jvm.internal.m.a(this.f3403g, ccVar.f3403g) && kotlin.jvm.internal.m.a(this.f3404h, ccVar.f3404h) && kotlin.jvm.internal.m.a(this.f3405i, ccVar.f3405i) && this.j == ccVar.j && kotlin.jvm.internal.m.a(this.f3406k, ccVar.f3406k) && this.f3407l == ccVar.f3407l && kotlin.jvm.internal.m.a(this.f3408m, ccVar.f3408m) && kotlin.jvm.internal.m.a(this.f3409n, ccVar.f3409n);
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f3397a.hashCode() * 31, 31, this.f3398b), 31, this.f3399c);
        String str = this.f3400d;
        int iF = s.f0.f(l.c.c(com.google.android.recaptcha.internal.a.e(this.f3404h, com.google.android.recaptcha.internal.a.e(this.f3403g, com.google.android.recaptcha.internal.a.e(this.f3402f, com.google.android.recaptcha.internal.a.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.f3401e), 31), 31), 31), 31, this.f3405i), 31, this.j);
        String str2 = this.f3406k;
        int iF2 = s.f0.f((iF + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f3407l);
        String str3 = this.f3408m;
        int iHashCode = (iF2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f3409n;
        return iHashCode + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NormalizedModpackProject(internalCatalogId=");
        sb2.append(this.f3397a);
        sb2.append(", title=");
        sb2.append(this.f3398b);
        sb2.append(", summary=");
        sb2.append(this.f3399c);
        sb2.append(", icon=");
        sb2.append(this.f3400d);
        sb2.append(", author=");
        sb2.append(this.f3401e);
        sb2.append(", sources=");
        sb2.append(this.f3402f);
        sb2.append(", minecraftVersions=");
        sb2.append(this.f3403g);
        sb2.append(", loaders=");
        sb2.append(this.f3404h);
        sb2.append(", downloads=");
        sb2.append(this.f3405i);
        sb2.append(", preflightCompatible=");
        sb2.append(this.j);
        sb2.append(", webUrl=");
        sb2.append(this.f3406k);
        sb2.append(", distributionAllowed=");
        sb2.append(this.f3407l);
        sb2.append(", authorUrl=");
        sb2.append(this.f3408m);
        sb2.append(", latestFileId=");
        return l.c.m(sb2, this.f3409n, ')');
    }

    public cc(String internalCatalogId, String title, String summary, String str, String str2, List list, List list2, List list3, Map map, boolean z2, String str3, boolean z8, String str4, String str5) {
        kotlin.jvm.internal.m.f(internalCatalogId, "internalCatalogId");
        kotlin.jvm.internal.m.f(title, "title");
        kotlin.jvm.internal.m.f(summary, "summary");
        this.f3397a = internalCatalogId;
        this.f3398b = title;
        this.f3399c = summary;
        this.f3400d = str;
        this.f3401e = str2;
        this.f3402f = list;
        this.f3403g = list2;
        this.f3404h = list3;
        this.f3405i = map;
        this.j = z2;
        this.f3406k = str3;
        this.f3407l = z8;
        this.f3408m = str4;
        this.f3409n = str5;
    }
}
