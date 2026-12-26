package x9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v1 f35563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f35564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f35565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k2 f35566e;

    public /* synthetic */ h2(k2 k2Var, v1 v1Var, long j, boolean z2, int i4) {
        this.f35562a = i4;
        this.f35563b = v1Var;
        this.f35564c = j;
        this.f35565d = z2;
        this.f35566e = k2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35562a) {
            case 0:
                k2 k2Var = this.f35566e;
                v1 v1Var = this.f35563b;
                k2Var.Z(v1Var);
                k2Var.P(v1Var, this.f35564c, this.f35565d);
                break;
            default:
                k2 k2Var2 = this.f35566e;
                v1 v1Var2 = this.f35563b;
                k2Var2.Z(v1Var2);
                k2Var2.P(v1Var2, this.f35564c, this.f35565d);
                break;
        }
    }
}
