package z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ag.j f36795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f36797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36798d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, cg.c cVar) {
        super(cVar);
        this.f36797c = bVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36796b = obj;
        this.f36798d |= Integer.MIN_VALUE;
        return this.f36797c.f(this);
    }
}
