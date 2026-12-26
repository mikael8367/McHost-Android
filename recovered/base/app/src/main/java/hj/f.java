package hj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f23491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f23492b;

    public f(d dVar, d dVar2) {
        if (dVar2 == null) {
            throw new NullPointerException("Nodes must be provided.");
        }
        this.f23491a = dVar;
        this.f23492b = dVar2;
    }

    public final String toString() {
        return "<NodeTuple keyNode=" + this.f23491a + "; valueNode=" + this.f23492b + ">";
    }
}
