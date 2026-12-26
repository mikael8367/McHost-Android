package i5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f23639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f23640b;

    public e(f fVar, Throwable th2) {
        super(th2);
        this.f23639a = fVar;
        this.f23640b = th2;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f23640b;
    }
}
