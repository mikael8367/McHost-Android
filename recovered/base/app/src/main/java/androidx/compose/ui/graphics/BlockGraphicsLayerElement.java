package androidx.compose.ui.graphics;

import d1.p;
import kg.c;
import kotlin.jvm.internal.m;
import s1.f;
import s1.s0;
import s1.w0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class BlockGraphicsLayerElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1190a;

    public BlockGraphicsLayerElement(c cVar) {
        this.f1190a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BlockGraphicsLayerElement) && m.a(this.f1190a, ((BlockGraphicsLayerElement) obj).f1190a);
    }

    @Override // s1.s0
    public final n f() {
        p pVar = new p();
        pVar.J = this.f1190a;
        return pVar;
    }

    @Override // s1.s0
    public final int hashCode() {
        return this.f1190a.hashCode();
    }

    @Override // s1.s0
    public final void m(n nVar) {
        p pVar = (p) nVar;
        pVar.J = this.f1190a;
        w0 w0Var = f.z(pVar, 2).F;
        if (w0Var != null) {
            w0Var.W0(pVar.J, true);
        }
    }

    public final String toString() {
        return "BlockGraphicsLayerElement(block=" + this.f1190a + ')';
    }
}
