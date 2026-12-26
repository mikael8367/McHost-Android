package androidx.compose.foundation.layout;

import kotlin.jvm.internal.m;
import s1.s0;
import x.t0;
import x.v0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class PaddingValuesElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t0 f1141a;

    public PaddingValuesElement(t0 t0Var) {
        this.f1141a = t0Var;
    }

    public final boolean equals(Object obj) {
        PaddingValuesElement paddingValuesElement = obj instanceof PaddingValuesElement ? (PaddingValuesElement) obj : null;
        if (paddingValuesElement == null) {
            return false;
        }
        return m.a(this.f1141a, paddingValuesElement.f1141a);
    }

    @Override // s1.s0
    public final n f() {
        v0 v0Var = new v0();
        v0Var.J = this.f1141a;
        return v0Var;
    }

    @Override // s1.s0
    public final int hashCode() {
        return this.f1141a.hashCode();
    }

    @Override // s1.s0
    public final void m(n nVar) {
        ((v0) nVar).J = this.f1141a;
    }
}
