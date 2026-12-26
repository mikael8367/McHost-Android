package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class l6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q6 f16005a;

    static {
        int i4 = h5.f15961a;
        f16005a = new q6();
    }

    public static void a(int i4, List list, y5 y5Var, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        k5 k5Var = (k5) y5Var.f16148b;
        int i10 = 0;
        if (!(list instanceof r5)) {
            if (!z2) {
                while (i10 < list.size()) {
                    int iIntValue = ((Integer) list.get(i10)).intValue();
                    k5Var.y(i4, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i10++;
                }
                return;
            }
            k5Var.x(i4, 2);
            int iH = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                int iIntValue2 = ((Integer) list.get(i11)).intValue();
                iH += k5.h((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            k5Var.z(iH);
            while (i10 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i10)).intValue();
                k5Var.z((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i10++;
            }
            return;
        }
        r5 r5Var = (r5) list;
        if (!z2) {
            while (i10 < r5Var.f16080c) {
                int iB = r5Var.b(i10);
                k5Var.y(i4, (iB >> 31) ^ (iB + iB));
                i10++;
            }
            return;
        }
        k5Var.x(i4, 2);
        int iH2 = 0;
        for (int i12 = 0; i12 < r5Var.f16080c; i12++) {
            int iB2 = r5Var.b(i12);
            iH2 += k5.h((iB2 >> 31) ^ (iB2 + iB2));
        }
        k5Var.z(iH2);
        while (i10 < r5Var.f16080c) {
            int iB3 = r5Var.b(i10);
            k5Var.z((iB3 >> 31) ^ (iB3 + iB3));
            i10++;
        }
    }

    public static void b(int i4, List list, y5 y5Var, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        k5 k5Var = (k5) y5Var.f16148b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                k5Var.A(i4, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
            return;
        }
        k5Var.x(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            long jLongValue2 = ((Long) list.get(i12)).longValue();
            i11 += k5.i((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        k5Var.z(i11);
        while (i10 < list.size()) {
            long jLongValue3 = ((Long) list.get(i10)).longValue();
            k5Var.B((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i10++;
        }
    }

    public static void c(int i4, List list, y5 y5Var, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        k5 k5Var = (k5) y5Var.f16148b;
        int i10 = 0;
        if (!(list instanceof r5)) {
            if (!z2) {
                while (i10 < list.size()) {
                    k5Var.y(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            k5Var.x(i4, 2);
            int iH = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iH += k5.h(((Integer) list.get(i11)).intValue());
            }
            k5Var.z(iH);
            while (i10 < list.size()) {
                k5Var.z(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        r5 r5Var = (r5) list;
        if (!z2) {
            while (i10 < r5Var.f16080c) {
                k5Var.y(i4, r5Var.b(i10));
                i10++;
            }
            return;
        }
        k5Var.x(i4, 2);
        int iH2 = 0;
        for (int i12 = 0; i12 < r5Var.f16080c; i12++) {
            iH2 += k5.h(r5Var.b(i12));
        }
        k5Var.z(iH2);
        while (i10 < r5Var.f16080c) {
            k5Var.z(r5Var.b(i10));
            i10++;
        }
    }

    public static void d(int i4, List list, y5 y5Var, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        k5 k5Var = (k5) y5Var.f16148b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                k5Var.A(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        k5Var.x(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += k5.i(((Long) list.get(i12)).longValue());
        }
        k5Var.z(i11);
        while (i10 < list.size()) {
            k5Var.B(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof r5)) {
            int i10 = 0;
            while (i4 < size) {
                i10 += k5.i(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return i10;
        }
        r5 r5Var = (r5) list;
        int i11 = 0;
        while (i4 < size) {
            i11 += k5.i(r5Var.b(i4));
            i4++;
        }
        return i11;
    }

    public static int g(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (k5.h(i4 << 3) + 4) * size;
    }

    public static int h(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (k5.h(i4 << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof r5)) {
            int i10 = 0;
            while (i4 < size) {
                i10 += k5.i(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return i10;
        }
        r5 r5Var = (r5) list;
        int i11 = 0;
        while (i4 < size) {
            i11 += k5.i(r5Var.b(i4));
            i4++;
        }
        return i11;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i4 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i4 += k5.i(((Long) list.get(i10)).longValue());
        }
        return i4;
    }

    public static int k(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof r5)) {
            int iH = 0;
            while (i4 < size) {
                int iIntValue = ((Integer) list.get(i4)).intValue();
                iH += k5.h((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i4++;
            }
            return iH;
        }
        r5 r5Var = (r5) list;
        int iH2 = 0;
        while (i4 < size) {
            int iB = r5Var.b(i4);
            iH2 += k5.h((iB >> 31) ^ (iB + iB));
            i4++;
        }
        return iH2;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i4 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            long jLongValue = ((Long) list.get(i10)).longValue();
            i4 += k5.i((jLongValue >> 63) ^ (jLongValue + jLongValue));
        }
        return i4;
    }

    public static int m(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof r5)) {
            int iH = 0;
            while (i4 < size) {
                iH += k5.h(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return iH;
        }
        r5 r5Var = (r5) list;
        int iH2 = 0;
        while (i4 < size) {
            iH2 += k5.h(r5Var.b(i4));
            i4++;
        }
        return iH2;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i4 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i4 += k5.i(((Long) list.get(i10)).longValue());
        }
        return i4;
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
    public static void o(Object obj, Object obj2) {
        q5 q5Var = (q5) obj;
        p6 p6Var = q5Var.zzc;
        p6 p6Var2 = ((q5) obj2).zzc;
        p6 p6Var3 = p6.f16060e;
        if (!p6Var3.equals(p6Var2)) {
            if (p6Var3.equals(p6Var)) {
                p6Var.getClass();
                p6Var2.getClass();
                int[] iArrCopyOf = Arrays.copyOf(p6Var.f16061a, 0);
                System.arraycopy(p6Var2.f16061a, 0, iArrCopyOf, 0, 0);
                Object[] objArrCopyOf = Arrays.copyOf(p6Var.f16062b, 0);
                System.arraycopy(p6Var2.f16062b, 0, objArrCopyOf, 0, 0);
                p6Var = new p6(iArrCopyOf, objArrCopyOf, true);
            } else {
                p6Var.getClass();
                if (!p6Var2.equals(p6Var3)) {
                    if (!p6Var.f16064d) {
                        throw new UnsupportedOperationException();
                    }
                    int[] iArr = p6Var.f16061a;
                    int length = iArr.length;
                    System.arraycopy(p6Var2.f16061a, 0, iArr, 0, 0);
                    System.arraycopy(p6Var2.f16062b, 0, p6Var.f16062b, 0, 0);
                }
            }
        }
        q5Var.zzc = p6Var;
    }

    public static void p(int i4, List list, y5 y5Var, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        k5 k5Var = (k5) y5Var.f16148b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                byte bBooleanValue = ((Boolean) list.get(i10)).booleanValue();
                k5Var.k(11);
                k5Var.n(i4 << 3);
                byte[] bArr = k5Var.f15996c;
                int i11 = k5Var.f15998e;
                bArr[i11] = bBooleanValue;
                k5Var.f15998e = i11 + 1;
                i10++;
            }
            return;
        }
        k5Var.x(i4, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Boolean) list.get(i13)).getClass();
            i12++;
        }
        k5Var.z(i12);
        while (i10 < list.size()) {
            byte bBooleanValue2 = ((Boolean) list.get(i10)).booleanValue();
            if (k5Var.f15998e == k5Var.f15997d) {
                k5Var.j();
            }
            byte[] bArr2 = k5Var.f15996c;
            int i14 = k5Var.f15998e;
            bArr2[i14] = bBooleanValue2;
            k5Var.f15998e = i14 + 1;
            i10++;
        }
    }

    public static void q(int i4, List list, y5 y5Var, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        k5 k5Var = (k5) y5Var.f16148b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                k5Var.s(i4, Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
                i10++;
            }
            return;
        }
        k5Var.x(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Double) list.get(i12)).getClass();
            i11 += 8;
        }
        k5Var.z(i11);
        while (i10 < list.size()) {
            k5Var.t(Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
            i10++;
        }
    }

    public static void r(int i4, List list, y5 y5Var, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        k5 k5Var = (k5) y5Var.f16148b;
        int i10 = 0;
        if (!(list instanceof r5)) {
            if (!z2) {
                while (i10 < list.size()) {
                    k5Var.u(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            k5Var.x(i4, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                i11 += k5.i(((Integer) list.get(i12)).intValue());
            }
            k5Var.z(i11);
            while (i10 < list.size()) {
                k5Var.v(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        r5 r5Var = (r5) list;
        if (!z2) {
            while (i10 < r5Var.f16080c) {
                k5Var.u(i4, r5Var.b(i10));
                i10++;
            }
            return;
        }
        k5Var.x(i4, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < r5Var.f16080c; i14++) {
            i13 += k5.i(r5Var.b(i14));
        }
        k5Var.z(i13);
        while (i10 < r5Var.f16080c) {
            k5Var.v(r5Var.b(i10));
            i10++;
        }
    }

    public static void s(int i4, List list, y5 y5Var, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        k5 k5Var = (k5) y5Var.f16148b;
        int i10 = 0;
        if (!(list instanceof r5)) {
            if (!z2) {
                while (i10 < list.size()) {
                    k5Var.q(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            k5Var.x(i4, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Integer) list.get(i12)).getClass();
                i11 += 4;
            }
            k5Var.z(i11);
            while (i10 < list.size()) {
                k5Var.r(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        r5 r5Var = (r5) list;
        if (!z2) {
            while (i10 < r5Var.f16080c) {
                k5Var.q(i4, r5Var.b(i10));
                i10++;
            }
            return;
        }
        k5Var.x(i4, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < r5Var.f16080c; i14++) {
            r5Var.b(i14);
            i13 += 4;
        }
        k5Var.z(i13);
        while (i10 < r5Var.f16080c) {
            k5Var.r(r5Var.b(i10));
            i10++;
        }
    }

    public static void t(int i4, List list, y5 y5Var, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        k5 k5Var = (k5) y5Var.f16148b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                k5Var.s(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        k5Var.x(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            i11 += 8;
        }
        k5Var.z(i11);
        while (i10 < list.size()) {
            k5Var.t(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void u(int i4, List list, y5 y5Var, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        k5 k5Var = (k5) y5Var.f16148b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                k5Var.q(i4, Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
                i10++;
            }
            return;
        }
        k5Var.x(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Float) list.get(i12)).getClass();
            i11 += 4;
        }
        k5Var.z(i11);
        while (i10 < list.size()) {
            k5Var.r(Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
            i10++;
        }
    }

    public static void v(int i4, List list, y5 y5Var, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        k5 k5Var = (k5) y5Var.f16148b;
        int i10 = 0;
        if (!(list instanceof r5)) {
            if (!z2) {
                while (i10 < list.size()) {
                    k5Var.u(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            k5Var.x(i4, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                i11 += k5.i(((Integer) list.get(i12)).intValue());
            }
            k5Var.z(i11);
            while (i10 < list.size()) {
                k5Var.v(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        r5 r5Var = (r5) list;
        if (!z2) {
            while (i10 < r5Var.f16080c) {
                k5Var.u(i4, r5Var.b(i10));
                i10++;
            }
            return;
        }
        k5Var.x(i4, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < r5Var.f16080c; i14++) {
            i13 += k5.i(r5Var.b(i14));
        }
        k5Var.z(i13);
        while (i10 < r5Var.f16080c) {
            k5Var.v(r5Var.b(i10));
            i10++;
        }
    }

    public static void w(int i4, List list, y5 y5Var, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        k5 k5Var = (k5) y5Var.f16148b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                k5Var.A(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        k5Var.x(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += k5.i(((Long) list.get(i12)).longValue());
        }
        k5Var.z(i11);
        while (i10 < list.size()) {
            k5Var.B(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void x(int i4, List list, y5 y5Var, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        k5 k5Var = (k5) y5Var.f16148b;
        int i10 = 0;
        if (!(list instanceof r5)) {
            if (!z2) {
                while (i10 < list.size()) {
                    k5Var.q(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            k5Var.x(i4, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Integer) list.get(i12)).getClass();
                i11 += 4;
            }
            k5Var.z(i11);
            while (i10 < list.size()) {
                k5Var.r(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        r5 r5Var = (r5) list;
        if (!z2) {
            while (i10 < r5Var.f16080c) {
                k5Var.q(i4, r5Var.b(i10));
                i10++;
            }
            return;
        }
        k5Var.x(i4, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < r5Var.f16080c; i14++) {
            r5Var.b(i14);
            i13 += 4;
        }
        k5Var.z(i13);
        while (i10 < r5Var.f16080c) {
            k5Var.r(r5Var.b(i10));
            i10++;
        }
    }

    public static void y(int i4, List list, y5 y5Var, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        k5 k5Var = (k5) y5Var.f16148b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                k5Var.s(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        k5Var.x(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            i11 += 8;
        }
        k5Var.z(i11);
        while (i10 < list.size()) {
            k5Var.t(((Long) list.get(i10)).longValue());
            i10++;
        }
    }
}
