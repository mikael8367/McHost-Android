package androidx.compose.ui.focus;

import b1.k;
import kg.c;
import x0.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final o a(o oVar, k kVar) {
        return oVar.j(new FocusRequesterElement(kVar));
    }

    public static final o b(o oVar, c cVar) {
        return oVar.j(new FocusChangedElement(cVar));
    }
}
