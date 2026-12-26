package g6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f22061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public dh.d f22062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f22063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f22064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22065e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, cg.c cVar) {
        super(cVar);
        this.f22064d = eVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f22063c = obj;
        this.f22065e |= Integer.MIN_VALUE;
        return this.f22064d.a(this);
    }
}
