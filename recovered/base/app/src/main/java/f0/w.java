package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f21465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21466b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(q qVar, int i4) {
        super(0);
        this.f21465a = qVar;
        this.f21466b = i4;
    }

    @Override // kg.a
    public final Object invoke() {
        return Integer.valueOf(this.f21465a.f21429f.g(this.f21466b));
    }
}
