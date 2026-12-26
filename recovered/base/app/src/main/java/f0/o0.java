package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.x f21414b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0(kotlin.jvm.internal.x xVar, int i4) {
        super(1);
        this.f21413a = i4;
        this.f21414b = xVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f21413a) {
            case 0:
                if (((q) obj).f21429f.f155a.f146a.f79a.length() > 0) {
                    this.f21414b.f26132a = false;
                }
                return vf.r.f34459a;
            default:
                if (!((n1.k) obj).J) {
                    return s1.j1.f31850a;
                }
                this.f21414b.f26132a = false;
                return s1.j1.f31852c;
        }
    }
}
