package i0;

import d1.u;
import l0.t0;
import t.b1;
import t.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b1 f23581a = new b1(15, v.f32464d, 2);

    public static final d a(boolean z2, float f10, l0.o oVar, int i4, int i10) throws Throwable {
        oVar.W(1635163520);
        if ((i10 & 1) != 0) {
            z2 = true;
        }
        if ((i10 & 2) != 0) {
            f10 = Float.NaN;
        }
        t0 t0VarR = l0.p.R(new u(u.f19349g), oVar);
        Boolean boolValueOf = Boolean.valueOf(z2);
        m2.e eVar = new m2.e(f10);
        oVar.W(511388516);
        boolean zG = oVar.g(boolValueOf) | oVar.g(eVar);
        Object objM = oVar.M();
        if (zG || objM == l0.k.f26310a) {
            objM = new d(z2, f10, t0VarR);
            oVar.i0(objM);
        }
        oVar.s(false);
        d dVar = (d) objM;
        oVar.s(false);
        return dVar;
    }
}
