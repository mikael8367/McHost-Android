package z7;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.app.LocaleManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.widget.AbsListView;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.google.android.gms.internal.ads.ae0;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.h51;
import com.google.android.gms.internal.ads.hq0;
import com.google.android.gms.internal.ads.i51;
import com.google.android.gms.internal.ads.jq0;
import com.google.android.gms.internal.ads.lg;
import com.google.android.gms.internal.ads.se0;
import com.google.android.gms.internal.ads.u00;
import com.google.android.gms.internal.ads.u10;
import com.google.android.gms.internal.ads.u41;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.wl;
import com.google.android.gms.internal.ads.wv;
import com.google.android.gms.internal.ads.y80;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.measurement.xd;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a0 f36977l = new a0(Looper.getMainLooper(), 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f36984g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile String f36985h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f36978a = new AtomicReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f36979b = new AtomicReference(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f36980c = new AtomicReference(new Bundle());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f36981d = new AtomicBoolean();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36982e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f36983f = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f36986i = false;
    public boolean j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ExecutorService f36987k = Executors.newSingleThreadExecutor();

    public static final String A(Context context, String str) {
        Context contextCreatePackageContext;
        if (str == null) {
            if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f15011h)).booleanValue()) {
                return N();
            }
            u7.k.C.f33314h.d("AdUtil.getUserAgent", new Exception("null afmaVersion"));
            str = a8.a.e().f274a;
        }
        String strReplace = null;
        try {
            if (b4.s.f1982b == null) {
                b4.s.f1982b = new b4.s();
            }
            b4.s sVar = b4.s.f1982b;
            if (TextUtils.isEmpty(sVar.f1983a)) {
                int i4 = v8.i.f34215e;
                try {
                    contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
                } catch (PackageManager.NameNotFoundException unused) {
                    contextCreatePackageContext = null;
                }
                sVar.f1983a = (String) we.c.q(context, new a6.u(20, contextCreatePackageContext, context, false));
            }
            strReplace = sVar.f1983a;
        } catch (Exception unused2) {
        }
        if (TextUtils.isEmpty(strReplace)) {
            strReplace = WebSettings.getDefaultUserAgent(context);
        }
        if (TextUtils.isEmpty(strReplace)) {
            strReplace = N();
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15289xg)).booleanValue()) {
            String str2 = Build.VERSION.RELEASE;
            String str3 = Build.MODEL;
            String str4 = Build.ID;
            StringBuilder sb2 = new StringBuilder(s.f0.h(10, str2) + String.valueOf(str3).length() + 7 + String.valueOf(str4).length());
            a4.a.u(sb2, "Android ", str2, "; ", str3);
            sb2.append(" Build/");
            sb2.append(str4);
            strReplace = strReplace.replace("Android 10; K", sb2.toString());
        }
        String strJ = a4.a.j(new StringBuilder(s.f0.h(10, strReplace) + String.valueOf(str).length()), strReplace, " (Mobile; ", str);
        try {
            if (d9.b.a(context).d()) {
                StringBuilder sb3 = new StringBuilder(strJ.length() + 4);
                sb3.append(strJ);
                sb3.append(";aia");
                strJ = sb3.toString();
            }
        } catch (Exception e10) {
            u7.k.C.f33314h.d("AdUtil.getUserAgent", e10);
        }
        return strJ.concat(")");
    }

    public static ArrayList H() {
        ul ulVar = yl.f14888a;
        ArrayList arrayListY = v7.r.f34166e.f34167a.y();
        ArrayList arrayList = new ArrayList();
        int size = arrayListY.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListY.get(i4);
            i4++;
            String str = (String) obj;
            b1.p pVarD = b1.p.d(new u41(','));
            str.getClass();
            Iterator itD = ((i51) pVarD.f1848c).d(pVarD, str);
            while (true) {
                h51 h51Var = (h51) itD;
                if (h51Var.hasNext()) {
                    try {
                        arrayList.add(Long.valueOf((String) h51Var.next()));
                    } catch (NumberFormatException unused) {
                        z.k("Experiment ID is not a number");
                    }
                }
            }
        }
        return arrayList;
    }

    public static y80 I(Context context) {
        if (Build.VERSION.SDK_INT < 33) {
            Locale locale = context.getResources().getConfiguration().getLocales().get(0);
            return new y80(locale.getLanguage(), locale.getCountry());
        }
        y80 y80Var = new y80(Locale.getDefault().getLanguage(), Locale.getDefault().getCountry());
        try {
            LocaleManager localeManagerA = g2.b.a(context.getSystemService(g2.b.e()));
            if (localeManagerA == null || localeManagerA.getSystemLocales().isEmpty()) {
                return y80Var;
            }
            Locale locale2 = localeManagerA.getSystemLocales().get(0);
            return new y80(locale2.getLanguage(), locale2.getCountry());
        } catch (Throwable th2) {
            u7.k.C.f33314h.d("AdUtil.getSystemDefaultLocale", th2);
            return y80Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    public static final boolean K(View view) {
        Activity activity;
        View rootView = view.getRootView();
        if (rootView == null) {
            activity = null;
        } else {
            Context context = rootView.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
        }
        if (activity == null) {
            return false;
        }
        Window window = activity.getWindow();
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        return (attributes == null || (attributes.flags & 524288) == 0) ? false : true;
    }

    public static final void L(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        Bundle extras = intent.getExtras() != null ? intent.getExtras() : new Bundle();
        extras.putBinder("android.support.customtabs.extra.SESSION", null);
        extras.putString("com.android.browser.application_id", context.getPackageName());
        intent.putExtras(extras);
    }

    public static final String M(Context context) {
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        return x(y(context));
    }

    public static final String N() {
        StringBuilder sb2 = new StringBuilder(256);
        sb2.append("Mozilla/5.0 (Linux; U; Android");
        String str = Build.VERSION.RELEASE;
        if (str != null) {
            sb2.append(" ");
            sb2.append(str);
        }
        sb2.append("; ");
        sb2.append(Locale.getDefault());
        String str2 = Build.DEVICE;
        if (str2 != null) {
            sb2.append("; ");
            sb2.append(str2);
            String str3 = Build.DISPLAY;
            if (str3 != null) {
                sb2.append(" Build/");
                sb2.append(str3);
            }
        }
        sb2.append(") AppleWebKit/533 Version/4.0 Safari/533");
        return sb2.toString();
    }

    public static final String O() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        return str2.startsWith(str) ? str2 : a4.a.j(new StringBuilder(s.f0.h(1, str) + str2.length()), str, " ", str2);
    }

    public static final HashMap P(String str) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                HashSet hashSet = new HashSet();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                if (jSONArrayOptJSONArray != null) {
                    for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i4);
                        if (strOptString != null) {
                            hashSet.add(strOptString);
                        }
                    }
                    map.put(next, hashSet);
                }
            }
            return map;
        } catch (JSONException e10) {
            u7.k.C.f33314h.d("AdUtil.getMapOfFileNamesToKeysFromJsonString", e10);
            return map;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.view.ViewParent] */
    public static final long Q(View view) {
        float f10;
        float fMin = Float.MAX_VALUE;
        do {
            boolean z2 = view instanceof View;
            f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            if (!z2) {
                break;
            }
            View view2 = (View) view;
            fMin = Math.min(fMin, view2.getAlpha());
            view = view2.getParent();
        } while (fMin > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (fMin >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f10 = fMin;
        }
        return Math.round(f10 * 100.0f);
    }

    public static final int a(View view) {
        ViewParent parent = view.getParent();
        while (true) {
            if (parent == null) {
                return 0;
            }
            if (parent instanceof ScrollView) {
                return 1;
            }
            if (parent instanceof AbsListView) {
                return 2;
            }
            if (parent instanceof HorizontalScrollView) {
                return 3;
            }
            if (parent instanceof e3.n) {
                return 4;
            }
            ul ulVar = yl.f15249v9;
            v7.r rVar = v7.r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                String str = (String) rVar.f34169c.a(yl.w9);
                if (TextUtils.isEmpty(str)) {
                    continue;
                } else {
                    for (String str2 : str.split(",")) {
                        if (parent.getClass().getName().toLowerCase(Locale.ROOT).contains(str2)) {
                            return 5;
                        }
                    }
                }
            }
            parent = parent.getParent();
        }
    }

    public static final t b(Context context) {
        try {
            Object objNewInstance = context.getClassLoader().loadClass("com.google.android.gms.ads.internal.util.WorkManagerUtil").getDeclaredConstructor(null).newInstance(null);
            if (objNewInstance instanceof IBinder) {
                IBinder iBinder = (IBinder) objNewInstance;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
                return iInterfaceQueryLocalInterface instanceof t ? (t) iInterfaceQueryLocalInterface : new s(iBinder, "com.google.android.gms.ads.internal.util.IWorkManagerUtil", 0);
            }
            int i4 = z.f37050b;
            a8.m.c("Instantiated WorkManagerUtil not instance of IBinder.");
            return null;
        } catch (Exception e10) {
            u7.k.C.f33314h.d("Failed to instantiate WorkManagerUtil", e10);
            return null;
        }
    }

    public static final boolean c(Context context) {
        int i4 = wv.f14329a;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return d9.b.a(context).f1976a.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0;
    }

    public static final boolean d(Context context) {
        try {
            if (b9.b.f2205h == null) {
                b9.b.f2205h = Boolean.valueOf(b9.b.i() && context.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE"));
            }
            return b9.b.f2205h.booleanValue();
        } catch (NoSuchMethodError unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0064 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0066 A[LOOP:1: B:20:0x005a->B:25:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x0054, please report this as an issue */
    public static final boolean e(String str) {
        String str2;
        int i4;
        if (a8.j.c()) {
            ul ulVar = yl.f15216t6;
            v7.r rVar = v7.r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                String str3 = (String) rVar.f34169c.a(yl.f15246v6);
                if (str3.isEmpty()) {
                    str2 = (String) v7.r.f34166e.f34169c.a(yl.f15230u6);
                    if (str2.isEmpty()) {
                        return true;
                    }
                    for (String str4 : str2.split(";")) {
                        if (str4.equals(str)) {
                            return true;
                        }
                    }
                } else {
                    for (String str5 : str3.split(";")) {
                        if (!str5.equals(str)) {
                        }
                    }
                    str2 = (String) v7.r.f34166e.f34169c.a(yl.f15230u6);
                    if (str2.isEmpty()) {
                        return true;
                    }
                    while (i4 < r2) {
                        if (str4.equals(str)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean f(Context context) {
        try {
            context.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi");
            return false;
        } catch (ClassNotFoundException unused) {
            return true;
        } catch (Throwable th2) {
            int i4 = z.f37050b;
            a8.m.d("Error loading class.", th2);
            u7.k.C.f33314h.d("AdUtil.isLiteSdk", th2);
            return false;
        }
    }

    public static final boolean g(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (activityManager == null || keyguardManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (Process.myPid() == runningAppProcessInfo.pid) {
                    return runningAppProcessInfo.importance != 100 || keyguardManager.inKeyguardRestrictedInputMode() || (powerManager = (PowerManager) context.getSystemService("power")) == null || !powerManager.isScreenOn();
                }
            }
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    public static final boolean h(Context context) {
        try {
            Bundle bundleY = y(context);
            return TextUtils.isEmpty(x(bundleY)) && !TextUtils.isEmpty(bundleY.getString("com.google.android.gms.ads.INTEGRATION_MANAGER"));
        } catch (RemoteException unused) {
        }
    }

    public static final boolean i(Context context) {
        Window window;
        if ((context instanceof Activity) && (window = ((Activity) context).getWindow()) != null && window.getDecorView() != null) {
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            window.getDecorView().getGlobalVisibleRect(rect, null);
            window.getDecorView().getWindowVisibleDisplayFrame(rect2);
            if (rect.bottom != 0 && rect2.bottom != 0 && rect.top == rect2.top) {
                return true;
            }
        }
        return false;
    }

    public static final void j(View view, int i4) {
        String str;
        int i10;
        int iHeight;
        int iWidth;
        String str2;
        String strA;
        hq0 hq0VarQ;
        jq0 jq0VarN0;
        View childAt = view;
        int[] iArr = new int[2];
        Rect rect = new Rect();
        try {
            String packageName = childAt.getContext().getPackageName();
            if (childAt instanceof ae0) {
                childAt = ((ae0) childAt).getChildAt(0);
            }
            if (childAt instanceof f8.d) {
                str = "NATIVE";
                i10 = 1;
            } else {
                str = "UNKNOWN";
                i10 = 0;
            }
            if (childAt.getLocalVisibleRect(rect)) {
                iWidth = rect.width();
                iHeight = rect.height();
            } else {
                iHeight = 0;
                iWidth = 0;
            }
            d0 d0Var = u7.k.C.f33309c;
            long jQ = Q(childAt);
            childAt.getLocationOnScreen(iArr);
            int i11 = iArr[0];
            int i12 = iArr[1];
            String str3 = "none";
            if (!(childAt instanceof u00) || (jq0VarN0 = ((u00) childAt).n0()) == null) {
                str2 = "none";
            } else {
                str2 = jq0VarN0.f9467b;
                int iHashCode = childAt.hashCode();
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(iHashCode).length());
                sb2.append(str2);
                sb2.append(":");
                sb2.append(iHashCode);
                childAt.setContentDescription(sb2.toString());
            }
            if (!(childAt instanceof u00) || (hq0VarQ = ((u00) childAt).q()) == null) {
                strA = str;
            } else {
                strA = hq0.a(hq0VarQ.f8731b);
                i10 = hq0VarQ.f8737e;
                str3 = hq0VarQ.E;
            }
            Locale locale = Locale.US;
            String str4 = "<Ad hashCode=" + childAt.hashCode() + ", package=" + packageName + ", adNetCls=" + str3 + ", gwsQueryId=" + str2 + ", format=" + strA + ", impType=" + i10 + ", class=" + childAt.getClass().getName() + ", x=" + i11 + ", y=" + i12 + ", width=" + childAt.getWidth() + ", height=" + childAt.getHeight() + ", vWidth=" + iWidth + ", vHeight=" + iHeight + ", alpha=" + jQ + ", state=" + Integer.toString(i4, 2) + ">";
            int i13 = z.f37050b;
            a8.m.e(str4);
        } catch (Exception e10) {
            int i14 = z.f37050b;
            a8.m.d("Failure getting view location.", e10);
        }
    }

    public static final AlertDialog.Builder k(Context context) {
        e0 e0Var = u7.k.C.f33312f;
        return new AlertDialog.Builder(context, R.style.Theme.Material.Dialog.Alert);
    }

    public static final void l(Context context, hq0 hq0Var, se0 se0Var) {
        bc0 bc0VarA = se0Var.a();
        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "can_show");
        u7.k kVar = u7.k.C;
        d0 d0Var = kVar.f33309c;
        bc0VarA.v("foreground", true != g(context) ? UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION : "0");
        bc0VarA.v("fg_al", true == kVar.f33313g.n() ? UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION : "0");
        if (hq0Var != null) {
            List list = hq0Var.f8764t;
            if (!list.isEmpty()) {
                bc0VarA.v("ancn", (String) list.get(0));
            }
            bc0VarA.v("ad_format", hq0.a(hq0Var.f8731b));
        }
        bc0VarA.w();
    }

    public static final boolean m(hq0 hq0Var) {
        return ((Boolean) v7.r.f34166e.f34169c.a(yl.Bf)).booleanValue() && hq0Var != null && hq0Var.f8737e == 4;
    }

    public static final int n(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e10) {
            String strConcat = "Could not parse value:".concat(e10.toString());
            int i4 = z.f37050b;
            a8.m.f(strConcat);
            return 0;
        }
    }

    public static final HashMap o(Uri uri) {
        String encodedQuery;
        if (uri == null) {
            return null;
        }
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f15274x)).booleanValue()) {
            HashMap map = new HashMap();
            for (String str : uri.getQueryParameterNames()) {
                if (!TextUtils.isEmpty(str)) {
                    map.put(str, uri.getQueryParameter(str));
                }
            }
            return map;
        }
        HashMap map2 = new HashMap();
        if (!uri.isOpaque() && (encodedQuery = uri.getEncodedQuery()) != null) {
            int i4 = 0;
            while (true) {
                int iIndexOf = encodedQuery.indexOf(38, i4);
                int length = encodedQuery.length();
                if (iIndexOf != -1) {
                    length = iIndexOf;
                }
                int iIndexOf2 = encodedQuery.indexOf(61, i4);
                if (iIndexOf2 > length || iIndexOf2 == -1) {
                    iIndexOf2 = length;
                }
                map2.put(Uri.decode(encodedQuery.substring(i4, iIndexOf2)), iIndexOf2 == length ? "" : Uri.decode(encodedQuery.substring(iIndexOf2 + 1, length)));
                if (iIndexOf == -1) {
                    break;
                }
                i4 = iIndexOf + 1;
            }
        }
        return map2;
    }

    public static final int[] p(Activity activity) {
        View viewFindViewById;
        Window window = activity.getWindow();
        return (window == null || (viewFindViewById = window.findViewById(R.id.content)) == null) ? new int[]{0, 0} : new int[]{viewFindViewById.getWidth(), viewFindViewById.getHeight()};
    }

    public static final int[] q(Activity activity) {
        View viewFindViewById;
        Window window = activity.getWindow();
        int[] iArr = (window == null || (viewFindViewById = window.findViewById(R.id.content)) == null) ? new int[]{0, 0} : new int[]{viewFindViewById.getTop(), viewFindViewById.getBottom()};
        v7.p pVar = v7.p.f34156g;
        return new int[]{pVar.f34157a.h(activity, iArr[0]), pVar.f34157a.h(activity, iArr[1])};
    }

    public static final boolean r(View view, PowerManager powerManager, KeyguardManager keyguardManager) {
        boolean z2 = u7.k.C.f33309c.f36982e || keyguardManager == null || !keyguardManager.inKeyguardRestrictedInputMode() || K(view);
        long jQ = Q(view);
        if (view.getVisibility() == 0 && view.isShown() && ((powerManager == null || powerManager.isScreenOn()) && z2)) {
            ul ulVar = yl.f14981f2;
            v7.r rVar = v7.r.f34166e;
            wl wlVar = rVar.f34169c;
            wl wlVar2 = rVar.f34169c;
            if ((!((Boolean) wlVar.a(ulVar)).booleanValue() || view.getLocalVisibleRect(new Rect()) || view.getGlobalVisibleRect(new Rect())) && (!((Boolean) wlVar2.a(yl.f15155pc)).booleanValue() || jQ >= ((Integer) wlVar2.a(yl.f15188rc)).intValue())) {
                return true;
            }
        }
        return false;
    }

    public static final void s(Context context, Intent intent) {
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Oc)).booleanValue()) {
            try {
                context.startActivity(intent);
                return;
            } catch (Throwable unused) {
                intent.addFlags(268435456);
                context.startActivity(intent);
                return;
            }
        }
        try {
            try {
                context.startActivity(intent);
            } catch (Throwable unused2) {
                intent.addFlags(268435456);
                context.startActivity(intent);
            }
        } catch (SecurityException e10) {
            int i4 = z.f37050b;
            a8.m.g("", e10);
            u7.k.C.f33314h.d("AdUtil.startActivityWithUnknownContext", e10);
        }
    }

    public static final void t(Context context, Uri uri) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            Bundle bundle = new Bundle();
            intent.putExtras(bundle);
            L(context, intent);
            bundle.putString("com.android.browser.application_id", context.getPackageName());
            context.startActivity(intent);
            String string = uri.toString();
            StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 26);
            sb2.append("Opening ");
            sb2.append(string);
            sb2.append(" in a new browser.");
            String string2 = sb2.toString();
            int i4 = z.f37050b;
            a8.m.a(string2);
        } catch (ActivityNotFoundException e10) {
            int i10 = z.f37050b;
            a8.m.d("No browser is found.", e10);
        }
    }

    public static int u(int i4) {
        if (i4 >= 5000) {
            return i4;
        }
        if (i4 <= 0) {
            return 60000;
        }
        String strA = x8.b.a(new StringBuilder(String.valueOf(i4).length() + 86), "HTTP timeout too low: ", i4, " milliseconds. Reverting to default timeout: 60000 milliseconds.");
        int i10 = z.f37050b;
        a8.m.f(strA);
        return 60000;
    }

    public static final void v(Context context, Intent intent, se0 se0Var, String str) {
        ul ulVar = yl.f15009gf;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (!((Boolean) wlVar.a(ulVar)).booleanValue() || !(context instanceof u10)) {
            s(context, intent);
            return;
        }
        try {
            Uri data = intent.getData();
            if (data == null || data.toString() == null || !data.toString().matches((String) wlVar2.a(yl.f15056jf))) {
                s(context, intent);
                return;
            }
            ((u10) context).a(intent);
            if (!((Boolean) wlVar2.a(yl.f15024hf)).booleanValue() || se0Var == null) {
                return;
            }
            bc0 bc0VarA = se0Var.a();
            bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "hila");
            if (str == null) {
                str = "";
            }
            bc0VarA.v("gqi", str);
            bc0VarA.y();
        } catch (ActivityNotFoundException e10) {
            e = e10;
            int i4 = z.f37050b;
            a8.m.d("Error occurred while starting activity for result", e);
            u7.k.C.f33314h.d("AdUtil.startActivityForResult", e);
            s(context, intent);
        } catch (SecurityException e11) {
            e = e11;
            int i10 = z.f37050b;
            a8.m.d("Error occurred while starting activity for result", e);
            u7.k.C.f33314h.d("AdUtil.startActivityForResult", e);
            s(context, intent);
        } catch (Exception e12) {
            int i11 = z.f37050b;
            a8.m.d("Error occurred while starting activity for result", e12);
            u7.k.C.f33314h.d("AdUtil.startActivityForResult", e12);
            s(context, intent);
        }
    }

    public static boolean w(String str, AtomicReference atomicReference, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Pattern patternCompile = (Pattern) atomicReference.get();
            if (patternCompile == null || !str2.equals(patternCompile.pattern())) {
                patternCompile = Pattern.compile(str2);
                atomicReference.set(patternCompile);
            }
            return patternCompile.matcher(str).matches();
        } catch (PatternSyntaxException unused) {
            return false;
        }
    }

    public static String x(Bundle bundle) {
        if (bundle == null) {
            return "";
        }
        String string = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        return (string.matches("^ca-app-pub-[0-9]{16}~[0-9]{10}$") || string.matches("^/\\d+~.+$")) ? string : "";
    }

    public static Bundle y(Context context) {
        try {
            return d9.b.a(context).b(128, context.getPackageName()).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e10) {
            z.l("Error getting metadata", e10);
            return null;
        }
    }

    public static final void z(com.google.android.gms.common.api.internal.z zVar, Bundle bundle) {
        Intent intent = (Intent) zVar.f6057b;
        if (bundle.isEmpty()) {
            return;
        }
        int i4 = bundle.getInt("h", -1);
        if (i4 >= 0) {
            if (i4 <= 0) {
                throw new IllegalArgumentException("Invalid value for the initialHeightPx argument");
            }
            intent.putExtra("androidx.browser.customtabs.extra.INITIAL_ACTIVITY_HEIGHT_PX", i4);
            intent.putExtra("androidx.browser.customtabs.extra.ACTIVITY_HEIGHT_RESIZE_BEHAVIOR", 0);
        }
        int i10 = bundle.getInt("cbp", -1);
        if (i10 < 0 || i10 > 2) {
            return;
        }
        if (i10 < 0 || i10 > 2) {
            throw new IllegalArgumentException("Invalid value for the position argument");
        }
        intent.putExtra("androidx.browser.customtabs.extra.CLOSE_BUTTON_POSITION", i10);
    }

    public final void B(Context context, String str, HttpURLConnection httpURLConnection, int i4) {
        int iU = u(i4);
        String strA = x8.b.a(new StringBuilder(String.valueOf(iU).length() + 28), "HTTP timeout: ", iU, " milliseconds.");
        int i10 = z.f37050b;
        a8.m.e(strA);
        httpURLConnection.setConnectTimeout(iU);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setReadTimeout(iU);
        if (TextUtils.isEmpty(httpURLConnection.getRequestProperty("User-Agent"))) {
            httpURLConnection.setRequestProperty("User-Agent", E(context, str));
        }
        httpURLConnection.setUseCaches(false);
    }

    public final void C(Context context) {
        if (this.f36986i) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        yl.a(context);
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Nc)).booleanValue() || Build.VERSION.SDK_INT < 33) {
            context.getApplicationContext().registerReceiver(new lg(this, 10), intentFilter);
        } else {
            context.getApplicationContext().registerReceiver(new lg(this, 10), intentFilter, 4);
        }
        this.f36986i = true;
    }

    public final void D(Context context) {
        if (this.j) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.ads.intent.DEBUG_LOGGING_ENABLEMENT_CHANGED");
        yl.a(context);
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Nc)).booleanValue() || Build.VERSION.SDK_INT < 33) {
            context.getApplicationContext().registerReceiver(new xd(3), intentFilter);
        } else {
            context.getApplicationContext().registerReceiver(new xd(3), intentFilter, 4);
        }
        this.j = true;
    }

    public final String E(Context context, String str) {
        ul ulVar = yl.f14920bd;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            if (this.f36985h != null) {
                return this.f36985h;
            }
            String strA = A(context, str);
            if (((Boolean) rVar.f34169c.a(yl.f15011h)).booleanValue() && str == null) {
                return strA;
            }
            this.f36985h = strA;
            return strA;
        }
        synchronized (this.f36983f) {
            try {
                String str2 = this.f36984g;
                if (str2 != null) {
                    return str2;
                }
                String strA2 = A(context, str);
                if (!((Boolean) rVar.f34169c.a(yl.f15011h)).booleanValue() || str != null) {
                    this.f36984g = strA2;
                }
                return strA2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean F(String str) {
        return w(str, this.f36978a, (String) v7.r.f34166e.f34169c.a(yl.X0));
    }

    public final boolean G(String str) {
        return w(str, this.f36979b, (String) v7.r.f34166e.f34169c.a(yl.Y0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0072, code lost:
    
        if (a8.f.t() != false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int J(android.content.Context r8, android.net.Uri r9, android.os.Bundle r10) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z7.d0.J(android.content.Context, android.net.Uri, android.os.Bundle):int");
    }
}
