package androidx.compose.foundation;

import d0.s1;
import d1.b0;
import d1.h0;
import d1.m0;
import l0.i2;
import t1.f0;
import u.q0;
import u.s0;
import w.k;
import x0.l;
import x0.o;
import y1.g;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static o a(o oVar, b0 b0Var) {
        return oVar.j(new BackgroundElement(0L, b0Var, h0.f19312a, 1));
    }

    public static final o b(o oVar, long j, m0 m0Var) {
        return oVar.j(new BackgroundElement(j, null, m0Var, 2));
    }

    public static /* synthetic */ o c(o oVar, long j) {
        return b(oVar, j, h0.f19312a);
    }

    public static final o d(o oVar, k kVar, q0 q0Var, boolean z2, String str, g gVar, kg.a aVar) {
        i2 i2Var = s0.f33169a;
        s1 s1Var = new s1(3, q0Var, kVar);
        o hoverableElement = l.f35300a;
        o oVarB = x0.a.b(hoverableElement, s1Var);
        if (z2) {
            hoverableElement = new HoverableElement(kVar);
        }
        return f0.r(oVar, f0.r(oVarB.j(hoverableElement), b.a(b.f1108a, z2, kVar)).j(new ClickableElement(kVar, z2, str, gVar, aVar)));
    }

    public static /* synthetic */ o e(o oVar, k kVar, q0 q0Var, boolean z2, g gVar, kg.a aVar, int i4) {
        if ((i4 & 4) != 0) {
            z2 = true;
        }
        boolean z8 = z2;
        if ((i4 & 16) != 0) {
            gVar = null;
        }
        return d(oVar, kVar, q0Var, z8, null, gVar, aVar);
    }

    public static o f(o oVar, boolean z2, String str, g gVar, kg.a aVar, int i4) {
        if ((i4 & 1) != 0) {
            z2 = true;
        }
        if ((i4 & 2) != 0) {
            str = null;
        }
        if ((i4 & 4) != 0) {
            gVar = null;
        }
        return x0.a.b(oVar, new u.o(z2, str, gVar, aVar));
    }
}
