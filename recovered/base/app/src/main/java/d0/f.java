package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.n implements kg.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f19024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f19025c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19026a;

    static {
        int i4 = 3;
        f19024b = new f(i4, 0);
        f19025c = new f(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i4, int i10) {
        super(i4);
        this.f19026a = i10;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        switch (this.f19026a) {
            case 0:
                x0.o oVar = (x0.o) obj;
                l0.o oVar2 = (l0.o) obj2;
                ((Number) obj3).intValue();
                oVar2.W(-2126899193);
                long j = ((f0.o1) oVar2.l(f0.p1.f21422a)).f21415a;
                oVar2.W(-1739374137);
                boolean zF = oVar2.f(j);
                Object objM = oVar2.M();
                if (zF || objM == l0.k.f26310a) {
                    objM = new e(0, j);
                    oVar2.i0(objM);
                }
                oVar2.s(false);
                x0.o oVarJ = oVar.j(androidx.compose.ui.draw.a.b(x0.l.f35300a, (kg.c) objM));
                oVar2.s(false);
                return oVarJ;
            default:
                kg.e eVar = (kg.e) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= oVar3.i(eVar) ? 4 : 2;
                }
                if ((iIntValue & 91) == 18 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    eVar.invoke(oVar3, Integer.valueOf(iIntValue & 14));
                }
                return vf.r.f34459a;
        }
    }
}
