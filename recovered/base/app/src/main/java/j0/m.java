package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b5.k f24340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f24341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f24342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5.k f24343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24344e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(b5.k kVar, ag.c cVar) {
        super(cVar);
        this.f24343d = kVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f24342c = obj;
        this.f24344e |= Integer.MIN_VALUE;
        return this.f24343d.emit(null, this);
    }
}
