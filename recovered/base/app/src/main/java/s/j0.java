package s;

import l0.h2;
import t.c1;
import t.d1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {
    public static final h2 a(long j, t.w wVar, String str, l0.o oVar, int i4, int i10) {
        oVar.W(-451899108);
        if ((i10 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        e1.c cVarG = d1.u.g(j);
        oVar.W(1157296644);
        boolean zG = oVar.g(cVarG);
        Object objM = oVar.M();
        if (zG || objM == l0.k.f26310a) {
            e1.c cVarG2 = d1.u.g(j);
            c cVar = c.f31691d;
            b0.d dVar = new b0.d(cVarG2, 21);
            c1 c1Var = d1.f32361a;
            c1 c1Var2 = new c1(cVar, dVar);
            oVar.i0(c1Var2);
            objM = c1Var2;
        }
        oVar.s(false);
        h2 h2VarB = t.d.b(new d1.u(j), (c1) objM, wVar, null, str2, oVar, 576 | ((i4 << 6) & 57344), 8);
        oVar.s(false);
        return h2VarB;
    }
}
