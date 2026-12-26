package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26300a;

    public j(String str) {
        this.f26300a = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f26300a;
    }
}
