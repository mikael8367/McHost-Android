package androidx.compose.ui.layout;

import kotlin.jvm.internal.m;
import q1.s;
import s1.s0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class LayoutIdElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1205a;

    public LayoutIdElement(Object obj) {
        this.f1205a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutIdElement) && m.a(this.f1205a, ((LayoutIdElement) obj).f1205a);
    }

    @Override // s1.s0
    public final n f() {
        s sVar = new s();
        sVar.J = this.f1205a;
        return sVar;
    }

    @Override // s1.s0
    public final int hashCode() {
        return this.f1205a.hashCode();
    }

    @Override // s1.s0
    public final void m(n nVar) {
        ((s) nVar).J = this.f1205a;
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.f1205a + ')';
    }
}
