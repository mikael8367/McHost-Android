package androidx.compose.ui.semantics;

import kg.c;
import kotlin.jvm.internal.m;
import s1.s0;
import x0.n;
import y1.j;
import y1.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ClearAndSetSemanticsElement extends s0 implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1224a;

    public ClearAndSetSemanticsElement(c cVar) {
        this.f1224a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ClearAndSetSemanticsElement) && m.a(this.f1224a, ((ClearAndSetSemanticsElement) obj).f1224a);
    }

    @Override // s1.s0
    public final n f() {
        return new y1.c(false, true, this.f1224a);
    }

    @Override // s1.s0
    public final int hashCode() {
        return this.f1224a.hashCode();
    }

    @Override // y1.k
    public final j k() {
        j jVar = new j();
        jVar.f36423b = false;
        jVar.f36424c = true;
        this.f1224a.invoke(jVar);
        return jVar;
    }

    @Override // s1.s0
    public final void m(n nVar) {
        ((y1.c) nVar).L = this.f1224a;
    }

    public final String toString() {
        return "ClearAndSetSemanticsElement(properties=" + this.f1224a + ')';
    }
}
