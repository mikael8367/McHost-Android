package k6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f25462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f25463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f25464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f25465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25466e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, cg.c cVar) {
        super(cVar);
        this.f25465d = hVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f25464c = obj;
        this.f25466e |= Integer.MIN_VALUE;
        return this.f25465d.b(null, this);
    }
}
