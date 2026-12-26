package d6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f19413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f19415c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, ag.c cVar) {
        super(cVar);
        this.f19415c = eVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f19413a = obj;
        this.f19414b |= Integer.MIN_VALUE;
        return this.f19415c.emit(null, this);
    }
}
