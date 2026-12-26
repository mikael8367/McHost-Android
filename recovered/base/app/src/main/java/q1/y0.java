package q1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b1 f30242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d0 f30243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x0 f30244c = new x0(this, 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x0 f30245d = new x0(this, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x0 f30246e = new x0(this, 1);

    public y0(b1 b1Var) {
        this.f30242a = b1Var;
    }

    public final d0 a() {
        d0 d0Var = this.f30243b;
        if (d0Var != null) {
            return d0Var;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }
}
