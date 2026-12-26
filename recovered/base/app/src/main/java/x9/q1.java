package x9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class q1 extends ea.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f35695b;

    public q1(j1 j1Var) {
        super(j1Var);
        ((j1) this.f20791a).W++;
    }

    public final void A() {
        if (this.f35695b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (y()) {
            return;
        }
        ((j1) this.f20791a).Y.incrementAndGet();
        this.f35695b = true;
    }

    public abstract boolean y();

    public final void z() {
        if (!this.f35695b) {
            throw new IllegalStateException("Not initialized");
        }
    }
}
