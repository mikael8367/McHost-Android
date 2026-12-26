package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f21424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a2.y f21429f;

    public q(long j, int i4, int i10, int i11, int i12, a2.y yVar) {
        this.f21424a = j;
        this.f21425b = i4;
        this.f21426c = i10;
        this.f21427d = i11;
        this.f21428e = i12;
        this.f21429f = yVar;
    }

    public final r a(int i4) {
        return new r(y0.u(this.f21429f, i4), i4, this.f21424a);
    }

    public final int b() {
        int i4 = this.f21426c;
        int i10 = this.f21427d;
        if (i4 < i10) {
            return 2;
        }
        return i4 > i10 ? 1 : 3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionInfo(id=");
        sb2.append(this.f21424a);
        sb2.append(", range=(");
        int i4 = this.f21426c;
        sb2.append(i4);
        sb2.append('-');
        a2.y yVar = this.f21429f;
        sb2.append(y0.u(yVar, i4));
        sb2.append(',');
        int i10 = this.f21427d;
        sb2.append(i10);
        sb2.append('-');
        sb2.append(y0.u(yVar, i10));
        sb2.append("), prevOffset=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f21428e, ')');
    }
}
