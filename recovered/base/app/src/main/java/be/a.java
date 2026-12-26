package be;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2284f;

    public a(int i4, int i10, int i11, int i12, int i13) {
        this.f2279a = i13;
        switch (i13) {
            case 1:
                this.f2284f = -1;
                this.f2280b = i4;
                this.f2281c = i10;
                this.f2282d = i11;
                this.f2283e = i12;
                break;
            default:
                this.f2280b = i4;
                this.f2281c = i12;
                this.f2282d = i10;
                this.f2283e = i11;
                this.f2284f = i10 + i11;
                break;
        }
    }

    public boolean a(int i4) {
        if (i4 != -1) {
            return this.f2282d == (i4 % 3) * 3;
        }
        return false;
    }

    public void b() {
        this.f2284f = (this.f2282d / 3) + ((this.f2283e / 30) * 3);
    }

    public String toString() {
        switch (this.f2279a) {
            case 1:
                return this.f2284f + "|" + this.f2283e;
            default:
                return super.toString();
        }
    }
}
