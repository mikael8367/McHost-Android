package t;

import l0.h2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 implements h2 {
    public long C;
    public final /* synthetic */ d0 D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Float f32336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Float f32337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l0.a1 f32338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r0 f32339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32341f;

    public b0(d0 d0Var, Float f10, Float f11, a0 a0Var) {
        c1 c1Var = d1.f32361a;
        this.D = d0Var;
        this.f32336a = f10;
        this.f32337b = f11;
        this.f32338c = l0.p.M(f10, l0.o0.f26392e);
        this.f32339d = new r0(a0Var, c1Var, this.f32336a, this.f32337b, null);
    }

    @Override // l0.h2
    public final Object getValue() {
        return this.f32338c.getValue();
    }
}
