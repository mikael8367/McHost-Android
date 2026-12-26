package b5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f2109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2110c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(w wVar, cg.c cVar) {
        super(cVar);
        this.f2109b = wVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f2108a = obj;
        this.f2110c |= Integer.MIN_VALUE;
        return this.f2109b.a(this);
    }
}
