package xb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements ub.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f35900a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f35901b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ub.c f35902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f35903d;

    public h(f fVar) {
        this.f35903d = fVar;
    }

    @Override // ub.g
    public final ub.g f(String str) {
        if (this.f35900a) {
            throw new ub.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f35900a = true;
        this.f35903d.h(this.f35902c, str, this.f35901b);
        return this;
    }

    @Override // ub.g
    public final ub.g g(boolean z2) {
        if (this.f35900a) {
            throw new ub.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f35900a = true;
        this.f35903d.g(this.f35902c, z2 ? 1 : 0, this.f35901b);
        return this;
    }
}
