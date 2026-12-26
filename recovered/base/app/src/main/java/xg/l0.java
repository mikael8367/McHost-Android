package xg;

/* JADX INFO: loaded from: classes2.dex */
public final class l0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d6.e f36128c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(d6.e eVar, ag.c cVar) {
        super(cVar);
        this.f36128c = eVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36126a = obj;
        this.f36127b |= Integer.MIN_VALUE;
        return this.f36128c.emit(null, this);
    }
}
