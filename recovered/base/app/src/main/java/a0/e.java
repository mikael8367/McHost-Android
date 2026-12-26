package a0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends cg.c {
    public int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c1.d f7a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f8b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f11e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f12f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, cg.c cVar) {
        super(cVar);
        this.f12f = fVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f11e = obj;
        this.C |= Integer.MIN_VALUE;
        return this.f12f.a(null, this);
    }
}
