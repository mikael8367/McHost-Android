package androidx.compose.ui.focus;

import kg.c;
import kotlin.jvm.internal.n;
import s1.s0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class FocusChangedElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f1186a;

    /* JADX WARN: Multi-variable type inference failed */
    public FocusChangedElement(c cVar) {
        this.f1186a = (n) cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusChangedElement) && this.f1186a.equals(((FocusChangedElement) obj).f1186a);
    }

    @Override // s1.s0
    public final x0.n f() {
        b1.a aVar = new b1.a();
        aVar.J = this.f1186a;
        return aVar;
    }

    @Override // s1.s0
    public final int hashCode() {
        return this.f1186a.hashCode();
    }

    @Override // s1.s0
    public final void m(x0.n nVar) {
        ((b1.a) nVar).J = this.f1186a;
    }

    public final String toString() {
        return "FocusChangedElement(onFocusChanged=" + this.f1186a + ')';
    }
}
