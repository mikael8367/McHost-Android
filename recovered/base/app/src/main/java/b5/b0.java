package b5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Throwable f2021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f2024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2025f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d0 d0Var, cg.c cVar) {
        super(cVar);
        this.f2024e = d0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f2023d = obj;
        this.f2025f |= Integer.MIN_VALUE;
        return this.f2024e.g(null, null, this);
    }
}
