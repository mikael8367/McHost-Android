package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p1 extends kotlin.jvm.internal.n implements kg.f {
    public final /* synthetic */ c2 C;
    public final /* synthetic */ kg.c D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1 f19172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0.k1 f19173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g2.u f19174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f19175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f19176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g2.o f19177f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(z1 z1Var, f0.k1 k1Var, g2.u uVar, boolean z2, boolean z8, g2.o oVar, c2 c2Var, kg.c cVar) {
        super(3);
        this.f19172a = z1Var;
        this.f19173b = k1Var;
        this.f19174c = uVar;
        this.f19175d = z2;
        this.f19176e = z8;
        this.f19177f = oVar;
        this.C = c2Var;
        this.D = cVar;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        l0.o oVar = (l0.o) obj2;
        ((Number) obj3).intValue();
        Object objC = t.f.c(2057323757, -492369756, oVar);
        l0.o0 o0Var = l0.k.f26310a;
        if (objC == o0Var) {
            objC = new f0.n1();
            oVar.i0(objC);
        }
        oVar.s(false);
        f0.n1 n1Var = (f0.n1) objC;
        oVar.W(-492369756);
        Object objM = oVar.M();
        if (objM == o0Var) {
            objM = new p0();
            oVar.i0(objM);
        }
        oVar.s(false);
        c2 c2Var = this.C;
        x0.o oVarA = androidx.compose.ui.input.key.a.a(x0.l.f35300a, new androidx.room.h(1, new o1(this.f19172a, this.f19173b, this.f19174c, this.f19175d, this.f19176e, n1Var, this.f19177f, c2Var, (p0) objM, this.D), o1.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, 25));
        oVar.s(false);
        return oVarA;
    }
}
