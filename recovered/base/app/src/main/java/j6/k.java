package j6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f24855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h6.f f24856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f24857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f24858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f24859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24860f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, cg.c cVar) {
        super(cVar);
        this.f24859e = lVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f24858d = obj;
        this.f24860f |= Integer.MIN_VALUE;
        return this.f24859e.a(this);
    }
}
