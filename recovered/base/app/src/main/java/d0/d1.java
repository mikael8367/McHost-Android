package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d1 extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1 f19009b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d1(h1 h1Var, int i4) {
        super(0);
        this.f19008a = i4;
        this.f19009b = h1Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f19008a) {
            case 0:
                this.f19009b.b();
                break;
            default:
                this.f19009b.onCancel();
                break;
        }
        return vf.r.f34459a;
    }
}
