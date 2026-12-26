package androidx.compose.ui.draw;

import d1.m;
import g1.b;
import kg.c;
import q1.j;
import x0.g;
import x0.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final o a(o oVar, c cVar) {
        return oVar.j(new DrawBehindElement(cVar));
    }

    public static final o b(o oVar, c cVar) {
        return oVar.j(new DrawWithCacheElement(cVar));
    }

    public static final o c(o oVar, c cVar) {
        return oVar.j(new DrawWithContentElement(cVar));
    }

    public static o d(o oVar, b bVar, g gVar, j jVar, float f10, m mVar, int i4) {
        if ((i4 & 4) != 0) {
            gVar = x0.b.f35287d;
        }
        g gVar2 = gVar;
        if ((i4 & 16) != 0) {
            f10 = 1.0f;
        }
        return oVar.j(new PainterElement(bVar, gVar2, jVar, f10, mVar));
    }
}
