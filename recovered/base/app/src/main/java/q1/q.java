package q1;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q implements j0, o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m2.l f30206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f30207b;

    public q(o oVar, m2.l lVar) {
        this.f30206a = lVar;
        this.f30207b = oVar;
    }

    @Override // q1.j0
    public final i0 E(int i4, int i10, Map map, kg.c cVar) {
        if (i4 < 0) {
            i4 = 0;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        if ((i4 & (-16777216)) == 0 && ((-16777216) & i10) == 0) {
            return new p(i4, i10, map);
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.i(i4, i10, "Size(", " x ", ") is out of range. Each dimension must be between 0 and 16777215.").toString());
    }

    @Override // m2.b
    public final long H(float f10) {
        return this.f30207b.H(f10);
    }

    @Override // m2.b
    public final float N(int i4) {
        return this.f30207b.N(i4);
    }

    @Override // m2.b
    public final float O(float f10) {
        return this.f30207b.O(f10);
    }

    @Override // q1.o
    public final boolean V() {
        return this.f30207b.V();
    }

    @Override // m2.b
    public final float W(float f10) {
        return this.f30207b.W(f10);
    }

    @Override // m2.b
    public final float b() {
        return this.f30207b.b();
    }

    @Override // m2.b
    public final int d0(float f10) {
        return this.f30207b.d0(f10);
    }

    @Override // m2.b
    public final float getFontScale() {
        return this.f30207b.getFontScale();
    }

    @Override // q1.o
    public final m2.l getLayoutDirection() {
        return this.f30206a;
    }

    @Override // m2.b
    public final long i0(long j) {
        return this.f30207b.i0(j);
    }

    @Override // m2.b
    public final float k0(long j) {
        return this.f30207b.k0(j);
    }

    @Override // m2.b
    public final long n(float f10) {
        return this.f30207b.n(f10);
    }

    @Override // m2.b
    public final long o(long j) {
        return this.f30207b.o(j);
    }

    @Override // m2.b
    public final float w(long j) {
        return this.f30207b.w(j);
    }
}
