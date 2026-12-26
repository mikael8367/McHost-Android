package t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.n f32446b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public q0(kg.c cVar, int i4) {
        super(1);
        this.f32445a = i4;
        switch (i4) {
            case 1:
                this.f32446b = (kotlin.jvm.internal.n) cVar;
                super(1);
                break;
            default:
                this.f32446b = (kotlin.jvm.internal.n) cVar;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [kg.c, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r4v2, types: [kg.c, kotlin.jvm.internal.n] */
    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f32445a) {
            case 0:
                return this.f32446b.invoke(Long.valueOf(((Number) obj).longValue()));
            default:
                v0.g gVar = (v0.g) this.f32446b.invoke((v0.k) obj);
                synchronized (v0.m.f33947b) {
                    v0.m.f33948c = v0.m.f33948c.g(gVar.d());
                }
                return gVar;
        }
    }
}
