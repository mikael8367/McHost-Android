package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u2 implements b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b3[] f18588a;

    @Override // com.google.protobuf.b3
    public final a3 a(Class cls) {
        for (b3 b3Var : this.f18588a) {
            if (b3Var.b(cls)) {
                return b3Var.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.protobuf.b3
    public final boolean b(Class cls) {
        for (b3 b3Var : this.f18588a) {
            if (b3Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
