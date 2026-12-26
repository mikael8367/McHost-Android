package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u0 extends w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f33603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f33604d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(y0 y0Var, long j, m mVar) {
        super(j);
        this.f33604d = y0Var;
        this.f33603c = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f33603c.B(this.f33604d);
    }

    @Override // ug.w0
    public final String toString() {
        return super.toString() + this.f33603c;
    }
}
