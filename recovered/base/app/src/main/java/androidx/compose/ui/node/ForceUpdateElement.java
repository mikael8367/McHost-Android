package androidx.compose.ui.node;

import kotlin.jvm.internal.m;
import s1.s0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class ForceUpdateElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0 f1207a;

    public ForceUpdateElement(s0 s0Var) {
        this.f1207a = s0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ForceUpdateElement) && m.a(this.f1207a, ((ForceUpdateElement) obj).f1207a);
    }

    @Override // s1.s0
    public final n f() {
        throw new IllegalStateException("Shouldn't be called");
    }

    @Override // s1.s0
    public final int hashCode() {
        return this.f1207a.hashCode();
    }

    @Override // s1.s0
    public final void m(n nVar) {
        throw new IllegalStateException("Shouldn't be called");
    }

    public final String toString() {
        return "ForceUpdateElement(original=" + this.f1207a + ')';
    }
}
