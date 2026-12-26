package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ho1 {
    protected transient int zzq;

    public static void e(Iterable iterable, List list) {
        iterable.getClass();
        if (iterable instanceof tp1) {
            List listZza = ((tp1) iterable).zza();
            if (list != null) {
                throw new ClassCastException();
            }
            list.size();
            Iterator it = listZza.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof qo1) {
                    throw null;
                }
                if (!(next instanceof byte[])) {
                    throw null;
                }
                byte[] bArr = (byte[]) next;
                qo1.t(bArr, 0, bArr.length);
                throw null;
            }
            return;
        }
        if (iterable instanceof cq1) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof eq1) {
                eq1 eq1Var = (eq1) list;
                int i4 = eq1Var.f7702c + size;
                int length = eq1Var.f7701b.length;
                if (i4 > length) {
                    if (length != 0) {
                        while (length < i4) {
                            length = hc.r(length, 3, 2, 1, 10);
                        }
                        eq1Var.f7701b = Arrays.copyOf(eq1Var.f7701b, length);
                    } else {
                        eq1Var.f7701b = new Object[Math.max(i4, 10)];
                    }
                }
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    cp1.g(size2, list);
                    throw null;
                }
                list.add(obj);
            }
            return;
        }
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i10 = 0; i10 < size3; i10++) {
            Object obj2 = list2.get(i10);
            if (obj2 == null) {
                cp1.g(size2, list);
                throw null;
            }
            list.add(obj2);
        }
    }

    public final oo1 a() {
        try {
            int iD = ((fp1) this).d(null);
            oo1 oo1Var = qo1.f12119b;
            byte[] bArr = new byte[iD];
            vo1 vo1Var = new vo1(bArr, iD);
            ((fp1) this).u(vo1Var);
            vo1Var.C();
            return new oo1(bArr);
        } catch (IOException e10) {
            throw new RuntimeException(f("ByteString"), e10);
        }
    }

    public final byte[] b() {
        try {
            int iD = ((fp1) this).d(null);
            byte[] bArr = new byte[iD];
            vo1 vo1Var = new vo1(bArr, iD);
            ((fp1) this).u(vo1Var);
            vo1Var.C();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException(f("byte array"), e10);
        }
    }

    public final void c(OutputStream outputStream) {
        fp1 fp1Var = (fp1) this;
        int iD = fp1Var.d(null);
        if (iD > 4096) {
            iD = 4096;
        }
        wo1 wo1Var = new wo1(outputStream, iD);
        fp1Var.u(wo1Var);
        if (wo1Var.f14272d > 0) {
            wo1Var.E1();
        }
    }

    public abstract int d(jq1 jq1Var);

    public final String f(String str) {
        String name = getClass().getName();
        StringBuilder sb2 = new StringBuilder(name.length() + 18 + str.length() + 44);
        a4.a.u(sb2, "Serializing ", name, " to a ", str);
        sb2.append(" threw an IOException (should never happen).");
        return sb2.toString();
    }
}
