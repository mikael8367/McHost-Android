package xg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x0 extends yg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f36209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ug.m f36210b;

    @Override // yg.d
    public final boolean a(yg.b bVar) {
        w0 w0Var = (w0) bVar;
        if (this.f36209a >= 0) {
            return false;
        }
        long j = w0Var.E;
        if (j < w0Var.F) {
            w0Var.F = j;
        }
        this.f36209a = j;
        return true;
    }

    @Override // yg.d
    public final ag.c[] b(yg.b bVar) {
        long j = this.f36209a;
        this.f36209a = -1L;
        this.f36210b = null;
        return ((w0) bVar).u(j);
    }
}
