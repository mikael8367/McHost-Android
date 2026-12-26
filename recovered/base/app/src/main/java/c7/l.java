package c7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f3028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3036i;
    public final String j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f3037k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f3038l;

    public l(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f3028a = num;
        this.f3029b = str;
        this.f3030c = str2;
        this.f3031d = str3;
        this.f3032e = str4;
        this.f3033f = str5;
        this.f3034g = str6;
        this.f3035h = str7;
        this.f3036i = str8;
        this.j = str9;
        this.f3037k = str10;
        this.f3038l = str11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            Integer num = this.f3028a;
            if (num != null ? num.equals(((l) aVar).f3028a) : ((l) aVar).f3028a == null) {
                String str = this.f3029b;
                if (str != null ? str.equals(((l) aVar).f3029b) : ((l) aVar).f3029b == null) {
                    String str2 = this.f3030c;
                    if (str2 != null ? str2.equals(((l) aVar).f3030c) : ((l) aVar).f3030c == null) {
                        String str3 = this.f3031d;
                        if (str3 != null ? str3.equals(((l) aVar).f3031d) : ((l) aVar).f3031d == null) {
                            String str4 = this.f3032e;
                            if (str4 != null ? str4.equals(((l) aVar).f3032e) : ((l) aVar).f3032e == null) {
                                String str5 = this.f3033f;
                                if (str5 != null ? str5.equals(((l) aVar).f3033f) : ((l) aVar).f3033f == null) {
                                    String str6 = this.f3034g;
                                    if (str6 != null ? str6.equals(((l) aVar).f3034g) : ((l) aVar).f3034g == null) {
                                        String str7 = this.f3035h;
                                        if (str7 != null ? str7.equals(((l) aVar).f3035h) : ((l) aVar).f3035h == null) {
                                            String str8 = this.f3036i;
                                            if (str8 != null ? str8.equals(((l) aVar).f3036i) : ((l) aVar).f3036i == null) {
                                                String str9 = this.j;
                                                if (str9 != null ? str9.equals(((l) aVar).j) : ((l) aVar).j == null) {
                                                    String str10 = this.f3037k;
                                                    if (str10 != null ? str10.equals(((l) aVar).f3037k) : ((l) aVar).f3037k == null) {
                                                        String str11 = this.f3038l;
                                                        if (str11 != null ? str11.equals(((l) aVar).f3038l) : ((l) aVar).f3038l == null) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.f3028a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.f3029b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f3030c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f3031d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f3032e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f3033f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.f3034g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.f3035h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.f3036i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.f3037k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.f3038l;
        return (str11 != null ? str11.hashCode() : 0) ^ iHashCode11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb2.append(this.f3028a);
        sb2.append(", model=");
        sb2.append(this.f3029b);
        sb2.append(", hardware=");
        sb2.append(this.f3030c);
        sb2.append(", device=");
        sb2.append(this.f3031d);
        sb2.append(", product=");
        sb2.append(this.f3032e);
        sb2.append(", osBuild=");
        sb2.append(this.f3033f);
        sb2.append(", manufacturer=");
        sb2.append(this.f3034g);
        sb2.append(", fingerprint=");
        sb2.append(this.f3035h);
        sb2.append(", locale=");
        sb2.append(this.f3036i);
        sb2.append(", country=");
        sb2.append(this.j);
        sb2.append(", mccMnc=");
        sb2.append(this.f3037k);
        sb2.append(", applicationBuild=");
        return l.c.n(sb2, this.f3038l, "}");
    }
}
