package u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.n implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f33142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f33143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y1.g f33144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.a f33145d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(boolean z2, String str, y1.g gVar, kg.a aVar) {
        super(3);
        this.f33142a = z2;
        this.f33143b = str;
        this.f33144c = gVar;
        this.f33145d = aVar;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        l0.o oVar = (l0.o) obj2;
        ((Number) obj3).intValue();
        oVar.W(-756081143);
        q0 q0Var = (q0) oVar.l(s0.f33169a);
        oVar.W(-492369756);
        Object objM = oVar.M();
        if (objM == l0.k.f26310a) {
            objM = s.f0.v(oVar);
        }
        oVar.s(false);
        y1.g gVar = this.f33144c;
        kg.a aVar = this.f33145d;
        x0.o oVarD = androidx.compose.foundation.a.d(x0.l.f35300a, (w.k) objM, q0Var, this.f33142a, this.f33143b, gVar, aVar);
        oVar.s(false);
        return oVarD;
    }
}
