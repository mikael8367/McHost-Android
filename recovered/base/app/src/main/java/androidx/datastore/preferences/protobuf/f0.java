package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m0[] f1291a;

    @Override // androidx.datastore.preferences.protobuf.m0
    public final w0 a(Class cls) {
        for (m0 m0Var : this.f1291a) {
            if (m0Var.b(cls)) {
                return m0Var.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final boolean b(Class cls) {
        for (m0 m0Var : this.f1291a) {
            if (m0Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
