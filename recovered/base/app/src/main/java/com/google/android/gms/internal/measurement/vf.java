package com.google.android.gms.internal.measurement;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.UUID;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class vf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WeakHashMap f17731a = new WeakHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f17732b = new WeakHashMap();

    /* JADX WARN: Code duplicated, block: B:53:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fd A[SYNTHETIC] */
    public static void a(Throwable th2) {
        Throwable cause;
        c1 c1Var;
        Closeable closeable;
        int i4;
        WeakHashMap weakHashMap = f17732b;
        synchronized (weakHashMap) {
            cause = th2;
            while (cause != null) {
                try {
                    if (weakHashMap.containsKey(cause)) {
                        break;
                    } else {
                        cause = cause.getCause();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            weakHashMap.put(th2, Boolean.valueOf(cause != null));
        }
        if (cause != null) {
            return;
        }
        WeakHashMap weakHashMap2 = f17731a;
        synchronized (weakHashMap2) {
            Throwable cause2 = th2;
            while (cause2 != null) {
                try {
                    if (weakHashMap2.containsKey(cause2)) {
                        break;
                    } else {
                        cause2 = cause2.getCause();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            if (cause2 == null) {
                c1Var = null;
            } else {
                weakHashMap2.put(th2, (sf) weakHashMap2.get(cause2));
                c1Var = new c1(20);
            }
        }
        if (c1Var != null || (closeable = wf.c().f17371b) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (closeable = wf.c().f17371b; closeable != null; closeable = ((rf) closeable).f17613a) {
            arrayList.add(closeable);
        }
        UUID uuid = ((rf) ((kg) arrayList.get(0))).f17614b;
        if (uuid == null) {
            throw new NullPointerException("Null rootTraceId");
        }
        ((kg) arrayList.get(0)).getClass();
        int size = arrayList.size();
        la.d dVar = la.g.f26565b;
        ea.z.d(size, "expectedSize");
        ea.z.d(size, "initialCapacity");
        Object[] objArrCopyOf = new Object[size];
        int size2 = arrayList.size();
        ea.z.d(size2, "expectedSize");
        ea.z.d(size2, "initialCapacity");
        Object[] objArrCopyOf2 = new Object[size2];
        int i10 = 0;
        boolean z2 = false;
        int i11 = 0;
        boolean z8 = false;
        for (kg kgVar : we.c.m(arrayList)) {
            String str = ((rf) kgVar).f17616d;
            str.getClass();
            int i12 = i11 + 1;
            if (objArrCopyOf2.length < i12) {
                objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, la.a.b(objArrCopyOf2.length, i12));
            } else {
                if (z8) {
                    objArrCopyOf2 = (Object[]) objArrCopyOf2.clone();
                }
                int i13 = i11 + 1;
                objArrCopyOf2[i11] = str;
                gg ggVarZzh = kgVar.zzh();
                ggVarZzh.getClass();
                i4 = i10 + 1;
                if (objArrCopyOf.length < i4) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, la.a.b(objArrCopyOf.length, i4));
                } else {
                    if (z2) {
                        objArrCopyOf = (Object[]) objArrCopyOf.clone();
                    }
                    objArrCopyOf[i10] = ggVarZzh;
                    i10++;
                    i11 = i13;
                }
                z2 = false;
                objArrCopyOf[i10] = ggVarZzh;
                i10++;
                i11 = i13;
            }
            z8 = false;
            int i14 = i11 + 1;
            objArrCopyOf2[i11] = str;
            gg ggVarZzh2 = kgVar.zzh();
            ggVarZzh2.getClass();
            i4 = i10 + 1;
            if (objArrCopyOf.length < i4) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, la.a.b(objArrCopyOf.length, i4));
            } else {
                if (z2) {
                    objArrCopyOf = (Object[]) objArrCopyOf.clone();
                }
                objArrCopyOf[i10] = ggVarZzh2;
                i10++;
                i11 = i14;
            }
            z2 = false;
            objArrCopyOf[i10] = ggVarZzh2;
            i10++;
            i11 = i14;
        }
        WeakHashMap weakHashMap3 = f17731a;
        synchronized (weakHashMap3) {
            try {
                la.s sVarI = la.g.i(objArrCopyOf2, i11);
                if (sVarI == null) {
                    throw new NullPointerException("Null spansNames");
                }
                la.s sVarI2 = la.g.i(objArrCopyOf, i10);
                if (sVarI2 == null) {
                    throw new NullPointerException("Null extras");
                }
                weakHashMap3.put(th2, new sf(sVarI, sVarI2, uuid));
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }
}
