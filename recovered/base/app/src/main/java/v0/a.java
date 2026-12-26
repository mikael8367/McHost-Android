package v0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.c f33895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.c f33896c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(kg.c cVar, kg.c cVar2, int i4) {
        super(1);
        this.f33894a = i4;
        this.f33895b = cVar;
        this.f33896c = cVar2;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4;
        switch (this.f33894a) {
            case 0:
                k kVar = (k) obj;
                synchronized (m.f33947b) {
                    i4 = m.f33949d;
                    m.f33949d = i4 + 1;
                }
                return new c(i4, kVar, this.f33895b, this.f33896c);
            case 1:
                this.f33895b.invoke(obj);
                this.f33896c.invoke(obj);
                return vf.r.f34459a;
            case 2:
                this.f33895b.invoke(obj);
                this.f33896c.invoke(obj);
                return vf.r.f34459a;
            default:
                this.f33895b.invoke(obj);
                this.f33896c.invoke(obj);
                return vf.r.f34459a;
        }
    }
}
