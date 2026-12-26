package sf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f32168c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile c f32169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f32170b;

    public static c a(c cVar) {
        if (cVar instanceof a) {
            return cVar;
        }
        a aVar = new a();
        aVar.f32170b = f32168c;
        aVar.f32169a = cVar;
        return aVar;
    }

    @Override // uf.a
    public final Object get() {
        Object obj;
        Object obj2 = this.f32170b;
        Object obj3 = f32168c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.f32170b;
            if (obj == obj3) {
                obj = this.f32169a.get();
                Object obj4 = this.f32170b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.f32170b = obj;
                this.f32169a = null;
            }
        }
        return obj;
    }
}
