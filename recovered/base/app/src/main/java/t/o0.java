package t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f32430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f32431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f32432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f32433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.c f32434e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(kotlin.jvm.internal.c0 c0Var, float f10, e eVar, i iVar, kg.c cVar) {
        super(1);
        this.f32430a = c0Var;
        this.f32431b = f10;
        this.f32432c = eVar;
        this.f32433d = iVar;
        this.f32434e = cVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = this.f32430a.f26126a;
        kotlin.jvm.internal.m.c(obj2);
        c.k((g) obj2, jLongValue, this.f32431b, this.f32432c, this.f32433d, this.f32434e);
        return vf.r.f34459a;
    }
}
