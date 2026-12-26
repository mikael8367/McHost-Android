package a8;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.gms.internal.ads.mn;
import com.google.android.gms.internal.ads.tx0;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.zq;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.network.model.HttpRequest;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import v7.b3;
import v7.d2;
import v7.d3;
import v7.r;
import v7.v2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final tx0 f287b = new tx0(Looper.getMainLooper(), 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f288c = p7.h.class.getName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f289d = b8.a.class.getName();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f290e = q7.c.class.getName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f291f = zq.class.getName();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f292g = p7.d.class.getName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f293a = -1.0f;

    public static final void a(Context context, String str, Bundle bundle, e eVar) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        bundle.putString("os", Build.VERSION.RELEASE);
        bundle.putString("api", String.valueOf(Build.VERSION.SDK_INT));
        bundle.putString("appid", applicationContext.getPackageName());
        if (str == null) {
            v8.f.f34210b.getClass();
            int iA = v8.f.a(context);
            str = l.c.f(iA, ".263305000", new StringBuilder(String.valueOf(iA).length() + 10));
        }
        bundle.putString("js", str);
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme(HttpRequest.DEFAULT_SCHEME).path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("id", "gmob-apps");
        for (String str2 : bundle.keySet()) {
            builderAppendQueryParameter.appendQueryParameter(str2, bundle.getString(str2));
        }
        eVar.zza(builderAppendQueryParameter.toString());
    }

    public static final int b(Context context, int i4) {
        return s(context.getResources().getDisplayMetrics(), i4);
    }

    public static final String c(Context context) {
        yl.a(context);
        ContentResolver contentResolver = context.getContentResolver();
        String string = contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id");
        if (string == null || t()) {
            string = "emulator";
        }
        return d(string, "MD5");
    }

    public static String d(String str, String str2) {
        for (int i4 = 0; i4 < 2; i4++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(str2);
                messageDigest.update(str.getBytes());
                return String.format(Locale.US, "%032X", new BigInteger(1, messageDigest.digest()));
            } catch (ArithmeticException unused) {
                return null;
            } catch (NoSuchAlgorithmException unused2) {
            }
        }
        return null;
    }

    public static ActivityManager.MemoryInfo i(Context context) {
        ActivityManager activityManager;
        if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
            return null;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        try {
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo;
        } catch (NullPointerException unused) {
            m.f("Error retrieving the memory information.");
            return memoryInfo;
        }
    }

    public static String j(Context context) {
        if (context == null) {
            return null;
        }
        try {
            Bundle bundle = d9.b.a(context).b(128, context.getPackageName()).metaData;
            if (bundle != null && bundle.containsKey("com.google.unity.ads.UNITY_VERSION")) {
                return bundle.getString("com.google.unity.ads.UNITY_VERSION");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    public static boolean o(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith((String) mn.f10653d.o());
    }

    public static int p(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null) {
            return -1;
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        Resources resources = context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null || resources.getConfiguration() == null) {
            return -1;
        }
        return Math.round(displayMetrics.heightPixels / displayMetrics.density);
    }

    public static j8.b q(v2 v2Var) {
        String str = v2Var.f34174a;
        p7.a aVarA = p7.a.a(v2Var.f34175b);
        if (aVarA == null) {
            return null;
        }
        b3 b3Var = v2Var.f34176c;
        p7.e eVar = new p7.e(2);
        d2 d2Var = (d2) eVar.f20791a;
        List list = b3Var.f34028e;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                d2Var.f34036a.add((String) it.next());
            }
        }
        d2Var.f34037b.putAll(b3Var.I);
        Bundle bundle = b3Var.J;
        for (String str2 : bundle.keySet()) {
            eVar.j(str2, bundle.getString(str2));
        }
        d2Var.f34047m = b3Var.T;
        String str3 = b3Var.H;
        if (str3 != null) {
            eVar.s(str3);
        }
        eVar.u(b3Var.R);
        d2Var.j = b3Var.L;
        p7.f fVar = new p7.f(eVar);
        u8.m mVar = new u8.m(str, aVarA);
        mVar.f33377e = fVar;
        mVar.f33374b = v2Var.f34177d;
        return new j8.b(mVar);
    }

    public static v2 r(Context context, j8.b bVar) {
        boolean z2;
        int iIntValue;
        b3 b3VarA = d3.a(context, bVar.f24903c.f29738a);
        int iIntValue2 = 1;
        b3VarA.f34026c.putBoolean("is_sdk_preload", true);
        int iIntValue3 = bVar.f24904d;
        if (iIntValue3 <= 0) {
            int iOrdinal = bVar.a().ordinal();
            if (iOrdinal == 1) {
                iIntValue3 = ((Integer) r.f34166e.f34169c.a(yl.f15094m0)).intValue();
            } else if (iOrdinal == 2) {
                iIntValue3 = ((Integer) r.f34166e.f34169c.a(yl.f15109n0)).intValue();
            } else if (iOrdinal != 5) {
                iIntValue3 = 1;
            } else {
                iIntValue3 = ((Integer) r.f34166e.f34169c.a(yl.f15076l0)).intValue();
            }
            z2 = true;
        } else {
            z2 = false;
        }
        int iOrdinal2 = bVar.a().ordinal();
        if (iOrdinal2 == 1) {
            iIntValue = ((Integer) r.f34166e.f34169c.a(yl.f15041j0)).intValue();
        } else if (iOrdinal2 == 2) {
            iIntValue = ((Integer) r.f34166e.f34169c.a(yl.f15058k0)).intValue();
        } else if (iOrdinal2 != 5) {
            iIntValue = 1;
        } else {
            iIntValue = ((Integer) r.f34166e.f34169c.a(yl.f15027i0)).intValue();
        }
        int iMax = Math.max(Math.min(iIntValue, 15), 1);
        int iOrdinal3 = bVar.a().ordinal();
        if (iOrdinal3 == 1) {
            iIntValue2 = ((Integer) r.f34166e.f34169c.a(yl.f15143p0)).intValue();
        } else if (iOrdinal3 == 2) {
            iIntValue2 = ((Integer) r.f34166e.f34169c.a(yl.f15159q0)).intValue();
        } else if (iOrdinal3 == 5) {
            iIntValue2 = ((Integer) r.f34166e.f34169c.a(yl.f15126o0)).intValue();
        }
        return new v2(bVar.f24901a, bVar.a().f29733a, b3VarA, Math.max(Math.min(iIntValue3, iMax), Math.min(iIntValue2, iMax)), z2);
    }

    public static final int s(DisplayMetrics displayMetrics, int i4) {
        return (int) TypedValue.applyDimension(1, i4, displayMetrics);
    }

    public static final boolean t() {
        boolean zBooleanValue = ((Boolean) r.f34166e.f34169c.a(yl.f15054jd)).booleanValue();
        if (Build.VERSION.SDK_INT < 31) {
            return Build.DEVICE.startsWith("generic");
        }
        String str = Build.FINGERPRINT;
        if (str.contains("generic") || str.contains("emulator")) {
            return true;
        }
        return zBooleanValue && Build.HARDWARE.contains("ranchu");
    }

    public final JSONArray e(Collection collection) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            f(jSONArray, it.next());
        }
        return jSONArray;
    }

    public final void f(JSONArray jSONArray, Object obj) {
        if (obj instanceof Bundle) {
            jSONArray.put(m((Bundle) obj));
            return;
        }
        if (obj instanceof Map) {
            jSONArray.put(k((Map) obj));
            return;
        }
        if (obj instanceof Collection) {
            jSONArray.put(e((Collection) obj));
        } else if (obj instanceof Object[]) {
            jSONArray.put(n((Object[]) obj));
        } else {
            jSONArray.put(obj);
        }
    }

    public final void g(JSONObject jSONObject, String str, Object obj) throws JSONException {
        if (((Boolean) r.f34166e.f34169c.a(yl.f15225u)).booleanValue()) {
            str = String.valueOf(str);
        }
        if (obj instanceof Bundle) {
            jSONObject.put(str, m((Bundle) obj));
            return;
        }
        if (obj instanceof Map) {
            jSONObject.put(str, k((Map) obj));
            return;
        }
        if (obj instanceof Collection) {
            jSONObject.put(String.valueOf(str), e((Collection) obj));
            return;
        }
        if (obj instanceof Object[]) {
            jSONObject.put(str, e(Arrays.asList((Object[]) obj)));
            return;
        }
        int i4 = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            Integer[] numArr = new Integer[length];
            while (i4 < length) {
                numArr[i4] = Integer.valueOf(iArr[i4]);
                i4++;
            }
            jSONObject.put(str, n(numArr));
            return;
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length2 = dArr.length;
            Double[] dArr2 = new Double[length2];
            while (i4 < length2) {
                dArr2[i4] = Double.valueOf(dArr[i4]);
                i4++;
            }
            jSONObject.put(str, n(dArr2));
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length3 = jArr.length;
            Long[] lArr = new Long[length3];
            while (i4 < length3) {
                lArr[i4] = Long.valueOf(jArr[i4]);
                i4++;
            }
            jSONObject.put(str, n(lArr));
            return;
        }
        if (!(obj instanceof boolean[])) {
            jSONObject.put(str, obj);
            return;
        }
        boolean[] zArr = (boolean[]) obj;
        int length4 = zArr.length;
        Boolean[] boolArr = new Boolean[length4];
        while (i4 < length4) {
            boolArr[i4] = Boolean.valueOf(zArr[i4]);
            i4++;
        }
        jSONObject.put(str, n(boolArr));
    }

    public final int h(Context context, int i4) {
        if (this.f293a < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            synchronized (this) {
                try {
                    if (this.f293a < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        WindowManager windowManager = (WindowManager) context.getSystemService("window");
                        if (windowManager == null) {
                            return 0;
                        }
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        defaultDisplay.getMetrics(displayMetrics);
                        this.f293a = displayMetrics.density;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return Math.round(i4 / this.f293a);
    }

    public final JSONObject k(Map map) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str : map.keySet()) {
                g(jSONObject, str, map.get(str));
            }
            return jSONObject;
        } catch (ClassCastException e10) {
            throw new JSONException("Could not convert map to JSON: ".concat(String.valueOf(e10.getMessage())));
        }
    }

    public final JSONObject l(Bundle bundle, JSONObject jSONObject) {
        if (bundle != null) {
            try {
                return m(bundle);
            } catch (JSONException e10) {
                m.d("Error converting Bundle to JSON", e10);
            }
        }
        return jSONObject;
    }

    public final JSONObject m(Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            g(jSONObject, str, bundle.get(str));
        }
        return jSONObject;
    }

    public final JSONArray n(Object[] objArr) {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : objArr) {
            f(jSONArray, obj);
        }
        return jSONArray;
    }
}
