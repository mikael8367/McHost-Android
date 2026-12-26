package df;

/* JADX INFO: loaded from: classes2.dex */
public final class a3 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f19746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d6.e f19748c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(d6.e eVar, ag.c cVar) {
        super(cVar);
        this.f19748c = eVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f19746a = obj;
        this.f19747b |= Integer.MIN_VALUE;
        return this.f19748c.emit(null, this);
    }
}
