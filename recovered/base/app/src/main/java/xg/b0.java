package xg;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c0 f36050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f36053d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, ag.c cVar) {
        super(cVar);
        this.f36053d = c0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36051b = obj;
        this.f36052c |= Integer.MIN_VALUE;
        return this.f36053d.emit(null, this);
    }
}
