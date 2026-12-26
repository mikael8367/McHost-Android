package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x0 f35248a = new x0(2, null, i.f35176c, 0, new v(x0.b.H));

    public static final q1.h0 a(g gVar, x0.e eVar, l0.o oVar) {
        q1.h0 h0Var;
        oVar.W(1089876336);
        if (kotlin.jvm.internal.m.a(gVar, i.f35176c) && eVar.equals(x0.b.H)) {
            h0Var = f35248a;
        } else {
            oVar.W(511388516);
            boolean zG = oVar.g(gVar) | oVar.g(eVar);
            Object objM = oVar.M();
            if (zG || objM == l0.k.f26310a) {
                x0 x0Var = new x0(2, null, gVar, gVar.a(), new v(eVar));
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
