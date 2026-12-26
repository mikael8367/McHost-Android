package wg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f35075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35076c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, cg.c cVar) {
        super(cVar);
        this.f35075b = hVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f35074a = obj;
        this.f35076c |= Integer.MIN_VALUE;
        Object objC = h.C(this.f35075b, this);
        return objC == bg.a.f2840a ? objC : new o(objC);
    }
}
