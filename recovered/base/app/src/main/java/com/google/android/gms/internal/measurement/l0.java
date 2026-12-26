package com.google.android.gms.internal.measurement;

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
public abstract class l0 {
    protected transient int zza;

    public static void d(Iterable iterable, List list) {
        iterable.getClass();
        if (iterable instanceof t1) {
            List listZza = ((t1) iterable).zza();
            if (list != null) {
                throw new ClassCastException();
            }
            list.size();
            Iterator it = listZza.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof r0) {
                    throw null;
                }
                if (!(next instanceof byte[])) {
                    throw null;
                }
                byte[] bArr = (byte[]) next;
                r0.i(bArr, 0, bArr.length);
                throw null;
            }
            return;
        }
        if (iterable instanceof g2) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof i2) {
                i2 i2Var = (i2) list;
                int i4 = i2Var.f17314c + size;
                int length = i2Var.f17313b.length;
                if (i4 > length) {
                    if (length != 0) {
                        while (length < i4) {
                            length = com.google.android.gms.internal.ads.hc.r(length, 3, 2, 1, 10);
                        }
                        i2Var.f17313b = Arrays.copyOf(i2Var.f17313b, length);
                    } else {
                        i2Var.f17313b = new Object[Math.max(i4, 10)];
                    }
                }
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    d1.b(size2, list);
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
                d1.b(size2, list);
                throw null;
            }
            list.add(obj2);
        }
    }

    public final byte[] a() {
        try {
            f1 f1Var = (f1) this;
            int iM = f1Var.m();
            byte[] bArr = new byte[iM];
            boolean z2 = w0.f17743d;
            u0 u0Var = new u0(bArr, iM);
            f1Var.f(u0Var);
            if (u0Var.L() > 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            if (u0Var.L() >= 0) {
                return bArr;
            }
            throw new IllegalStateException("Wrote more data than expected.");
        } catch (IOException e10) {
            String name = getClass().getName();
            throw new RuntimeException(a4.a.j(new StringBuilder(name.length() + 72), "Serializing ", name, " to a byte array threw an IOException (should never happen)."), e10);
        }
    }

    public final void b(OutputStream outputStream) {
        f1 f1Var = (f1) this;
        int iM = f1Var.m();
        boolean z2 = w0.f17743d;
        if (iM > 4096) {
            iM = 4096;
        }
        v0 v0Var = new v0(outputStream, iM);
        f1Var.f(v0Var);
        if (v0Var.f17698g > 0) {
            v0Var.P();
        }
    }

    public abstract int c(k2 k2Var);
}
