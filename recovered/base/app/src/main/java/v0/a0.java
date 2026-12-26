package v0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a0 implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0.d f33897a = new l0.d(0);

    public final boolean f(int i4) {
        return (i4 & this.f33897a.get()) != 0;
    }

    public final void g(int i4) {
        l0.d dVar;
        int i10;
        do {
            dVar = this.f33897a;
            i10 = dVar.get();
            if ((i10 & i4) != 0) {
                return;
            }
        } while (!dVar.compareAndSet(i10, i10 | i4));
    }
}
