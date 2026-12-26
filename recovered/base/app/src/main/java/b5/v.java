package b5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kg.a f2112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f2113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f2115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2116f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, cg.c cVar) {
        super(cVar);
        this.f2115e = wVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f2114d = obj;
        this.f2116f |= Integer.MIN_VALUE;
        return this.f2115e.b(0L, null, this);
    }
}
