package t;

import cf.pj;
import kb.a2;
import l0.h2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k0 f32356a = c.o(7, null);

    static {
        Object obj = h1.f32387a;
        int i4 = c1.f.f2956d;
        a2.a(0.5f, 0.5f);
        int i10 = c1.c.f2939e;
        d9.a.a(0.5f, 0.5f);
        int i11 = m2.i.f28111c;
        cf.c1.a(1, 1);
    }

    public static final h2 a(float f10, b1 b1Var, String str, l0.o oVar, int i4, int i10) {
        oVar.W(668842840);
        Float fValueOf = Float.valueOf(0.01f);
        if ((i10 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        oVar.W(841393662);
        h hVar = b1Var;
        if (b1Var == f32356a) {
            oVar.W(1157296644);
            boolean zG = oVar.g(fValueOf);
            Object objM = oVar.M();
            if (zG || objM == l0.k.f26310a) {
                objM = c.o(3, fValueOf);
                oVar.i0(objM);
            }
            oVar.s(false);
            hVar = (h) objM;
        }
        oVar.s(false);
        h2 h2VarB = b(Float.valueOf(f10), d1.f32361a, hVar, fValueOf, str2, oVar, (i4 << 3) & 57344, 0);
        oVar.s(false);
        return h2VarB;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    public static final h2 b(Object obj, c1 c1Var, h hVar, Float f10, String str, l0.o oVar, int i4, int i10) throws Throwable {
        h k0Var;
        oVar.W(-1994373980);
        Float f11 = (i10 & 8) != 0 ? null : f10;
        oVar.W(-492369756);
        Object objM = oVar.M();
        l0.o0 o0Var = l0.k.f26310a;
        if (objM == o0Var) {
            objM = l0.p.M(null, l0.o0.f26392e);
            oVar.i0(objM);
        }
        oVar.s(false);
        l0.t0 t0Var = (l0.t0) objM;
        oVar.W(-492369756);
        Object objM2 = oVar.M();
        if (objM2 == o0Var) {
            objM2 = new b(obj, c1Var, f11);
            oVar.i0(objM2);
        }
        oVar.s(false);
        b bVar = (b) objM2;
        l0.t0 t0VarR = l0.p.R(null, oVar);
        if (f11 == null || !(hVar instanceof k0)) {
            k0Var = hVar;
        } else {
            k0 k0Var2 = (k0) hVar;
            if (kotlin.jvm.internal.m.a(k0Var2.f32408c, f11)) {
                k0Var = hVar;
            } else {
                k0Var = new k0(k0Var2.f32406a, k0Var2.f32407b, f11);
            }
        }
        l0.t0 t0VarR2 = l0.p.R(k0Var, oVar);
        oVar.W(-492369756);
        Object objM3 = oVar.M();
        if (objM3 == o0Var) {
            objM3 = pj.c(-1, 6, null);
            oVar.i0(objM3);
        }
        oVar.s(false);
        wg.l lVar = (wg.l) objM3;
        l0.p.j(new a0.g(20, lVar, obj), oVar);
        l0.p.h(lVar, new af.f1(lVar, bVar, t0VarR2, t0VarR, (ag.c) null), oVar);
        h2 h2Var = (h2) t0Var.getValue();
        if (h2Var == null) {
            h2Var = bVar.f32329c;
        }
        oVar.s(false);
        return h2Var;
    }
}
