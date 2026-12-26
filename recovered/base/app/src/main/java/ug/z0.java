package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z0 extends y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f33625e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f33626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public wf.k f33628d;

    @Override // ug.y
    public final y o0(int i4) {
        zg.b.a(1);
        return this;
    }

    public final void p0(boolean z2) {
        long j = this.f33626b - (z2 ? 4294967296L : 1L);
        this.f33626b = j;
        if (j <= 0 && this.f33627c) {
            shutdown();
        }
    }

    public final void q0(n0 n0Var) {
        wf.k kVar = this.f33628d;
        if (kVar == null) {
            kVar = new wf.k();
            this.f33628d = kVar;
        }
        kVar.addLast(n0Var);
    }

    public abstract Thread r0();

    public final void s0(boolean z2) {
        this.f33626b = (z2 ? 4294967296L : 1L) + this.f33626b;
        if (z2) {
            return;
        }
        this.f33627c = true;
    }

    public abstract void shutdown();

    public abstract long t0();

    public final boolean u0() {
        wf.k kVar = this.f33628d;
        if (kVar == null) {
            return false;
        }
        n0 n0Var = (n0) (kVar.isEmpty() ? null : kVar.removeFirst());
        if (n0Var == null) {
            return false;
        }
        n0Var.run();
        return true;
    }

    public void v0(long j, w0 w0Var) {
        f0.E.A0(j, w0Var);
    }
}
