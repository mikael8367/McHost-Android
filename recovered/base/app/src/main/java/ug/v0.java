package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v0 extends w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g2 f33611c;

    public v0(long j, g2 g2Var) {
        super(j);
        this.f33611c = g2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f33611c.run();
    }

    @Override // ug.w0
    public final String toString() {
        return super.toString() + this.f33611c;
    }
}
