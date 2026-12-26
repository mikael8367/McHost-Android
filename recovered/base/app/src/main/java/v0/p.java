package v0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p0.c f33958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33960e;

    public p(p0.c cVar) {
        this.f33958c = cVar;
    }

    @Override // v0.b0
    public final void a(b0 b0Var) {
        synchronized (s.f33965a) {
            kotlin.jvm.internal.m.d(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");
            this.f33958c = ((p) b0Var).f33958c;
            this.f33959d = ((p) b0Var).f33959d;
            this.f33960e = ((p) b0Var).f33960e;
        }
    }

    @Override // v0.b0
    public final b0 b() {
        return new p(this.f33958c);
    }
}
