package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l2 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1.b f24306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x0.o f24308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f24309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f24310e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(g1.b bVar, String str, x0.o oVar, long j, int i4) {
        super(2);
        this.f24306a = bVar;
        this.f24307b = str;
        this.f24308c = oVar;
        this.f24309d = j;
        this.f24310e = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        m2.a(this.f24306a, this.f24307b, this.f24308c, this.f24309d, (l0.o) obj, l0.p.X(this.f24310e | 1));
        return vf.r.f34459a;
    }
}
