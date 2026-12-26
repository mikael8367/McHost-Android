package m1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f28085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f28086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f28087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f28088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28089e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, cg.c cVar) {
        super(cVar);
        this.f28088d = gVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f28087c = obj;
        this.f28089e |= Integer.MIN_VALUE;
        return this.f28088d.r(0L, this);
    }
}
