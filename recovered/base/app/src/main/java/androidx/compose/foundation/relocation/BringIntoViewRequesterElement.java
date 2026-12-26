package androidx.compose.foundation.relocation;

import a0.f;
import a0.h;
import kotlin.jvm.internal.m;
import s1.s0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class BringIntoViewRequesterElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f1158a;

    public BringIntoViewRequesterElement(f fVar) {
        this.f1158a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BringIntoViewRequesterElement) {
            return m.a(this.f1158a, ((BringIntoViewRequesterElement) obj).f1158a);
        }
        return false;
    }

    @Override // s1.s0
    public final n f() {
        return new h(this.f1158a);
    }

    @Override // s1.s0
    public final int hashCode() {
        return this.f1158a.hashCode();
    }

    @Override // s1.s0
    public final void m(n nVar) {
        h hVar = (h) nVar;
        f fVar = hVar.L;
        if (fVar != null) {
            fVar.f13a.l(hVar);
        }
        f fVar2 = this.f1158a;
        if (fVar2 != null) {
            fVar2.f13a.b(hVar);
        }
        hVar.L = fVar2;
    }
}
