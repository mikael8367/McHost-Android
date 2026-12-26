package bb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p implements bc.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f2265c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f2266a = f2265c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile bc.b f2267b;

    public p(bc.b bVar) {
        this.f2267b = bVar;
    }

    @Override // bc.b
    public final Object get() {
        Object obj;
        Object obj2 = this.f2266a;
        Object obj3 = f2265c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f2266a;
                if (obj == obj3) {
                    obj = this.f2267b.get();
                    this.f2266a = obj;
                    this.f2267b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }
}
