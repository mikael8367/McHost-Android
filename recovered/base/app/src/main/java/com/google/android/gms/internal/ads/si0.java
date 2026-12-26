package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class si0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a8.a f12853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hq0 f12854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u00 f12855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final se0 f12856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public av0 f12857f;

    public si0(Context context, a8.a aVar, hq0 hq0Var, u00 u00Var, se0 se0Var) {
        this.f12852a = context;
        this.f12853b = aVar;
        this.f12854c = hq0Var;
        this.f12855d = u00Var;
        this.f12856e = se0Var;
    }

    public final synchronized boolean a() {
        u00 u00Var;
        hq0 hq0Var = this.f12854c;
        if (hq0Var.T) {
            ul ulVar = yl.x6;
            v7.r rVar = v7.r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                if (((Boolean) rVar.f34169c.a(yl.A6)).booleanValue() && (u00Var = this.f12855d) != null) {
                    if (this.f12857f != null) {
                        int i4 = z7.z.f37050b;
                        a8.m.f("Omid javascript session service already started for ad.");
                        return false;
                    }
                    Context context = this.f12852a;
                    u7.k kVar = u7.k.C;
                    kVar.f33329x.getClass();
                    if (!o90.e(context)) {
                        int i10 = z7.z.f37050b;
                        a8.m.f("Unable to initialize omid.");
                        return false;
                    }
                    sq0 sq0Var = hq0Var.V;
                    sq0Var.getClass();
                    if (((JSONObject) sq0Var.f12909b).optBoolean((String) rVar.f34169c.a(yl.C6), true)) {
                        a8.a aVar = this.f12853b;
                        o90 o90Var = kVar.f33329x;
                        WebView webViewZzD = u00Var.zzD();
                        o90Var.getClass();
                        av0 av0Var = (av0) o90.o(new bc0(5, aVar, webViewZzD));
                        if (((Boolean) rVar.f34169c.a(yl.B6)).booleanValue()) {
                            se0 se0Var = this.f12856e;
                            String str = av0Var != null ? UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION : "0";
                            bc0 bc0VarA = se0Var.a();
                            bc0VarA.v("omid_js_session_success", str);
                            bc0VarA.w();
                        }
                        if (av0Var == null) {
                            int i11 = z7.z.f37050b;
                            a8.m.f("Unable to create javascript session service.");
                            return false;
                        }
                        int i12 = z7.z.f37050b;
                        a8.m.e("Created omid javascript session service.");
                        this.f12857f = av0Var;
                        u00Var.T(this);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final synchronized void b() {
        u00 u00Var;
        try {
            av0 av0Var = this.f12857f;
            if (av0Var == null || (u00Var = this.f12855d) == null) {
                return;
            }
            ArrayList arrayListA0 = u00Var.a0();
            int size = arrayListA0.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayListA0.get(i4);
                i4++;
                u7.k.C.f33329x.getClass();
                o90.p(new pa.k0(25, av0Var, (View) obj));
            }
            u00Var.c("onSdkLoaded", w71.f14129d);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void c() {
        u00 u00Var;
        if (this.f12857f == null || (u00Var = this.f12855d) == null) {
            return;
        }
        u00Var.c("onSdkImpression", w71.f14129d);
    }
}
