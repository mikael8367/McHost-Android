package androidx.compose.ui.draw;

import a1.b;
import kg.c;
import kotlin.jvm.internal.m;
import s1.s0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class DrawWithCacheElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1179a;

    public DrawWithCacheElement(c cVar) {
        this.f1179a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithCacheElement) && m.a(this.f1179a, ((DrawWithCacheElement) obj).f1179a);
    }

    @Override // s1.s0
    public final n f() {
        return new b(new a1.c(), this.f1179a);
    }

    @Override // s1.s0
    public final int hashCode() {
        return this.f1179a.hashCode();
    }

    @Override // s1.s0
    public final void m(n nVar) {
        b bVar = (b) nVar;
        bVar.L = this.f1179a;
        bVar.z0();
    }

    public final String toString() {
        return "DrawWithCacheElement(onBuildDrawCache=" + this.f1179a + ')';
    }
}
