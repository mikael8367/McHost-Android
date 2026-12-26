package f7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements uf.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f21652c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile b f21653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f21654b;

    public static uf.a a(b bVar) {
        if (bVar instanceof a) {
            return bVar;
        }
        a aVar = new a();
        aVar.f21654b = f21652c;
        aVar.f21653a = bVar;
        return aVar;
    }

    @Override // uf.a
    public final Object get() {
        Object obj;
        Object obj2 = this.f21654b;
        Object obj3 = f21652c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f21654b;
                if (obj == obj3) {
                    obj = this.f21653a.get();
                    Object obj4 = this.f21654b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f21654b = obj;
                    this.f21653a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }
}
