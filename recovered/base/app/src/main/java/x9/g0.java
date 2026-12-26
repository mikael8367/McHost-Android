package x9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g0 extends c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f35533b;

    public g0(j1 j1Var) {
        super(j1Var);
        ((j1) this.f20791a).W++;
    }

    public abstract boolean A();

    public final void y() {
        if (!this.f35533b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void z() {
        if (this.f35533b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (A()) {
            return;
        }
        ((j1) this.f20791a).Y.incrementAndGet();
        this.f35533b = true;
    }
}
