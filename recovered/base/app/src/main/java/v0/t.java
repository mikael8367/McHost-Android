package v0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o0.d f33967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33968d;

    public t(o0.d dVar) {
        this.f33967c = dVar;
    }

    @Override // v0.b0
    public final void a(b0 b0Var) {
        kotlin.jvm.internal.m.d(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>");
        t tVar = (t) b0Var;
        synchronized (s.f33966b) {
            this.f33967c = tVar.f33967c;
            this.f33968d = tVar.f33968d;
        }
    }

    @Override // v0.b0
    public final b0 b() {
        return new t(this.f33967c);
    }
}
