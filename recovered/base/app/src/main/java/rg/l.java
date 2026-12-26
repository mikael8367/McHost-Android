package rg;

import cf.hj;
import cf.j5;
import cf.th;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import lf.e4;
import qf.t1;
import s.f0;
import wf.t;
import wf.v;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l extends m {
    public static j B(Iterator it) {
        kotlin.jvm.internal.m.f(it, "<this>");
        return new a(new hg.n(it, 2));
    }

    public static h C(j jVar, kg.c predicate) {
        kotlin.jvm.internal.m.f(predicate, "predicate");
        return new h(jVar, true, predicate);
    }

    public static Object D(j jVar) {
        Iterator it = jVar.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static j E(kg.c nextFunction, Object obj) {
        kotlin.jvm.internal.m.f(nextFunction, "nextFunction");
        return obj == null ? f.f31604a : new b(new t1(obj, 1), nextFunction);
    }

    public static String F(j jVar, String str) {
        kotlin.jvm.internal.m.f(jVar, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int i4 = 0;
        for (Object obj : jVar) {
            i4++;
            if (i4 > 1) {
                sb2.append((CharSequence) str);
            }
            j5.d(sb2, obj, null);
        }
        sb2.append((CharSequence) "");
        return sb2.toString();
    }

    public static r G(j jVar, kg.c cVar) {
        kotlin.jvm.internal.m.f(jVar, "<this>");
        return new r(jVar, cVar);
    }

    public static h H(j jVar, kg.c cVar) {
        return new h(new r(jVar, cVar), false, new e4(29));
    }

    public static i I(j jVar, j jVar2) {
        j jVarS = wf.l.s(new j[]{jVar, jVar2});
        e4 e4Var = new e4(27);
        if (!(jVarS instanceof r)) {
            return new i(jVarS, new e4(28), e4Var);
        }
        r rVar = (r) jVarS;
        return new i(rVar.f31631a, rVar.f31632b, e4Var);
    }

    public static j J(j jVar, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(f0.n("Requested element count ", i4, " is less than zero.").toString());
        }
        if (i4 == 0) {
            return f.f31604a;
        }
        return jVar instanceof e ? ((e) jVar).a(i4) : new d(jVar, i4, 1);
    }

    public static List K(j jVar) {
        kotlin.jvm.internal.m.f(jVar, "<this>");
        Iterator it = jVar.iterator();
        if (!it.hasNext()) {
            return t.f35060a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return th.E(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static Set L(j jVar) {
        Iterator it = jVar.iterator();
        if (!it.hasNext()) {
            return v.f35062a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return hj.r(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }
}
