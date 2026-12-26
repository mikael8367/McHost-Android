package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f4 extends xo1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f7852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f7853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long[] f7854d;

    public static String A1(bn0 bn0Var) {
        int iL = bn0Var.L();
        int i4 = bn0Var.f6618b;
        bn0Var.G(iL);
        return new String(bn0Var.f6617a, i4, iL);
    }

    public static HashMap B1(bn0 bn0Var) {
        int iH = bn0Var.h();
        HashMap map = new HashMap(iH);
        for (int i4 = 0; i4 < iH; i4++) {
            String strA1 = A1(bn0Var);
            Serializable serializableC1 = C1(bn0Var.K(), bn0Var);
            if (serializableC1 != null) {
                map.put(strA1, serializableC1);
            }
        }
        return map;
    }

    public static Serializable C1(int i4, bn0 bn0Var) {
        if (i4 == 0) {
            return Double.valueOf(Double.longBitsToDouble(bn0Var.d()));
        }
        if (i4 == 1) {
            return Boolean.valueOf(bn0Var.K() == 1);
        }
        if (i4 == 2) {
            return A1(bn0Var);
        }
        if (i4 != 3) {
            if (i4 == 8) {
                return B1(bn0Var);
            }
            if (i4 != 10) {
                if (i4 != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(bn0Var.d()));
                bn0Var.G(2);
                return date;
            }
            int iH = bn0Var.h();
            ArrayList arrayList = new ArrayList(iH);
            for (int i10 = 0; i10 < iH; i10++) {
                Serializable serializableC1 = C1(bn0Var.K(), bn0Var);
                if (serializableC1 != null) {
                    arrayList.add(serializableC1);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strA1 = A1(bn0Var);
            int iK = bn0Var.K();
            if (iK == 9) {
                return map;
            }
            Serializable serializableC2 = C1(iK, bn0Var);
            if (serializableC2 != null) {
                map.put(strA1, serializableC2);
            }
        }
    }
}
