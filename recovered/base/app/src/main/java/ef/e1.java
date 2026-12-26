package ef;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e1 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.c f20945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f20946c;

    public /* synthetic */ e1(kg.c cVar, l0.t0 t0Var, int i4) {
        this.f20944a = i4;
        this.f20945b = cVar;
        this.f20946c = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f20944a) {
            case 0:
                this.f20945b.invoke((String) this.f20946c.getValue());
                break;
            default:
                Boolean bool = (Boolean) this.f20946c.getValue();
                bool.booleanValue();
                this.f20945b.invoke(bool);
                break;
        }
        return vf.r.f34459a;
    }
}
