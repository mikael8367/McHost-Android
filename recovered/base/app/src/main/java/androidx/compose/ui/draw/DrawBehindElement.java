package androidx.compose.ui.draw;

import a1.d;
import kg.c;
import kotlin.jvm.internal.m;
import s1.s0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class DrawBehindElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1178a;

    public DrawBehindElement(c cVar) {
        this.f1178a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawBehindElement) && m.a(this.f1178a, ((DrawBehindElement) obj).f1178a);
    }

    @Override // s1.s0
    public final n f() {
        d dVar = new d();
        dVar.J = this.f1178a;
        return dVar;
    }

    @Override // s1.s0
    public final int hashCode() {
        return this.f1178a.hashCode();
    }

    @Override // s1.s0
    public final void m(n nVar) {
        ((d) nVar).J = this.f1178a;
    }

    public final String toString() {
        return "DrawBehindElement(onDraw=" + this.f1178a + ')';
    }
}
