package x9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class u3 extends q3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f35773c;

    public u3(z3 z3Var) {
        super(z3Var);
        this.f35702b.N++;
    }

    public abstract void A();

    public final void y() {
        if (!this.f35773c) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void z() {
        if (this.f35773c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        A();
        this.f35702b.O++;
        this.f35773c = true;
    }
}
