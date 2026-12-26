package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.c f26407b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q0(kg.c cVar, int i4) {
        super(1);
        this.f26406a = i4;
        this.f26407b = cVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4;
        switch (this.f26406a) {
            case 0:
                return this.f26407b.invoke(Long.valueOf(((Number) obj).longValue() / 1000000));
            case 1:
                long j = ((m2.k) obj).f28117a;
                return new m2.k(cf.e1.a(((Number) this.f26407b.invoke(Integer.valueOf((int) (j >> 32)))).intValue(), (int) (j & 4294967295L)));
            case 2:
                long j10 = ((m2.k) obj).f28117a;
                return new m2.k(cf.e1.a(((Number) this.f26407b.invoke(Integer.valueOf((int) (j10 >> 32)))).intValue(), (int) (j10 & 4294967295L)));
            default:
                v0.k kVar = (v0.k) obj;
                synchronized (v0.m.f33947b) {
                    i4 = v0.m.f33949d;
                    v0.m.f33949d = i4 + 1;
                }
                return new v0.f(i4, kVar, this.f26407b);
        }
    }
}
