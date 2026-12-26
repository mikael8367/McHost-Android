package androidx.compose.ui.layout;

import kg.c;
import kg.f;
import q1.g0;
import q1.s;
import x0.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final Object a(g0 g0Var) {
        Object objF = g0Var.F();
        s sVar = objF instanceof s ? (s) objF : null;
        if (sVar != null) {
            return sVar.J;
        }
        return null;
    }

    public static final o b(o oVar, f fVar) {
        return oVar.j(new LayoutElement(fVar));
    }

    public static final o c(o oVar, Object obj) {
        return oVar.j(new LayoutIdElement(obj));
    }

    public static final o d(o oVar, c cVar) {
        return oVar.j(new OnGloballyPositionedElement(cVar));
    }
}
