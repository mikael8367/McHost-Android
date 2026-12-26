package v8;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f34243d = new u(null, true, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f34246c;

    public u(String str, boolean z2, Exception exc) {
        this.f34244a = z2;
        this.f34245b = str;
        this.f34246c = exc;
    }

    public static u b(String str) {
        return new u(str, false, null);
    }

    public static u c(String str, Exception exc) {
        return new u(str, false, exc);
    }

    public String a() {
        return this.f34245b;
    }
}
