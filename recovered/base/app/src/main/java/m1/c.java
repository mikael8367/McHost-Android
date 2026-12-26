package m1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f28073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f28074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28075c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, cg.c cVar) {
        super(cVar);
        this.f28074b = dVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f28073a = obj;
        this.f28075c |= Integer.MIN_VALUE;
        return this.f28074b.b(0L, this);
    }
}
