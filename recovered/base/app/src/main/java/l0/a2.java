package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a2 extends v0.b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f26230c;

    public a2(Object obj) {
        this.f26230c = obj;
    }

    @Override // v0.b0
    public final void a(v0.b0 b0Var) {
        kotlin.jvm.internal.m.d(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
        this.f26230c = ((a2) b0Var).f26230c;
    }

    @Override // v0.b0
    public final v0.b0 b() {
        return new a2(this.f26230c);
    }
}
