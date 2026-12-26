package q1;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w implements z0, j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f30228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f30229b;

    public w(d0 d0Var) {
        this.f30229b = d0Var;
        this.f30228a = d0Var.D;
    }

    @Override // q1.j0
    public final i0 E(int i4, int i10, Map map, kg.c cVar) {
        return this.f30228a.E(i4, i10, map, cVar);
    }

    @Override // m2.b
    public final long H(float f10) {
        return this.f30228a.H(f10);
    }

    @Override // m2.b
    public final float N(int i4) {
        return this.f30228a.N(i4);
    }

    @Override // m2.b
    public final float O(float f10) {
        return f10 / this.f30228a.b();
    }

    @Override // q1.o
    public final boolean V() {
        return this.f30228a.V();
    }

    @Override // m2.b
    public final float W(float f10) {
        return this.f30228a.b() * f10;
    }

    @Override // m2.b
    public final float b() {
        return this.f30228a.f30239b;
    }

    @Override // m2.b
    public final int d0(float f10) {
        return this.f30228a.d0(f10);
    }

    @Override // m2.b
    public final float getFontScale() {
        return this.f30228a.f30240c;
    }

    @Override // q1.o
    public final m2.l getLayoutDirection() {
        return this.f30228a.f30238a;
    }

    @Override // m2.b
    public final long i0(long j) {
        return this.f30228a.i0(j);
    }

    @Override // m2.b
    public final float k0(long j) {
        return this.f30228a.k0(j);
    }

    @Override // m2.b
    public final long n(float f10) {
        return this.f30228a.n(f10);
    }

    @Override // m2.b
    public final long o(long j) {
        return this.f30228a.o(j);
    }

    @Override // q1.z0
    public final List t(Object obj, kg.e eVar) {
        d0 d0Var = this.f30229b;
        androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) d0Var.C.get(obj);
        List listL = aVar != null ? aVar.l() : null;
        if (listL != null) {
            return listL;
        }
        HashMap map = d0Var.F;
        n0.f fVar = d0Var.I;
        int i4 = fVar.f28283c;
        int i10 = d0Var.f30175e;
        if (i4 < i10) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.");
        }
        if (i4 == i10) {
            fVar.b(obj);
        } else {
            fVar.o(i10, obj);
        }
        d0Var.f30175e++;
        if (!map.containsKey(obj)) {
            d0Var.H.put(obj, d0Var.f(obj, eVar));
            androidx.compose.ui.node.a aVar2 = d0Var.f30171a;
            if (aVar2.T.f31861c == 3) {
                aVar2.M(true);
            } else {
                androidx.compose.ui.node.a.N(aVar2, true, 2);
            }
        }
        androidx.compose.ui.node.a aVar3 = (androidx.compose.ui.node.a) map.get(obj);
        if (aVar3 == null) {
            return wf.t.f35060a;
        }
        List listH0 = aVar3.T.f31872o.h0();
        n0.c cVar = (n0.c) listH0;
        int i11 = cVar.f28275a.f28283c;
        for (int i12 = 0; i12 < i11; i12++) {
            ((s1.k0) cVar.get(i12)).f31855a0.f31860b = true;
        }
        return listH0;
    }

    @Override // m2.b
    public final float w(long j) {
        return this.f30228a.w(j);
    }
}
