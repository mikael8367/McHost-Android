package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h2 f24111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w.j f24112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f24113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f24114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24115e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(h2 h2Var, cg.c cVar) {
        super(cVar);
        this.f24114d = h2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f24113c = obj;
        this.f24115e |= Integer.MIN_VALUE;
        return this.f24114d.a(null, this);
    }
}
