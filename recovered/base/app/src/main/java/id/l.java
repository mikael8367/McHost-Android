package id;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class l extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f23860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final StackTraceElement[] f23861b;

    static {
        f23860a = System.getProperty("surefire.test.class.path") != null;
        f23861b = new StackTraceElement[0];
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }
}
