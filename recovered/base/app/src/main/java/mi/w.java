package mi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f28234a;

    public w(String str, x xVar) {
        super(str);
        this.f28234a = xVar;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return getMessage() + " (" + this.f28234a + ")";
    }

    public w(String str, x xVar, RuntimeException runtimeException) {
        super(str, runtimeException);
        this.f28234a = xVar;
    }
}
