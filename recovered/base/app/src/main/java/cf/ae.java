package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ge f3231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f3233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ne f3235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3237g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final he f3238h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3239i;
    public final String j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f3240k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f3241l;

    public ae(ge geVar, String str, List list, String str2, ne neVar, String str3, String str4, he heVar, String str5, String str6, String str7, String str8) {
        this.f3231a = geVar;
        this.f3232b = str;
        this.f3233c = list;
        this.f3234d = str2;
        this.f3235e = neVar;
        this.f3236f = str3;
        this.f3237g = str4;
        this.f3238h = heVar;
        this.f3239i = str5;
        this.j = str6;
        this.f3240k = str7;
        this.f3241l = str8;
    }

    public static ae a(ae aeVar, String str, String str2) {
        ge geVar = aeVar.f3231a;
        String str3 = aeVar.f3232b;
        List list = aeVar.f3233c;
        String str4 = aeVar.f3234d;
        ne neVar = aeVar.f3235e;
        String str5 = aeVar.f3236f;
        String str6 = aeVar.f3237g;
        he heVar = aeVar.f3238h;
        String str7 = aeVar.f3239i;
        String str8 = aeVar.f3240k;
        aeVar.getClass();
        return new ae(geVar, str3, list, str4, neVar, str5, str6, heVar, str7, str, str8, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ae)) {
            return false;
        }
        ae aeVar = (ae) obj;
        return kotlin.jvm.internal.m.a(this.f3231a, aeVar.f3231a) && kotlin.jvm.internal.m.a(this.f3232b, aeVar.f3232b) && kotlin.jvm.internal.m.a(this.f3233c, aeVar.f3233c) && kotlin.jvm.internal.m.a(this.f3234d, aeVar.f3234d) && kotlin.jvm.internal.m.a(this.f3235e, aeVar.f3235e) && kotlin.jvm.internal.m.a(this.f3236f, aeVar.f3236f) && kotlin.jvm.internal.m.a(this.f3237g, aeVar.f3237g) && kotlin.jvm.internal.m.a(this.f3238h, aeVar.f3238h) && kotlin.jvm.internal.m.a(this.f3239i, aeVar.f3239i) && kotlin.jvm.internal.m.a(this.j, aeVar.j) && kotlin.jvm.internal.m.a(this.f3240k, aeVar.f3240k) && kotlin.jvm.internal.m.a(this.f3241l, aeVar.f3241l);
    }

    public final int hashCode() {
        int iE = com.google.android.recaptcha.internal.a.e(this.f3233c, com.google.android.recaptcha.internal.a.d(this.f3231a.hashCode() * 31, 31, this.f3232b), 31);
        String str = this.f3234d;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        ne neVar = this.f3235e;
        int iHashCode2 = (iHashCode + (neVar == null ? 0 : neVar.hashCode())) * 31;
        String str2 = this.f3236f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f3237g;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        he heVar = this.f3238h;
        int iHashCode5 = (iHashCode4 + (heVar == null ? 0 : heVar.hashCode())) * 31;
        String str4 = this.f3239i;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.j;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f3240k;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f3241l;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PluginDetail(hit=");
        sb2.append(this.f3231a);
        sb2.append(", license=");
        sb2.append(this.f3232b);
        sb2.append(", versions=");
        sb2.append(this.f3233c);
        sb2.append(", source=");
        sb2.append(this.f3234d);
        sb2.append(", version=");
        sb2.append(this.f3235e);
        sb2.append(", reason=");
        sb2.append(this.f3236f);
        sb2.append(", clientNotice=");
        sb2.append(this.f3237g);
        sb2.append(", inspection=");
        sb2.append(this.f3238h);
        sb2.append(", inspectionReason=");
        sb2.append(this.f3239i);
        sb2.append(", runtimeStatus=");
        sb2.append(this.j);
        sb2.append(", loadEvidence=");
        sb2.append(this.f3240k);
        sb2.append(", networkStatus=");
        return l.c.m(sb2, this.f3241l, ')');
    }
}
