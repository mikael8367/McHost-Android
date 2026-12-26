package z;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f36817a = new e0(2);

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        f0 f0Var = (f0) obj2;
        u0.c cVar = (u0.c) f0Var.f36822b.getValue();
        if (cVar != null) {
            Iterator it = f0Var.f36823c.iterator();
            while (it.hasNext()) {
                cVar.d(it.next());
            }
        }
        Map mapD = f0Var.f36821a.d();
        if (mapD.isEmpty()) {
            return null;
        }
        return mapD;
    }
}
