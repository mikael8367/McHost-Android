package x9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r2 f35740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r2 f35741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f35742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f35743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f35744e;

    public s2(u2 u2Var, r2 r2Var, r2 r2Var2, long j, boolean z2) {
        this.f35740a = r2Var;
        this.f35741b = r2Var2;
        this.f35742c = j;
        this.f35743d = z2;
        this.f35744e = u2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35744e.E(this.f35740a, this.f35741b, this.f35742c, this.f35743d, null);
    }
}
