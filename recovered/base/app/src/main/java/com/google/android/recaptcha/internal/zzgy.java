package com.google.android.recaptcha.internal;

import cf.th;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import wf.l;
import wf.n;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzgy implements zzgx {
    public static final zzgy zza = new zzgy();

    private zzgy() {
    }

    private static final List zzc(Object obj) {
        if (obj instanceof byte[]) {
            return l.S((byte[]) obj);
        }
        int i4 = 0;
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length = sArr.length;
            if (length != 0) {
                if (length == 1) {
                    return th.E(Short.valueOf(sArr[0]));
                }
                ArrayList arrayList = new ArrayList(sArr.length);
                int length2 = sArr.length;
                while (i4 < length2) {
                    arrayList.add(Short.valueOf(sArr[i4]));
                    i4++;
                }
                return arrayList;
            }
        } else if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length;
            if (length3 != 0) {
                return length3 != 1 ? l.V(iArr) : th.E(Integer.valueOf(iArr[0]));
            }
        } else {
            if (obj instanceof long[]) {
                return l.T((long[]) obj);
            }
            if (obj instanceof float[]) {
                float[] fArr = (float[]) obj;
                int length4 = fArr.length;
                if (length4 != 0) {
                    if (length4 == 1) {
                        return th.E(Float.valueOf(fArr[0]));
                    }
                    ArrayList arrayList2 = new ArrayList(fArr.length);
                    int length5 = fArr.length;
                    while (i4 < length5) {
                        arrayList2.add(Float.valueOf(fArr[i4]));
                        i4++;
                    }
                    return arrayList2;
                }
            } else {
                if (!(obj instanceof double[])) {
                    return null;
                }
                double[] dArr = (double[]) obj;
                int length6 = dArr.length;
                if (length6 != 0) {
                    if (length6 == 1) {
                        return th.E(Double.valueOf(dArr[0]));
                    }
                    ArrayList arrayList3 = new ArrayList(dArr.length);
                    int length7 = dArr.length;
                    while (i4 < length7) {
                        arrayList3.add(Double.valueOf(dArr[i4]));
                        i4++;
                    }
                    return arrayList3;
                }
            }
        }
        return t.f35060a;
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int i4, zzgd zzgdVar, zzue... zzueVarArr) throws zzce {
        if (zzueVarArr.length != 2) {
            throw new zzce(4, 3, null);
        }
        Object objZza = zzgdVar.zzc().zza(zzueVarArr[0]);
        if (true != Objects.nonNull(objZza)) {
            objZza = null;
        }
        if (objZza == null) {
            throw new zzce(4, 5, null);
        }
        Object objZza2 = zzgdVar.zzc().zza(zzueVarArr[1]);
        if (true != Objects.nonNull(objZza2)) {
            objZza2 = null;
        }
        if (objZza2 == null) {
            throw new zzce(4, 5, null);
        }
        zzgdVar.zzc().zze(i4, zzb(objZza, objZza2));
    }

    public final Object zzb(Object obj, Object obj2) throws zzce {
        List listZzc = zzc(obj);
        List listZzc2 = zzc(obj2);
        if (obj instanceof Number) {
            if (obj2 instanceof Number) {
                return Double.valueOf(Math.pow(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()));
            }
            if (listZzc2 != null) {
                ArrayList arrayList = new ArrayList(n.T(listZzc2, 10));
                Iterator it = listZzc2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Double.valueOf(Math.pow(((Number) it.next()).doubleValue(), ((Number) obj).doubleValue())));
                }
                return arrayList.toArray(new Double[0]);
            }
        }
        if (listZzc != null && (obj2 instanceof Number)) {
            ArrayList arrayList2 = new ArrayList(n.T(listZzc, 10));
            Iterator it2 = listZzc.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Double.valueOf(Math.pow(((Number) it2.next()).doubleValue(), ((Number) obj2).doubleValue())));
            }
            return arrayList2.toArray(new Double[0]);
        }
        if (listZzc == null || listZzc2 == null) {
            throw new zzce(4, 5, null);
        }
        zzgw.zza(this, listZzc.size(), listZzc2.size());
        int size = listZzc.size();
        Double[] dArr = new Double[size];
        for (int i4 = 0; i4 < size; i4++) {
            dArr[i4] = Double.valueOf(Math.pow(((Number) listZzc.get(i4)).doubleValue(), ((Number) listZzc2.get(i4)).doubleValue()));
        }
        return dArr;
    }
}
