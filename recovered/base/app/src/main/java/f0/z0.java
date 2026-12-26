package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f21502b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z0(int i4, kg.a aVar) {
        super(1);
        this.f21501a = i4;
        this.f21502b = aVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f21501a) {
            case 0:
                return new c1.c(((c1.c) this.f21502b.invoke()).f2940a);
            case 1:
                return new c1.c(((c1.c) this.f21502b.invoke()).f2940a);
            case 2:
                this.f21502b.invoke();
                return vf.r.f34459a;
            case 3:
                long j = ((c1.c) obj).f2940a;
                this.f21502b.invoke();
                return vf.r.f34459a;
            default:
                y.k kVar = (y.k) this.f21502b.invoke();
                int iC = kVar.c();
                int i4 = 0;
                while (i4 < iC) {
                    if (kVar.d(i4).equals(obj)) {
                        return Integer.valueOf(i4);
                    }
                    i4++;
                }
                i4 = -1;
                return Integer.valueOf(i4);
        }
    }
}
