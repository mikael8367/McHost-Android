package t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x0 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f32474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f32475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f32476d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x0(y0 y0Var, Object obj, int i4, int i10) {
        super(2);
        this.f32473a = i10;
        this.f32474b = y0Var;
        this.f32475c = obj;
        this.f32476d = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        int i4 = this.f32473a;
        l0.o oVar = (l0.o) obj;
        ((Number) obj2).intValue();
        switch (i4) {
            case 0:
                this.f32474b.a(this.f32475c, oVar, l0.p.X(this.f32476d | 1));
                break;
            default:
                this.f32474b.h(this.f32475c, oVar, l0.p.X(this.f32476d | 1));
                break;
        }
        return vf.r.f34459a;
    }
}
