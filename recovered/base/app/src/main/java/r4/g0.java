package r4;

import android.os.Bundle;
import cf.l3;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends h0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f31326e;

    public g0(int i4, boolean z2) {
        this.f31326e = i4;
    }

    @Override // r4.h0
    public final Object a(Bundle bundle, String key) {
        switch (this.f31326e) {
            case 0:
                kotlin.jvm.internal.m.f(bundle, "bundle");
                kotlin.jvm.internal.m.f(key, "key");
                return (Boolean) bundle.get(key);
            case 1:
                kotlin.jvm.internal.m.f(bundle, "bundle");
                kotlin.jvm.internal.m.f(key, "key");
                Object obj = bundle.get(key);
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlin.Int");
                return (Integer) obj;
            case 2:
                kotlin.jvm.internal.m.f(bundle, "bundle");
                kotlin.jvm.internal.m.f(key, "key");
                Object obj2 = bundle.get(key);
                kotlin.jvm.internal.m.d(obj2, "null cannot be cast to non-null type kotlin.Long");
                return (Long) obj2;
            default:
                kotlin.jvm.internal.m.f(bundle, "bundle");
                kotlin.jvm.internal.m.f(key, "key");
                return (String) bundle.get(key);
        }
    }

    @Override // r4.h0
    public final String b() {
        switch (this.f31326e) {
            case 0:
                return "boolean";
            case 1:
                return "integer";
            case 2:
                return "long";
            default:
                return "string";
        }
    }

    @Override // r4.h0
    public final Object c(String str) {
        boolean z2;
        int i4;
        String strSubstring;
        long j;
        switch (this.f31326e) {
            case 0:
                if (str.equals(AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE)) {
                    z2 = true;
                } else {
                    if (!str.equals("false")) {
                        throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
                    }
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 1:
                if (sg.r.Y(str, "0x", false)) {
                    String strSubstring2 = str.substring(2);
                    kotlin.jvm.internal.m.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                    l3.i(16);
                    i4 = Integer.parseInt(strSubstring2, 16);
                } else {
                    i4 = Integer.parseInt(str);
                }
                return Integer.valueOf(i4);
            case 2:
                if (sg.r.P(str, "L", false)) {
                    strSubstring = str.substring(0, str.length() - 1);
                    kotlin.jvm.internal.m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                } else {
                    strSubstring = str;
                }
                if (sg.r.Y(str, "0x", false)) {
                    String strSubstring3 = strSubstring.substring(2);
                    kotlin.jvm.internal.m.e(strSubstring3, "this as java.lang.String).substring(startIndex)");
                    l3.i(16);
                    j = Long.parseLong(strSubstring3, 16);
                } else {
                    j = Long.parseLong(strSubstring);
                }
                return Long.valueOf(j);
            default:
                if (str.equals("null")) {
                    return null;
                }
                return str;
        }
    }

    @Override // r4.h0
    public final void e(Bundle bundle, String key, Object obj) {
        switch (this.f31326e) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                kotlin.jvm.internal.m.f(key, "key");
                bundle.putBoolean(key, zBooleanValue);
                break;
            case 1:
                int iIntValue = ((Number) obj).intValue();
                kotlin.jvm.internal.m.f(key, "key");
                bundle.putInt(key, iIntValue);
                break;
            case 2:
                long jLongValue = ((Number) obj).longValue();
                kotlin.jvm.internal.m.f(key, "key");
                bundle.putLong(key, jLongValue);
                break;
            default:
                kotlin.jvm.internal.m.f(key, "key");
                bundle.putString(key, (String) obj);
                break;
        }
    }
}
