package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xz implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14674a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f14677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f14678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f14679f;

    public /* synthetic */ xz(hx hxVar, Throwable th2, wt0 wt0Var, String str, xc.c cVar) {
        this.f14676c = hxVar;
        this.f14677d = th2;
        this.f14678e = wt0Var;
        this.f14675b = str;
        this.f14679f = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0150  */
    /* JADX WARN: Code duplicated, block: B:56:0x016d  */
    /* JADX WARN: Code duplicated, block: B:65:0x018a  */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        int i4 = this.f14674a;
        Object obj = this.f14679f;
        Object obj2 = this.f14678e;
        Object obj3 = this.f14677d;
        Object obj4 = this.f14676c;
        Object obj5 = this.f14675b;
        switch (i4) {
            case 0:
                HashMap map = new HashMap();
                map.put("event", "precacheCanceled");
                map.put("src", (String) obj5);
                String str2 = (String) obj4;
                if (!TextUtils.isEmpty(str2)) {
                    map.put("cachedSrc", str2);
                }
                String str3 = (String) obj3;
                String str4 = "internal";
                switch (str3.hashCode()) {
                    case -1947652542:
                        str = "interrupted";
                        str3.equals(str);
                        break;
                    case -1396664534:
                        if (str3.equals("badUrl")) {
                            str4 = "network";
                        }
                        break;
                    case -1347010958:
                        str = "inProgress";
                        str3.equals(str);
                        break;
                    case -918817863:
                        if (str3.equals("downloadTimeout")) {
                            str4 = "network";
                        }
                        break;
                    case -659376217:
                        str = "contentLengthMissing";
                        str3.equals(str);
                        break;
                    case -642208130:
                        str = "playerFailed";
                        str3.equals(str);
                        break;
                    case -354048396:
                        if (str3.equals("sizeExceeded")) {
                            str4 = "policy";
                        }
                        break;
                    case -32082395:
                        if (str3.equals("externalAbort")) {
                            str4 = "policy";
                        }
                        break;
                    case 3387234:
                        str = "noop";
                        str3.equals(str);
                        break;
                    case 96784904:
                        str = "error";
                        str3.equals(str);
                        break;
                    case 580119100:
                        if (str3.equals("expireFailed")) {
                            str4 = "io";
                        }
                        break;
                    case 725497484:
                        if (str3.equals("noCacheDir")) {
                            str4 = "io";
                        }
                        break;
                }
                map.put(HandleInvocationsFromAdViewer.KEY_AD_TYPE, str4);
                map.put("reason", str3);
                String str5 = (String) obj2;
                if (!TextUtils.isEmpty(str5)) {
                    map.put("message", str5);
                }
                ((yz) obj).r(map);
                return;
            case 1:
                boolean zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(yl.f14919bc)).booleanValue();
                Throwable th2 = (Throwable) obj3;
                w30 w30Var = (w30) ((hx) obj4).f8824e;
                if (zBooleanValue) {
                    dv.e(w30Var.f14050a).b("AttributionReporting.registerSourceAndPingClickUrl", th2);
                } else {
                    dv.a(w30Var.f14050a).b("AttributionReportingSampled.registerSourceAndPingClickUrl", th2);
                }
                wt0 wt0Var = (wt0) obj2;
                wt0Var.b((String) obj5, (xc.c) obj, null, null);
                return;
            case 2:
                sf0 sf0Var = (sf0) obj4;
                String str6 = (String) obj5;
                of0 of0Var = (of0) obj3;
                ar0 ar0Var = (ar0) obj2;
                ArrayList arrayList = (ArrayList) obj;
                sf0Var.getClass();
                try {
                    try {
                        if (Objects.equals(str6, "com.google.ads.mediation.admob.AdMobAdapter")) {
                            of0Var.zze();
                            return;
                        }
                        Context context = (Context) sf0Var.f12823g.get();
                        if (context == null) {
                            context = sf0Var.f12822f;
                        }
                        try {
                            ar0Var.f6316a.p2(new e9.b(context), of0Var, arrayList);
                            return;
                        } catch (Throwable th3) {
                            throw new uq0(th3);
                        }
                    } catch (RemoteException e10) {
                        int i10 = z7.z.f37050b;
                        a8.m.d("", e10);
                        return;
                    }
                } catch (RemoteException e11) {
                    throw new bb.m(4, e11);
                } catch (uq0 unused) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 74);
                    sb2.append("Failed to initialize adapter. ");
                    sb2.append(str6);
                    sb2.append(" does not implement the initialize() method.");
                    of0Var.R2(sb2.toString());
                    return;
                }
            case 3:
                t21 t21Var = (t21) obj4;
                HashMap map2 = (HashMap) obj3;
                map2.putAll(t21Var.f13070f.c());
                t21Var.e(map2);
                map2.put("f", "c");
                map2.put("ctx", (Context) obj2);
                map2.put("view", (View) obj);
                map2.put("act", null);
                map2.put("bds", (String) obj5);
                return;
            default:
                t21 t21Var2 = (t21) obj5;
                HashMap map3 = (HashMap) obj4;
                Context context2 = (Context) obj3;
                View view = (View) obj2;
                map3.putAll(t21Var2.f13070f.b(context2, view));
                t21Var2.e(map3);
                map3.put("f", "v");
                map3.put("ctx", context2);
                map3.put("view", view);
                map3.put("act", (Activity) obj);
                map3.put("bds", null);
                return;
        }
    }

    public /* synthetic */ xz(sf0 sf0Var, String str, of0 of0Var, ar0 ar0Var, ArrayList arrayList) {
        this.f14676c = sf0Var;
        this.f14675b = str;
        this.f14677d = of0Var;
        this.f14678e = ar0Var;
        this.f14679f = arrayList;
    }

    public /* synthetic */ xz(t21 t21Var, HashMap map, Context context, View view, Activity activity) {
        this.f14675b = t21Var;
        this.f14676c = map;
        this.f14677d = context;
        this.f14678e = view;
        this.f14679f = activity;
    }

    public /* synthetic */ xz(t21 t21Var, HashMap map, Context context, View view, String str) {
        this.f14676c = t21Var;
        this.f14677d = map;
        this.f14678e = context;
        this.f14679f = view;
        this.f14675b = str;
    }

    public xz(yz yzVar, String str, String str2, String str3, String str4) {
        this.f14675b = str;
        this.f14676c = str2;
        this.f14677d = str3;
        this.f14678e = str4;
        this.f14679f = yzVar;
    }
}
