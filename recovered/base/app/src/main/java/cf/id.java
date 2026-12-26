package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class id extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f3989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ od f3990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3991c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id(od odVar, cg.c cVar) {
        super(cVar);
        this.f3990b = odVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f3989a = obj;
        this.f3991c |= Integer.MIN_VALUE;
        return od.d(this.f3990b, null, this);
    }
}
