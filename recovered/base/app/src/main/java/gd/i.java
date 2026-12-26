package gd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f22255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f22256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22257c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, cg.c cVar) {
        super(cVar);
        this.f22256b = jVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f22255a = obj;
        this.f22257c |= Integer.MIN_VALUE;
        return this.f22256b.b(this);
    }
}
