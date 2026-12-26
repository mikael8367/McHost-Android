package bf;

import lf.x6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t2 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2746c;

    public /* synthetic */ t2(l0.t0 t0Var, l0.t0 t0Var2, int i4) {
        this.f2744a = i4;
        this.f2745b = t0Var;
        this.f2746c = t0Var2;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f2744a) {
            case 0:
                this.f2745b.setValue(Boolean.FALSE);
                this.f2746c.setValue(null);
                break;
            case 1:
                this.f2745b.setValue(null);
                this.f2746c.setValue("");
                break;
            case 2:
                this.f2745b.setValue(Boolean.FALSE);
                this.f2746c.setValue(Boolean.TRUE);
                break;
            case 3:
                this.f2745b.setValue(Boolean.FALSE);
                this.f2746c.setValue(null);
                break;
            case 4:
                this.f2745b.setValue(null);
                this.f2746c.setValue("");
                break;
            case 5:
                if (!((Boolean) this.f2745b.getValue()).booleanValue()) {
                    this.f2746c.setValue(null);
                }
                return vf.r.f34459a;
            default:
                if (!x6.d(this.f2745b)) {
                    this.f2746c.setValue(null);
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }
}
