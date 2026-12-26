package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a2 f17972a;

    static {
        int i4 = q1.f18081a;
        f17972a = new a2(6);
    }

    public static void a(int i4, List list, p2 p2Var, boolean z2) throws androidx.datastore.preferences.protobuf.l {
        if (list == null || list.isEmpty()) {
            return;
        }
        u1 u1Var = (u1) p2Var.f18072a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                u1Var.v(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        u1Var.A(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            i11 += 8;
        }
        u1Var.C(i11);
        while (i10 < list.size()) {
            u1Var.w(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void b(int i4, List list, p2 p2Var, boolean z2) throws androidx.datastore.preferences.protobuf.l {
        if (list == null || list.isEmpty()) {
            return;
        }
        u1 u1Var = (u1) p2Var.f18072a;
        int i10 = 0;
        if (!(list instanceof d2)) {
            if (!z2) {
                while (i10 < list.size()) {
                    int iIntValue = ((Integer) list.get(i10)).intValue();
                    u1Var.B(i4, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i10++;
                }
                return;
            }
            u1Var.A(i4, 2);
            int iF = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                int iIntValue2 = ((Integer) list.get(i11)).intValue();
                iF += u1.F((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            u1Var.C(iF);
            while (i10 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i10)).intValue();
                u1Var.C((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i10++;
            }
            return;
        }
        d2 d2Var = (d2) list;
        if (!z2) {
            while (i10 < d2Var.f17971c) {
                int iB = d2Var.b(i10);
                u1Var.B(i4, (iB >> 31) ^ (iB + iB));
                i10++;
            }
            return;
        }
        u1Var.A(i4, 2);
        int iF2 = 0;
        for (int i12 = 0; i12 < d2Var.f17971c; i12++) {
            int iB2 = d2Var.b(i12);
            iF2 += u1.F((iB2 >> 31) ^ (iB2 + iB2));
        }
        u1Var.C(iF2);
        while (i10 < d2Var.f17971c) {
            int iB3 = d2Var.b(i10);
            u1Var.C((iB3 >> 31) ^ (iB3 + iB3));
            i10++;
        }
    }

    public static void c(int i4, List list, p2 p2Var, boolean z2) throws androidx.datastore.preferences.protobuf.l {
        if (list == null || list.isEmpty()) {
            return;
        }
        u1 u1Var = (u1) p2Var.f18072a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                u1Var.D(i4, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
            return;
        }
        u1Var.A(i4, 2);
        int iG = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            long jLongValue2 = ((Long) list.get(i11)).longValue();
            iG += u1.G((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        u1Var.C(iG);
        while (i10 < list.size()) {
            long jLongValue3 = ((Long) list.get(i10)).longValue();
            u1Var.E((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i10++;
        }
    }

    public static void d(int i4, List list, p2 p2Var, boolean z2) throws androidx.datastore.preferences.protobuf.l {
        if (list == null || list.isEmpty()) {
            return;
        }
        u1 u1Var = (u1) p2Var.f18072a;
        int i10 = 0;
        if (!(list instanceof d2)) {
            if (!z2) {
                while (i10 < list.size()) {
                    u1Var.B(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            u1Var.A(i4, 2);
            int iF = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iF += u1.F(((Integer) list.get(i11)).intValue());
            }
            u1Var.C(iF);
            while (i10 < list.size()) {
                u1Var.C(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        d2 d2Var = (d2) list;
        if (!z2) {
            while (i10 < d2Var.f17971c) {
                u1Var.B(i4, d2Var.b(i10));
                i10++;
            }
            return;
        }
        u1Var.A(i4, 2);
        int iF2 = 0;
        for (int i12 = 0; i12 < d2Var.f17971c; i12++) {
            iF2 += u1.F(d2Var.b(i12));
        }
        u1Var.C(iF2);
        while (i10 < d2Var.f17971c) {
            u1Var.C(d2Var.b(i10));
            i10++;
        }
    }

    public static void e(int i4, List list, p2 p2Var, boolean z2) throws androidx.datastore.preferences.protobuf.l {
        if (list == null || list.isEmpty()) {
            return;
        }
        u1 u1Var = (u1) p2Var.f18072a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                u1Var.D(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        u1Var.A(i4, 2);
        int iG = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iG += u1.G(((Long) list.get(i11)).longValue());
        }
        u1Var.C(iG);
        while (i10 < list.size()) {
            u1Var.E(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static boolean f(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int g(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof d2)) {
            int iG = 0;
            while (i4 < size) {
                iG += u1.G(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return iG;
        }
        d2 d2Var = (d2) list;
        int iG2 = 0;
        while (i4 < size) {
            iG2 += u1.G(d2Var.b(i4));
            i4++;
        }
        return iG2;
    }

    public static int h(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (u1.F(i4 << 3) + 4) * size;
    }

    public static int i(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (u1.F(i4 << 3) + 8) * size;
    }

    public static int j(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof d2)) {
            int iG = 0;
            while (i4 < size) {
                iG += u1.G(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return iG;
        }
        d2 d2Var = (d2) list;
        int iG2 = 0;
        while (i4 < size) {
            iG2 += u1.G(d2Var.b(i4));
            i4++;
        }
        return iG2;
    }

    public static int k(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iG = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iG += u1.G(((Long) list.get(i4)).longValue());
        }
        return iG;
    }

    public static int l(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof d2)) {
            int iF = 0;
            while (i4 < size) {
                int iIntValue = ((Integer) list.get(i4)).intValue();
                iF += u1.F((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i4++;
            }
            return iF;
        }
        d2 d2Var = (d2) list;
        int iF2 = 0;
        while (i4 < size) {
            int iB = d2Var.b(i4);
            iF2 += u1.F((iB >> 31) ^ (iB + iB));
            i4++;
        }
        return iF2;
    }

    public static int m(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iG = 0;
        for (int i4 = 0; i4 < size; i4++) {
            long jLongValue = ((Long) list.get(i4)).longValue();
            iG += u1.G((jLongValue >> 63) ^ (jLongValue + jLongValue));
        }
        return iG;
    }

    public static int n(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof d2)) {
            int iF = 0;
            while (i4 < size) {
                iF += u1.F(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return iF;
        }
        d2 d2Var = (d2) list;
        int iF2 = 0;
        while (i4 < size) {
            iF2 += u1.F(d2Var.b(i4));
            i4++;
        }
        return iF2;
    }

    public static int o(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iG = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iG += u1.G(((Long) list.get(i4)).longValue());
        }
        return iG;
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
    public static void p(Object obj, Object obj2) {
        c2 c2Var = (c2) obj;
        k3 k3Var = c2Var.zzc;
        k3 k3Var2 = ((c2) obj2).zzc;
        k3 k3Var3 = k3.f18020f;
        if (!k3Var3.equals(k3Var2)) {
            if (k3Var3.equals(k3Var)) {
                int i4 = k3Var.f18021a + k3Var2.f18021a;
                int[] iArrCopyOf = Arrays.copyOf(k3Var.f18022b, i4);
                System.arraycopy(k3Var2.f18022b, 0, iArrCopyOf, k3Var.f18021a, k3Var2.f18021a);
                Object[] objArrCopyOf = Arrays.copyOf(k3Var.f18023c, i4);
                System.arraycopy(k3Var2.f18023c, 0, objArrCopyOf, k3Var.f18021a, k3Var2.f18021a);
                k3Var = new k3(i4, iArrCopyOf, objArrCopyOf, true);
            } else {
                k3Var.getClass();
                if (!k3Var2.equals(k3Var3)) {
                    if (!k3Var.f18025e) {
                        throw new UnsupportedOperationException();
                    }
                    int i10 = k3Var.f18021a + k3Var2.f18021a;
                    k3Var.e(i10);
                    System.arraycopy(k3Var2.f18022b, 0, k3Var.f18022b, k3Var.f18021a, k3Var2.f18021a);
                    System.arraycopy(k3Var2.f18023c, 0, k3Var.f18023c, k3Var.f18021a, k3Var2.f18021a);
                    k3Var.f18021a = i10;
                }
            }
        }
        c2Var.zzc = k3Var;
    }

    public static void q(int i4, List list, p2 p2Var, boolean z2) throws androidx.datastore.preferences.protobuf.l {
        if (list == null || list.isEmpty()) {
            return;
        }
        u1 u1Var = (u1) p2Var.f18072a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                boolean zBooleanValue = ((Boolean) list.get(i10)).booleanValue();
                u1Var.C(i4 << 3);
                u1Var.r(zBooleanValue ? (byte) 1 : (byte) 0);
                i10++;
            }
            return;
        }
        u1Var.A(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Boolean) list.get(i12)).getClass();
            i11++;
        }
        u1Var.C(i11);
        while (i10 < list.size()) {
            u1Var.r(((Boolean) list.get(i10)).booleanValue() ? (byte) 1 : (byte) 0);
            i10++;
        }
    }

    public static void r(int i4, List list, p2 p2Var, boolean z2) throws androidx.datastore.preferences.protobuf.l {
        if (list == null || list.isEmpty()) {
            return;
        }
        u1 u1Var = (u1) p2Var.f18072a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                u1Var.v(i4, Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
                i10++;
            }
            return;
        }
        u1Var.A(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Double) list.get(i12)).getClass();
            i11 += 8;
        }
        u1Var.C(i11);
        while (i10 < list.size()) {
            u1Var.w(Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
            i10++;
        }
    }

    public static void s(int i4, List list, p2 p2Var, boolean z2) throws androidx.datastore.preferences.protobuf.l {
        if (list == null || list.isEmpty()) {
            return;
        }
        u1 u1Var = (u1) p2Var.f18072a;
        int i10 = 0;
        if (!(list instanceof d2)) {
            if (!z2) {
                while (i10 < list.size()) {
                    u1Var.x(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            u1Var.A(i4, 2);
            int iG = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iG += u1.G(((Integer) list.get(i11)).intValue());
            }
            u1Var.C(iG);
            while (i10 < list.size()) {
                u1Var.y(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        d2 d2Var = (d2) list;
        if (!z2) {
            while (i10 < d2Var.f17971c) {
                u1Var.x(i4, d2Var.b(i10));
                i10++;
            }
            return;
        }
        u1Var.A(i4, 2);
        int iG2 = 0;
        for (int i12 = 0; i12 < d2Var.f17971c; i12++) {
            iG2 += u1.G(d2Var.b(i12));
        }
        u1Var.C(iG2);
        while (i10 < d2Var.f17971c) {
            u1Var.y(d2Var.b(i10));
            i10++;
        }
    }

    public static void t(int i4, List list, p2 p2Var, boolean z2) throws androidx.datastore.preferences.protobuf.l {
        if (list == null || list.isEmpty()) {
            return;
        }
        u1 u1Var = (u1) p2Var.f18072a;
        int i10 = 0;
        if (!(list instanceof d2)) {
            if (!z2) {
                while (i10 < list.size()) {
                    u1Var.t(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            u1Var.A(i4, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Integer) list.get(i12)).getClass();
                i11 += 4;
            }
            u1Var.C(i11);
            while (i10 < list.size()) {
                u1Var.u(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        d2 d2Var = (d2) list;
        if (!z2) {
            while (i10 < d2Var.f17971c) {
                u1Var.t(i4, d2Var.b(i10));
                i10++;
            }
            return;
        }
        u1Var.A(i4, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < d2Var.f17971c; i14++) {
            d2Var.b(i14);
            i13 += 4;
        }
        u1Var.C(i13);
        while (i10 < d2Var.f17971c) {
            u1Var.u(d2Var.b(i10));
            i10++;
        }
    }

    public static void u(int i4, List list, p2 p2Var, boolean z2) throws androidx.datastore.preferences.protobuf.l {
        if (list == null || list.isEmpty()) {
            return;
        }
        u1 u1Var = (u1) p2Var.f18072a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                u1Var.v(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        u1Var.A(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            i11 += 8;
        }
        u1Var.C(i11);
        while (i10 < list.size()) {
            u1Var.w(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void v(int i4, List list, p2 p2Var, boolean z2) throws androidx.datastore.preferences.protobuf.l {
        if (list == null || list.isEmpty()) {
            return;
        }
        u1 u1Var = (u1) p2Var.f18072a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                u1Var.t(i4, Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
                i10++;
            }
            return;
        }
        u1Var.A(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Float) list.get(i12)).getClass();
            i11 += 4;
        }
        u1Var.C(i11);
        while (i10 < list.size()) {
            u1Var.u(Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
            i10++;
        }
    }

    public static void w(int i4, List list, p2 p2Var, boolean z2) throws androidx.datastore.preferences.protobuf.l {
        if (list == null || list.isEmpty()) {
            return;
        }
        u1 u1Var = (u1) p2Var.f18072a;
        int i10 = 0;
        if (!(list instanceof d2)) {
            if (!z2) {
                while (i10 < list.size()) {
                    u1Var.x(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            u1Var.A(i4, 2);
            int iG = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iG += u1.G(((Integer) list.get(i11)).intValue());
            }
            u1Var.C(iG);
            while (i10 < list.size()) {
                u1Var.y(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        d2 d2Var = (d2) list;
        if (!z2) {
            while (i10 < d2Var.f17971c) {
                u1Var.x(i4, d2Var.b(i10));
                i10++;
            }
            return;
        }
        u1Var.A(i4, 2);
        int iG2 = 0;
        for (int i12 = 0; i12 < d2Var.f17971c; i12++) {
            iG2 += u1.G(d2Var.b(i12));
        }
        u1Var.C(iG2);
        while (i10 < d2Var.f17971c) {
            u1Var.y(d2Var.b(i10));
            i10++;
        }
    }

    public static void x(int i4, List list, p2 p2Var, boolean z2) throws androidx.datastore.preferences.protobuf.l {
        if (list == null || list.isEmpty()) {
            return;
        }
        u1 u1Var = (u1) p2Var.f18072a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                u1Var.D(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        u1Var.A(i4, 2);
        int iG = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iG += u1.G(((Long) list.get(i11)).longValue());
        }
        u1Var.C(iG);
        while (i10 < list.size()) {
            u1Var.E(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void y(int i4, List list, p2 p2Var, boolean z2) throws androidx.datastore.preferences.protobuf.l {
        if (list == null || list.isEmpty()) {
            return;
        }
        u1 u1Var = (u1) p2Var.f18072a;
        int i10 = 0;
        if (!(list instanceof d2)) {
            if (!z2) {
                while (i10 < list.size()) {
                    u1Var.t(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            u1Var.A(i4, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Integer) list.get(i12)).getClass();
                i11 += 4;
            }
            u1Var.C(i11);
            while (i10 < list.size()) {
                u1Var.u(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        d2 d2Var = (d2) list;
        if (!z2) {
            while (i10 < d2Var.f17971c) {
                u1Var.t(i4, d2Var.b(i10));
                i10++;
            }
            return;
        }
        u1Var.A(i4, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < d2Var.f17971c; i14++) {
            d2Var.b(i14);
            i13 += 4;
        }
        u1Var.C(i13);
        while (i10 < d2Var.f17971c) {
            u1Var.u(d2Var.b(i10));
            i10++;
        }
    }
}
