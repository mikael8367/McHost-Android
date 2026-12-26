package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kg.c f22943a;

    public abstract void a(f1.d dVar);

    public kg.c b() {
        return this.f22943a;
    }

    public final void c() {
        kg.c cVarB = b();
        if (cVarB != null) {
            cVarB.invoke(this);
        }
    }

    public void d(b0.d dVar) {
        this.f22943a = dVar;
    }
}
