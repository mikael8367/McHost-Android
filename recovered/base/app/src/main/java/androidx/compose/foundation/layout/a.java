package androidx.compose.foundation.layout;

import m2.l;
import x.t0;
import x.u0;
import x0.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static u0 a(int i4, float f10) {
        if ((i4 & 1) != 0) {
            f10 = 0;
        }
        float f11 = 0;
        return new u0(f10, f11, f10, f11);
    }

    public static u0 b(float f10) {
        return new u0(0, 0, 0, f10);
    }

    public static o c(o oVar, float f10) {
        return oVar.j(new AspectRatioElement(f10));
    }

    public static final float d(t0 t0Var, l lVar) {
        return lVar == l.f28118a ? t0Var.c(lVar) : t0Var.b(lVar);
    }

    public static final float e(t0 t0Var, l lVar) {
        return lVar == l.f28118a ? t0Var.b(lVar) : t0Var.c(lVar);
    }

    public static final o f(o oVar) {
        return oVar.j(new IntrinsicHeightElement());
    }

    public static final o g(o oVar, kg.c cVar) {
        return oVar.j(new OffsetPxElement(cVar));
    }

    public static final o h(o oVar, float f10, float f11) {
        return oVar.j(new OffsetElement(f10, f11));
    }

    public static final o i(o oVar, t0 t0Var) {
        return oVar.j(new PaddingValuesElement(t0Var));
    }

    public static final o j(o oVar, float f10) {
        return oVar.j(new PaddingElement(f10, f10, f10, f10));
    }

    public static final o k(o oVar, float f10, float f11) {
        return oVar.j(new PaddingElement(f10, f11, f10, f11));
    }

    public static o l(o oVar, float f10, float f11, int i4) {
        if ((i4 & 1) != 0) {
            f10 = 0;
        }
        if ((i4 & 2) != 0) {
            f11 = 0;
        }
        return k(oVar, f10, f11);
    }

    public static final o m(o oVar, float f10, float f11, float f12, float f13) {
        return oVar.j(new PaddingElement(f10, f11, f12, f13));
    }

    public static o n(o oVar, float f10, float f11, float f12, float f13, int i4) {
        if ((i4 & 1) != 0) {
            f10 = 0;
        }
        if ((i4 & 2) != 0) {
            f11 = 0;
        }
        if ((i4 & 4) != 0) {
            f12 = 0;
        }
        if ((i4 & 8) != 0) {
            f13 = 0;
        }
        return m(oVar, f10, f11, f12, f13);
    }

    public static final o o(o oVar) {
        return oVar.j(new IntrinsicWidthElement());
    }
}
