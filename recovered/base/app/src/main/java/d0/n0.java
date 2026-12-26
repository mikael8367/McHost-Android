package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0.k1 f19141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f19143c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(f0.k1 k1Var, boolean z2, int i4) {
        super(2);
        this.f19141a = k1Var;
        this.f19142b = z2;
        this.f19143c = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iX = l0.p.X(this.f19143c | 1);
        z0.h(this.f19141a, this.f19142b, (l0.o) obj, iX);
        return vf.r.f34459a;
    }
}
