package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x0 f35129a = new x0(1, i.f35174a, null, 0, new w(x0.b.E));

    public static final q1.h0 a(e eVar, x0.f fVar, l0.o oVar) {
        q1.h0 h0Var;
        oVar.W(-837807694);
        if (kotlin.jvm.internal.m.a(eVar, i.f35174a) && fVar.equals(x0.b.E)) {
            h0Var = f35129a;
        } else {
            oVar.W(511388516);
            boolean zG = oVar.g(eVar) | oVar.g(fVar);
            Object objM = oVar.M();
            if (zG || objM == l0.k.f26310a) {
                x0 x0Var = new x0(1, eVar, null, eVar.a(), new w(fVar));
                oVar.i0(x0Var);
                objM = x0Var;
            }
            oVar.s(false);
            h0Var = (q1.h0) objM;
        }
        oVar.s(false);
        return h0Var;
    }
}
