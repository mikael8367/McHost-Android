package xg;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f36134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f36135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f36136e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, ag.c cVar) {
        super(cVar);
        this.f36134c = nVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36132a = obj;
        this.f36133b |= Integer.MIN_VALUE;
        return this.f36134c.collect(null, this);
    }
}
