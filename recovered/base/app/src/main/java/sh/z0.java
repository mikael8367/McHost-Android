package sh;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z0 {
    public static List a(HashSet hashSet) {
        Iterator it = hashSet.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            z0 z0Var = (z0) it.next();
            if (z0Var instanceof x0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((x0) z0Var);
                it.remove();
            }
        }
        return arrayList == null ? Collections.EMPTY_LIST : arrayList;
    }

    public static z0 b(z0 z0Var, z0 z0Var2) {
        u0 u0Var;
        if (z0Var == null || z0Var == (u0Var = u0.f32297a)) {
            return z0Var2;
        }
        if (z0Var2 == null || z0Var2 == u0Var) {
            return z0Var;
        }
        t0 t0Var = new t0(z0Var, z0Var2);
        z0[] z0VarArr = t0Var.f32290a;
        return z0VarArr.length == 1 ? z0VarArr[0] : t0Var;
    }

    public abstract boolean c(ni.k kVar, rh.q qVar);

    public z0 d(ni.k kVar, rh.q qVar) {
        return this;
    }
}
