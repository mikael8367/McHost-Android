package gf;

/* JADX INFO: loaded from: classes2.dex */
public final class c2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f22339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d6.e f22341c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(d6.e eVar, ag.c cVar) {
        super(cVar);
        this.f22341c = eVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f22339a = obj;
        this.f22340b |= Integer.MIN_VALUE;
        return this.f22341c.emit(null, this);
    }
}
