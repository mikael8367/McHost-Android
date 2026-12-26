package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f1409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f1 f1410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f1 f1411c;

    static {
        Class<?> cls;
        Class<?> cls2;
        u0 u0Var = u0.f1397c;
        f1 f1Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f1409a = cls;
        try {
            u0 u0Var2 = u0.f1397c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                f1Var = (f1) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        f1410b = f1Var;
        f1411c = new f1();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iC = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iC += m.C(((Integer) list.get(i4)).intValue());
        }
        return iC;
    }

    public static int b(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (m.A(i4) + 4) * size;
    }

    public static int c(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (m.A(i4) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iC = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iC += m.C(((Integer) list.get(i4)).intValue());
        }
        return iC;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iC = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iC += m.C(((Long) list.get(i4)).longValue());
        }
        return iC;
    }

    public static int f(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iB = 0;
        for (int i4 = 0; i4 < size; i4++) {
            int iIntValue = ((Integer) list.get(i4)).intValue();
            iB += m.B((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return iB;
    }

    public static int g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iC = 0;
        for (int i4 = 0; i4 < size; i4++) {
            long jLongValue = ((Long) list.get(i4)).longValue();
            iC += m.C((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iC;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iB = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iB += m.B(((Integer) list.get(i4)).intValue());
        }
        return iB;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iC = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iC += m.C(((Long) list.get(i4)).longValue());
        }
        return iC;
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
    public static void k(f1 f1Var, Object obj, Object obj2) {
        f1Var.getClass();
        w wVar = (w) obj;
        e1 e1Var = wVar.unknownFields;
        e1 e1Var2 = ((w) obj2).unknownFields;
        e1 e1Var3 = e1.f1283f;
        if (!e1Var3.equals(e1Var2)) {
            if (e1Var3.equals(e1Var)) {
                int i4 = e1Var.f1284a + e1Var2.f1284a;
                int[] iArrCopyOf = Arrays.copyOf(e1Var.f1285b, i4);
                System.arraycopy(e1Var2.f1285b, 0, iArrCopyOf, e1Var.f1284a, e1Var2.f1284a);
                Object[] objArrCopyOf = Arrays.copyOf(e1Var.f1286c, i4);
                System.arraycopy(e1Var2.f1286c, 0, objArrCopyOf, e1Var.f1284a, e1Var2.f1284a);
                e1Var = new e1(i4, iArrCopyOf, objArrCopyOf, true);
            } else {
                e1Var.getClass();
                if (!e1Var2.equals(e1Var3)) {
                    if (!e1Var.f1288e) {
                        throw new UnsupportedOperationException();
                    }
                    int i10 = e1Var.f1284a + e1Var2.f1284a;
                    e1Var.a(i10);
                    System.arraycopy(e1Var2.f1285b, 0, e1Var.f1285b, e1Var.f1284a, e1Var2.f1284a);
                    System.arraycopy(e1Var2.f1286c, 0, e1Var.f1286c, e1Var.f1284a, e1Var2.f1284a);
                    e1Var.f1284a = i10;
                }
            }
        }
        wVar.unknownFields = e1Var;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i4, List list, g0 g0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) g0Var.f1297a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                mVar.H(i4, ((Boolean) list.get(i10)).booleanValue());
                i10++;
            }
            return;
        }
        mVar.T(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Boolean) list.get(i12)).getClass();
            Logger logger = m.f1341k;
            i11++;
        }
        mVar.V(i11);
        while (i10 < list.size()) {
            mVar.F(((Boolean) list.get(i10)).booleanValue() ? (byte) 1 : (byte) 0);
            i10++;
        }
    }

    public static void n(int i4, List list, g0 g0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) g0Var.f1297a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                double dDoubleValue = ((Double) list.get(i10)).doubleValue();
                mVar.getClass();
                mVar.M(i4, Double.doubleToRawLongBits(dDoubleValue));
                i10++;
            }
            return;
        }
        mVar.T(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Double) list.get(i12)).getClass();
            Logger logger = m.f1341k;
            i11 += 8;
        }
        mVar.V(i11);
        while (i10 < list.size()) {
            mVar.N(Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
            i10++;
        }
    }

    public static void o(int i4, List list, g0 g0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) g0Var.f1297a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                mVar.O(i4, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        mVar.T(i4, 2);
        int iC = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iC += m.C(((Integer) list.get(i11)).intValue());
        }
        mVar.V(iC);
        while (i10 < list.size()) {
            mVar.P(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void p(int i4, List list, g0 g0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) g0Var.f1297a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                mVar.K(i4, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        mVar.T(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Integer) list.get(i12)).getClass();
            Logger logger = m.f1341k;
            i11 += 4;
        }
        mVar.V(i11);
        while (i10 < list.size()) {
            mVar.L(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void q(int i4, List list, g0 g0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) g0Var.f1297a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                mVar.M(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        mVar.T(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            Logger logger = m.f1341k;
            i11 += 8;
        }
        mVar.V(i11);
        while (i10 < list.size()) {
            mVar.N(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void r(int i4, List list, g0 g0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) g0Var.f1297a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                float fFloatValue = ((Float) list.get(i10)).floatValue();
                mVar.getClass();
                mVar.K(i4, Float.floatToRawIntBits(fFloatValue));
                i10++;
            }
            return;
        }
        mVar.T(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Float) list.get(i12)).getClass();
            Logger logger = m.f1341k;
            i11 += 4;
        }
        mVar.V(i11);
        while (i10 < list.size()) {
            mVar.L(Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
            i10++;
        }
    }

    public static void s(int i4, List list, g0 g0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) g0Var.f1297a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                mVar.O(i4, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        mVar.T(i4, 2);
        int iC = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iC += m.C(((Integer) list.get(i11)).intValue());
        }
        mVar.V(iC);
        while (i10 < list.size()) {
            mVar.P(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void t(int i4, List list, g0 g0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) g0Var.f1297a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                mVar.W(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        mVar.T(i4, 2);
        int iC = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iC += m.C(((Long) list.get(i11)).longValue());
        }
        mVar.V(iC);
        while (i10 < list.size()) {
            mVar.X(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void u(int i4, List list, g0 g0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) g0Var.f1297a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                mVar.K(i4, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        mVar.T(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Integer) list.get(i12)).getClass();
            Logger logger = m.f1341k;
            i11 += 4;
        }
        mVar.V(i11);
        while (i10 < list.size()) {
            mVar.L(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void v(int i4, List list, g0 g0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) g0Var.f1297a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                mVar.M(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        mVar.T(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            Logger logger = m.f1341k;
            i11 += 8;
        }
        mVar.V(i11);
        while (i10 < list.size()) {
            mVar.N(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void w(int i4, List list, g0 g0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) g0Var.f1297a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                mVar.U(i4, (iIntValue >> 31) ^ (iIntValue << 1));
                i10++;
            }
            return;
        }
        mVar.T(i4, 2);
        int iB = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            int iIntValue2 = ((Integer) list.get(i11)).intValue();
            iB += m.B((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        mVar.V(iB);
        while (i10 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i10)).intValue();
            mVar.V((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i10++;
        }
    }

    public static void x(int i4, List list, g0 g0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) g0Var.f1297a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                mVar.W(i4, (jLongValue >> 63) ^ (jLongValue << 1));
                i10++;
            }
            return;
        }
        mVar.T(i4, 2);
        int iC = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            long jLongValue2 = ((Long) list.get(i11)).longValue();
            iC += m.C((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        mVar.V(iC);
        while (i10 < list.size()) {
            long jLongValue3 = ((Long) list.get(i10)).longValue();
            mVar.X((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i10++;
        }
    }

    public static void y(int i4, List list, g0 g0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) g0Var.f1297a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                mVar.U(i4, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        mVar.T(i4, 2);
        int iB = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iB += m.B(((Integer) list.get(i11)).intValue());
        }
        mVar.V(iB);
        while (i10 < list.size()) {
            mVar.V(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void z(int i4, List list, g0 g0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) g0Var.f1297a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                mVar.W(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        mVar.T(i4, 2);
        int iC = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iC += m.C(((Long) list.get(i11)).longValue());
        }
        mVar.V(iC);
        while (i10 < list.size()) {
            mVar.X(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static Object j(Object obj, int i4, x xVar, Object obj2, f1 f1Var) {
        return obj2;
    }
}
