package bb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s implements bc.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a6.o f2273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f2274d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bc.a f2275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile bc.b f2276b;

    static {
        int i4 = 1;
        f2273c = new a6.o(i4);
        f2274d = new f(i4);
    }

    public s(a6.o oVar, bc.b bVar) {
        this.f2275a = oVar;
        this.f2276b = bVar;
    }

    public final void a(bc.a aVar) {
        bc.b bVar;
        bc.b bVar2;
        bc.b bVar3 = this.f2276b;
        f fVar = f2274d;
        if (bVar3 != fVar) {
            aVar.e(bVar3);
            return;
        }
        synchronized (this) {
            bVar = this.f2276b;
            if (bVar != fVar) {
                bVar2 = bVar;
            } else {
                this.f2275a = new r(0, this.f2275a, aVar);
                bVar2 = null;
            }
        }
        if (bVar2 != null) {
            aVar.e(bVar);
        }
    }

    @Override // bc.b
    public final Object get() {
        return this.f2276b.get();
    }
}
