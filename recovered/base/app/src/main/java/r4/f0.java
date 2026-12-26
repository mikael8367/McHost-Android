package r4;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends h0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f31325e;

    public static float[] f(String str) {
        return new float[]{Float.valueOf(Float.parseFloat(str)).floatValue()};
    }

    public static int[] g(String str) {
        return new int[]{((Number) h0.f31329a.c(str)).intValue()};
    }

    public static long[] h(String str) {
        return new long[]{((Number) h0.f31330b.c(str)).longValue()};
    }

    public static boolean[] i(String str) {
        return new boolean[]{((Boolean) h0.f31331c.c(str)).booleanValue()};
    }

    @Override // r4.h0
    public final Object a(Bundle bundle, String key) {
        switch (this.f31325e) {
            case 0:
                kotlin.jvm.internal.m.f(bundle, "bundle");
                kotlin.jvm.internal.m.f(key, "key");
                return (boolean[]) bundle.get(key);
            case 1:
                kotlin.jvm.internal.m.f(bundle, "bundle");
                kotlin.jvm.internal.m.f(key, "key");
                return (float[]) bundle.get(key);
            case 2:
                kotlin.jvm.internal.m.f(bundle, "bundle");
                kotlin.jvm.internal.m.f(key, "key");
                Object obj = bundle.get(key);
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlin.Float");
                return (Float) obj;
            case 3:
                kotlin.jvm.internal.m.f(bundle, "bundle");
                kotlin.jvm.internal.m.f(key, "key");
                return (int[]) bundle.get(key);
            case 4:
                kotlin.jvm.internal.m.f(bundle, "bundle");
                kotlin.jvm.internal.m.f(key, "key");
                return (long[]) bundle.get(key);
            default:
                kotlin.jvm.internal.m.f(bundle, "bundle");
                kotlin.jvm.internal.m.f(key, "key");
                return (String[]) bundle.get(key);
        }
    }

    @Override // r4.h0
    public final String b() {
        switch (this.f31325e) {
            case 0:
                return "boolean[]";
            case 1:
                return "float[]";
            case 2:
                return "float";
            case 3:
                return "integer[]";
            case 4:
                return "long[]";
            default:
                return "string[]";
        }
    }

    @Override // r4.h0
    public final Object c(String str) {
        switch (this.f31325e) {
            case 0:
                return i(str);
            case 1:
                return f(str);
            case 2:
                return Float.valueOf(Float.parseFloat(str));
            case 3:
                return g(str);
            case 4:
                return h(str);
            default:
                return new String[]{str};
        }
    }

    @Override // r4.h0
    public Object d(String str, Object obj) {
        switch (this.f31325e) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                if (zArr == null) {
                    return i(str);
                }
                boolean[] zArrI = i(str);
                int length = zArr.length;
                boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + 1);
                System.arraycopy(zArrI, 0, zArrCopyOf, length, 1);
                kotlin.jvm.internal.m.c(zArrCopyOf);
                return zArrCopyOf;
            case 1:
                float[] fArr = (float[]) obj;
                if (fArr == null) {
                    return f(str);
                }
                float[] fArrF = f(str);
                int length2 = fArr.length;
                float[] fArrCopyOf = Arrays.copyOf(fArr, length2 + 1);
                System.arraycopy(fArrF, 0, fArrCopyOf, length2, 1);
                kotlin.jvm.internal.m.c(fArrCopyOf);
                return fArrCopyOf;
            case 2:
            default:
                return super.d(str, obj);
            case 3:
                int[] iArr = (int[]) obj;
                if (iArr == null) {
                    return g(str);
                }
                int[] iArrG = g(str);
                int length3 = iArr.length;
                int[] iArrCopyOf = Arrays.copyOf(iArr, length3 + 1);
                System.arraycopy(iArrG, 0, iArrCopyOf, length3, 1);
                kotlin.jvm.internal.m.c(iArrCopyOf);
                return iArrCopyOf;
            case 4:
                long[] jArr = (long[]) obj;
                if (jArr == null) {
                    return h(str);
                }
                long[] jArrH = h(str);
                int length4 = jArr.length;
                long[] jArrCopyOf = Arrays.copyOf(jArr, length4 + 1);
                System.arraycopy(jArrH, 0, jArrCopyOf, length4, 1);
                kotlin.jvm.internal.m.c(jArrCopyOf);
                return jArrCopyOf;
            case 5:
                String[] strArr = (String[]) obj;
                if (strArr == null) {
                    return new String[]{str};
                }
                int length5 = strArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(strArr, length5 + 1);
                System.arraycopy(new String[]{str}, 0, objArrCopyOf, length5, 1);
                kotlin.jvm.internal.m.c(objArrCopyOf);
                return (String[]) objArrCopyOf;
        }
    }

    @Override // r4.h0
    public final void e(Bundle bundle, String key, Object obj) {
        switch (this.f31325e) {
            case 0:
                kotlin.jvm.internal.m.f(key, "key");
                bundle.putBooleanArray(key, (boolean[]) obj);
                break;
            case 1:
                kotlin.jvm.internal.m.f(key, "key");
                bundle.putFloatArray(key, (float[]) obj);
                break;
            case 2:
                float fFloatValue = ((Number) obj).floatValue();
                kotlin.jvm.internal.m.f(key, "key");
                bundle.putFloat(key, fFloatValue);
                break;
            case 3:
                kotlin.jvm.internal.m.f(key, "key");
                bundle.putIntArray(key, (int[]) obj);
                break;
            case 4:
                kotlin.jvm.internal.m.f(key, "key");
                bundle.putLongArray(key, (long[]) obj);
                break;
            default:
                kotlin.jvm.internal.m.f(key, "key");
                bundle.putStringArray(key, (String[]) obj);
                break;
        }
    }
}
