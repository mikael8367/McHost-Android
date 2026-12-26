package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f21254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f21256c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(p pVar, boolean z2, boolean z8) {
        super(1);
        this.f21254a = pVar;
        this.f21255b = z2;
        this.f21256c = z8;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        y1.j jVar = (y1.j) obj;
        long jA = this.f21254a.a();
        jVar.d(l0.f21387c, new k0(this.f21255b ? d0.r0.f19187b : d0.r0.f19188c, jA, this.f21256c ? 1 : 3, d9.a.o(jA)));
        return vf.r.f34459a;
    }
}
