package wf;

import cf.hj;
import cf.j5;
import cf.nh;
import cf.th;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l extends nh {
    public static /* synthetic */ void A(int i4, int i10, int i11, Object[] objArr, Object[] objArr2) {
        if ((i11 & 4) != 0) {
            i4 = 0;
        }
        if ((i11 & 8) != 0) {
            i10 = objArr.length;
        }
        y(0, i4, i10, objArr, objArr2);
    }

    public static /* synthetic */ void B(int i4, int i10, int[] iArr, int[] iArr2) {
        if ((i10 & 8) != 0) {
            i4 = iArr.length;
        }
        x(0, 0, i4, iArr, iArr2);
    }

    public static byte[] C(byte[] bArr, int i4, int i10) {
        kotlin.jvm.internal.m.f(bArr, "<this>");
        nh.d(i10, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i10);
        kotlin.jvm.internal.m.e(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    public static Object[] D(Object[] objArr, int i4, int i10) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        nh.d(i10, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i4, i10);
        kotlin.jvm.internal.m.e(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    public static void E(int i4, int i10, Object obj, Object[] objArr) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        Arrays.fill(objArr, i4, i10, obj);
    }

    public static void F(long[] jArr) {
        int length = jArr.length;
        kotlin.jvm.internal.m.f(jArr, "<this>");
        Arrays.fill(jArr, 0, length, -9187201950435737472L);
    }

    public static ArrayList H(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object I(Object[] objArr) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static Object J(Object[] objArr) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static int K(long[] jArr) {
        kotlin.jvm.internal.m.f(jArr, "<this>");
        return jArr.length - 1;
    }

    public static Object L(Object[] objArr, int i4) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        if (i4 < 0 || i4 >= objArr.length) {
            return null;
        }
        return objArr[i4];
    }

    public static int M(Object obj, Object[] objArr) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        int i4 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i4 < length) {
                if (objArr[i4] == null) {
                    return i4;
                }
                i4++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i4 < length2) {
            if (obj.equals(objArr[i4])) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    public static String N(byte[] bArr, String str, kg.c cVar, int i4) {
        String str2 = (i4 & 2) != 0 ? "" : "[";
        String str3 = (i4 & 4) == 0 ? "]" : "";
        if ((i4 & 32) != 0) {
            cVar = null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) str2);
        int i10 = 0;
        for (byte b10 : bArr) {
            i10++;
            if (i10 > 1) {
                sb2.append((CharSequence) str);
            }
            if (cVar != null) {
                sb2.append((CharSequence) cVar.invoke(Byte.valueOf(b10)));
            } else {
                sb2.append((CharSequence) String.valueOf((int) b10));
            }
        }
        sb2.append((CharSequence) str3);
        return sb2.toString();
    }

    public static String O(Object[] objArr, int i4) {
        String str = (i4 & 1) != 0 ? ", " : ",";
        String str2 = (i4 & 2) != 0 ? "" : "[";
        String str3 = (i4 & 4) == 0 ? "]" : "";
        kotlin.jvm.internal.m.f(objArr, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) str2);
        int i10 = 0;
        for (Object obj : objArr) {
            i10++;
            if (i10 > 1) {
                sb2.append((CharSequence) str);
            }
            j5.d(sb2, obj, null);
        }
        sb2.append((CharSequence) str3);
        return sb2.toString();
    }

    public static byte[] P(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
        kotlin.jvm.internal.m.c(bArrCopyOf);
        return bArrCopyOf;
    }

    public static char Q(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static final void R(Object[] objArr, LinkedHashSet linkedHashSet) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
    }

    public static List S(byte[] bArr) {
        kotlin.jvm.internal.m.f(bArr, "<this>");
        int length = bArr.length;
        if (length == 0) {
            return t.f35060a;
        }
        if (length == 1) {
            return th.E(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b10 : bArr) {
            arrayList.add(Byte.valueOf(b10));
        }
        return arrayList;
    }

    public static List T(long[] jArr) {
        kotlin.jvm.internal.m.f(jArr, "<this>");
        int length = jArr.length;
        if (length == 0) {
            return t.f35060a;
        }
        if (length == 1) {
            return th.E(Long.valueOf(jArr[0]));
        }
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j : jArr) {
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static List U(Object[] objArr) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            return t.f35060a;
        }
        if (length == 1) {
            return th.E(objArr[0]);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(...)");
        return r(objArrCopyOf);
    }

    public static ArrayList V(int[] iArr) {
        kotlin.jvm.internal.m.f(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i4 : iArr) {
            arrayList.add(Integer.valueOf(i4));
        }
        return arrayList;
    }

    public static Set W(Object[] objArr) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            return v.f35062a;
        }
        if (length == 1) {
            return hj.r(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(a0.j0(objArr.length));
        R(objArr, linkedHashSet);
        return linkedHashSet;
    }

    public static List r(Object[] objArr) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        kotlin.jvm.internal.m.e(listAsList, "asList(...)");
        return listAsList;
    }

    public static rg.j s(Object[] objArr) {
        return objArr.length == 0 ? rg.f.f31604a : new hg.n(objArr, 5);
    }

    public static boolean t(Object obj, Object[] objArr) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        return M(obj, objArr) >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0010 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0012 A[RETURN] */
    public static boolean u(char[] cArr, char c10) {
        int length = cArr.length;
        int i4 = 0;
        while (i4 < length) {
            if (c10 == cArr[i4]) {
                if (i4 >= 0) {
                    return true;
                }
                return false;
            }
            i4++;
        }
        i4 = -1;
        if (i4 >= 0) {
            return true;
        }
        return false;
    }

    public static boolean v(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr.length == objArr2.length) {
            int length = objArr.length;
            for (int i4 = 0; i4 < length; i4++) {
                Object obj = objArr[i4];
                Object obj2 = objArr2[i4];
                if (obj != obj2) {
                    if (obj != null && obj2 != null) {
                        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                            if (!v((Object[]) obj, (Object[]) obj2)) {
                            }
                        } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                            if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                            }
                        } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                            if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                            }
                        } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                            if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                            }
                        } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                            if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                            }
                        } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                            if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                            }
                        } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                            if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                            }
                        } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                            if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                            }
                        } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                            if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                            }
                        } else if ((obj instanceof vf.m) && (obj2 instanceof vf.m)) {
                            if (!Arrays.equals((byte[]) null, (byte[]) null)) {
                            }
                        } else if ((obj instanceof vf.q) && (obj2 instanceof vf.q)) {
                            if (!Arrays.equals((short[]) null, (short[]) null)) {
                            }
                        } else if ((obj instanceof vf.n) && (obj2 instanceof vf.n)) {
                            if (!Arrays.equals((int[]) null, (int[]) null)) {
                            }
                        } else if ((obj instanceof vf.o) && (obj2 instanceof vf.o)) {
                            if (!Arrays.equals((long[]) null, (long[]) null)) {
                            }
                        } else if (!obj.equals(obj2)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static void w(int i4, int i10, int i11, byte[] bArr, byte[] destination) {
        kotlin.jvm.internal.m.f(bArr, "<this>");
        kotlin.jvm.internal.m.f(destination, "destination");
        System.arraycopy(bArr, i10, destination, i4, i11 - i10);
    }

    public static void x(int i4, int i10, int i11, int[] iArr, int[] destination) {
        kotlin.jvm.internal.m.f(iArr, "<this>");
        kotlin.jvm.internal.m.f(destination, "destination");
        System.arraycopy(iArr, i10, destination, i4, i11 - i10);
    }

    public static void y(int i4, int i10, int i11, Object[] objArr, Object[] destination) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        kotlin.jvm.internal.m.f(destination, "destination");
        System.arraycopy(objArr, i10, destination, i4, i11 - i10);
    }

    public static void z(char[] cArr, char[] cArr2, int i4, int i10, int i11) {
        kotlin.jvm.internal.m.f(cArr, "<this>");
        System.arraycopy(cArr, i10, cArr2, i4, i11 - i10);
    }
}
