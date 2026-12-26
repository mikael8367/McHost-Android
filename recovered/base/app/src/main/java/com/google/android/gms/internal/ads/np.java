package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.IBinder;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class np implements tp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ np f10956b = new np(20);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ np f10957c = new np(21);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ np f10958d = new np(22);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ np f10959e = new np(23);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ np f10960f = new np(24);
    public static final /* synthetic */ np C = new np(27);

    public /* synthetic */ np(int i4) {
        this.f10961a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01b5  */
    private final void a(Object obj, Map map) {
        yz yzVar;
        pz pzVar;
        yz b00Var;
        u00 u00Var = (u00) obj;
        if (a8.m.j(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            a8.m.a("Precache GMSG: ".concat(jSONObject.toString()));
        }
        qz qzVar = u7.k.C.A;
        if (map.containsKey("abort")) {
            if (qzVar.a(u00Var)) {
                return;
            }
            a8.m.f("Precache abort but no precache task running.");
            return;
        }
        String str = (String) map.get("src");
        Integer numB = b("periodicReportIntervalMs", map);
        b("exoPlayerRenderingIntervalMs", map);
        b("exoPlayerIdleIntervalMs", map);
        dz dzVar = new dz((String) map.get("flags"));
        pz pzVar2 = null;
        int i4 = 0;
        if (str != null) {
            String[] strArr = {str};
            String str2 = (String) map.get("demuxed");
            if (str2 != null) {
                try {
                    JSONArray jSONArray = new JSONArray(str2);
                    String[] strArr2 = new String[jSONArray.length()];
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        strArr2[i10] = jSONArray.getString(i10);
                    }
                    strArr = strArr2;
                } catch (JSONException unused) {
                    a8.m.f("Malformed demuxed URL list for precache: ".concat(str2));
                    strArr = null;
                }
            }
            if (strArr == null) {
                strArr = new String[]{str};
            }
            if (dzVar.f7474k) {
                ArrayList arrayList = qzVar.f12196a;
                int size = arrayList.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        pzVar = null;
                        break;
                    }
                    Object obj2 = arrayList.get(i11);
                    i11++;
                    pzVar = (pz) obj2;
                    if (pzVar.f11793b == u00Var && str.equals(pzVar.f11795d)) {
                        break;
                    }
                }
            } else {
                ArrayList arrayList2 = qzVar.f12196a;
                int size2 = arrayList2.size();
                int i12 = 0;
                do {
                    if (i12 >= size2) {
                        pzVar = null;
                        break;
                    } else {
                        Object obj3 = arrayList2.get(i12);
                        i12++;
                        pzVar = (pz) obj3;
                    }
                } while (pzVar.f11793b != u00Var);
            }
            if (pzVar != null) {
                a8.m.f("Precache task is already running.");
                return;
            }
            if (u00Var.zzk() == null) {
                a8.m.f("Precache requires a dependency provider.");
                return;
            }
            Integer numB2 = b("player", map);
            if (numB2 == null) {
                numB2 = 0;
            }
            if (numB != null) {
                u00Var.z0(numB.intValue());
            }
            int iIntValue = numB2.intValue();
            Object obj4 = u00Var.zzk().f33226b;
            if (iIntValue > 0) {
                int i13 = k00.R.get();
                if (i13 < dzVar.f7471g) {
                    c00 c00Var = new c00(u00Var);
                    k00 k00Var = new k00(u00Var.getContext(), dzVar, (u00) c00Var.f15471c.get(), null);
                    int i14 = z7.z.f37050b;
                    a8.m.e("ExoPlayerAdapter initialized.");
                    c00Var.f6730d = k00Var;
                    k00Var.F = c00Var;
                    b00Var = c00Var;
                } else {
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15192s)).booleanValue()) {
                        i13 = b00.K.get();
                    }
                    b00Var = i13 < dzVar.f7466b ? new b00(u00Var, dzVar) : new a00(u00Var);
                }
            } else {
                zz zzVar = new zz(u00Var);
                File cacheDir = zzVar.f15469a.getCacheDir();
                if (cacheDir == null) {
                    int i15 = z7.z.f37050b;
                    a8.m.f("Context.getCacheDir() returned null");
                    b00Var = zzVar;
                } else {
                    File file = new File(new File(cacheDir, "admobVideoStreams").getPath());
                    zzVar.f15868d = file;
                    if (!file.isDirectory() && !file.mkdirs()) {
                        String strValueOf = String.valueOf(file.getAbsolutePath());
                        int i16 = z7.z.f37050b;
                        a8.m.f("Could not create preload cache directory at ".concat(strValueOf));
                        zzVar.f15868d = null;
                        b00Var = zzVar;
                    } else if (file.setReadable(true, false)) {
                        b00Var = zzVar;
                        if (!file.setExecutable(true, false)) {
                            String strValueOf2 = String.valueOf(file.getAbsolutePath());
                            int i17 = z7.z.f37050b;
                            a8.m.f("Could not set cache file permissions at ".concat(strValueOf2));
                            zzVar.f15868d = null;
                            b00Var = zzVar;
                        }
                    } else {
                        String strValueOf3 = String.valueOf(file.getAbsolutePath());
                        int i18 = z7.z.f37050b;
                        a8.m.f("Could not set cache file permissions at ".concat(strValueOf3));
                        zzVar.f15868d = null;
                        b00Var = zzVar;
                    }
                }
            }
            new pz(u00Var, b00Var, str, strArr).w();
            yzVar = b00Var;
        } else {
            ArrayList arrayList3 = qzVar.f12196a;
            int size3 = arrayList3.size();
            while (i4 < size3) {
                Object obj5 = arrayList3.get(i4);
                i4++;
                pz pzVar3 = (pz) obj5;
                if (pzVar3.f11793b == u00Var) {
                    pzVar2 = pzVar3;
                    break;
                }
            }
            if (pzVar2 == null) {
                a8.m.f("Precache must specify a source.");
                return;
            }
            yzVar = pzVar2.f11794c;
        }
        Integer numB3 = b("minBufferMs", map);
        if (numB3 != null) {
            yzVar.m(numB3.intValue());
        }
        Integer numB4 = b("maxBufferMs", map);
        if (numB4 != null) {
            yzVar.l(numB4.intValue());
        }
        Integer numB5 = b("bufferForPlaybackMs", map);
        if (numB5 != null) {
            yzVar.n(numB5.intValue());
        }
        Integer numB6 = b("bufferForPlaybackAfterRebufferMs", map);
        if (numB6 != null) {
            yzVar.o(numB6.intValue());
        }
    }

    public static final Integer b(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt((String) map.get(str)));
        } catch (NumberFormatException unused) {
            String str2 = (String) map.get(str);
            String strQ = s.f0.q(new StringBuilder(str.length() + 39 + String.valueOf(str2).length()), "Precache invalid numeric parameter '", str, "': ", str2);
            int i4 = z7.z.f37050b;
            a8.m.f(strQ);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0327  */
    /* JADX WARN: Code duplicated, block: B:107:0x034a  */
    /* JADX WARN: Code duplicated, block: B:108:0x034d  */
    /* JADX WARN: Code duplicated, block: B:275:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:276:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:279:0x0710  */
    /* JADX WARN: Code duplicated, block: B:439:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:86:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x0302  */
    /* JADX WARN: Code duplicated, block: B:92:0x030b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0314  */
    /* JADX WARN: Code duplicated, block: B:98:0x031d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.tp
    public final void e(Object obj, Map map) {
        JSONObject jSONObjectZzc;
        JSONObject jSONObjectMo46zzd;
        fl0 fl0Var;
        fl0 fl0Var2;
        fl0 fl0Var3;
        String str;
        String str2;
        f41 f41Var;
        n6.d dVar;
        m41 m41Var;
        uj0 uj0Var;
        char c10;
        Intent uri;
        Intent intent;
        ResolveInfo resolveInfoResolveActivity;
        boolean z2;
        String[] strArrSplit;
        char c11 = 0;
        int i4 = 0;
        int i10 = 1;
        switch (this.f10961a) {
            case 0:
                u00 u00Var = (u00) obj;
                WindowManager windowManager = (WindowManager) u00Var.getContext().getSystemService("window");
                z7.d0 d0Var = u7.k.C.f33309c;
                DisplayMetrics displayMetrics = new DisplayMetrics();
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                int i11 = displayMetrics.widthPixels;
                int i12 = displayMetrics.heightPixels;
                int[] iArr = new int[2];
                HashMap map2 = new HashMap();
                ((View) u00Var).getLocationInWindow(iArr);
                map2.put("xInPixels", Integer.valueOf(iArr[0]));
                a4.a.o(iArr[1], map2, "yInPixels", i11, "windowWidthInPixels");
                map2.put("windowHeightInPixels", Integer.valueOf(i12));
                u00Var.c("locationReady", map2);
                int i13 = z7.z.f37050b;
                a8.m.f("GET LOCATION COMPILED");
                return;
            case 1:
                u00 u00Var2 = (u00) obj;
                wn wnVarQ0 = u00Var2.Q0();
                if (wnVarQ0 == null || (jSONObjectZzc = wnVarQ0.zzc()) == null) {
                    u00Var2.e("nativeAdViewSignalsReady", new JSONObject());
                    return;
                } else {
                    u00Var2.e("nativeAdViewSignalsReady", jSONObjectZzc);
                    return;
                }
            case 2:
                u00 u00Var3 = (u00) obj;
                wn wnVarQ1 = u00Var3.Q0();
                if (wnVarQ1 == null || (jSONObjectMo46zzd = wnVarQ1.mo46zzd()) == null) {
                    u00Var3.e("nativeClickMetaReady", new JSONObject());
                    return;
                } else {
                    u00Var3.e("nativeClickMetaReady", jSONObjectMo46zzd);
                    return;
                }
            case 3:
                u00 u00Var4 = (u00) obj;
                com.google.android.gms.common.api.internal.r rVar = u7.k.C.f33324s;
                Context context = u00Var4.getContext();
                synchronized (rVar) {
                    rVar.f6035d = u00Var4;
                    if (!rVar.c(context)) {
                        rVar.e("Unable to bind", "on_play_store_bind");
                        return;
                    }
                    HashMap map3 = new HashMap();
                    map3.put(HandleInvocationsFromAdViewer.KEY_ACTION, "fetch_completed");
                    rVar.f("on_play_store_bind", map3);
                    return;
                }
            case 4:
                u00 u00Var5 = (u00) obj;
                if (TextUtils.isEmpty((CharSequence) map.get("appId"))) {
                    z7.z.k("Missing App Id, cannot show LMD Overlay without it");
                    return;
                }
                g41 g41Var = new g41();
                g41Var.f8180c = 8388691;
                byte b10 = (byte) (g41Var.f8184g | 1);
                g41Var.f8181d = -1.0f;
                g41Var.f8184g = (byte) (((byte) (((byte) (((byte) (b10 | 2)) | 4)) | 8)) | 16);
                g41Var.f8179b = (String) map.get("appId");
                g41Var.f8182e = u00Var5.getWidth();
                g41Var.f8184g = (byte) (g41Var.f8184g | 32);
                IBinder windowToken = u00Var5.B().getWindowToken();
                if (windowToken == null) {
                    throw new NullPointerException("Null windowToken");
                }
                g41Var.f8178a = windowToken;
                if (map.containsKey("gravityX") && map.containsKey("gravityY")) {
                    g41Var.f8180c = Integer.parseInt((String) map.get("gravityY")) | Integer.parseInt((String) map.get("gravityX"));
                    g41Var.f8184g = (byte) (g41Var.f8184g | 1);
                } else {
                    g41Var.f8180c = 81;
                    g41Var.f8184g = (byte) (g41Var.f8184g | 1);
                }
                if (map.containsKey("verticalMargin")) {
                    g41Var.f8181d = Float.parseFloat((String) map.get("verticalMargin"));
                    g41Var.f8184g = (byte) (g41Var.f8184g | 2);
                } else {
                    g41Var.f8181d = 0.02f;
                    g41Var.f8184g = (byte) (g41Var.f8184g | 2);
                }
                if (map.containsKey("enifd")) {
                    g41Var.f8183f = (String) map.get("enifd");
                }
                try {
                    u7.k.C.f33324s.d(u00Var5, g41Var.a());
                    return;
                } catch (NullPointerException e10) {
                    u7.k.C.f33314h.d("DefaultGmsgHandlers.ShowLMDOverlay", e10);
                    z7.z.k("Missing parameters for LMD Overlay show request");
                    return;
                }
            case 5:
                com.google.android.gms.common.api.internal.r rVar2 = u7.k.C.f33324s;
                if (!rVar2.f6032a || (fl0Var = (fl0) rVar2.f6036e) == null) {
                    z7.z.k("LastMileDelivery not connected");
                    return;
                } else {
                    ((m41) fl0Var.f8039b).a(rVar2.g(), (n6.d) rVar2.f6037f, 1);
                    rVar2.f("onLMDOverlayExpand", new HashMap());
                    return;
                }
            case 6:
                com.google.android.gms.common.api.internal.r rVar3 = u7.k.C.f33324s;
                if (!rVar3.f6032a || (fl0Var2 = (fl0) rVar3.f6036e) == null) {
                    z7.z.k("LastMileDelivery not connected");
                    return;
                } else {
                    ((m41) fl0Var2.f8039b).a(rVar3.g(), (n6.d) rVar3.f6037f, 2);
                    rVar3.f("onLMDOverlayCollapse", new HashMap());
                    return;
                }
            case 7:
                com.google.android.gms.common.api.internal.r rVar4 = u7.k.C.f33324s;
                if (!rVar4.f6032a || (fl0Var3 = (fl0) rVar4.f6036e) == null) {
                    z7.z.k("LastMileDelivery not connected");
                    return;
                }
                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f15172qd)).booleanValue() || TextUtils.isEmpty((String) rVar4.f6034c)) {
                    String str3 = (String) rVar4.f6033b;
                    if (str3 != null) {
                        str2 = str3;
                        str = null;
                    } else {
                        rVar4.e("Missing session token and/or appId", "onLMDupdate");
                        str = null;
                    }
                    f41Var = new f41(str2, str);
                    dVar = (n6.d) rVar4.f6037f;
                    m41Var = (m41) fl0Var3.f8039b;
                    uj0Var = m41Var.f10466a;
                    if (uj0Var == null) {
                        m41.f10464c.c("error: %s", "Play Store not found.");
                        return;
                    } else {
                        if (m41.c(dVar, "Failed to apply OverlayDisplayDismissRequest: missing appId and sessionToken.", Arrays.asList(str2, str))) {
                            uj0Var.f(new yo0(9, uj0Var, new s1(12, m41Var, f41Var, dVar)));
                            return;
                        }
                        return;
                    }
                }
                str = (String) rVar4.f6034c;
                str2 = null;
                f41Var = new f41(str2, str);
                dVar = (n6.d) rVar4.f6037f;
                m41Var = (m41) fl0Var3.f8039b;
                uj0Var = m41Var.f10466a;
                if (uj0Var == null) {
                    m41.f10464c.c("error: %s", "Play Store not found.");
                    return;
                } else {
                    if (m41.c(dVar, "Failed to apply OverlayDisplayDismissRequest: missing appId and sessionToken.", Arrays.asList(str2, str))) {
                        return;
                    }
                    uj0Var.f(new yo0(9, uj0Var, new s1(12, m41Var, f41Var, dVar)));
                    return;
                }
            case 8:
                u00 u00Var6 = (u00) obj;
                try {
                    uy0 uy0VarF = uy0.f(u00Var6.getContext());
                    uy0VarF.getClass();
                    synchronized (uy0.class) {
                        uy0VarF.c(false);
                        break;
                    }
                    vy0.f(u00Var6.getContext()).g();
                    wy0.d(u00Var6.getContext()).l();
                    return;
                } catch (IOException e11) {
                    u7.k.C.f33314h.d("DefaultGmsgHandlers.ResetPaid", e11);
                    return;
                }
            case 9:
                u00 u00Var7 = (u00) obj;
                try {
                    String str4 = (String) map.get("enabled");
                    np npVar = sp.f12872a;
                    if (!r41.J(str4, AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE) && !r41.J(str4, "false")) {
                        return;
                    }
                    ry0 ry0VarH = ry0.h(u00Var7.getContext());
                    boolean z8 = Boolean.parseBoolean(str4);
                    ry0VarH.getClass();
                    synchronized (ry0.class) {
                        try {
                            ((u50) ry0VarH.f12567b).x(Boolean.valueOf(z8), "paidv2_user_option");
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return;
                } catch (IOException e12) {
                    u7.k.C.f33314h.d("DefaultGmsgHandlers.SetPaidv2PersonalizationEnabled", e12);
                    return;
                }
            case 10:
                u00 u00Var8 = (u00) obj;
                try {
                    JSONObject jSONObject = new JSONObject((String) map.get("args"));
                    Iterator<String> itKeys = jSONObject.keys();
                    SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(u00Var8.getContext()).edit();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object obj2 = jSONObject.get(next);
                        if (obj2 instanceof Integer) {
                            editorEdit.putInt(next, ((Integer) obj2).intValue());
                        } else if (obj2 instanceof Long) {
                            editorEdit.putLong(next, ((Long) obj2).longValue());
                        } else if (obj2 instanceof Double) {
                            editorEdit.putFloat(next, ((Double) obj2).floatValue());
                        } else if (obj2 instanceof Float) {
                            editorEdit.putFloat(next, ((Float) obj2).floatValue());
                        } else if (obj2 instanceof Boolean) {
                            editorEdit.putBoolean(next, ((Boolean) obj2).booleanValue());
                        } else if (obj2 instanceof String) {
                            editorEdit.putString(next, (String) obj2);
                        }
                    }
                    editorEdit.apply();
                    return;
                } catch (JSONException e13) {
                    u7.k.C.f33314h.d("GMSG write local storage KV pairs handler", e13);
                    return;
                }
            case 11:
                u00 u00Var9 = (u00) obj;
                try {
                    JSONArray jSONArray = new JSONArray((String) map.get("args"));
                    SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(u00Var9.getContext()).edit();
                    for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                        editorEdit2.remove(jSONArray.getString(i14));
                    }
                    editorEdit2.apply();
                    return;
                } catch (JSONException e14) {
                    u7.k.C.f33314h.d("GMSG clear local storage keys handler", e14);
                    return;
                }
            case 12:
                u00 u00Var10 = (u00) obj;
                if (u00Var10.e0() != null) {
                    ((fp0) u00Var10.e0()).i4(3);
                }
                y7.d dVarL0 = u00Var10.l0();
                if (dVarL0 != null) {
                    dVarL0.c();
                    return;
                }
                y7.d dVarS0 = u00Var10.s0();
                if (dVarS0 != null) {
                    dVarS0.c();
                    return;
                } else {
                    int i15 = z7.z.f37050b;
                    a8.m.f("A GMSG tried to close something that wasn't an overlay.");
                    return;
                }
            case 13:
                ((u00) obj).j0(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(map.get("custom_close")));
                return;
            case 14:
                String strValueOf = String.valueOf((String) map.get("string"));
                int i16 = z7.z.f37050b;
                a8.m.e("Received log message: ".concat(strValueOf));
                return;
            case 15:
                wn wnVarQ2 = ((u00) obj).Q0();
                if (wnVarQ2 != null) {
                    wnVarQ2.mo43zza();
                    return;
                }
                return;
            case 16:
                ((u00) obj).V0(!Boolean.parseBoolean((String) map.get("disabled")));
                return;
            case 17:
                u00 u00Var11 = (u00) obj;
                String str5 = (String) map.get(HandleInvocationsFromAdViewer.KEY_ACTION);
                if ("pause".equals(str5)) {
                    u00Var11.k();
                    return;
                } else {
                    if ("resume".equals(str5)) {
                        u00Var11.n();
                        return;
                    }
                    return;
                }
            case 18:
                u00 u00Var12 = (u00) obj;
                if (map.containsKey("start")) {
                    o10 o10VarP = u00Var12.P();
                    synchronized (o10VarP.f11100d) {
                        break;
                    }
                    o10VarP.Z++;
                    o10VarP.A();
                    return;
                }
                if (map.containsKey("stop")) {
                    o10 o10VarP2 = u00Var12.P();
                    o10VarP2.Z--;
                    o10VarP2.A();
                    return;
                } else {
                    if (map.containsKey("cancel")) {
                        o10 o10VarP3 = u00Var12.P();
                        pj pjVar = o10VarP3.f11096b;
                        if (pjVar != null) {
                            pjVar.b(10005);
                        }
                        o10VarP3.Y = true;
                        o10VarP3.J = 10004;
                        o10VarP3.K = "Page loaded delay cancel.";
                        o10VarP3.A();
                        o10VarP3.f11094a.destroy();
                        return;
                    }
                    return;
                }
            case 19:
                u00 u00Var13 = (u00) obj;
                if (map.containsKey("start")) {
                    u00Var13.A0(true);
                }
                if (map.containsKey("stop")) {
                    u00Var13.A0(false);
                    return;
                }
                return;
            case 20:
                u00 u00Var14 = (u00) obj;
                np npVar2 = sp.f12872a;
                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.L9)).booleanValue()) {
                    int i17 = z7.z.f37050b;
                    a8.m.f("canOpenAppGmsgHandler disabled.");
                    return;
                }
                String str6 = (String) map.get("package_name");
                if (TextUtils.isEmpty(str6)) {
                    int i18 = z7.z.f37050b;
                    a8.m.f("Package name missing in canOpenApp GMSG.");
                    return;
                }
                HashMap map4 = new HashMap();
                Boolean boolValueOf = Boolean.valueOf(u00Var14.getContext().getPackageManager().getLaunchIntentForPackage(str6) != null);
                map4.put(str6, boolValueOf);
                StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 13 + boolValueOf.toString().length());
                sb2.append("/canOpenApp;");
                sb2.append(str6);
                sb2.append(";");
                sb2.append(boolValueOf);
                z7.z.k(sb2.toString());
                u00Var14.c("openableApp", map4);
                return;
            case 21:
                u00 u00Var15 = (u00) obj;
                np npVar3 = sp.f12872a;
                PackageManager packageManager = u00Var15.getContext().getPackageManager();
                try {
                    try {
                        JSONArray jSONArray2 = new JSONObject((String) map.get("data")).getJSONArray("intents");
                        JSONObject jSONObject2 = new JSONObject();
                        int i19 = 0;
                        while (i19 < jSONArray2.length()) {
                            try {
                                JSONObject jSONObject3 = jSONArray2.getJSONObject(i19);
                                String strOptString = jSONObject3.optString("id");
                                String strOptString2 = jSONObject3.optString("u");
                                String strOptString3 = jSONObject3.optString("i");
                                String strOptString4 = jSONObject3.optString("m");
                                String strOptString5 = jSONObject3.optString("p");
                                String strOptString6 = jSONObject3.optString("c");
                                String strOptString7 = jSONObject3.optString("intent_url");
                                try {
                                    try {
                                        if (!TextUtils.isEmpty(strOptString7)) {
                                            try {
                                                uri = Intent.parseUri(strOptString7, i4);
                                                i4 = i4;
                                            } catch (URISyntaxException e15) {
                                                String strValueOf2 = String.valueOf(strOptString7);
                                                int i20 = z7.z.f37050b;
                                                a8.m.d("Error parsing the url: ".concat(strValueOf2), e15);
                                                uri = null;
                                            }
                                            if (uri == null) {
                                                uri = new Intent();
                                                if (!TextUtils.isEmpty(strOptString2)) {
                                                    uri.setData(Uri.parse(strOptString2));
                                                }
                                                if (!TextUtils.isEmpty(strOptString3)) {
                                                    uri.setAction(strOptString3);
                                                }
                                                if (!TextUtils.isEmpty(strOptString4)) {
                                                    uri.setType(strOptString4);
                                                }
                                                if (!TextUtils.isEmpty(strOptString5)) {
                                                    uri.setPackage(strOptString5);
                                                }
                                                if (!TextUtils.isEmpty(strOptString6)) {
                                                    strArrSplit = strOptString6.split("/", 2);
                                                    if (strArrSplit.length == 2) {
                                                        uri.setComponent(new ComponentName(strArrSplit[i4], strArrSplit[1]));
                                                    }
                                                }
                                            }
                                            intent = uri;
                                            c10 = 0;
                                            resolveInfoResolveActivity = packageManager.resolveActivity(intent, 65536);
                                            if (resolveInfoResolveActivity != null) {
                                                z2 = 1;
                                            } else {
                                                z2 = i4;
                                            }
                                            jSONObject2.put(strOptString, z2);
                                            i19++;
                                            c11 = c10;
                                            i4 = i4;
                                        }
                                        jSONObject2.put(strOptString, z2);
                                    } catch (JSONException e16) {
                                        int i21 = z7.z.f37050b;
                                        a8.m.d("Error constructing openable urls response.", e16);
                                    }
                                    resolveInfoResolveActivity = packageManager.resolveActivity(intent, 65536);
                                } catch (NullPointerException e17) {
                                    u7.k.C.f33314h.d(intent.toString(), e17);
                                    resolveInfoResolveActivity = null;
                                }
                                uri = null;
                                if (uri == null) {
                                    uri = new Intent();
                                    if (!TextUtils.isEmpty(strOptString2)) {
                                        uri.setData(Uri.parse(strOptString2));
                                    }
                                    if (!TextUtils.isEmpty(strOptString3)) {
                                        uri.setAction(strOptString3);
                                    }
                                    if (!TextUtils.isEmpty(strOptString4)) {
                                        uri.setType(strOptString4);
                                    }
                                    if (!TextUtils.isEmpty(strOptString5)) {
                                        uri.setPackage(strOptString5);
                                    }
                                    if (!TextUtils.isEmpty(strOptString6)) {
                                        strArrSplit = strOptString6.split("/", 2);
                                        if (strArrSplit.length == 2) {
                                            uri.setComponent(new ComponentName(strArrSplit[i4], strArrSplit[1]));
                                        }
                                    }
                                }
                                intent = uri;
                                c10 = 0;
                                if (resolveInfoResolveActivity != null) {
                                    z2 = 1;
                                } else {
                                    z2 = i4;
                                }
                            } catch (JSONException e18) {
                                c10 = c11;
                                i4 = i4;
                                int i22 = z7.z.f37050b;
                                a8.m.d("Error parsing the intent data.", e18);
                            }
                            i19++;
                            c11 = c10;
                            i4 = i4;
                            break;
                        }
                        u00Var15.e("openableIntents", jSONObject2);
                        return;
                    } catch (JSONException unused) {
                        u00Var15.e("openableIntents", new JSONObject());
                        return;
                    }
                } catch (JSONException unused2) {
                    u00Var15.e("openableIntents", new JSONObject());
                    return;
                }
            case 22:
                u00 u00Var16 = (u00) obj;
                np npVar4 = sp.f12872a;
                String str7 = (String) map.get("u");
                if (str7 == null) {
                    int i23 = z7.z.f37050b;
                    a8.m.f("URL missing from httpTrack GMSG.");
                    return;
                } else if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f14995g)).booleanValue() || !str7.isEmpty()) {
                    new z7.u(u00Var16.getContext(), u00Var16.zzs().f274a, str7, u00Var16.q() != null ? u00Var16.q().f8773x0 : null).w();
                    return;
                } else {
                    int i24 = z7.z.f37050b;
                    a8.m.f("URL is empty from httpTrack GMSG.");
                    return;
                }
            case 23:
                u00 u00Var17 = (u00) obj;
                np npVar5 = sp.f12872a;
                String str8 = (String) map.get("tx");
                String str9 = (String) map.get("ty");
                String str10 = (String) map.get("td");
                try {
                    int i25 = Integer.parseInt(str8);
                    int i26 = Integer.parseInt(str9);
                    int i27 = Integer.parseInt(str10);
                    qf qfVarH0 = u00Var17.H0();
                    if (qfVarH0 != null) {
                        qfVarH0.f12042b.a(i25, i26, i27);
                        return;
                    }
                    return;
                } catch (NumberFormatException unused3) {
                    int i28 = z7.z.f37050b;
                    a8.m.f("Could not parse touch parameters from gmsg.");
                    return;
                }
            case 24:
                u00 u00Var18 = (u00) obj;
                np npVar6 = sp.f12872a;
                String str11 = (String) map.get("urls");
                if (TextUtils.isEmpty(str11)) {
                    int i29 = z7.z.f37050b;
                    a8.m.f("URLs missing in canOpenURLs GMSG.");
                    return;
                }
                String[] strArrSplit2 = str11.split(",");
                HashMap map5 = new HashMap();
                PackageManager packageManager2 = u00Var18.getContext().getPackageManager();
                int length = strArrSplit2.length;
                int i30 = 0;
                while (i30 < length) {
                    String str12 = strArrSplit2[i30];
                    String[] strArrSplit3 = str12.split(";", 2);
                    Boolean boolValueOf2 = Boolean.valueOf(packageManager2.resolveActivity(new Intent(strArrSplit3.length > i10 ? strArrSplit3[i10].trim() : "android.intent.action.VIEW", Uri.parse(strArrSplit3[0].trim())), 65536) != null ? i10 : 0);
                    map5.put(str12, boolValueOf2);
                    int i31 = i10;
                    StringBuilder sb3 = new StringBuilder(str12.length() + 14 + boolValueOf2.toString().length());
                    sb3.append("/canOpenURLs;");
                    sb3.append(str12);
                    sb3.append(";");
                    sb3.append(boolValueOf2);
                    z7.z.k(sb3.toString());
                    i30++;
                    i10 = i31;
                }
                u00Var18.c("openableURLs", map5);
                return;
            case 25:
                u00 u00Var19 = (u00) obj;
                m10 m10VarZzh = u00Var19.zzh();
                if (m10VarZzh == null) {
                    try {
                        m10 m10Var = new m10(u00Var19, Float.parseFloat((String) map.get("duration")), UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(map.get("customControlsAllowed")), UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(map.get("clickToExpandAllowed")));
                        u00Var19.B0(m10Var);
                        m10VarZzh = m10Var;
                    } catch (NullPointerException e19) {
                        e = e19;
                        int i32 = z7.z.f37050b;
                        a8.m.d("Unable to parse videoMeta message.", e);
                        u7.k.C.f33314h.d("VideoMetaGmsgHandler.onGmsg", e);
                        return;
                    } catch (NumberFormatException e20) {
                        e = e20;
                        int i33 = z7.z.f37050b;
                        a8.m.d("Unable to parse videoMeta message.", e);
                        u7.k.C.f33314h.d("VideoMetaGmsgHandler.onGmsg", e);
                        return;
                    }
                }
                float f10 = Float.parseFloat((String) map.get("duration"));
                boolean zEquals = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(map.get("muted"));
                float f11 = Float.parseFloat((String) map.get("currentTime"));
                int i34 = Integer.parseInt((String) map.get("playbackState"));
                if (i34 >= 0 && i34 <= 3) {
                    i4 = i34;
                }
                String str13 = (String) map.get("aspectRatio");
                float f12 = TextUtils.isEmpty(str13) ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : Float.parseFloat(str13);
                if (a8.m.j(3)) {
                    StringBuilder sb4 = new StringBuilder(String.valueOf(f11).length() + 45 + String.valueOf(f10).length() + 13 + String.valueOf(zEquals).length() + 19 + String.valueOf(i4).length() + 17 + String.valueOf(str13).length());
                    sb4.append("Video Meta GMSG: currentTime : ");
                    sb4.append(f11);
                    sb4.append(" , duration : ");
                    sb4.append(f10);
                    sb4.append(" , isMuted : ");
                    sb4.append(zEquals);
                    sb4.append(" , playbackState : ");
                    sb4.append(i4);
                    sb4.append(" , aspectRatio : ");
                    sb4.append(str13);
                    a8.m.a(sb4.toString());
                }
                m10VarZzh.k4(f11, f10, i4, zEquals, f12);
                return;
            case 26:
                a(obj, map);
                return;
            default:
                int i35 = z7.z.f37050b;
                a8.m.a("Show native ad policy validator overlay.");
                ((u00) obj).B().setVisibility(0);
                return;
        }
    }
}
