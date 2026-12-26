package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d5 extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f24050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m2.b f24051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g5 f24052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.c f24053d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(boolean z2, m2.b bVar, g5 g5Var, kg.c cVar) {
        super(0);
        this.f24050a = z2;
        this.f24051b = bVar;
        this.f24052c = g5Var;
        this.f24053d = cVar;
    }

    @Override // kg.a
    public final Object invoke() {
        return new f5(this.f24050a, this.f24051b, this.f24052c, this.f24053d);
    }
}
