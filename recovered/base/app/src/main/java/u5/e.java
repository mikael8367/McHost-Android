package u5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f33244b;

    public /* synthetic */ e(f fVar, int i4) {
        this.f33243a = i4;
        this.f33244b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f33243a) {
            case 0:
                f.a(this.f33244b);
                break;
            default:
                f.b(this.f33244b);
                break;
        }
    }
}
