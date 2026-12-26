package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class la extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f4242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wa f4243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4244d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la(wa waVar, cg.c cVar) {
        super(cVar);
        this.f4243c = waVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4242b = obj;
        this.f4244d |= Integer.MIN_VALUE;
        return this.f4243c.I(null, null, this);
    }
}
