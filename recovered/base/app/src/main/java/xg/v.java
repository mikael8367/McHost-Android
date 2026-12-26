package xg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b5.k f36189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f36190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f36191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5.k f36192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36193e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(b5.k kVar, ag.c cVar) {
        super(cVar);
        this.f36192d = kVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36191c = obj;
        this.f36193e |= Integer.MIN_VALUE;
        return this.f36192d.emit(null, this);
    }
}
