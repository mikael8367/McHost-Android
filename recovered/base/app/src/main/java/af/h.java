package af;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f582e;

    public /* synthetic */ h(float f10, float f11, float f12, float f13, int i4) {
        this.f578a = i4;
        this.f579b = f10;
        this.f580c = f11;
        this.f581d = f12;
        this.f582e = f13;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        m2.b offset = (m2.b) obj;
        switch (this.f578a) {
            case 0:
                kotlin.jvm.internal.m.f(offset, "$this$offset");
                break;
            default:
                kotlin.jvm.internal.m.f(offset, "$this$offset");
                break;
        }
        return new m2.i(cf.c1.a(x2.q(this.f579b - this.f580c), x2.q(this.f581d - this.f582e)));
    }
}
