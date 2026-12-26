package ia;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f23707c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile i f23708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f23709b;

    /* JADX WARN: Multi-variable type inference failed */
    public static f b(g gVar) {
        if (gVar instanceof f) {
            return (f) gVar;
        }
        f fVar = new f();
        fVar.f23709b = f23707c;
        fVar.f23708a = gVar;
        return fVar;
    }

    @Override // ia.i
    public final Object a() {
        Object objA;
        Object obj = this.f23709b;
        Object obj2 = f23707c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objA = this.f23709b;
                if (objA == obj2) {
                    objA = this.f23708a.a();
                    Object obj3 = this.f23709b;
                    if (obj3 != obj2 && obj3 != objA) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objA + ". This is likely due to a circular dependency.");
                    }
                    this.f23709b = objA;
                    this.f23708a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objA;
    }
}
