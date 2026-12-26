package androidx.compose.ui.input.nestedscroll;

import kotlin.jvm.internal.m;
import m1.d;
import m1.g;
import s1.s0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class NestedScrollElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m1.a f1199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f1200b;

    public NestedScrollElement(m1.a aVar, d dVar) {
        this.f1199a = aVar;
        this.f1200b = dVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) obj;
        return m.a(nestedScrollElement.f1199a, this.f1199a) && m.a(nestedScrollElement.f1200b, this.f1200b);
    }

    @Override // s1.s0
    public final n f() {
        return new g(this.f1199a, this.f1200b);
    }

    @Override // s1.s0
    public final int hashCode() {
        int iHashCode = this.f1199a.hashCode() * 31;
        d dVar = this.f1200b;
        return iHashCode + (dVar != null ? dVar.hashCode() : 0);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        g gVar = (g) nVar;
        gVar.J = this.f1199a;
        d dVar = gVar.K;
        if (dVar.f28076a == gVar) {
            dVar.f28076a = null;
        }
        d dVar2 = this.f1200b;
        if (dVar2 == null) {
            gVar.K = new d();
        } else if (!dVar2.equals(dVar)) {
            gVar.K = dVar2;
        }
        if (gVar.I) {
            d dVar3 = gVar.K;
            dVar3.f28076a = gVar;
            dVar3.f28077b = new a2.a(gVar, 24);
            dVar3.f28078c = gVar.o0();
        }
    }
}
