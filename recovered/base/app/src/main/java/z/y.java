package z;

import q1.w0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f36876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public w0 f36877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36878d;

    public y(int i4, long j) {
        this.f36875a = i4;
        this.f36876b = j;
    }

    @Override // z.x
    public final void cancel() {
        if (this.f36878d) {
            return;
        }
        this.f36878d = true;
        w0 w0Var = this.f36877c;
        if (w0Var != null) {
            w0Var.a();
        }
        this.f36877c = null;
    }
}
