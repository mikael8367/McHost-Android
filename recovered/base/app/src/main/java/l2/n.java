package l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f26523b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(o oVar, int i4) {
        super(0);
        this.f26522a = i4;
        this.f26523b = oVar;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f26522a) {
            case 0:
                return Float.valueOf(this.f26523b.a());
            default:
                return this.f26523b;
        }
    }
}
