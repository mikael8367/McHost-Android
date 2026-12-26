package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z1 extends v0.b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f26484c;

    public z1(long j) {
        this.f26484c = j;
    }

    @Override // v0.b0
    public final void a(v0.b0 b0Var) {
        kotlin.jvm.internal.m.d(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f26484c = ((z1) b0Var).f26484c;
    }

    @Override // v0.b0
    public final v0.b0 b() {
        return new z1(this.f26484c);
    }
}
