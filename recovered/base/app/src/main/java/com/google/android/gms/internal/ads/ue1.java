package com.google.android.gms.internal.ads;

import android.media.AudioDescriptor;
import android.os.Build;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ue1 {
    public static v61 a(List list) {
        if (Build.VERSION.SDK_INT < 31 || list == null) {
            s61 s61Var = v61.f13811b;
            return r71.f12346e;
        }
        TreeSet treeSet = new TreeSet(Comparator.comparing(vw1.f13996b).reversed());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioDescriptor audioDescriptorE = ow1.e(it.next());
            if (audioDescriptorE.getStandard() == 1) {
                byte[] descriptor = audioDescriptorE.getDescriptor();
                int length = descriptor.length;
                if (length != 3) {
                    a4.a.s(new StringBuilder(String.valueOf(length).length() + 20), "Invalid SAD length: ", length, "AudioDescriptorUtil");
                } else {
                    byte b10 = descriptor[0];
                    int i4 = (b10 & 7) + 1;
                    if (((b10 >> 3) & 15) == 1) {
                        treeSet.add(Integer.valueOf(zr0.e(i4)));
                    }
                }
            }
        }
        return v61.n(treeSet);
    }

    public static final tn1 b(fo1 fo1Var) throws IOException {
        String strM0;
        int iX = fo1Var.X();
        tn1 tn1VarE = e(fo1Var, iX);
        if (tn1VarE == null) {
            return d(fo1Var, iX);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            int iK = fo1Var.C;
            if (iK == 0) {
                iK = fo1Var.k();
            }
            String str = null;
            if (iK == 2 || iK == 4 || iK == 17) {
                if (tn1VarE instanceof sn1) {
                    int iK2 = fo1Var.C;
                    if (iK2 == 0) {
                        iK2 = fo1Var.k();
                    }
                    if (iK2 != 4) {
                        throw fo1Var.t0("END_ARRAY");
                    }
                    int i4 = fo1Var.G;
                    fo1Var.G = i4 - 1;
                    int[] iArr = fo1Var.I;
                    int i10 = i4 - 2;
                    iArr[i10] = iArr[i10] + 1;
                    fo1Var.C = 0;
                } else {
                    int iK3 = fo1Var.C;
                    if (iK3 == 0) {
                        iK3 = fo1Var.k();
                    }
                    if (iK3 != 2) {
                        throw fo1Var.t0("END_OBJECT");
                    }
                    int i11 = fo1Var.G;
                    int i12 = i11 - 1;
                    fo1Var.G = i12;
                    fo1Var.H[i12] = null;
                    int[] iArr2 = fo1Var.I;
                    int i13 = i11 - 2;
                    iArr2[i13] = iArr2[i13] + 1;
                    fo1Var.C = 0;
                }
                if (arrayDeque.isEmpty()) {
                    return tn1VarE;
                }
                tn1VarE = (tn1) arrayDeque.removeLast();
            } else {
                if (tn1VarE instanceof vn1) {
                    int iK4 = fo1Var.C;
                    if (iK4 == 0) {
                        iK4 = fo1Var.k();
                    }
                    if (iK4 == 14) {
                        strM0 = fo1Var.n0();
                    } else if (iK4 == 12) {
                        strM0 = fo1Var.m0('\'');
                    } else {
                        if (iK4 != 13) {
                            throw fo1Var.t0("a name");
                        }
                        strM0 = fo1Var.m0('\"');
                    }
                    str = strM0;
                    fo1Var.C = 0;
                    fo1Var.H[fo1Var.G - 1] = str;
                    if (!yv0.n(str)) {
                        throw new IOException("illegal characters in string");
                    }
                }
                int iX2 = fo1Var.X();
                tn1 tn1VarE2 = e(fo1Var, iX2);
                tn1 tn1VarD = tn1VarE2 == null ? d(fo1Var, iX2) : tn1VarE2;
                if (tn1VarE instanceof sn1) {
                    ((sn1) tn1VarE).f12870a.add(tn1VarD);
                } else {
                    vn1 vn1Var = (vn1) tn1VarE;
                    if (vn1Var.f13951a.containsKey(str)) {
                        throw new IOException("duplicate key: ".concat(String.valueOf(str)));
                    }
                    vn1Var.f13951a.put(str, tn1VarD);
                }
                if (tn1VarE2 != null) {
                    arrayDeque.addLast(tn1VarE);
                    if (arrayDeque.size() > 100) {
                        throw new IOException("too many recursions");
                    }
                    tn1VarE = tn1VarD;
                } else {
                    continue;
                }
            }
        }
    }

    public static void c(go1 go1Var, tn1 tn1Var) throws IOException {
        eo1 eo1Var = go1Var.f8330a;
        if (tn1Var == null || (tn1Var instanceof un1)) {
            if (go1Var.E != null) {
                go1Var.Q();
            }
            go1Var.m0();
            eo1Var.write("null");
            return;
        }
        if (tn1Var instanceof xn1) {
            xn1 xn1VarD = tn1Var.d();
            Serializable serializable = xn1VarD.f14607a;
            if (!(serializable instanceof Number)) {
                if (serializable instanceof Boolean) {
                    boolean zBooleanValue = ((Boolean) serializable).booleanValue();
                    go1Var.Q();
                    go1Var.m0();
                    eo1Var.write(true != zBooleanValue ? "false" : AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
                    return;
                }
                String strA = xn1VarD.a();
                if (strA != null) {
                    go1Var.Q();
                    go1Var.m0();
                    go1Var.X(strA);
                    return;
                } else {
                    if (go1Var.E != null) {
                        go1Var.Q();
                    }
                    go1Var.m0();
                    eo1Var.write("null");
                    return;
                }
            }
            Number numberE = xn1VarD.e();
            go1Var.Q();
            String string = numberE.toString();
            Class<?> cls = numberE.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
                if (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN")) {
                    if (go1Var.D != 1) {
                        throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(string));
                    }
                } else if (cls != Float.class && cls != Double.class && !go1.F.matcher(string).matches()) {
                    String strValueOf = String.valueOf(cls);
                    throw new IllegalArgumentException(s.f0.q(new StringBuilder(strValueOf.length() + 47 + string.length()), "String created by ", strValueOf, " is not a valid JSON number: ", string));
                }
            }
            go1Var.m0();
            eo1Var.append((CharSequence) string);
            return;
        }
        boolean z2 = tn1Var instanceof sn1;
        if (z2) {
            go1Var.Q();
            go1Var.m0();
            int i4 = go1Var.f8332c;
            int[] iArr = go1Var.f8331b;
            if (i4 == iArr.length) {
                go1Var.f8331b = Arrays.copyOf(iArr, i4 + i4);
            }
            int[] iArr2 = go1Var.f8331b;
            int i10 = go1Var.f8332c;
            go1Var.f8332c = i10 + 1;
            iArr2[i10] = 1;
            eo1Var.write(91);
            if (!z2) {
                throw new IllegalStateException("Not a JSON Array: ".concat(tn1Var.toString()));
            }
            ArrayList arrayList = ((sn1) tn1Var).f12870a;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                c(go1Var, (tn1) obj);
            }
            go1Var.k(1, 2, ']');
            return;
        }
        if (!(tn1Var instanceof vn1)) {
            throw new IllegalArgumentException("Couldn't write ".concat(String.valueOf(tn1Var.getClass())));
        }
        go1Var.Q();
        go1Var.m0();
        int i12 = go1Var.f8332c;
        int[] iArr3 = go1Var.f8331b;
        if (i12 == iArr3.length) {
            go1Var.f8331b = Arrays.copyOf(iArr3, i12 + i12);
        }
        int[] iArr4 = go1Var.f8331b;
        int i13 = go1Var.f8332c;
        go1Var.f8332c = i13 + 1;
        iArr4[i13] = 3;
        eo1Var.write(123);
        Iterator it = ((ao1) tn1Var.b().f13951a.entrySet()).iterator();
        while (((zn1) it).hasNext()) {
            bo1 bo1VarA = ((zn1) it).a();
            String str = (String) bo1VarA.getKey();
            Objects.requireNonNull(str, "name == null");
            if (go1Var.E != null) {
                throw new IllegalStateException("Already wrote a name, expecting a value.");
            }
            int I = go1Var.I();
            if (I != 3 && I != 5) {
                throw new IllegalStateException("Please begin an object before writing a name.");
            }
            go1Var.E = str;
            c(go1Var, (tn1) bo1VarA.getValue());
        }
        go1Var.k(3, 5, '}');
    }

    public static final tn1 d(fo1 fo1Var, int i4) throws IOException {
        int i10 = i4 - 1;
        if (i10 == 5) {
            String strI = fo1Var.I();
            if (yv0.n(strI)) {
                return new xn1(strI);
            }
            throw new IOException("illegal characters in string");
        }
        if (i10 == 6) {
            return new xn1(new ve1(fo1Var.I()));
        }
        boolean z2 = true;
        if (i10 != 7) {
            if (i10 != 8) {
                throw new IllegalStateException("Unexpected token: ".concat(an1.a(i4)));
            }
            int iK = fo1Var.C;
            if (iK == 0) {
                iK = fo1Var.k();
            }
            if (iK != 7) {
                throw fo1Var.t0("null");
            }
            fo1Var.C = 0;
            int[] iArr = fo1Var.I;
            int i11 = fo1Var.G - 1;
            iArr[i11] = iArr[i11] + 1;
            return un1.f13651a;
        }
        int iK2 = fo1Var.C;
        if (iK2 == 0) {
            iK2 = fo1Var.k();
        }
        if (iK2 == 5) {
            fo1Var.C = 0;
            int[] iArr2 = fo1Var.I;
            int i12 = fo1Var.G - 1;
            iArr2[i12] = iArr2[i12] + 1;
        } else {
            if (iK2 != 6) {
                throw fo1Var.t0("a boolean");
            }
            fo1Var.C = 0;
            int[] iArr3 = fo1Var.I;
            int i13 = fo1Var.G - 1;
            iArr3[i13] = iArr3[i13] + 1;
            z2 = false;
        }
        return new xn1(Boolean.valueOf(z2));
    }

    public static final tn1 e(fo1 fo1Var, int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            int iK = fo1Var.C;
            if (iK == 0) {
                iK = fo1Var.k();
            }
            if (iK != 3) {
                throw fo1Var.t0("BEGIN_ARRAY");
            }
            fo1Var.o0(1);
            fo1Var.I[fo1Var.G - 1] = 0;
            fo1Var.C = 0;
            return new sn1();
        }
        if (i10 != 2) {
            return null;
        }
        int iK2 = fo1Var.C;
        if (iK2 == 0) {
            iK2 = fo1Var.k();
        }
        if (iK2 != 1) {
            throw fo1Var.t0("BEGIN_OBJECT");
        }
        fo1Var.o0(3);
        fo1Var.C = 0;
        return new vn1();
    }

    public static boolean f(byte b10) {
        return b10 > -65;
    }
}
