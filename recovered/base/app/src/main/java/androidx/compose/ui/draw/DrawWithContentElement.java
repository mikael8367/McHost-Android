package androidx.compose.ui.draw;

import a1.f;
import kg.c;
import kotlin.jvm.internal.m;
import s1.s0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class DrawWithContentElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1180a;

    public DrawWithContentElement(c cVar) {
        this.f1180a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithContentElement) && m.a(this.f1180a, ((DrawWithContentElement) obj).f1180a);
    }

    @Override // s1.s0
    public final n f() {
        f fVar = new f();
        fVar.J = this.f1180a;
        return fVar;
    }

    @Override // s1.s0
    public final int hashCode() {
        return this.f1180a.hashCode();
    }

    @Override // s1.s0
    public final void m(n nVar) {
        ((f) nVar).J = this.f1180a;
    }

    public final String toString() {
        return "DrawWithContentElement(onDraw=" + this.f1180a + ')';
    }
}
