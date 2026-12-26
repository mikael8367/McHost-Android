package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class sa extends cg.c {
    public int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kg.c f4836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public wa f4837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wa f4840f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa(wa waVar, cg.c cVar) {
        super(cVar);
        this.f4840f = waVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4839e = obj;
        this.C |= Integer.MIN_VALUE;
        return this.f4840f.P(null, false, null, this);
    }
}
