package r;

import cf.hj;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.m;
import r5.i;
import r5.j;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f31214a;

    public b(int i4) {
        switch (i4) {
            case 1:
                this.f31214a = new LinkedHashMap();
                break;
            default:
                this.f31214a = new LinkedHashMap(0, 0.75f, true);
                break;
        }
    }

    public i a() {
        i iVar = new i(this.f31214a);
        hj.u(iVar);
        return iVar;
    }

    public void b(Object obj, String key) {
        Object[] objArr;
        m.f(key, "key");
        if (obj == null) {
            obj = null;
        } else {
            f fVarA = d0.a(obj.getClass());
            if (!(fVarA.equals(d0.a(Boolean.TYPE)) ? true : fVarA.equals(d0.a(Byte.TYPE)) ? true : fVarA.equals(d0.a(Integer.TYPE)) ? true : fVarA.equals(d0.a(Long.TYPE)) ? true : fVarA.equals(d0.a(Float.TYPE)) ? true : fVarA.equals(d0.a(Double.TYPE)) ? true : fVarA.equals(d0.a(String.class)) ? true : fVarA.equals(d0.a(Boolean[].class)) ? true : fVarA.equals(d0.a(Byte[].class)) ? true : fVarA.equals(d0.a(Integer[].class)) ? true : fVarA.equals(d0.a(Long[].class)) ? true : fVarA.equals(d0.a(Float[].class)) ? true : fVarA.equals(d0.a(Double[].class)) ? true : fVarA.equals(d0.a(String[].class)))) {
                int i4 = 0;
                if (fVarA.equals(d0.a(boolean[].class))) {
                    boolean[] zArr = (boolean[]) obj;
                    String str = j.f31466a;
                    int length = zArr.length;
                    objArr = new Boolean[length];
                    while (i4 < length) {
                        objArr[i4] = Boolean.valueOf(zArr[i4]);
                        i4++;
                    }
                } else if (fVarA.equals(d0.a(byte[].class))) {
                    byte[] bArr = (byte[]) obj;
                    String str2 = j.f31466a;
                    int length2 = bArr.length;
                    objArr = new Byte[length2];
                    while (i4 < length2) {
                        objArr[i4] = Byte.valueOf(bArr[i4]);
                        i4++;
                    }
                } else if (fVarA.equals(d0.a(int[].class))) {
                    int[] iArr = (int[]) obj;
                    String str3 = j.f31466a;
                    int length3 = iArr.length;
                    objArr = new Integer[length3];
                    while (i4 < length3) {
                        objArr[i4] = Integer.valueOf(iArr[i4]);
                        i4++;
                    }
                } else if (fVarA.equals(d0.a(long[].class))) {
                    long[] jArr = (long[]) obj;
                    String str4 = j.f31466a;
                    int length4 = jArr.length;
                    objArr = new Long[length4];
                    while (i4 < length4) {
                        objArr[i4] = Long.valueOf(jArr[i4]);
                        i4++;
                    }
                } else if (fVarA.equals(d0.a(float[].class))) {
                    float[] fArr = (float[]) obj;
                    String str5 = j.f31466a;
                    int length5 = fArr.length;
                    objArr = new Float[length5];
                    while (i4 < length5) {
                        objArr[i4] = Float.valueOf(fArr[i4]);
                        i4++;
                    }
                } else {
                    if (!fVarA.equals(d0.a(double[].class))) {
                        throw new IllegalArgumentException("Key " + key + " has invalid type " + fVarA);
                    }
                    double[] dArr = (double[]) obj;
                    String str6 = j.f31466a;
                    int length6 = dArr.length;
                    objArr = new Double[length6];
                    while (i4 < length6) {
                        objArr[i4] = Double.valueOf(dArr[i4]);
                        i4++;
                    }
                }
                obj = objArr;
            }
        }
        this.f31214a.put(key, obj);
    }

    public void c(HashMap values) {
        m.f(values, "values");
        for (Map.Entry entry : values.entrySet()) {
            b(entry.getValue(), (String) entry.getKey());
        }
    }
}
