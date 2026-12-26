package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.network.model.HttpRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bq implements tp {
    public final z60 C;
    public final t60 D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u7.a f6653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final se0 f6654b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final cu f6656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ji0 f6657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w30 f6658f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a8.p f6655c = null;
    public y7.a E = null;
    public final jy F = ky.f9970h;

    public bq(u7.a aVar, cu cuVar, ji0 ji0Var, se0 se0Var, w30 w30Var, z60 z60Var, t60 t60Var) {
        this.f6653a = aVar;
        this.f6656d = cuVar;
        this.f6657e = ji0Var;
        this.f6654b = se0Var;
        this.f6658f = w30Var;
        this.C = z60Var;
        this.D = t60Var;
    }

    public static int a(Map map) {
        String str = (String) map.get("o");
        if (str == null) {
            return -1;
        }
        if ("p".equalsIgnoreCase(str)) {
            return 7;
        }
        if ("l".equalsIgnoreCase(str)) {
            return 6;
        }
        return "c".equalsIgnoreCase(str) ? 14 : -1;
    }

    public static Uri b(Context context, qf qfVar, Uri uri, View view, Activity activity, tq0 tq0Var) {
        if (qfVar != null) {
            try {
                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Qd)).booleanValue() || tq0Var == null) {
                    if (qfVar.c(uri)) {
                        return qfVar.b(uri, context, view, activity);
                    }
                } else if (qfVar.c(uri)) {
                    return tq0Var.a(uri, context, view, activity);
                }
            } catch (rf unused) {
            } catch (Exception e10) {
                u7.k.C.f33314h.d("OpenGmsgHandler.maybeAddClickSignalsToUri", e10);
            }
        }
        return uri;
    }

    public static Uri c(Uri uri) {
        try {
            if (uri.getQueryParameter("aclk_ms") == null) {
                return uri;
            }
            return uri.buildUpon().appendQueryParameter("aclk_upms", String.valueOf(SystemClock.uptimeMillis())).build();
        } catch (UnsupportedOperationException e10) {
            String strValueOf = String.valueOf(uri.toString());
            int i4 = z7.z.f37050b;
            a8.m.d("Error adding click uptime parameter to url: ".concat(strValueOf), e10);
            return uri;
        }
    }

    public final void d(String str, Bundle bundle, String str2) {
        se0 se0Var = this.f6654b;
        if (se0Var == null) {
            return;
        }
        String strEncodeToString = bundle != null ? Base64.encodeToString(v7.p.f34156g.f34157a.l(bundle, new JSONObject()).toString().getBytes(), 1) : null;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Qe)).booleanValue()) {
            bc0 bc0VarA = se0Var.a();
            bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, str);
            if (str2 != null) {
                bc0VarA.v("gqi", str2);
            }
            if (strEncodeToString != null) {
                bc0VarA.v("hsoe", strEncodeToString);
            }
            bc0VarA.y();
        }
    }

    @Override // com.google.android.gms.internal.ads.tp
    public final void e(Object obj, Map map) {
        w30 w30Var;
        v7.a aVar = (v7.a) obj;
        String str = (String) map.get("u");
        HashMap map2 = new HashMap();
        u00 u00Var = (u00) aVar;
        if (u00Var.q() != null) {
            map2 = u00Var.q().f8771w0;
        }
        String strI = iz.i(str, u00Var.getContext(), true, map2);
        String str2 = (String) map.get("a");
        if (str2 == null) {
            int i4 = z7.z.f37050b;
            a8.m.f("Action missing from an open GMSG.");
            return;
        }
        u7.a aVar2 = this.f6653a;
        if (aVar2 != null && !aVar2.a()) {
            aVar2.b(strI);
        } else {
            ListenableFuture listenableFutureA = (((Boolean) v7.r.f34166e.f34169c.a(yl.Nb)).booleanValue() && (w30Var = this.f6658f) != null && w30.b(strI)) ? w30Var.a(strI, v7.p.f34156g.f34161e) : r41.f(strI);
            listenableFutureA.a(new ka1(0, listenableFutureA, new hx(6, this, map, aVar, str2, false)), this.F);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0080, code lost:
    
        if (((java.lang.Boolean) v7.r.f34166e.f34169c.a(com.google.android.gms.internal.ads.yl.f14917ba)).booleanValue() != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00fb, code lost:
    
        if ((android.os.Build.VERSION.SDK_INT < 33 ? ((java.lang.Boolean) v7.r.f34166e.f34169c.a(com.google.android.gms.internal.ads.yl.W9)).booleanValue() : ((java.lang.Boolean) v7.r.f34166e.f34169c.a(com.google.android.gms.internal.ads.yl.V9)).booleanValue()) != false) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean f(v7.a r11, android.content.Context r12, java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.bq.f(v7.a, android.content.Context, java.lang.String, java.lang.String):boolean");
    }

    public final void g(Context context, String str, String str2) {
        ji0 ji0Var = this.f6657e;
        ji0Var.I(str);
        se0 se0Var = this.f6654b;
        if (se0Var != null) {
            r41.m("dialog_not_shown_reason", str2);
            oi0.j4(context, se0Var, ji0Var, str, "dialog_not_shown", w71.d(1, new Object[]{"dialog_not_shown_reason", str2}, null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0112  */
    /* JADX WARN: Code duplicated, block: B:35:0x0119  */
    /* JADX WARN: Code duplicated, block: B:48:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0157  */
    /* JADX WARN: Code duplicated, block: B:50:0x0162  */
    public final void h(v7.a aVar, Map map, boolean z2, String str, boolean z8, boolean z10) {
        Uri uriBuild;
        Intent intent;
        Intent intentX;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ResolveInfo resolveInfoR;
        boolean z11 = true;
        i(true);
        u00 u00Var = (u00) aVar;
        Context context = u00Var.getContext();
        qf qfVarH0 = u00Var.H0();
        View viewB = u00Var.B();
        tq0 tq0VarN = u00Var.N();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        String str2 = (String) map.get("u");
        if (TextUtils.isEmpty(str2)) {
            intentX = null;
        } else {
            Uri uriC = c(b(context, qfVarH0, Uri.parse(str2), viewB, null, tq0VarN));
            boolean z12 = Boolean.parseBoolean((String) map.get("use_first_package"));
            boolean z13 = Boolean.parseBoolean((String) map.get("use_running_process"));
            if (!Boolean.parseBoolean((String) map.get("use_custom_tabs"))) {
                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.L5)).booleanValue()) {
                    z11 = false;
                }
            }
            if ("http".equalsIgnoreCase(uriC.getScheme())) {
                uriBuild = uriC.buildUpon().scheme(HttpRequest.DEFAULT_SCHEME).build();
            } else {
                uriBuild = HttpRequest.DEFAULT_SCHEME.equalsIgnoreCase(uriC.getScheme()) ? uriC.buildUpon().scheme("http").build() : null;
            }
            ArrayList arrayList = new ArrayList();
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.addFlags(268435456);
            intent2.setData(uriC);
            intent2.setAction("android.intent.action.VIEW");
            if (uriBuild == null) {
                intent = null;
            } else {
                Intent intent3 = new Intent("android.intent.action.VIEW");
                intent3.addFlags(268435456);
                intent3.setData(uriBuild);
                intent3.setAction("android.intent.action.VIEW");
                intent = intent3;
            }
            if (z11) {
                z7.d0 d0Var = u7.k.C.f33309c;
                z7.d0.L(context, intent2);
                z7.d0.L(context, intent);
            }
            ResolveInfo resolveInfoR2 = hf1.r(intent2, arrayList, context);
            if (resolveInfoR2 != null) {
                intentX = hf1.x(intent2, resolveInfoR2);
            } else if (intent != null && (resolveInfoR = hf1.r(intent, new ArrayList(), context)) != null) {
                intentX = hf1.x(intent2, resolveInfoR);
                if (hf1.r(intentX, new ArrayList(), context) == null) {
                    if (!arrayList.isEmpty()) {
                        intentX = intent2;
                    } else if (!z13) {
                        if (z12) {
                            intentX = hf1.x(intent2, (ResolveInfo) arrayList.get(0));
                        } else {
                            intentX = intent2;
                        }
                    } else if (z12) {
                        intentX = hf1.x(intent2, (ResolveInfo) arrayList.get(0));
                    } else {
                        intentX = intent2;
                    }
                }
            } else if (!arrayList.isEmpty()) {
                intentX = intent2;
            } else if (!z13 && activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                int size = arrayList.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size) {
                        ResolveInfo resolveInfo = (ResolveInfo) arrayList.get(i4);
                        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                        while (true) {
                            int i10 = i4 + 1;
                            if (!it.hasNext()) {
                                i4 = i10;
                            } else if (it.next().processName.equals(resolveInfo.activityInfo.packageName)) {
                                intentX = hf1.x(intent2, resolveInfo);
                            }
                        }
                    } else if (z12) {
                        intentX = hf1.x(intent2, (ResolveInfo) arrayList.get(0));
                    } else {
                        intentX = intent2;
                    }
                }
            } else if (z12) {
                intentX = hf1.x(intent2, (ResolveInfo) arrayList.get(0));
            } else {
                intentX = intent2;
            }
        }
        if (!z2 || this.f6657e == null || intentX == null || !f(aVar, u00Var.getContext(), intentX.getData().toString(), str)) {
            try {
                ((u00) aVar).D0(new y7.e(intentX, this.E), z8, z10, str);
            } catch (ActivityNotFoundException e10) {
                String message = e10.getMessage();
                int i11 = z7.z.f37050b;
                a8.m.f(message);
            }
        }
    }

    public final void i(boolean z2) {
        cu cuVar = this.f6656d;
        if (cuVar != null) {
            cuVar.B(z2);
        }
    }

    public final void j(int i4) {
        se0 se0Var;
        String str;
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.O5)).booleanValue() || (se0Var = this.f6654b) == null) {
            return;
        }
        bc0 bc0VarA = se0Var.a();
        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "cct_action");
        switch (i4) {
            case 2:
                str = "CONTEXT_NOT_AN_ACTIVITY";
                break;
            case 3:
                str = "CONTEXT_NULL";
                break;
            case 4:
                str = "CCT_NOT_SUPPORTED";
                break;
            case 5:
                str = "CCT_READY_TO_OPEN";
                break;
            case 6:
                str = "ACTIVITY_NOT_FOUND";
                break;
            case 7:
                str = "EMPTY_URL";
                break;
            case 8:
                str = "UNKNOWN";
                break;
            case 9:
                str = "WRONG_EXP_SETUP";
                break;
            default:
                str = "OPT_OUT";
                break;
        }
        bc0VarA.v("cct_open_status", str);
        bc0VarA.w();
    }
}
