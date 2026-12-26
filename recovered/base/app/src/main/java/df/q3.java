package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f20139e;

    public final void a(long j, String str) {
        this.f20139e = j;
        if (sg.k.e0(str, "Saving worlds", false)) {
            this.f20135a = true;
            return;
        }
        if (this.f20135a) {
            if (sg.k.e0(str, "Saving chunks for level", false)) {
                this.f20136b++;
            } else if (sg.k.e0(str, "All dimensions are saved", false)) {
                this.f20138d = true;
            } else if (sg.k.e0(str, "All chunks are saved", false)) {
                this.f20137c++;
            }
        }
    }
}
