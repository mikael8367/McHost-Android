package xg;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f36154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p f36155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f36156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public yg.s f36157f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, ag.c cVar) {
        super(cVar);
        this.f36154c = pVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36152a = obj;
        this.f36153b |= Integer.MIN_VALUE;
        return this.f36154c.collect(null, this);
    }
}
