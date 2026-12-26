package ve;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends cg.c {
    public final /* synthetic */ f C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f34313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f34314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f34315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f34316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f34317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f34318f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, cg.c cVar) {
        super(cVar);
        this.C = fVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34318f = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.d(null, null, null, null, this);
    }
}
