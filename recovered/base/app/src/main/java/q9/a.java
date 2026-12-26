package q9;

import com.google.android.gms.internal.ads.ur;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f30377a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile ur f30378b;

    public static int a(int i4, int i10) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i10 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i11 = i4 / i10;
        int i12 = i4 - (i10 * i11);
        if (i12 == 0) {
            return i11;
        }
        int i13 = ((i4 ^ i10) >> 31) | 1;
        switch (e0.f30395a[roundingMode.ordinal()]) {
            case 1:
                throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
            case 2:
                return i11;
            case 3:
                if (i13 >= 0) {
                    return i11;
                }
                break;
            case 4:
                break;
            case 5:
                if (i13 <= 0) {
                    return i11;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i12);
                int iAbs2 = iAbs - (Math.abs(i10) - iAbs);
                if (iAbs2 == 0) {
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    return i11;
                }
                if (iAbs2 <= 0) {
                    return i11;
                }
                break;
            default:
                throw new AssertionError();
        }
        return i11 + i13;
    }

    public static int b(k kVar) {
        Iterator it = kVar.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    public static String c(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String strJ;
        int i4 = 0;
        int i10 = 0;
        while (true) {
            length = objArr.length;
            if (i10 >= length) {
                break;
            }
            Object obj = objArr[i10];
            if (obj == null) {
                strJ = "null";
            } else {
                try {
                    strJ = obj.toString();
                } catch (Exception e10) {
                    String strI = l.c.i(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strI), (Throwable) e10);
                    strJ = l.c.j("<", strI, " threw ", e10.getClass().getName(), ">");
                }
            }
            objArr[i10] = strJ;
            i10++;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + (length * 16));
        int i11 = 0;
        while (true) {
            length2 = objArr.length;
            if (i4 >= length2 || (iIndexOf = str.indexOf("%s", i11)) == -1) {
                break;
            }
            sb2.append((CharSequence) str, i11, iIndexOf);
            sb2.append(objArr[i4]);
            i4++;
            i11 = iIndexOf + 2;
        }
        sb2.append((CharSequence) str, i11, str.length());
        if (i4 < length2) {
            sb2.append(" [");
            sb2.append(objArr[i4]);
            for (int i12 = i4 + 1; i12 < objArr.length; i12++) {
                sb2.append(", ");
                sb2.append(objArr[i12]);
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    public static String d(j0 j0Var) {
        StringBuilder sb2 = new StringBuilder(j0Var.e());
        for (int i4 = 0; i4 < j0Var.e(); i4++) {
            byte bA = j0Var.a(i4);
            if (bA == 34) {
                sb2.append("\\\"");
            } else if (bA == 39) {
                sb2.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bA >>> 6) & 3) + 48));
                            sb2.append((char) (((bA >>> 3) & 7) + 48));
                            sb2.append((char) ((bA & 7) + 48));
                        } else {
                            sb2.append((char) bA);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static void e(int i4, int i10) {
        String strC;
        if (i4 < 0 || i4 >= i10) {
            if (i4 < 0) {
                strC = c("%s (%s) must not be negative", "index", Integer.valueOf(i4));
            } else {
                if (i10 < 0) {
                    throw new IllegalArgumentException(l.c.e(i10, "negative size: "));
                }
                strC = c("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i4), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strC);
        }
    }

    public static void f(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 == null) {
            throw new NullPointerException(s.f0.o("null value in entry: ", obj.toString(), "=null"));
        }
    }

    public static final void g(StringBuilder sb2, Iterator it, kj.d dVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb2.append(kj.d.m(entry.getKey()));
            sb2.append(" : ");
            sb2.append(kj.d.m(entry.getValue()));
            while (it.hasNext()) {
                sb2.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb2.append(kj.d.m(entry2.getKey()));
                sb2.append(" : ");
                sb2.append(kj.d.m(entry2.getValue()));
            }
        }
    }

    public static boolean h(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static boolean i(Comparator comparator, Collection collection) {
        Object objComparator;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            objComparator = ((SortedSet) collection).comparator();
            if (objComparator == null) {
                objComparator = r.f30435b;
            }
        } else {
            if (!(collection instanceof y)) {
                return false;
            }
            objComparator = ((o) ((y) collection)).f30428d;
        }
        return comparator.equals(objComparator);
    }

    public static byte[] j(byte[]... bArr) {
        int i4 = 0;
        int length = 0;
        while (true) {
            if (i4 >= bArr.length) {
                break;
            }
            length += bArr[i4].length;
            i4++;
        }
        byte[] bArr2 = new byte[length];
        int i10 = 0;
        for (byte[] bArr3 : bArr) {
            int length2 = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i10, length2);
            i10 += length2;
        }
        return bArr2;
    }

    public static final t0 k(v0 v0Var) throws o0 {
        try {
            u0 u0VarX = v0Var.X();
            if (u0VarX == null) {
                throw new o0("Parser being asked to parse an empty input stream");
            }
            try {
                try {
                    byte b10 = u0VarX.f30445a;
                    byte b11 = u0VarX.f30446b;
                    int i4 = 0;
                    if (b10 == -128) {
                        long jK = v0Var.k();
                        if (jK > 1000) {
                            throw new o0("Parser being asked to read a large CBOR array");
                        }
                        l(b11, jK);
                        t0[] t0VarArr = new t0[(int) jK];
                        while (i4 < jK) {
                            t0VarArr[i4] = k(v0Var);
                            i4++;
                        }
                        return new l0(i.j(t0VarArr));
                    }
                    if (b10 != -96) {
                        if (b10 == -64) {
                            throw new o0("Tags are currently unsupported");
                        }
                        if (b10 == -32) {
                            return new m0(v0Var.l0());
                        }
                        if (b10 == 0 || b10 == 32) {
                            long jI = v0Var.I();
                            l(b11, jI > 0 ? jI : ~jI);
                            return new p0(jI);
                        }
                        if (b10 == 64) {
                            v0Var.o0((byte) 64);
                            byte[] bArrQ0 = v0Var.q0();
                            int length = bArrQ0.length;
                            l(b11, length);
                            return new n0(j0.i(length, bArrQ0));
                        }
                        if (b10 == 96) {
                            v0Var.o0((byte) 96);
                            String str = new String(v0Var.q0(), StandardCharsets.UTF_8);
                            l(b11, str.length());
                            return new r0(str);
                        }
                        throw new o0("Unidentifiable major type: " + ((b10 >> 5) & 7));
                    }
                    long jQ = v0Var.Q();
                    if (jQ > 1000) {
                        throw new o0("Parser being asked to read a large CBOR map");
                    }
                    l(b11, jQ);
                    int i10 = (int) jQ;
                    j7[] j7VarArr = new j7[i10];
                    t0 t0Var = null;
                    int i11 = 0;
                    while (i11 < jQ) {
                        t0 t0VarK = k(v0Var);
                        if (t0Var != null && t0VarK.compareTo(t0Var) <= 0) {
                            throw new androidx.datastore.preferences.protobuf.l("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + t0Var.toString() + "\nCurrent key: " + t0VarK.toString());
                        }
                        j7VarArr[i11] = new j7(21, t0VarK, k(v0Var), false);
                        i11++;
                        t0Var = t0VarK;
                    }
                    TreeMap treeMap = new TreeMap();
                    while (i4 < i10) {
                        j7 j7Var = j7VarArr[i4];
                        if (treeMap.containsKey((t0) j7Var.f16542b)) {
                            throw new androidx.datastore.preferences.protobuf.l("Attempted to add duplicate key to canonical CBOR Map.");
                        }
                        treeMap.put((t0) j7Var.f16542b, (t0) j7Var.f16543c);
                        i4++;
                    }
                    return new q0(n.c(treeMap));
                } catch (IOException | RuntimeException e10) {
                    e = e10;
                    throw new o0(e);
                }
            } catch (RuntimeException e11) {
                e = e11;
                throw new o0(e);
            }
        } catch (IOException e12) {
            throw new o0(e12);
        }
    }

    public static final void l(byte b10, long j) throws androidx.datastore.preferences.protobuf.l {
        switch (b10) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new androidx.datastore.preferences.protobuf.l("Integer value " + j + " after add info could have been represented in 0 additional bytes, but used 1");
            case 25:
                if (j >= 256) {
                    return;
                }
                throw new androidx.datastore.preferences.protobuf.l("Integer value " + j + " after add info could have been represented in 0-1 additional bytes, but used 2");
            case 26:
                if (j >= 65536) {
                    return;
                }
                throw new androidx.datastore.preferences.protobuf.l("Integer value " + j + " after add info could have been represented in 0-2 additional bytes, but used 4");
            case 27:
                if (j >= 4294967296L) {
                    return;
                }
                throw new androidx.datastore.preferences.protobuf.l("Integer value " + j + " after add info could have been represented in 0-4 additional bytes, but used 8");
            default:
                return;
        }
    }

    public static void m(int i4, int i10, int i11) {
        String strN;
        if (i4 < 0 || i10 < i4 || i10 > i11) {
            if (i4 < 0 || i4 > i11) {
                strN = n(i4, i11, "start index");
            } else {
                strN = (i10 < 0 || i10 > i11) ? n(i10, i11, "end index") : c("end index (%s) must not be less than start index (%s)", Integer.valueOf(i10), Integer.valueOf(i4));
            }
            throw new IndexOutOfBoundsException(strN);
        }
    }

    public static String n(int i4, int i10, String str) {
        if (i4 < 0) {
            return c("%s (%s) must not be negative", str, Integer.valueOf(i4));
        }
        if (i10 >= 0) {
            return c("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i4), Integer.valueOf(i10));
        }
        throw new IllegalArgumentException(l.c.e(i10, "negative size: "));
    }
}
