package f0;

import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.t1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g1 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21315a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f21316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0.a f21317c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(x0.o oVar, t0.a aVar) {
        super(2);
        this.f21316b = oVar;
        this.f21317c = aVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f21315a) {
            case 0:
                ((Number) obj2).intValue();
                int iX = l0.p.X(49);
                y0.f(this.f21316b, this.f21317c, (l0.o) obj, iX);
                break;
            default:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    String strZ = t1.z(R.string.m3c_dialog, oVar);
                    x0.o oVarN = androidx.compose.foundation.layout.c.n(this.f21316b, j0.f.f24093a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, j0.f.f24094b, 10);
                    oVar.W(-874813489);
                    boolean zG = oVar.g(strZ);
                    Object objM = oVar.M();
                    if (zG || objM == l0.k.f26310a) {
                        objM = new f6.w(strZ, 1);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    x0.o oVarJ = oVarN.j(y1.l.a(x0.l.f35300a, false, (kg.c) objM));
                    oVar.W(733328855);
                    q1.h0 h0VarC = x.n.c(x0.b.f35284a, true, oVar);
                    oVar.W(-1323940314);
                    int i4 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarJ);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarC, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar, i4, hVar);
                    }
                    l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                    this.f21317c.invoke(oVar, 0);
                    oVar.s(false);
                    oVar.s(true);
                    oVar.s(false);
                    oVar.s(false);
                }
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(x0.o oVar, t0.a aVar, int i4) {
        super(2);
        this.f21316b = oVar;
        this.f21317c = aVar;
    }
}
