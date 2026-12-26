package com.google.android.gms.ads;

import a8.f;
import a8.m;
import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.webkit.WebView;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.dg0;
import com.google.android.gms.internal.ads.tx;
import com.google.android.gms.internal.ads.tx0;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.zu;
import com.unity3d.services.UnityAdsConstants;
import e9.b;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p.a;
import p.g;
import p7.p;
import p7.r;
import p7.u;
import v7.g1;
import v7.g2;
import v7.h2;
import v7.k2;
import v7.w2;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class MobileAds {
    public static final String ERROR_DOMAIN = "com.google.android.gms.ads";

    private MobileAds() {
    }

    public static void disableMediationAdapterInitialization(Context context) {
        k2 k2VarD = k2.d();
        synchronized (k2VarD.f34133i) {
            k2VarD.b(context);
            g1 g1Var = k2VarD.j;
            if (g1Var == null) {
                return;
            }
            try {
                g1Var.zzs();
            } catch (RemoteException unused) {
                m.c("Unable to disable mediation adapter initialization.");
            }
        }
    }

    public static InitializationStatus getInitializationStatus() {
        return k2.d().f();
    }

    private static String getInternalVersion() {
        k2 k2VarD = k2.d();
        synchronized (k2VarD.f34133i) {
            z.j("MobileAds.initialize() must be called prior to getting version string.", k2VarD.j != null);
            g1 g1Var = k2VarD.j;
            if (g1Var == null) {
                return "";
            }
            try {
                String strZzm = g1Var.zzm();
                if (strZzm == null) {
                    strZzm = "";
                }
                return strZzm;
            } catch (RemoteException e10) {
                m.d("Unable to get internal version.", e10);
                return "";
            }
        }
    }

    public static p getRequestConfiguration() {
        return k2.d().f34134k;
    }

    public static r getVersion() {
        k2.d();
        String[] strArrSplit = TextUtils.split("25.5.0", "\\.");
        if (strArrSplit.length != 3) {
            return new r(0, 0, 0);
        }
        try {
            return new r(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]));
        } catch (NumberFormatException unused) {
            return new r(0, 0, 0);
        }
    }

    public static void initialize(Context context) {
        k2.d().e(context, null);
    }

    public static void openAdInspector(Context context, p7.m mVar) {
        k2 k2VarD = k2.d();
        synchronized (k2VarD.f34133i) {
            k2VarD.b(context);
            g1 g1Var = k2VarD.j;
            if (g1Var == null) {
                return;
            }
            try {
                g1Var.S2(new dg0(2));
            } catch (RemoteException unused) {
                m.c("Unable to open the ad inspector.");
                if (mVar != null) {
                    mVar.a();
                }
            }
        }
    }

    public static void openDebugMenu(Context context, String str) {
        k2 k2VarD = k2.d();
        synchronized (k2VarD.f34133i) {
            z.j("MobileAds.initialize() must be called prior to opening debug menu.", k2VarD.j != null);
            g1 g1Var = k2VarD.j;
            if (g1Var == null) {
                return;
            }
            try {
                g1Var.j2(new b(context), str);
            } catch (RemoteException e10) {
                m.d("Unable to open debug menu.", e10);
            }
        }
    }

    public static boolean putPublisherFirstPartyIdEnabled(boolean z2) {
        k2 k2VarD = k2.d();
        synchronized (k2VarD.f34133i) {
            z.j("MobileAds.initialize() must be called prior to enable/disable the publisher first-party ID.", k2VarD.j != null);
            g1 g1Var = k2VarD.j;
            if (g1Var == null) {
                return false;
            }
            try {
                g1Var.f0(z2);
                return true;
            } catch (RemoteException e10) {
                String str = z2 ? "enable" : "disable";
                StringBuilder sb2 = new StringBuilder(str.length() + 40);
                sb2.append("Unable to ");
                sb2.append(str);
                sb2.append(" the publisher first-party ID.");
                m.d(sb2.toString(), e10);
                return false;
            }
        }
    }

    public static p.m registerCustomTabsSession(Context context, g gVar, String str, a aVar) {
        k2.d();
        z.d("#008 Must be called on the main UI thread.");
        tx txVarR = zu.r(context);
        if (txVarR == null) {
            m.c("Internal error, query info generator is null.");
            return null;
        }
        try {
            return (p.m) b.G1(txVarR.F2(new b(context), new b(gVar), str, new b(aVar)));
        } catch (RemoteException | IllegalArgumentException e10) {
            m.d("Unable to register custom tabs session. Error: ", e10);
            return null;
        }
    }

    public static void registerRtbAdapter(Class<? extends RtbAdapter> cls) {
        k2 k2VarD = k2.d();
        synchronized (k2VarD.f34133i) {
            g1 g1Var = k2VarD.j;
            if (g1Var == null) {
                return;
            }
            try {
                g1Var.A(cls.getCanonicalName());
            } catch (RemoteException e10) {
                m.d("Unable to register RtbAdapter", e10);
            }
        }
    }

    public static void registerWebView(WebView webView) {
        k2.d();
        z.d("#008 Must be called on the main UI thread.");
        if (webView == null) {
            m.c("The webview to be registered cannot be null.");
            return;
        }
        tx txVarR = zu.r(webView.getContext());
        if (txVarR == null) {
            m.c("Internal error, query info generator is null.");
            return;
        }
        try {
            txVarR.w(new b(webView));
        } catch (RemoteException e10) {
            m.d("", e10);
        }
    }

    public static void setAppMuted(boolean z2) {
        k2 k2VarD = k2.d();
        synchronized (k2VarD.f34133i) {
            z.j("MobileAds.initialize() must be called prior to setting app muted state.", k2VarD.j != null);
            g1 g1Var = k2VarD.j;
            if (g1Var == null) {
                return;
            }
            try {
                g1Var.F(z2);
            } catch (RemoteException e10) {
                m.d("Unable to set app mute state.", e10);
            }
        }
    }

    public static void setAppVolume(float f10) {
        k2 k2VarD = k2.d();
        k2VarD.getClass();
        boolean z2 = true;
        z.a("The app volume must be a value between 0 and 1 inclusive.", f10 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f10 <= 1.0f);
        synchronized (k2VarD.f34133i) {
            if (k2VarD.j == null) {
                z2 = false;
            }
            z.j("MobileAds.initialize() must be called prior to setting the app volume.", z2);
            g1 g1Var = k2VarD.j;
            if (g1Var == null) {
                return;
            }
            try {
                g1Var.M0(f10);
            } catch (RemoteException e10) {
                m.d("Unable to set app volume.", e10);
            }
        }
    }

    private static void setPlugin(String str) {
        k2 k2VarD = k2.d();
        synchronized (k2VarD.f34133i) {
            z.j("MobileAds.initialize() must be called prior to setting the plugin.", k2VarD.j != null);
            g1 g1Var = k2VarD.j;
            if (g1Var == null) {
                return;
            }
            try {
                g1Var.y(str);
            } catch (RemoteException e10) {
                m.d("Unable to set plugin.", e10);
            }
        }
    }

    public static void setRequestConfiguration(p pVar) {
        k2 k2VarD = k2.d();
        k2VarD.getClass();
        z.a("Null passed to setRequestConfiguration.", pVar != null);
        synchronized (k2VarD.f34133i) {
            try {
                p pVar2 = k2VarD.f34134k;
                k2VarD.f34134k = pVar;
                g1 g1Var = k2VarD.j;
                if (g1Var == null) {
                    return;
                }
                if (pVar2.f29755a != pVar.f29755a && g1Var != null) {
                    try {
                        g1Var.U3(new w2(pVar));
                    } catch (RemoteException e10) {
                        m.d("Unable to set request configuration parcel.", e10);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Deprecated
    public static void startPreload(Context context, List<j8.b> list, j8.a aVar) {
        Status status;
        k2 k2VarD = k2.d();
        k2VarD.getClass();
        boolean z2 = false;
        yl.a(context);
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        for (j8.b bVar : list) {
            String strValueOf = String.valueOf(bVar.a());
            String str = bVar.f24901a;
            String strJ = a4.a.j(new StringBuilder(strValueOf.length() + 1 + String.valueOf(str).length()), strValueOf, "#", str);
            tx0 tx0Var = f.f287b;
            map.put(strJ, Integer.valueOf(((Integer) (map.containsKey(strJ) ? map.get(strJ) : 0)).intValue() + 1));
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (((Integer) ((Map.Entry) it.next()).getValue()).intValue() > 1) {
                hashSet.add("Preload configurations include duplicated ad unit IDs and ad format combinations");
                z2 = true;
                break;
            }
        }
        HashMap map2 = new HashMap();
        for (j8.b bVar2 : list) {
            p7.a aVarA = bVar2.a();
            if (k2.f34123l.contains(bVar2.a())) {
                tx0 tx0Var2 = f.f287b;
                map2.put(aVarA, Integer.valueOf(((Integer) (map2.containsKey(aVarA) ? map2.get(aVarA) : 0)).intValue() + 1));
                int i4 = bVar2.f24904d;
                if (i4 > 15) {
                    Locale locale = Locale.US;
                    hashSet.add("Preload configurations' buffer size exceeds the maximum limit 15 for " + aVarA.name());
                } else if (i4 < 0) {
                    Locale locale2 = Locale.US;
                    hashSet.add("Preload configurations' buffer size less than 0 for " + aVarA.name());
                }
            } else {
                hashSet.add("PreloadConfiguration ad format is not supported:".concat(String.valueOf(bVar2.a())));
            }
            z2 = true;
        }
        EnumMap enumMap = new EnumMap(p7.a.class);
        p7.a aVar2 = p7.a.APP_OPEN_AD;
        ul ulVar = yl.K5;
        v7.r rVar = v7.r.f34166e;
        enumMap.put(aVar2, (Integer) rVar.f34169c.a(ulVar));
        enumMap.put(p7.a.INTERSTITIAL, (Integer) rVar.f34169c.a(yl.I5));
        enumMap.put(p7.a.REWARDED, (Integer) rVar.f34169c.a(yl.J5));
        for (Map.Entry entry : map2.entrySet()) {
            p7.a aVar3 = (p7.a) entry.getKey();
            int iIntValue = ((Integer) entry.getValue()).intValue();
            tx0 tx0Var3 = f.f287b;
            Integer num = (Integer) (enumMap.containsKey(aVar3) ? enumMap.get(aVar3) : 0);
            if (iIntValue > num.intValue()) {
                Locale locale3 = Locale.US;
                hashSet.add("Preload configurations' size exceeds the maximum limit " + num + " for " + aVar3.name());
                z2 = true;
            }
        }
        if (z2) {
            StringBuilder sb2 = new StringBuilder();
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                sb2.append((String) it2.next());
                if (it2.hasNext()) {
                    sb2.append(", ");
                }
            }
            String string = sb2.toString();
            m.c(string);
            status = new Status(13, string, null, null);
        } else {
            status = Status.f5936e;
        }
        String str2 = status.f5939b;
        if (str2 == null) {
            str2 = "";
        }
        z.a(str2, status.e());
        synchronized (k2VarD.f34129e) {
            ArrayList arrayList = new ArrayList();
            Iterator<j8.b> it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList.add(f.r(context, it3.next()));
            }
            try {
                u.c(context).w2(arrayList, new h2("com.google.android.gms.ads.internal.client.IAdPreloadCallback"));
            } catch (RemoteException e10) {
                m.d("Unable to start preload.", e10);
            }
        }
    }

    private static void stop() {
        k2 k2VarD = k2.d();
        synchronized (k2VarD.f34128d) {
            k2VarD.f34132h = false;
            k2VarD.f34131g = false;
            k2VarD.f34130f.clear();
        }
        synchronized (k2VarD.f34133i) {
            try {
                g1 g1Var = k2VarD.j;
                if (g1Var != null) {
                    g1Var.z();
                }
            } catch (RemoteException e10) {
                m.d("Unable to stop the SDK.", e10);
            }
            k2VarD.j = null;
            g2 g2Var = k2VarD.f34125a;
            if (g2Var != null) {
                g2Var.q();
                k2VarD.f34125a = null;
            }
            g2 g2Var2 = k2VarD.f34126b;
            if (g2Var2 != null) {
                g2Var2.q();
                k2VarD.f34126b = null;
            }
            g2 g2Var3 = k2VarD.f34127c;
            if (g2Var3 != null) {
                g2Var3.q();
                k2VarD.f34127c = null;
            }
        }
    }

    public static void initialize(Context context, OnInitializationCompleteListener onInitializationCompleteListener) {
        k2.d().e(context, onInitializationCompleteListener);
    }
}
