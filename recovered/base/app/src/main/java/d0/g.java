package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f19056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f19057b;

    static {
        float f10 = 25;
        f19056a = f10;
        f19057b = (f10 * 2.0f) / 2.4142137f;
    }

    public static final void a(long j, x0.o oVar, l0.o oVar2, int i4) {
        oVar2.X(-5185995);
        if ((((oVar2.f(j) ? 4 : 2) | i4 | (oVar2.g(oVar) ? 32 : 16)) & 731) == 146 && oVar2.E()) {
            oVar2.Q();
        } else {
            oVar2.W(-1739374713);
            boolean zF = oVar2.f(j);
            Object objM = oVar2.M();
            if (zF || objM == l0.k.f26310a) {
                objM = new a(j);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            f0.y0.a((f0.p) objM, f0.l.f21383c, t0.f.b(oVar2, -1458480226, new b(oVar)), oVar2, 432);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new c(j, oVar, i4);
        }
    }

    public static final void b(x0.o oVar, l0.o oVar2, int i4) {
        oVar2.X(694251107);
        if ((((oVar2.g(oVar) ? 4 : 2) | i4) & 11) == 2 && oVar2.E()) {
            oVar2.Q();
        } else {
            we.c.c(oVar2, x0.a.b(androidx.compose.foundation.layout.c.m(oVar, f19057b, f19056a), f.f19024b));
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new b(oVar, i4);
        }
    }
}
