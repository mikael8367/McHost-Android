package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c6 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kg.e f24002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0.a f24003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f24004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f24005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f24006e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(kg.e eVar, t0.a aVar, kg.e eVar2, long j, long j10) {
        super(2);
        this.f24002a = eVar;
        this.f24003b = aVar;
        this.f24004c = eVar2;
        this.f24005d = j;
        this.f24006e = j10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        l0.o oVar = (l0.o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            l0.i2 i2Var = d7.f24060a;
            a2.b0 b0VarA = d7.a((c7) oVar.l(i2Var), k0.y.f25410e);
            a2.b0 b0VarA2 = d7.a((c7) oVar.l(i2Var), k0.d0.f25265d);
            l0.p.a(a7.f23934a.a(b0VarA), t0.f.b(oVar, 835891690, new b6(this.f24002a, this.f24003b, this.f24004c, b0VarA2, this.f24005d, this.f24006e)), oVar, 48);
        }
        return vf.r.f34459a;
    }
}
