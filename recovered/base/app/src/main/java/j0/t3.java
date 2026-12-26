package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t3 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f5 f24584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.a f24585c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t3(f5 f5Var, kg.a aVar, int i4) {
        super(1);
        this.f24583a = i4;
        this.f24584b = f5Var;
        this.f24585c = aVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f24583a) {
            case 0:
                if (!this.f24584b.c()) {
                    this.f24585c.invoke();
                }
                break;
            default:
                if (!this.f24584b.c()) {
                    this.f24585c.invoke();
                }
                break;
        }
        return vf.r.f34459a;
    }
}
