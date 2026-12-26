package d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f18948b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(a0 a0Var, int i4) {
        super(0);
        this.f18947a = i4;
        this.f18948b = a0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f18947a) {
            case 0:
                this.f18948b.c();
                break;
            case 1:
                this.f18948b.b();
                break;
            default:
                this.f18948b.c();
                break;
        }
        return vf.r.f34459a;
    }
}
