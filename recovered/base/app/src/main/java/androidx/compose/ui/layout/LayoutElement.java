package androidx.compose.ui.layout;

import kg.f;
import kotlin.jvm.internal.m;
import q1.u;
import s1.s0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class LayoutElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f1204a;

    public LayoutElement(f fVar) {
        this.f1204a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutElement) && m.a(this.f1204a, ((LayoutElement) obj).f1204a);
    }

    @Override // s1.s0
    public final n f() {
        u uVar = new u();
        uVar.J = this.f1204a;
        return uVar;
    }

    @Override // s1.s0
    public final int hashCode() {
        return this.f1204a.hashCode();
    }

    @Override // s1.s0
    public final void m(n nVar) {
        ((u) nVar).J = this.f1204a;
    }

    public final String toString() {
        return "LayoutElement(measure=" + this.f1204a + ')';
    }
}
