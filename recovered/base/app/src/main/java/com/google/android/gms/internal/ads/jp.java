package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.nativead.NativeAd;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jp implements tp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9458b;

    public /* synthetic */ jp(Object obj, int i4) {
        this.f9457a = i4;
        this.f9458b = obj;
    }

    private final /* synthetic */ void a(Object obj, Map map) {
        if (map != null) {
            String str = (String) map.get("height");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                int i4 = Integer.parseInt(str);
                k10 k10Var = (k10) this.f9458b;
                synchronized (k10Var) {
                    try {
                        if (k10Var.g0 != i4) {
                            k10Var.g0 = i4;
                            k10Var.requestLayout();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Exception e10) {
                int i10 = z7.z.f37050b;
                a8.m.g("Exception occurred while getting webview content height", e10);
            }
        }
    }

    public static final Bundle b(Map map) {
        Bundle bundle = new Bundle();
        bundle.putString("request_origin", "inspector_ooct");
        if (map.containsKey("networkExtras")) {
            try {
                JSONObject jSONObject = new JSONObject((String) map.get("networkExtras"));
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject.get(next);
                    if (obj instanceof String) {
                        bundle.putString(next, (String) obj);
                    } else if (obj instanceof Integer) {
                        bundle.putInt(next, ((Integer) obj).intValue());
                    } else if (obj instanceof Boolean) {
                        bundle.putBoolean(next, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Float) {
                        bundle.putFloat(next, ((Float) obj).floatValue());
                    } else if (obj instanceof Double) {
                        bundle.putDouble(next, ((Double) obj).doubleValue());
                    } else if (obj instanceof Long) {
                        bundle.putLong(next, ((Long) obj).longValue());
                    }
                }
            } catch (JSONException e10) {
                u7.k.C.f33314h.d("OutOfContextTestingGmsgHandler.generateNetworkExtras", e10);
            }
        }
        return bundle;
    }

    public static final ArrayList c(String str, String str2) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                arrayList.add(jSONArray.getString(i4));
            }
            return arrayList;
        } catch (JSONException e10) {
            u7.k.C.f33314h.d("OutOfContextTestingGmsgHandler.stringArrayToList.".concat(str2), e10);
            return new ArrayList();
        }
    }

    /* JADX WARN: Code duplicated, block: B:148:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:150:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:153:0x0402  */
    /* JADX WARN: Code duplicated, block: B:156:0x041a  */
    /* JADX WARN: Code duplicated, block: B:173:0x0467  */
    /* JADX WARN: Code duplicated, block: B:175:0x0474  */
    /* JADX WARN: Code duplicated, block: B:178:0x048c  */
    /* JADX WARN: Code duplicated, block: B:186:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:189:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:197:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:199:0x0504  */
    /* JADX WARN: Code duplicated, block: B:413:0x049a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:0x04d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.tp
    public final void e(Object obj, Map map) {
        p7.g gVar;
        p7.t tVar;
        p7.f fVar;
        boolean z2;
        f8.c cVar;
        HashMap map2;
        Object obj2;
        p7.j hVar;
        p7.f fVar2;
        p7.g gVar2;
        g6 g6Var;
        p7.t tVar2;
        f8.c cVar2;
        String str;
        String str2;
        Bundle bundleX = null;
        bundleX = null;
        ewVar = null;
        ew ewVar = null;
        activityZzj = null;
        Activity activityZzj = null;
        switch (this.f9457a) {
            case 0:
                kp kpVar = (kp) this.f9458b;
                if (kpVar == null) {
                    return;
                }
                String str3 = (String) map.get(MediationMetaData.KEY_NAME);
                if (str3 == null) {
                    int i4 = z7.z.f37050b;
                    a8.m.e("Ad metadata with no name parameter.");
                    str3 = "";
                }
                String str4 = str3;
                if (map.containsKey("info")) {
                    try {
                        bundleX = kb.a2.x(new JSONObject((String) map.get("info")));
                    } catch (JSONException e10) {
                        int i10 = z7.z.f37050b;
                        a8.m.d("Failed to convert ad metadata to JSON.", e10);
                    }
                }
                if (bundleX != null) {
                    kpVar.b(bundleX, str4);
                    return;
                } else {
                    int i11 = z7.z.f37050b;
                    a8.m.c("Failed to convert ad metadata to Bundle.");
                    return;
                }
            case 1:
                String str5 = (String) map.get(MediationMetaData.KEY_NAME);
                if (str5 != null) {
                    ((lp) this.f9458b).y(str5, (String) map.get("info"));
                    return;
                } else {
                    int i12 = z7.z.f37050b;
                    a8.m.f("App event with no name parameter.");
                    return;
                }
            case 2:
                u00 u00Var = (u00) obj;
                boolean zEquals = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(map.get("transparentBackground"));
                boolean zEquals2 = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(map.get("blur"));
                float f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                try {
                    if (map.get("blurRadius") != null) {
                        f10 = Float.parseFloat((String) map.get("blurRadius"));
                    }
                    break;
                } catch (NumberFormatException e11) {
                    int i13 = z7.z.f37050b;
                    a8.m.d("Fail to parse float", e11);
                }
                vp vpVar = (vp) this.f9458b;
                synchronized (vpVar) {
                    vpVar.f13960a = zEquals;
                    vpVar.f13963d.set(true);
                }
                synchronized (vpVar) {
                    vpVar.f13961b = zEquals2;
                    vpVar.f13962c = f10;
                }
                u00Var.k0((int) f10, zEquals);
                return;
            case 3:
                if (map == null || !map.containsKey("id") || TextUtils.isEmpty((CharSequence) map.get("id")) || !map.containsKey("event_type") || TextUtils.isEmpty((CharSequence) map.get("event_type"))) {
                    z7.z.k("Ignoring onDeviceStorageEvent GMSG: missing required parameters.");
                    return;
                }
                try {
                    long j = Long.parseLong((String) map.get("id"));
                    int i14 = Integer.parseInt((String) map.get("event_type"));
                    u7.k.C.f33316k.getClass();
                    ((df0) this.f9458b).a(i14, j, System.currentTimeMillis());
                    return;
                } catch (NumberFormatException e12) {
                    z7.z.l("Ignoring onDeviceStorageEvent GMSG: invalid number format for ID or eventType.", e12);
                    return;
                }
            case 4:
                ul ulVar = yl.f14900ab;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    p7.g gVar3 = p7.g.j;
                    Bundle bundle = new Bundle();
                    bundle.putString("request_origin", "inspector_ooct");
                    p7.f fVar3 = new p7.f((p7.e) new p7.e(2).k(bundle));
                    String str6 = (String) map.get(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID);
                    if (TextUtils.isEmpty(str6)) {
                        str6 = "";
                    }
                    String str7 = (String) map.get("format");
                    String str8 = TextUtils.isEmpty(str7) ? "" : str7;
                    boolean z8 = false;
                    if (((Boolean) rVar.f34169c.a(yl.f14936cb)).booleanValue()) {
                        boolean z10 = map.containsKey("isGamRequest") && ((String) map.get("isGamRequest")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                        if (z10) {
                            q7.a aVar = new q7.a(2);
                            if (map.containsKey("keywords")) {
                                ArrayList arrayListC = c((String) map.get("keywords"), "keywords");
                                int size = arrayListC.size();
                                int i15 = 0;
                                while (i15 < size) {
                                    Object obj3 = arrayListC.get(i15);
                                    i15++;
                                    ((v7.d2) aVar.f20791a).f34036a.add((String) obj3);
                                }
                            }
                            aVar.k(b(map));
                            if (map.containsKey("customTargeting")) {
                                try {
                                    JSONObject jSONObject = new JSONObject((String) map.get("customTargeting"));
                                    Iterator<String> itKeys = jSONObject.keys();
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        aVar.j(next, jSONObject.getString(next));
                                    }
                                } catch (JSONException e13) {
                                    u7.k.C.f33314h.d("OutOfContextTestingGmsgHandler.generateAdManagerAdRequest", e13);
                                }
                            }
                            if (map.containsKey("contentUrl") && !TextUtils.isEmpty((CharSequence) map.get("contentUrl"))) {
                                aVar.s((String) map.get("contentUrl"));
                            }
                            if (map.containsKey("neighboringContentUrlStrings")) {
                                aVar.u(c((String) map.get("neighboringContentUrlStrings"), "neighboringContentUrlStrings"));
                            }
                            if (map.containsKey("requestAgent")) {
                                ((v7.d2) aVar.f20791a).j = (String) map.get("requestAgent");
                            }
                            if (map.containsKey("publisherProvidedId")) {
                                ((v7.d2) aVar.f20791a).f34044i = (String) map.get("publisherProvidedId");
                            }
                            if (map.containsKey("categoryExclusions")) {
                                ArrayList arrayListC2 = c((String) map.get("categoryExclusions"), "categoryExclusions");
                                int size2 = arrayListC2.size();
                                int i16 = 0;
                                while (i16 < size2) {
                                    Object obj4 = arrayListC2.get(i16);
                                    i16++;
                                    ((v7.d2) aVar.f20791a).f34041f.add((String) obj4);
                                }
                            }
                            fVar2 = new q7.b(aVar);
                        } else {
                            p7.e eVar = new p7.e(2);
                            if (map.containsKey("keywords")) {
                                ArrayList arrayListC3 = c((String) map.get("keywords"), "keywords");
                                int size3 = arrayListC3.size();
                                int i17 = 0;
                                while (i17 < size3) {
                                    Object obj5 = arrayListC3.get(i17);
                                    i17++;
                                    ((v7.d2) eVar.f20791a).f34036a.add((String) obj5);
                                }
                            }
                            eVar.k(b(map));
                            if (map.containsKey("customTargeting")) {
                                try {
                                    JSONObject jSONObject2 = new JSONObject((String) map.get("customTargeting"));
                                    Iterator<String> itKeys2 = jSONObject2.keys();
                                    while (itKeys2.hasNext()) {
                                        String next2 = itKeys2.next();
                                        eVar.j(next2, jSONObject2.getString(next2));
                                    }
                                } catch (JSONException e14) {
                                    u7.k.C.f33314h.d("OutOfContextTestingGmsgHandler.generateAdMobAdRequest", e14);
                                }
                            }
                            if (map.containsKey("contentUrl") && !TextUtils.isEmpty((CharSequence) map.get("contentUrl"))) {
                                eVar.s((String) map.get("contentUrl"));
                            }
                            if (map.containsKey("neighboringContentUrlStrings")) {
                                eVar.u(c((String) map.get("neighboringContentUrlStrings"), "neighboringContentUrlStrings"));
                            }
                            if (map.containsKey("requestAgent")) {
                                ((v7.d2) eVar.f20791a).j = (String) map.get("requestAgent");
                            }
                            fVar2 = new p7.f(eVar);
                        }
                        p7.f fVar4 = fVar2;
                        String str9 = (String) map.get("width");
                        String str10 = (String) map.get("height");
                        if (TextUtils.isEmpty(str9) || TextUtils.isEmpty(str10)) {
                            gVar2 = p7.g.j;
                        } else {
                            try {
                                gVar = new p7.g(Integer.parseInt(str9), Integer.parseInt(str10));
                            } catch (NumberFormatException e15) {
                                u7.k.C.f33314h.d("OutOfContextTestingGmsgHandler.generateAdSize", e15);
                                gVar2 = p7.g.j;
                                gVar = gVar2;
                            }
                            if (!map.containsKey("clickToExpandRequested") || map.containsKey("customControlsRequested") || map.containsKey("startMuted")) {
                                g6Var = new g6();
                                g6Var.f8190a = true;
                                g6Var.f8191b = false;
                                g6Var.f8192c = false;
                                if (map.containsKey("startMuted")) {
                                    g6Var.f8190a = ((String) map.get("startMuted")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                                }
                                if (map.containsKey("customControlsRequested")) {
                                    g6Var.f8191b = ((String) map.get("customControlsRequested")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                                }
                                if (map.containsKey("clickToExpandRequested")) {
                                    g6Var.f8192c = ((String) map.get("clickToExpandRequested")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                                }
                                tVar2 = new p7.t(g6Var);
                            } else {
                                tVar2 = null;
                            }
                            if (!map.containsKey("customMuteThisAdRequested") || map.containsKey("disableImageLoading") || map.containsKey("mediaAspectRatio") || map.containsKey("preferredAdChoicesPosition") || map.containsKey("shouldRequestMultipleImages") || (tVar2 != null && str8.equals("NATIVE"))) {
                                cVar2 = new f8.c();
                                if (map.containsKey("disableImageLoading")) {
                                    cVar2.f21660a = ((String) map.get("disableImageLoading")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                                }
                                if (map.containsKey("mediaAspectRatio")) {
                                    str2 = (String) map.get("mediaAspectRatio");
                                    if (!TextUtils.isEmpty(str2)) {
                                        try {
                                            cVar2.f21661b = Integer.parseInt(str2);
                                        } catch (NumberFormatException e16) {
                                            u7.k.C.f33314h.d("OutOfContextTestingGmsgHandler.generateNativeAdOptionsBuilder.mediaAspectRatio", e16);
                                        }
                                    }
                                }
                                if (map.containsKey("shouldRequestMultipleImages")) {
                                    cVar2.f21662c = ((String) map.get("shouldRequestMultipleImages")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                                }
                                if (map.containsKey("preferredAdChoicesPosition")) {
                                    str = (String) map.get("preferredAdChoicesPosition");
                                    if (!TextUtils.isEmpty(str)) {
                                        try {
                                            cVar2.f21663d = Integer.parseInt(str);
                                        } catch (NumberFormatException e17) {
                                            u7.k.C.f33314h.d("OutOfContextTestingGmsgHandler.generateNativeAdOptionsBuilder.preferredAdChoicesPosition", e17);
                                        }
                                    }
                                }
                                if (map.containsKey("customMuteThisAdRequested")) {
                                    cVar2.f21665f = ((String) map.get("customMuteThisAdRequested")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                                }
                                if (tVar2 != null) {
                                    cVar2.f21664e = tVar2;
                                }
                                cVar = new f8.c(cVar2);
                                tVar = tVar2;
                                fVar = fVar4;
                                z2 = z10;
                            } else {
                                tVar = tVar2;
                                fVar = fVar4;
                                cVar = null;
                                z2 = z10;
                            }
                        }
                        gVar = gVar2;
                        if (map.containsKey("clickToExpandRequested")) {
                            g6Var = new g6();
                            g6Var.f8190a = true;
                            g6Var.f8191b = false;
                            g6Var.f8192c = false;
                            if (map.containsKey("startMuted")) {
                                g6Var.f8190a = ((String) map.get("startMuted")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                            }
                            if (map.containsKey("customControlsRequested")) {
                                g6Var.f8191b = ((String) map.get("customControlsRequested")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                            }
                            if (map.containsKey("clickToExpandRequested")) {
                                g6Var.f8192c = ((String) map.get("clickToExpandRequested")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                            }
                            tVar2 = new p7.t(g6Var);
                        } else {
                            g6Var = new g6();
                            g6Var.f8190a = true;
                            g6Var.f8191b = false;
                            g6Var.f8192c = false;
                            if (map.containsKey("startMuted")) {
                                g6Var.f8190a = ((String) map.get("startMuted")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                            }
                            if (map.containsKey("customControlsRequested")) {
                                g6Var.f8191b = ((String) map.get("customControlsRequested")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                            }
                            if (map.containsKey("clickToExpandRequested")) {
                                g6Var.f8192c = ((String) map.get("clickToExpandRequested")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                            }
                            tVar2 = new p7.t(g6Var);
                        }
                        if (map.containsKey("customMuteThisAdRequested")) {
                            cVar2 = new f8.c();
                            if (map.containsKey("disableImageLoading")) {
                                cVar2.f21660a = ((String) map.get("disableImageLoading")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                            }
                            if (map.containsKey("mediaAspectRatio")) {
                                str2 = (String) map.get("mediaAspectRatio");
                                if (!TextUtils.isEmpty(str2)) {
                                    cVar2.f21661b = Integer.parseInt(str2);
                                }
                            }
                            if (map.containsKey("shouldRequestMultipleImages")) {
                                cVar2.f21662c = ((String) map.get("shouldRequestMultipleImages")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                            }
                            if (map.containsKey("preferredAdChoicesPosition")) {
                                str = (String) map.get("preferredAdChoicesPosition");
                                if (!TextUtils.isEmpty(str)) {
                                    cVar2.f21663d = Integer.parseInt(str);
                                }
                            }
                            if (map.containsKey("customMuteThisAdRequested")) {
                                cVar2.f21665f = ((String) map.get("customMuteThisAdRequested")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                            }
                            if (tVar2 != null) {
                                cVar2.f21664e = tVar2;
                            }
                            cVar = new f8.c(cVar2);
                            tVar = tVar2;
                            fVar = fVar4;
                            z2 = z10;
                        } else {
                            cVar2 = new f8.c();
                            if (map.containsKey("disableImageLoading")) {
                                cVar2.f21660a = ((String) map.get("disableImageLoading")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                            }
                            if (map.containsKey("mediaAspectRatio")) {
                                str2 = (String) map.get("mediaAspectRatio");
                                if (!TextUtils.isEmpty(str2)) {
                                    cVar2.f21661b = Integer.parseInt(str2);
                                }
                            }
                            if (map.containsKey("shouldRequestMultipleImages")) {
                                cVar2.f21662c = ((String) map.get("shouldRequestMultipleImages")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                            }
                            if (map.containsKey("preferredAdChoicesPosition")) {
                                str = (String) map.get("preferredAdChoicesPosition");
                                if (!TextUtils.isEmpty(str)) {
                                    cVar2.f21663d = Integer.parseInt(str);
                                }
                            }
                            if (map.containsKey("customMuteThisAdRequested")) {
                                cVar2.f21665f = ((String) map.get("customMuteThisAdRequested")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                            }
                            if (tVar2 != null) {
                                cVar2.f21664e = tVar2;
                            }
                            cVar = new f8.c(cVar2);
                            tVar = tVar2;
                            fVar = fVar4;
                            z2 = z10;
                        }
                        break;
                    } else {
                        gVar = gVar3;
                        tVar = null;
                        fVar = fVar3;
                        z2 = false;
                        cVar = null;
                    }
                    String str11 = (String) map.get(HandleInvocationsFromAdViewer.KEY_ACTION);
                    if (TextUtils.isEmpty(str11) || TextUtils.isEmpty(str6)) {
                        return;
                    }
                    if (str11.equals("load") && !TextUtils.isEmpty(str8)) {
                        og0 og0Var = (og0) this.f9458b;
                        synchronized (og0Var) {
                            try {
                                switch (str8.hashCode()) {
                                    case -1999289321:
                                        if (str8.equals("NATIVE")) {
                                            p7.c cVar3 = new p7.c(og0Var.l4(), str6);
                                            try {
                                                cVar3.f29735b.y1(new ip(new u50(5, og0Var, str6, z8), 1));
                                                break;
                                            } catch (RemoteException e18) {
                                                a8.m.g("Failed to add google native ad listener", e18);
                                            }
                                            try {
                                                cVar3.f29735b.u3(new v7.z2(new ng0(og0Var)));
                                                break;
                                            } catch (RemoteException e19) {
                                                a8.m.g("Failed to set AdListener.", e19);
                                            }
                                            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14936cb)).booleanValue() && cVar != null) {
                                                cVar3.b(cVar);
                                            }
                                            cVar3.a().a(fVar);
                                            return;
                                        }
                                        return;
                                    case -1372958932:
                                        if (str8.equals("INTERSTITIAL")) {
                                            b8.a.a(og0Var.l4(), str6, fVar, new lg0(og0Var, str6));
                                        }
                                        return;
                                    case -428325382:
                                        if (str8.equals("APP_OPEN_AD")) {
                                            wi.a(og0Var.l4(), str6, fVar, new jg0(og0Var, str6, 0));
                                            return;
                                        }
                                        return;
                                    case 543046670:
                                        if (str8.equals("REWARDED")) {
                                            sw.a(og0Var.l4(), str6, fVar, new mg0(og0Var, str6));
                                            return;
                                        }
                                        return;
                                    case 1854800829:
                                        if (str8.equals("REWARDED_INTERSTITIAL")) {
                                            yw.a(og0Var.l4(), str6, fVar, new jg0(og0Var, str6, 1));
                                            return;
                                        }
                                        return;
                                    case 1951953708:
                                        if (str8.equals("BANNER")) {
                                            ul ulVar2 = yl.f14936cb;
                                            v7.r rVar2 = v7.r.f34166e;
                                            if (((Boolean) rVar2.f34169c.a(ulVar2)).booleanValue() && z2) {
                                                Context contextL4 = og0Var.l4();
                                                hVar = new q7.c(contextL4);
                                                w8.z.i(contextL4, "Context cannot be null");
                                            } else {
                                                hVar = new p7.h(og0Var.l4());
                                            }
                                            hVar.setAdSize(gVar);
                                            hVar.setAdUnitId(str6);
                                            hVar.setAdListener(new kg0(og0Var, str6, hVar));
                                            if (((Boolean) rVar2.f34169c.a(ulVar2)).booleanValue() && z2 && tVar != null) {
                                                ((q7.c) hVar).setVideoOptions(tVar);
                                            }
                                            hVar.b(fVar);
                                            return;
                                        }
                                        return;
                                    default:
                                        return;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    if (str11.equals("show")) {
                        og0 og0Var2 = (og0) this.f9458b;
                        synchronized (og0Var2) {
                            try {
                                ig0 ig0Var = og0Var2.f11318d;
                                u00 u00Var2 = ig0Var.f9053d;
                                if (u00Var2 != null && !u00Var2.V()) {
                                    activityZzj = ig0Var.f9053d.zzj();
                                }
                                if (activityZzj != null && (obj2 = (map2 = og0Var2.f11315a).get(str6)) != null) {
                                    ul ulVar3 = yl.f14918bb;
                                    v7.r rVar3 = v7.r.f34166e;
                                    if (!((Boolean) rVar3.f34169c.a(ulVar3)).booleanValue() || (obj2 instanceof wi) || (obj2 instanceof b8.a) || (obj2 instanceof sw) || (obj2 instanceof yw)) {
                                        map2.remove(str6);
                                    }
                                    og0Var2.k4(og0.m4(obj2));
                                    if (obj2 instanceof wi) {
                                        wi wiVar = (wi) obj2;
                                        try {
                                            wiVar.f14216a.x0(new e9.b(activityZzj), wiVar.f14217b);
                                            break;
                                        } catch (RemoteException e20) {
                                            a8.m.i("#007 Could not call remote method.", e20);
                                        }
                                        return;
                                    }
                                    if (obj2 instanceof b8.a) {
                                        ((b8.a) obj2).b(activityZzj);
                                        return;
                                    }
                                    if (obj2 instanceof sw) {
                                        ((sw) obj2).b(activityZzj, o90.L);
                                        return;
                                    }
                                    if (obj2 instanceof yw) {
                                        yw ywVar = (yw) obj2;
                                        o90 o90Var = o90.K;
                                        xw xwVar = ywVar.f15422c;
                                        xwVar.f14654b = o90Var;
                                        try {
                                            jw jwVar = ywVar.f15420a;
                                            if (jwVar != null) {
                                                jwVar.l0(xwVar);
                                                jwVar.v0(new e9.b(activityZzj));
                                            }
                                            break;
                                        } catch (RemoteException e21) {
                                            a8.m.i("#007 Could not call remote method.", e21);
                                        }
                                        return;
                                    }
                                    if (((Boolean) rVar3.f34169c.a(ulVar3)).booleanValue() && ((obj2 instanceof p7.h) || (obj2 instanceof NativeAd))) {
                                        Intent intent = new Intent();
                                        Context contextL5 = og0Var2.l4();
                                        intent.setClassName(contextL5, "com.google.android.gms.ads.OutOfContextTestingActivity");
                                        intent.putExtra("adUnit", str6);
                                        z7.d0 d0Var = u7.k.C.f33309c;
                                        z7.d0.s(contextL5, intent);
                                        return;
                                    }
                                    throw th;
                                }
                                return;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                fq fqVar = (fq) this.f9458b;
                String str12 = (String) map.get(HandleInvocationsFromAdViewer.KEY_ACTION);
                if (!"grant".equals(str12)) {
                    if ("video_start".equals(str12)) {
                        fqVar.c();
                        return;
                    } else {
                        if ("video_complete".equals(str12)) {
                            fqVar.l();
                            return;
                        }
                        return;
                    }
                }
                try {
                    int i18 = Integer.parseInt((String) map.get("amount"));
                    String str13 = (String) map.get(HandleInvocationsFromAdViewer.KEY_AD_TYPE);
                    if (!TextUtils.isEmpty(str13)) {
                        ewVar = new ew(str13, i18);
                    }
                } catch (NumberFormatException e22) {
                    int i19 = z7.z.f37050b;
                    a8.m.g("Unable to parse reward amount.", e22);
                }
                fqVar.t(ewVar);
                return;
            case 6:
                if (!map.containsKey("text") || TextUtils.isEmpty((CharSequence) map.get("text"))) {
                    return;
                }
                z7.z.k("Opening Share Sheet with text: ".concat(String.valueOf((String) map.get("text"))));
                Intent intent2 = new Intent();
                intent2.setAction("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", (String) map.get("text"));
                if (map.containsKey("title")) {
                    intent2.putExtra("android.intent.extra.TITLE", (String) map.get("title"));
                }
                try {
                    z7.d0 d0Var2 = u7.k.C.f33309c;
                    z7.d0.s((Context) this.f9458b, intent2);
                    return;
                } catch (RuntimeException e23) {
                    a8.m.g("Failed to open Share Sheet", e23);
                    u7.k.C.f33314h.d("ShareSheetGmsgHandler.onGmsg", e23);
                    return;
                }
            case 7:
                String str14 = (String) map.get(HandleInvocationsFromAdViewer.KEY_ACTION);
                if (str14 == null) {
                    int i20 = z7.z.f37050b;
                    a8.m.f("Action missing from video GMSG.");
                    return;
                }
                if (str14.equals("src")) {
                    String str15 = (String) map.get("src");
                    if (str15 == null) {
                        int i21 = z7.z.f37050b;
                        a8.m.f("src missing from video GMSG.");
                        return;
                    }
                    as asVar = (as) this.f9458b;
                    asVar.getClass();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("mediaUrl", str15);
                    asVar.f6317a.b(bundle2);
                    return;
                }
                return;
            case 8:
                a(obj, map);
                return;
            default:
                ((cc0) this.f9458b).f6850b.d(map);
                return;
        }
    }
}
