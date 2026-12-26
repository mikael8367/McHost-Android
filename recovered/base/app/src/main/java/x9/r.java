package x9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f35706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f35707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f35708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f35709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f35710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f35711i;
    public final Long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f35712k;

    public r(String str, String str2, long j, long j10, long j11, long j12, long j13, Long l10, Long l11, Long l12, Boolean bool) {
        w8.z.e(str);
        w8.z.e(str2);
        w8.z.b(j >= 0);
        w8.z.b(j10 >= 0);
        w8.z.b(j11 >= 0);
        w8.z.b(j13 >= 0);
        this.f35703a = str;
        this.f35704b = str2;
        this.f35705c = j;
        this.f35706d = j10;
        this.f35707e = j11;
        this.f35708f = j12;
        this.f35709g = j13;
        this.f35710h = l10;
        this.f35711i = l11;
        this.j = l12;
        this.f35712k = bool;
    }

    public final r a(long j) {
        return new r(this.f35703a, this.f35704b, this.f35705c, this.f35706d, this.f35707e, j, this.f35709g, this.f35710h, this.f35711i, this.j, this.f35712k);
    }

    public final r b(Long l10, Long l11, Boolean bool) {
        return new r(this.f35703a, this.f35704b, this.f35705c, this.f35706d, this.f35707e, this.f35708f, this.f35709g, this.f35710h, l10, l11, bool);
    }
}
