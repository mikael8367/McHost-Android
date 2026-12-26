package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w5 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.w0 f27702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.w0 f27703c;

    public /* synthetic */ w5(l0.w0 w0Var, l0.w0 w0Var2, int i4) {
        this.f27701a = i4;
        this.f27702b = w0Var;
        this.f27703c = w0Var2;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f27701a;
        float fFloatValue = ((Float) obj).floatValue();
        switch (i4) {
            case 0:
                this.f27702b.i(fFloatValue);
                l0.w0 w0Var = this.f27703c;
                float fH = w0Var.h();
                if (fH <= fFloatValue) {
                    fFloatValue = fH;
                }
                w0Var.i(fFloatValue);
                break;
            default:
                float fH2 = this.f27702b.h();
                if (fFloatValue > fH2) {
                    fFloatValue = fH2;
                }
                this.f27703c.i(fFloatValue);
                break;
        }
        return vf.r.f34459a;
    }
}
