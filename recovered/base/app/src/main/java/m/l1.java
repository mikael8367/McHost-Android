package m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f27929g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f27930h;

    public final void a(int i4, int i10) {
        this.f27925c = i4;
        this.f27926d = i10;
        this.f27930h = true;
        if (this.f27929g) {
            if (i10 != Integer.MIN_VALUE) {
                this.f27923a = i10;
            }
            if (i4 != Integer.MIN_VALUE) {
                this.f27924b = i4;
                return;
            }
            return;
        }
        if (i4 != Integer.MIN_VALUE) {
            this.f27923a = i4;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f27924b = i10;
        }
    }
}
