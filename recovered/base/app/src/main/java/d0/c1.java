package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c1 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1 f18992b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c1(h1 h1Var, int i4) {
        super(1);
        this.f18991a = i4;
        this.f18992b = h1Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f18991a) {
            case 0:
                this.f18992b.a(((c1.c) obj).f2940a);
                break;
            default:
                n1.q qVar = (n1.q) obj;
                this.f18992b.e(n1.o.f(qVar, false));
                qVar.a();
                break;
        }
        return vf.r.f34459a;
    }
}
