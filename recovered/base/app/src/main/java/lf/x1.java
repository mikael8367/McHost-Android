package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x1 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.c f27745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27747d;

    public /* synthetic */ x1(kg.c cVar, String str, l0.t0 t0Var, int i4) {
        this.f27744a = i4;
        this.f27745b = cVar;
        this.f27746c = str;
        this.f27747d = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f27744a) {
            case 0:
                this.f27745b.invoke(this.f27746c);
                this.f27747d.setValue(Boolean.FALSE);
                break;
            default:
                this.f27745b.invoke(this.f27746c);
                this.f27747d.setValue(Boolean.FALSE);
                break;
        }
        return vf.r.f34459a;
    }
}
