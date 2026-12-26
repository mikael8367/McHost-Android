package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c1 f17401a;

    static {
        int i4 = n0.f17470a;
        f17401a = new c1(1);
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void b(Object obj, Object obj2) {
        f1 f1Var = (f1) obj;
        q2 q2Var = f1Var.zzc;
        q2 q2Var2 = ((f1) obj2).zzc;
        q2 q2Var3 = q2.f17569f;
        if (!q2Var3.equals(q2Var2)) {
            if (q2Var3.equals(q2Var)) {
                int i4 = q2Var.f17570a + q2Var2.f17570a;
                int[] iArrCopyOf = Arrays.copyOf(q2Var.f17571b, i4);
                System.arraycopy(q2Var2.f17571b, 0, iArrCopyOf, q2Var.f17570a, q2Var2.f17570a);
                Object[] objArrCopyOf = Arrays.copyOf(q2Var.f17572c, i4);
                System.arraycopy(q2Var2.f17572c, 0, objArrCopyOf, q2Var.f17570a, q2Var2.f17570a);
                q2Var = new q2(i4, iArrCopyOf, objArrCopyOf, true);
            } else {
                q2Var.getClass();
                if (!q2Var2.equals(q2Var3)) {
                    if (!q2Var.f17574e) {
                        throw new UnsupportedOperationException();
                    }
                    int i10 = q2Var.f17570a + q2Var2.f17570a;
                    q2Var.e(i10);
                    System.arraycopy(q2Var2.f17571b, 0, q2Var.f17571b, q2Var.f17570a, q2Var2.f17570a);
                    System.arraycopy(q2Var2.f17572c, 0, q2Var.f17572c, q2Var.f17570a, q2Var2.f17570a);
                    q2Var.f17570a = i10;
                }
            }
        }
        f1Var.zzc = q2Var;
    }

    public static Object c(Object obj, int i4, p1 p1Var, i1 i1Var, Object obj2, c1 c1Var) {
        if (i1Var == null) {
            return obj2;
        }
        if (p1Var == null) {
            Iterator it = p1Var.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!i1Var.zza(iIntValue)) {
                    if (obj2 == null) {
                        c1Var.getClass();
                        obj2 = c1.d(obj);
                    }
                    c1Var.getClass();
                    ((q2) obj2).d(i4 << 3, Long.valueOf(iIntValue));
                    it.remove();
                }
            }
            return obj2;
        }
        int size = p1Var.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Integer num = (Integer) p1Var.get(i11);
            int iIntValue2 = num.intValue();
            if (i1Var.zza(iIntValue2)) {
                if (i11 != i10) {
                    p1Var.set(i10, num);
                }
                i10++;
            } else {
                if (obj2 == null) {
                    c1Var.getClass();
                    obj2 = c1.d(obj);
                }
                c1Var.getClass();
                ((q2) obj2).d(i4 << 3, Long.valueOf(iIntValue2));
            }
        }
        if (i10 != size) {
            p1Var.subList(i10, size).clear();
        }
        return obj2;
    }

    public static void d(int i4, List list, m6 m6Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w0 w0Var = (w0) m6Var.f17458b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                w0Var.w(i4, Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
                i10++;
            }
            return;
        }
        w0Var.r(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Double) list.get(i12)).getClass();
            i11 += 8;
        }
        w0Var.F(i11);
        while (i10 < list.size()) {
            w0Var.I(Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
            i10++;
        }
    }

    public static void e(int i4, List list, m6 m6Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w0 w0Var = (w0) m6Var.f17458b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                w0Var.u(i4, Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
                i10++;
            }
            return;
        }
        w0Var.r(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Float) list.get(i12)).getClass();
            i11 += 4;
        }
        w0Var.F(i11);
        while (i10 < list.size()) {
            w0Var.G(Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
            i10++;
        }
    }

    public static void f(int i4, List list, m6 m6Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w0 w0Var = (w0) m6Var.f17458b;
        int i10 = 0;
        if (!(list instanceof v1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    w0Var.v(i4, ((Long) list.get(i10)).longValue());
                    i10++;
                }
                return;
            }
            w0Var.r(i4, 2);
            int iQ = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iQ += w0.q(((Long) list.get(i11)).longValue());
            }
            w0Var.F(iQ);
            while (i10 < list.size()) {
                w0Var.H(((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        v1 v1Var = (v1) list;
        if (!z2) {
            while (i10 < v1Var.f17703c) {
                w0Var.v(i4, v1Var.b(i10));
                i10++;
            }
            return;
        }
        w0Var.r(i4, 2);
        int iQ2 = 0;
        for (int i12 = 0; i12 < v1Var.f17703c; i12++) {
            iQ2 += w0.q(v1Var.b(i12));
        }
        w0Var.F(iQ2);
        while (i10 < v1Var.f17703c) {
            w0Var.H(v1Var.b(i10));
            i10++;
        }
    }

    public static void g(int i4, List list, m6 m6Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w0 w0Var = (w0) m6Var.f17458b;
        int i10 = 0;
        if (!(list instanceof v1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    w0Var.v(i4, ((Long) list.get(i10)).longValue());
                    i10++;
                }
                return;
            }
            w0Var.r(i4, 2);
            int iQ = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iQ += w0.q(((Long) list.get(i11)).longValue());
            }
            w0Var.F(iQ);
            while (i10 < list.size()) {
                w0Var.H(((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        v1 v1Var = (v1) list;
        if (!z2) {
            while (i10 < v1Var.f17703c) {
                w0Var.v(i4, v1Var.b(i10));
                i10++;
            }
            return;
        }
        w0Var.r(i4, 2);
        int iQ2 = 0;
        for (int i12 = 0; i12 < v1Var.f17703c; i12++) {
            iQ2 += w0.q(v1Var.b(i12));
        }
        w0Var.F(iQ2);
        while (i10 < v1Var.f17703c) {
            w0Var.H(v1Var.b(i10));
            i10++;
        }
    }

    public static void h(int i4, List list, m6 m6Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w0 w0Var = (w0) m6Var.f17458b;
        int i10 = 0;
        if (!(list instanceof v1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    long jLongValue = ((Long) list.get(i10)).longValue();
                    w0Var.v(i4, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i10++;
                }
                return;
            }
            w0Var.r(i4, 2);
            int iQ = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                long jLongValue2 = ((Long) list.get(i11)).longValue();
                iQ += w0.q((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            w0Var.F(iQ);
            while (i10 < list.size()) {
                long jLongValue3 = ((Long) list.get(i10)).longValue();
                w0Var.H((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i10++;
            }
            return;
        }
        v1 v1Var = (v1) list;
        if (!z2) {
            while (i10 < v1Var.f17703c) {
                long jB = v1Var.b(i10);
                w0Var.v(i4, (jB >> 63) ^ (jB + jB));
                i10++;
            }
            return;
        }
        w0Var.r(i4, 2);
        int iQ2 = 0;
        for (int i12 = 0; i12 < v1Var.f17703c; i12++) {
            long jB2 = v1Var.b(i12);
            iQ2 += w0.q((jB2 >> 63) ^ (jB2 + jB2));
        }
        w0Var.F(iQ2);
        while (i10 < v1Var.f17703c) {
            long jB3 = v1Var.b(i10);
            w0Var.H((jB3 >> 63) ^ (jB3 + jB3));
            i10++;
        }
    }

    public static void i(int i4, List list, m6 m6Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w0 w0Var = (w0) m6Var.f17458b;
        int i10 = 0;
        if (!(list instanceof v1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    w0Var.w(i4, ((Long) list.get(i10)).longValue());
                    i10++;
                }
                return;
            }
            w0Var.r(i4, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Long) list.get(i12)).getClass();
                i11 += 8;
            }
            w0Var.F(i11);
            while (i10 < list.size()) {
                w0Var.I(((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        v1 v1Var = (v1) list;
        if (!z2) {
            while (i10 < v1Var.f17703c) {
                w0Var.w(i4, v1Var.b(i10));
                i10++;
            }
            return;
        }
        w0Var.r(i4, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < v1Var.f17703c; i14++) {
            v1Var.b(i14);
            i13 += 8;
        }
        w0Var.F(i13);
        while (i10 < v1Var.f17703c) {
            w0Var.I(v1Var.b(i10));
            i10++;
        }
    }

    public static void j(int i4, List list, m6 m6Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w0 w0Var = (w0) m6Var.f17458b;
        int i10 = 0;
        if (!(list instanceof v1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    w0Var.w(i4, ((Long) list.get(i10)).longValue());
                    i10++;
                }
                return;
            }
            w0Var.r(i4, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Long) list.get(i12)).getClass();
                i11 += 8;
            }
            w0Var.F(i11);
            while (i10 < list.size()) {
                w0Var.I(((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        v1 v1Var = (v1) list;
        if (!z2) {
            while (i10 < v1Var.f17703c) {
                w0Var.w(i4, v1Var.b(i10));
                i10++;
            }
            return;
        }
        w0Var.r(i4, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < v1Var.f17703c; i14++) {
            v1Var.b(i14);
            i13 += 8;
        }
        w0Var.F(i13);
        while (i10 < v1Var.f17703c) {
            w0Var.I(v1Var.b(i10));
            i10++;
        }
    }

    public static void k(int i4, List list, m6 m6Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w0 w0Var = (w0) m6Var.f17458b;
        int i10 = 0;
        if (!(list instanceof g1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    w0Var.s(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            w0Var.r(i4, 2);
            int iQ = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iQ += w0.q(((Integer) list.get(i11)).intValue());
            }
            w0Var.F(iQ);
            while (i10 < list.size()) {
                w0Var.E(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        g1 g1Var = (g1) list;
        if (!z2) {
            while (i10 < g1Var.f17213c) {
                w0Var.s(i4, g1Var.d(i10));
                i10++;
            }
            return;
        }
        w0Var.r(i4, 2);
        int iQ2 = 0;
        for (int i12 = 0; i12 < g1Var.f17213c; i12++) {
            iQ2 += w0.q(g1Var.d(i12));
        }
        w0Var.F(iQ2);
        while (i10 < g1Var.f17213c) {
            w0Var.E(g1Var.d(i10));
            i10++;
        }
    }

    public static void l(int i4, List list, m6 m6Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w0 w0Var = (w0) m6Var.f17458b;
        int i10 = 0;
        if (!(list instanceof g1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    w0Var.t(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            w0Var.r(i4, 2);
            int iP = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iP += w0.p(((Integer) list.get(i11)).intValue());
            }
            w0Var.F(iP);
            while (i10 < list.size()) {
                w0Var.F(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        g1 g1Var = (g1) list;
        if (!z2) {
            while (i10 < g1Var.f17213c) {
                w0Var.t(i4, g1Var.d(i10));
                i10++;
            }
            return;
        }
        w0Var.r(i4, 2);
        int iP2 = 0;
        for (int i12 = 0; i12 < g1Var.f17213c; i12++) {
            iP2 += w0.p(g1Var.d(i12));
        }
        w0Var.F(iP2);
        while (i10 < g1Var.f17213c) {
            w0Var.F(g1Var.d(i10));
            i10++;
        }
    }

    public static void m(int i4, List list, m6 m6Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w0 w0Var = (w0) m6Var.f17458b;
        int i10 = 0;
        if (!(list instanceof g1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    int iIntValue = ((Integer) list.get(i10)).intValue();
                    w0Var.t(i4, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i10++;
                }
                return;
            }
            w0Var.r(i4, 2);
            int iP = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                int iIntValue2 = ((Integer) list.get(i11)).intValue();
                iP += w0.p((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            w0Var.F(iP);
            while (i10 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i10)).intValue();
                w0Var.F((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i10++;
            }
            return;
        }
        g1 g1Var = (g1) list;
        if (!z2) {
            while (i10 < g1Var.f17213c) {
                int iD = g1Var.d(i10);
                w0Var.t(i4, (iD >> 31) ^ (iD + iD));
                i10++;
            }
            return;
        }
        w0Var.r(i4, 2);
        int iP2 = 0;
        for (int i12 = 0; i12 < g1Var.f17213c; i12++) {
            int iD2 = g1Var.d(i12);
            iP2 += w0.p((iD2 >> 31) ^ (iD2 + iD2));
        }
        w0Var.F(iP2);
        while (i10 < g1Var.f17213c) {
            int iD3 = g1Var.d(i10);
            w0Var.F((iD3 >> 31) ^ (iD3 + iD3));
            i10++;
        }
    }

    public static void n(int i4, List list, m6 m6Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w0 w0Var = (w0) m6Var.f17458b;
        int i10 = 0;
        if (!(list instanceof g1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    w0Var.u(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            w0Var.r(i4, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Integer) list.get(i12)).getClass();
                i11 += 4;
            }
            w0Var.F(i11);
            while (i10 < list.size()) {
                w0Var.G(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        g1 g1Var = (g1) list;
        if (!z2) {
            while (i10 < g1Var.f17213c) {
                w0Var.u(i4, g1Var.d(i10));
                i10++;
            }
            return;
        }
        w0Var.r(i4, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < g1Var.f17213c; i14++) {
            g1Var.d(i14);
            i13 += 4;
        }
        w0Var.F(i13);
        while (i10 < g1Var.f17213c) {
            w0Var.G(g1Var.d(i10));
            i10++;
        }
    }

    public static void o(int i4, List list, m6 m6Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w0 w0Var = (w0) m6Var.f17458b;
        int i10 = 0;
        if (!(list instanceof g1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    w0Var.u(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            w0Var.r(i4, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Integer) list.get(i12)).getClass();
                i11 += 4;
            }
            w0Var.F(i11);
            while (i10 < list.size()) {
                w0Var.G(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        g1 g1Var = (g1) list;
        if (!z2) {
            while (i10 < g1Var.f17213c) {
                w0Var.u(i4, g1Var.d(i10));
                i10++;
            }
            return;
        }
        w0Var.r(i4, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < g1Var.f17213c; i14++) {
            g1Var.d(i14);
            i13 += 4;
        }
        w0Var.F(i13);
        while (i10 < g1Var.f17213c) {
            w0Var.G(g1Var.d(i10));
            i10++;
        }
    }

    public static void p(int i4, List list, m6 m6Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w0 w0Var = (w0) m6Var.f17458b;
        int i10 = 0;
        if (!(list instanceof g1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    w0Var.s(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            w0Var.r(i4, 2);
            int iQ = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iQ += w0.q(((Integer) list.get(i11)).intValue());
            }
            w0Var.F(iQ);
            while (i10 < list.size()) {
                w0Var.E(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        g1 g1Var = (g1) list;
        if (!z2) {
            while (i10 < g1Var.f17213c) {
                w0Var.s(i4, g1Var.d(i10));
                i10++;
            }
            return;
        }
        w0Var.r(i4, 2);
        int iQ2 = 0;
        for (int i12 = 0; i12 < g1Var.f17213c; i12++) {
            iQ2 += w0.q(g1Var.d(i12));
        }
        w0Var.F(iQ2);
        while (i10 < g1Var.f17213c) {
            w0Var.E(g1Var.d(i10));
            i10++;
        }
    }

    public static void q(int i4, List list, m6 m6Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w0 w0Var = (w0) m6Var.f17458b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                w0Var.x(i4, ((Boolean) list.get(i10)).booleanValue());
                i10++;
            }
            return;
        }
        w0Var.r(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Boolean) list.get(i12)).getClass();
            i11++;
        }
        w0Var.F(i11);
        while (i10 < list.size()) {
            w0Var.D(((Boolean) list.get(i10)).booleanValue() ? (byte) 1 : (byte) 0);
            i10++;
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof v1)) {
            int iQ = 0;
            while (i4 < size) {
                iQ += w0.q(((Long) list.get(i4)).longValue());
                i4++;
            }
            return iQ;
        }
        v1 v1Var = (v1) list;
        int iQ2 = 0;
        while (i4 < size) {
            iQ2 += w0.q(v1Var.b(i4));
            i4++;
        }
        return iQ2;
    }

    public static int s(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof v1)) {
            int iQ = 0;
            while (i4 < size) {
                iQ += w0.q(((Long) list.get(i4)).longValue());
                i4++;
            }
            return iQ;
        }
        v1 v1Var = (v1) list;
        int iQ2 = 0;
        while (i4 < size) {
            iQ2 += w0.q(v1Var.b(i4));
            i4++;
        }
        return iQ2;
    }

    public static int t(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof v1)) {
            int iQ = 0;
            while (i4 < size) {
                long jLongValue = ((Long) list.get(i4)).longValue();
                iQ += w0.q((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i4++;
            }
            return iQ;
        }
        v1 v1Var = (v1) list;
        int iQ2 = 0;
        while (i4 < size) {
            long jB = v1Var.b(i4);
            iQ2 += w0.q((jB >> 63) ^ (jB + jB));
            i4++;
        }
        return iQ2;
    }

    public static int u(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g1)) {
            int iQ = 0;
            while (i4 < size) {
                iQ += w0.q(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return iQ;
        }
        g1 g1Var = (g1) list;
        int iQ2 = 0;
        while (i4 < size) {
            iQ2 += w0.q(g1Var.d(i4));
            i4++;
        }
        return iQ2;
    }

    public static int v(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g1)) {
            int iQ = 0;
            while (i4 < size) {
                iQ += w0.q(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return iQ;
        }
        g1 g1Var = (g1) list;
        int iQ2 = 0;
        while (i4 < size) {
            iQ2 += w0.q(g1Var.d(i4));
            i4++;
        }
        return iQ2;
    }

    public static int w(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g1)) {
            int iP = 0;
            while (i4 < size) {
                iP += w0.p(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return iP;
        }
        g1 g1Var = (g1) list;
        int iP2 = 0;
        while (i4 < size) {
            iP2 += w0.p(g1Var.d(i4));
            i4++;
        }
        return iP2;
    }

    public static int x(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g1)) {
            int iP = 0;
            while (i4 < size) {
                int iIntValue = ((Integer) list.get(i4)).intValue();
                iP += w0.p((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i4++;
            }
            return iP;
        }
        g1 g1Var = (g1) list;
        int iP2 = 0;
        while (i4 < size) {
            int iD = g1Var.d(i4);
            iP2 += w0.p((iD >> 31) ^ (iD + iD));
            i4++;
        }
        return iP2;
    }

    public static int y(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (w0.p(i4 << 3) + 4) * size;
    }

    public static int z(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (w0.p(i4 << 3) + 8) * size;
    }
}
