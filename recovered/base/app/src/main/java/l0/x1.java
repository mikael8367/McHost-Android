package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x1 extends v0.b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f26473c;

    public x1(float f10) {
        this.f26473c = f10;
    }

    @Override // v0.b0
    public final void a(v0.b0 b0Var) {
        kotlin.jvm.internal.m.d(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f26473c = ((x1) b0Var).f26473c;
    }

    @Override // v0.b0
    public final v0.b0 b() {
        return new x1(this.f26473c);
    }
}
