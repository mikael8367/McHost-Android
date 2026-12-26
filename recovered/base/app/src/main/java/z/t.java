package z;

import java.util.HashMap;
import java.util.Map;
import q1.i0;
import q1.j0;
import q1.z0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f36862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z0 f36863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y.k f36864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f36865d = new HashMap();

    public t(r rVar, z0 z0Var) {
        this.f36862a = rVar;
        this.f36863b = z0Var;
        this.f36864c = (y.k) rVar.f36860b.invoke();
    }

    @Override // q1.j0
    public final i0 E(int i4, int i10, Map map, kg.c cVar) {
        return this.f36863b.E(i4, i10, map, cVar);
    }

    @Override // m2.b
    public final long H(float f10) {
        return this.f36863b.H(f10);
    }

    @Override // m2.b
    public final float N(int i4) {
        return this.f36863b.N(i4);
    }

    @Override // m2.b
    public final float O(float f10) {
        return this.f36863b.O(f10);
    }

    @Override // q1.o
    public final boolean V() {
        return this.f36863b.V();
    }

    @Override // m2.b
    public final float W(float f10) {
        return this.f36863b.W(f10);
    }

    @Override // m2.b
    public final float b() {
        return this.f36863b.b();
    }

    @Override // m2.b
    public final int d0(float f10) {
        return this.f36863b.d0(f10);
    }

    @Override // m2.b
    public final float getFontScale() {
        return this.f36863b.getFontScale();
    }

    @Override // q1.o
    public final m2.l getLayoutDirection() {
        return this.f36863b.getLayoutDirection();
    }

    @Override // m2.b
    public final long i0(long j) {
        return this.f36863b.i0(j);
    }

    @Override // m2.b
    public final float k0(long j) {
        return this.f36863b.k0(j);
    }

    @Override // m2.b
    public final long n(float f10) {
        return this.f36863b.n(f10);
    }

    @Override // m2.b
    public final long o(long j) {
        return this.f36863b.o(j);
    }

    @Override // m2.b
    public final float w(long j) {
        return this.f36863b.w(j);
    }
}
