package com.google.android.gms.internal.ads;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Pair;
import android.view.MotionEvent;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f12588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f12589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f12590d;

    public /* synthetic */ s1(int i4, Object obj, Object obj2, Object obj3) {
        this.f12587a = i4;
        this.f12588b = obj;
        this.f12589c = obj2;
        this.f12590d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        jb jbVar;
        final int i4 = 1;
        final int i10 = 0;
        switch (this.f12587a) {
            case 0:
                zu zuVar = (zu) this.f12588b;
                jy1 jy1Var = (jy1) this.f12589c;
                fu1 fu1Var = (fu1) this.f12590d;
                zuVar.getClass();
                String str = zr0.f15760a;
                jw1 jw1Var = ((pu1) zuVar.f15779b).f11749a.M;
                fw1 fw1VarL = jw1Var.l();
                jw1Var.h(fw1VarL, 1017, new sq0(fw1VarL, jy1Var, fu1Var));
                return;
            case 1:
                hb hbVar = (hb) this.f12588b;
                synchronized (hbVar.f8604e) {
                    break;
                }
                com.google.android.gms.common.api.internal.z zVar = (com.google.android.gms.common.api.internal.z) this.f12589c;
                kb kbVar = (kb) zVar.f6059d;
                if (kbVar == null) {
                    hbVar.i(zVar.f6057b);
                } else {
                    synchronized (hbVar.f8604e) {
                        jbVar = hbVar.f8605f;
                        break;
                    }
                    jbVar.b(kbVar);
                }
                if (zVar.f6056a) {
                    hbVar.a("intermediate-response");
                } else {
                    hbVar.b("done");
                }
                Runnable runnable = (Runnable) this.f12590d;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 2:
                ni niVar = (ni) this.f12588b;
                WebView webView = (WebView) this.f12589c;
                if (webView.getSettings().getJavaScriptEnabled()) {
                    try {
                        webView.evaluateJavascript("(function() { return  {text:document.body.innerText}})();", niVar);
                        return;
                    } catch (Throwable unused) {
                        niVar.onReceiveValue("");
                        return;
                    }
                }
                return;
            case 3:
                yy yyVar = ((ty) this.f12590d).M;
                if (yyVar != null) {
                    yyVar.c("error", "what", (String) this.f12588b, "extra", (String) this.f12589c);
                    return;
                }
                return;
            case 4:
                ((k10) this.f12588b).p((String) this.f12589c, (ValueCallback) this.f12590d);
                return;
            case 5:
                w10 w10Var = (w10) this.f12588b;
                Context context = (Context) this.f12589c;
                a8.a aVar = (a8.a) this.f12590d;
                u7.k kVar = u7.k.C;
                kVar.f33316k.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                kVar.f33309c.E(context, aVar.f274a);
                ul ulVar = yl.Wf;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    kVar.f33316k.getClass();
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    bc0 bc0VarA = w10Var.f14030b.a();
                    bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "webview_startup_l");
                    StringBuilder sb2 = new StringBuilder(String.valueOf(jElapsedRealtime2).length());
                    sb2.append(jElapsedRealtime2);
                    bc0VarA.v("webview_startup_l", sb2.toString());
                    bc0VarA.w();
                }
                if (((Boolean) rVar.f34169c.a(yl.f14941cg)).booleanValue()) {
                    ky.f9968f.execute(new g(w10Var, 27));
                    return;
                }
                return;
            case 6:
                ((wt0) this.f12588b).b((String) this.f12589c, (xc.c) this.f12590d, null, null);
                return;
            case 7:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.f12588b;
                String str2 = (String) this.f12589c;
                a8.p pVar = (a8.p) this.f12590d;
                ContentValues contentValues = new ContentValues();
                contentValues.put("event_state", (Integer) 1);
                sQLiteDatabase.update("offline_buffered_pings", contentValues, "gws_query_id = ?", new String[]{str2});
                ji0.Q(sQLiteDatabase, pVar);
                return;
            case 8:
                pk0.c((nq0) this.f12588b, (hq0) this.f12589c, (yi0) this.f12590d);
                return;
            case 9:
                fu0 fu0Var = (fu0) this.f12588b;
                au0 au0Var = (au0) this.f12589c;
                du0 du0Var = (du0) this.f12590d;
                if (fu0Var.f8089b.compareAndSet(false, true)) {
                    au0Var.c(du0Var, true);
                    return;
                }
                return;
            case 10:
                p21 p21Var = (p21) this.f12588b;
                hx0 hx0Var = (hx0) this.f12589c;
                MotionEvent motionEvent = (MotionEvent) this.f12590d;
                try {
                    try {
                        hx0Var.g(motionEvent);
                        break;
                    } catch (ix0 e10) {
                        p21Var.f11506d.d(15005, e10);
                        break;
                    }
                    return;
                } finally {
                    motionEvent.recycle();
                }
            case 11:
                t21 t21Var = (t21) this.f12588b;
                HashMap map = (HashMap) this.f12589c;
                Context context2 = (Context) this.f12590d;
                map.putAll(t21Var.f13070f.a());
                t21Var.e(map);
                map.put("f", "q");
                map.put("ctx", context2);
                return;
            case 12:
                m41 m41Var = (m41) this.f12588b;
                f41 f41Var = (f41) this.f12589c;
                n6.d dVar = (n6.d) this.f12590d;
                String str3 = m41Var.f10467b;
                try {
                    uj0 uj0Var = m41Var.f10466a;
                    if (uj0Var == null) {
                        throw null;
                    }
                    e41 e41Var = (e41) uj0Var.F;
                    if (e41Var == null) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("callerPackage", str3);
                    String str4 = f41Var.f7870a;
                    if (!m41.b(str4)) {
                        str4.getClass();
                        bundle.putString("sessionToken", str4.trim());
                    }
                    String str5 = f41Var.f7871b;
                    if (!m41.b(str5)) {
                        str5.getClass();
                        bundle.putString("appId", str5.trim());
                    }
                    l41 l41Var = new l41(m41Var, dVar);
                    c41 c41Var = (c41) e41Var;
                    Parcel parcelG1 = c41Var.g1();
                    vh.c(parcelG1, bundle);
                    vh.e(parcelG1, l41Var);
                    c41Var.M1(parcelG1, 2);
                    return;
                } catch (RemoteException e11) {
                    m41.f10464c.d(e11, "dismiss overlay display from: %s", str3);
                    return;
                }
            case 13:
                m41 m41Var2 = (m41) this.f12588b;
                h41 h41Var = (h41) this.f12589c;
                n6.d dVar2 = (n6.d) this.f12590d;
                String str6 = m41Var2.f10467b;
                try {
                    uj0 uj0Var2 = m41Var2.f10466a;
                    if (uj0Var2 == null) {
                        throw null;
                    }
                    e41 e41Var2 = (e41) uj0Var2.F;
                    if (e41Var2 == null) {
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("callerPackage", str6);
                    bundle2.putBinder("windowToken", h41Var.f8532a);
                    String str7 = h41Var.f8537f;
                    if (!m41.b(str7)) {
                        str7.getClass();
                        bundle2.putString("adFieldEnifd", str7.trim());
                    }
                    bundle2.putInt("layoutGravity", h41Var.f8534c);
                    bundle2.putFloat("layoutVerticalMargin", h41Var.f8535d);
                    bundle2.putInt("displayMode", 0);
                    bundle2.putInt("triggerMode", 0);
                    bundle2.putInt("theme", 0);
                    bundle2.putInt("windowWidthPx", h41Var.f8536e);
                    if (!m41.b(null) || !m41.b(null)) {
                        throw null;
                    }
                    String str8 = h41Var.f8533b;
                    if (!m41.b(str8)) {
                        str8.getClass();
                        bundle2.putString("appId", str8.trim());
                    }
                    if (!m41.b(null)) {
                        throw null;
                    }
                    bundle2.putBoolean("stableSessionToken", true);
                    l41 l41Var2 = new l41(m41Var2, dVar2);
                    c41 c41Var2 = (c41) e41Var2;
                    Parcel parcelG2 = c41Var2.g1();
                    parcelG2.writeString(str6);
                    vh.c(parcelG2, bundle2);
                    vh.e(parcelG2, l41Var2);
                    c41Var2.M1(parcelG2, 1);
                    return;
                } catch (RemoteException e12) {
                    m41.f10464c.d(e12, "show overlay display from: %s", str6);
                    return;
                }
            case 14:
                lv1 lv1Var = (lv1) this.f12588b;
                r61 r61Var = (r61) this.f12589c;
                vz1 vz1Var = (vz1) this.f12590d;
                jw1 jw1Var2 = lv1Var.f10347c;
                r71 r71VarF = r61Var.f();
                dw1 dw1Var = jw1Var2.f9523g;
                dw1Var.getClass();
                fj fjVar = jw1Var2.f9520d;
                fjVar.getClass();
                fjVar.f8022b = v61.n(r71VarF);
                if (!r71VarF.isEmpty()) {
                    fjVar.f8025e = (vz1) r71VarF.get(0);
                    vz1Var.getClass();
                    fjVar.f8026f = vz1Var;
                }
                if (((vz1) fjVar.f8024d) == null) {
                    fjVar.f8024d = fj.t(dw1Var, (v61) fjVar.f8022b, (vz1) fjVar.f8025e, (og) fjVar.f8021a);
                }
                fjVar.r(dw1Var.p1());
                return;
            case 15:
                Pair pair = (Pair) this.f12589c;
                ((jw1) ((pv1) this.f12588b).f11755b.F).d(((Integer) pair.first).intValue(), (vz1) pair.second, (sz1) this.f12590d);
                return;
            case 16:
                bc0 bc0Var = (bc0) this.f12588b;
                jy1 jy1Var2 = (jy1) this.f12589c;
                fu1 fu1Var2 = (fu1) this.f12590d;
                bc0Var.getClass();
                String str9 = zr0.f15760a;
                jw1 jw1Var3 = ((pu1) bc0Var.f6536c).f11749a.M;
                fw1 fw1VarL2 = jw1Var3.l();
                jw1Var3.h(fw1VarL2, 1009, new ps0(fw1VarL2, jy1Var2, fu1Var2));
                return;
            default:
                AudioTrack audioTrack = (AudioTrack) this.f12588b;
                Handler handler = (Handler) this.f12589c;
                final zg0 zg0Var = (zg0) this.f12590d;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.lx1
                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i10) {
                                    case 0:
                                        zg0 zg0Var2 = zg0Var;
                                        zg0Var2.getClass();
                                        if (Thread.currentThread() == zg0Var2.f15667a) {
                                            zg0Var2.c(-1, hw1.f8813b);
                                            zg0Var2.d();
                                        }
                                        break;
                                    default:
                                        zg0 zg0Var3 = zg0Var;
                                        zg0Var3.getClass();
                                        if (Thread.currentThread() == zg0Var3.f15667a) {
                                            zg0Var3.c(-1, hw1.f8813b);
                                            zg0Var3.d();
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    synchronized (px1.f11765o) {
                        try {
                            int i11 = px1.f11767q - 1;
                            px1.f11767q = i11;
                            if (i11 == 0) {
                                ScheduledExecutorService scheduledExecutorService = px1.f11766p;
                                if (scheduledExecutorService == null) {
                                    throw null;
                                }
                                scheduledExecutorService.shutdown();
                                px1.f11766p = null;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                } catch (Throwable th3) {
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.lx1
                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i4) {
                                    case 0:
                                        zg0 zg0Var2 = zg0Var;
                                        zg0Var2.getClass();
                                        if (Thread.currentThread() == zg0Var2.f15667a) {
                                            zg0Var2.c(-1, hw1.f8813b);
                                            zg0Var2.d();
                                        }
                                        break;
                                    default:
                                        zg0 zg0Var3 = zg0Var;
                                        zg0Var3.getClass();
                                        if (Thread.currentThread() == zg0Var3.f15667a) {
                                            zg0Var3.c(-1, hw1.f8813b);
                                            zg0Var3.d();
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    synchronized (px1.f11765o) {
                        try {
                            int i12 = px1.f11767q - 1;
                            px1.f11767q = i12;
                            if (i12 == 0) {
                                ScheduledExecutorService scheduledExecutorService2 = px1.f11766p;
                                if (scheduledExecutorService2 == null) {
                                    throw null;
                                }
                                scheduledExecutorService2.shutdown();
                                px1.f11766p = null;
                            }
                            throw th3;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
        }
    }

    public s1(oi oiVar, ki kiVar, WebView webView, boolean z2) {
        this.f12587a = 2;
        this.f12589c = webView;
        this.f12590d = oiVar;
        this.f12588b = new ni(this, kiVar, webView, z2);
    }

    public s1(ty tyVar, String str, String str2) {
        this.f12587a = 3;
        this.f12588b = str;
        this.f12589c = str2;
        this.f12590d = tyVar;
    }
}
