package xg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u0 implements ug.r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w0 f36185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f36186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f36187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ug.m f36188d;

    public u0(w0 w0Var, long j, Object obj, ug.m mVar) {
        this.f36185a = w0Var;
        this.f36186b = j;
        this.f36187c = obj;
        this.f36188d = mVar;
    }

    @Override // ug.r0
    public final void a() {
        w0 w0Var = this.f36185a;
        synchronized (w0Var) {
            if (this.f36186b < w0Var.o()) {
                return;
            }
            Object[] objArr = w0Var.D;
            kotlin.jvm.internal.m.c(objArr);
            long j = this.f36186b;
            if (objArr[((int) j) & (objArr.length - 1)] != this) {
                return;
            }
            k.f(objArr, j, k.f36117b);
            w0Var.j();
        }
    }
}
