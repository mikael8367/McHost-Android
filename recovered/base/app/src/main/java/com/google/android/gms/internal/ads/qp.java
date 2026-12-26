package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qp implements tp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f12122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f12123c;

    public /* synthetic */ qp(int i4, Object obj, Object obj2) {
        this.f12121a = i4;
        this.f12122b = obj;
        this.f12123c = obj2;
    }

    public void a(String str, eq eqVar) {
        synchronized (this.f12122b) {
            ((HashMap) this.f12123c).put(str, eqVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.tp
    public final void e(Object obj, Map map) {
        String str;
        boolean z2 = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.f12121a) {
            case 0:
                u00 u00Var = (u00) obj;
                sp.b(map, (v90) this.f12122b);
                String str2 = (String) map.get("u");
                if (str2 == null) {
                    int i4 = z7.z.f37050b;
                    a8.m.f("URL missing from click GMSG.");
                    return;
                }
                w30 w30Var = (w30) this.f12123c;
                ga1 ga1VarS = ga1.s(sp.a(u00Var, str2));
                rp rpVar = new rp(w30Var, str2, objArr2 == true ? 1 : 0);
                jy jyVar = ky.f9963a;
                q91 q91VarT = r41.T(ga1VarS, rpVar, jyVar);
                q91VarT.a(new ka1(objArr == true ? 1 : 0, q91VarT, new wy0(u00Var, 8)), jyVar);
                return;
            case 1:
                Map map2 = (Map) this.f12123c;
                u7.k kVar = u7.k.C;
                kx kxVar = kVar.f33330y;
                kx kxVar2 = kVar.f33330y;
                Context context = (Context) this.f12122b;
                if (kxVar.a(context)) {
                    String str3 = (String) map.get("eventName");
                    String str4 = (String) map.get("eventId");
                    int iHashCode = str3.hashCode();
                    if (iHashCode != 94399) {
                        if (iHashCode != 94401) {
                            if (iHashCode == 94407 && str3.equals("_ai")) {
                                Map map3 = (Map) map2.get("_ai");
                                kxVar2.getClass();
                                kxVar2.h(context, kx.f(map3), "_ai", str4);
                                return;
                            }
                        } else if (str3.equals("_ac")) {
                            Map map4 = (Map) map2.get("_ac");
                            kxVar2.getClass();
                            kxVar2.h(context, kx.f(map4), "_ac", str4);
                            return;
                        }
                    } else if (str3.equals("_aa")) {
                        kxVar2.h(context, null, "_aa", str4);
                        return;
                    }
                    int i10 = z7.z.f37050b;
                    a8.m.c("logScionEvent gmsg contained unsupported eventName");
                    return;
                }
                return;
            case 2:
                String str5 = (String) map.get("id");
                String str6 = (String) map.get("fail");
                String str7 = (String) map.get("fail_reason");
                String str8 = (String) map.get("fail_stack");
                String str9 = (String) map.get("result");
                if (true == TextUtils.isEmpty(str8)) {
                    str7 = "Unknown Fail Reason.";
                }
                String strConcat = TextUtils.isEmpty(str8) ? "" : "\n".concat(String.valueOf(str8));
                synchronized (this.f12122b) {
                    try {
                        eq eqVar = (eq) ((HashMap) this.f12123c).remove(str5);
                        if (eqVar == null) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 50);
                            sb2.append("Received result for unexpected method invocation: ");
                            sb2.append(str5);
                            String string = sb2.toString();
                            int i11 = z7.z.f37050b;
                            a8.m.f(string);
                            return;
                        }
                        if (!TextUtils.isEmpty(str6)) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + strConcat.length());
                            sb3.append(str7);
                            sb3.append(strConcat);
                            eqVar.zzb(sb3.toString());
                            return;
                        }
                        if (str9 == null) {
                            eqVar.a(null);
                            return;
                        }
                        try {
                            JSONObject jSONObject = new JSONObject(str9);
                            if (z7.z.m()) {
                                String string2 = jSONObject.toString(2);
                                StringBuilder sb4 = new StringBuilder(String.valueOf(string2).length() + 13);
                                sb4.append("Result GMSG: ");
                                sb4.append(string2);
                                z7.z.k(sb4.toString());
                            }
                            eqVar.a(jSONObject);
                            break;
                        } catch (JSONException e10) {
                            eqVar.zzb(e10.getMessage());
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 3:
                ta0 ta0Var = (ta0) ((WeakReference) this.f12122b).get();
                if (ta0Var == null) {
                    return;
                }
                ta0Var.C.c();
                ul ulVar = yl.We;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    View view = (View) ((WeakReference) this.f12123c).get();
                    hq0 hq0Var = ta0Var.F;
                    tb0 tb0Var = ta0Var.f13186a0;
                    tb0Var.getClass();
                    if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue() || view == null) {
                        return;
                    }
                    for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                        if (parent.getClass().getName().startsWith("androidx.compose.ui")) {
                            str = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
                            bc0 bc0VarA = tb0Var.f13201a.a();
                            bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "hcp");
                            bc0VarA.v("hcp", str);
                            bc0VarA.s(hq0Var);
                            bc0VarA.w();
                            return;
                        }
                    }
                    str = "0";
                    bc0 bc0VarA2 = tb0Var.f13201a.a();
                    bc0VarA2.v(HandleInvocationsFromAdViewer.KEY_ACTION, "hcp");
                    bc0VarA2.v("hcp", str);
                    bc0VarA2.s(hq0Var);
                    bc0VarA2.w();
                    return;
                }
                return;
            case 4:
                vb0 vb0Var = (vb0) this.f12122b;
                try {
                    vb0Var.f13844f = Long.valueOf(Long.parseLong((String) map.get("timestamp")));
                } catch (NumberFormatException unused) {
                    int i12 = z7.z.f37050b;
                    a8.m.c("Failed to call parse unconfirmedClickTimestamp.");
                }
                cp cpVar = (cp) this.f12123c;
                vb0Var.f13843e = (String) map.get("id");
                String str10 = (String) map.get("asset_id");
                if (cpVar == null) {
                    int i13 = z7.z.f37050b;
                    a8.m.a("Received unconfirmed click but UnconfirmedClickListener is null.");
                    return;
                }
                try {
                    Parcel parcelG1 = cpVar.g1();
                    parcelG1.writeString(str10);
                    cpVar.G1(parcelG1, 1);
                    return;
                } catch (RemoteException e11) {
                    a8.m.i("#007 Could not call remote method.", e11);
                    return;
                }
                break;
            case 5:
                xd0 xd0Var = (xd0) this.f12122b;
                u00 u00Var2 = (u00) this.f12123c;
                n40 n40Var = xd0Var.f14529i;
                synchronized (n40Var) {
                    n40Var.f10766c.add(u00Var2);
                    i40 i40Var = n40Var.f10764a;
                    u00Var2.C0("/updateActiveView", i40Var.f8913e);
                    u00Var2.C0("/untrackActiveViewUnit", i40Var.f8914f);
                }
                return;
            default:
                u00 u00Var3 = (u00) obj;
                String str11 = (String) map.get("u");
                if (str11 == null) {
                    int i14 = z7.z.f37050b;
                    a8.m.f("URL missing from httpTrack GMSG.");
                    return;
                }
                hq0 hq0VarQ = u00Var3.q();
                if (hq0VarQ != null && !hq0VarQ.f8744i0) {
                    ((wt0) this.f12122b).b(str11, hq0VarQ.f8773x0, null, null);
                    return;
                }
                jq0 jq0VarN0 = u00Var3.n0();
                if (jq0VarN0 == null) {
                    u7.k.C.f33314h.d("BufferingGmsgHandlers.getBufferingHttpTrackGmsgHandler", new IllegalArgumentException("Common configuration cannot be null"));
                    return;
                }
                ji0 ji0Var = (ji0) this.f12123c;
                u7.k.C.f33316k.getClass();
                sb sbVar = new sb(2, System.currentTimeMillis(), jq0VarN0.f9467b, str11);
                ji0Var.getClass();
                ji0Var.k(new u50(7, ji0Var, sbVar, z2));
                return;
        }
    }

    public qp() {
        this.f12121a = 2;
        this.f12122b = new Object();
        this.f12123c = new HashMap();
    }

    public qp(ta0 ta0Var, View view) {
        this.f12121a = 3;
        this.f12122b = new WeakReference(ta0Var);
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.We)).booleanValue()) {
            this.f12123c = new WeakReference(view);
        } else {
            this.f12123c = new WeakReference(null);
        }
    }
}
