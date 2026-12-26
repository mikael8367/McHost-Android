package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Random;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uj0 implements ja0 {
    public Object C;
    public final Object D;
    public Object E;
    public Object F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f13598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f13599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f13600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f13601f;

    public uj0(Context context, a8.a aVar, my myVar, hq0 hq0Var, u00 u00Var, rq0 rq0Var, boolean z2, vp vpVar, oi0 oi0Var, se0 se0Var) {
        this.f13597b = context;
        this.f13598c = aVar;
        this.f13599d = myVar;
        this.f13600e = hq0Var;
        this.f13601f = u00Var;
        this.C = rq0Var;
        this.D = vpVar;
        this.f13596a = z2;
        this.E = oi0Var;
        this.F = se0Var;
    }

    public void a(int i4, long j) {
        if (i4 == 0) {
            new yc.f("Unable to fetch the latest version of the template.");
            d();
        } else {
            ((ScheduledExecutorService) this.C).schedule(new t1(this, i4, j, 1), ((Random) this.D).nextInt(4), TimeUnit.SECONDS);
        }
    }

    public void b(InputStream inputStream) throws IOException {
        boolean zIsEmpty;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
        String strY = "";
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            strY = l.c.y(strY, line);
            if (line.contains("}")) {
                int iIndexOf = strY.indexOf(123);
                int iLastIndexOf = strY.lastIndexOf(125);
                strY = (iIndexOf < 0 || iLastIndexOf < 0 || iIndexOf >= iLastIndexOf) ? "" : strY.substring(iIndexOf, iLastIndexOf + 1);
                if (strY.isEmpty()) {
                    continue;
                } else {
                    try {
                        JSONObject jSONObject = new JSONObject(strY);
                        if (jSONObject.has("featureDisabled") && jSONObject.getBoolean("featureDisabled")) {
                            zc.g gVar = (zc.g) this.f13601f;
                            new yc.f("The server is temporarily unavailable. Try again in a few minutes.");
                            gVar.a();
                            break;
                        }
                        synchronized (this) {
                            zIsEmpty = ((LinkedHashSet) this.f13597b).isEmpty();
                        }
                        if (zIsEmpty) {
                            break;
                        }
                        if (jSONObject.has("latestTemplateVersionNumber")) {
                            long j = ((zc.e) this.f13599d).f37179g.f37211a.getLong("last_template_version", 0L);
                            long j10 = jSONObject.getLong("latestTemplateVersionNumber");
                            if (j10 > j) {
                                a(3, j10);
                            }
                        }
                        if (jSONObject.has("retryIntervalSeconds")) {
                            e(jSONObject.getInt("retryIntervalSeconds"));
                        }
                        strY = "";
                    } catch (JSONException e10) {
                        new yc.c(10, "Unable to parse config update message.", e10.getCause());
                        d();
                        Log.e("FirebaseRemoteConfig", "Unable to parse latest config update message.", e10);
                    }
                }
            }
        }
        bufferedReader.close();
    }

    public void c() {
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.f13598c;
        if (httpURLConnection == null) {
            return;
        }
        InputStream inputStream = null;
        try {
            try {
                try {
                    inputStream = httpURLConnection.getInputStream();
                    b(inputStream);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (IOException e10) {
                    Log.d("FirebaseRemoteConfig", "Exception thrown when closing connection stream. Retrying connection...", e10);
                }
            } catch (IOException e11) {
                if (!this.f13596a) {
                    Log.d("FirebaseRemoteConfig", "Real-time connection was closed due to an exception.", e11);
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            }
        } catch (Throwable th2) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e12) {
                    Log.d("FirebaseRemoteConfig", "Exception thrown when closing connection stream. Retrying connection...", e12);
                }
            }
            throw th2;
        }
    }

    public synchronized void d() {
        Iterator it = ((LinkedHashSet) this.f13597b).iterator();
        while (it.hasNext()) {
            ((zc.g) it.next()).a();
        }
    }

    public synchronized void e(int i4) {
        ((b9.a) this.E).getClass();
        Date date = new Date(new Date(System.currentTimeMillis()).getTime() + (((long) i4) * 1000));
        zc.j jVar = (zc.j) this.F;
        synchronized (jVar.f37214d) {
            jVar.f37211a.edit().putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    public void f(Runnable runnable) {
        ((Handler) ((j51) this.f13598c).mo48zza()).post(new cr0(5, this, runnable));
    }

    @Override // com.google.android.gms.internal.ads.ja0
    public void i(boolean z2, Context context, q70 q70Var) {
        boolean z8;
        float f10;
        boolean z10;
        vp vpVar = (vp) this.D;
        x20 x20Var = (x20) r41.d0((my) this.f13599d);
        u00 u00Var = (u00) this.f13601f;
        u00Var.T0(true);
        boolean z11 = this.f13596a;
        boolean z12 = false;
        boolean zA = z11 ? vpVar.a(false) : false;
        z7.d0 d0Var = u7.k.C.f33309c;
        boolean zI = z7.d0.i((Context) this.f13597b);
        if (z11) {
            synchronized (vpVar) {
                z10 = vpVar.f13961b;
            }
            if (z10) {
                z12 = true;
                z8 = z12;
            } else {
                z8 = false;
                z12 = true;
            }
        } else {
            z8 = z12;
        }
        if (z12) {
            synchronized (vpVar) {
                f10 = vpVar.f13962c;
            }
        } else {
            f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f11 = f10;
        hq0 hq0Var = (hq0) this.f13600e;
        u7.f fVar = new u7.f(zA, zI, z8, f11, z2, hq0Var.O, false);
        if (q70Var != null) {
            q70Var.A1();
        }
        ga0 ga0Var = (ga0) x20Var.L0.zzb();
        int i4 = hq0Var.Q;
        a8.a aVar = (a8.a) this.f13598c;
        String str = hq0Var.B;
        lq0 lq0Var = hq0Var.f8762s;
        x9.a0.j(context, new AdOverlayInfoParcel(ga0Var, u00Var, i4, aVar, str, fVar, lq0Var.f10302b, lq0Var.f10301a, ((rq0) this.C).f12493g, q70Var, hq0Var.b() ? (oi0) this.E : null, u00Var.zzn()), true, (se0) this.F);
    }

    @Override // com.google.android.gms.internal.ads.ja0
    public hq0 zzb() {
        return (hq0) this.f13600e;
    }

    public uj0() {
        this.f13597b = new HashMap();
        this.f13598c = new HashMap();
        this.f13599d = new HashMap();
        this.f13600e = new HashSet();
        this.f13601f = new HashSet();
        this.C = new HashSet();
        this.D = new HashMap();
        this.E = new HashSet();
        this.F = new WeakHashMap();
    }

    public uj0(Context context, wb1 wb1Var, Intent intent) {
        this.f13601f = new ArrayList();
        this.f13597b = context;
        this.f13599d = wb1Var;
        this.f13600e = "OverlayDisplayService";
        this.C = intent;
        this.f13598c = yv0.b(new ap0(15, (byte) 0));
        this.D = new IBinder.DeathRecipient() { // from class: com.google.android.gms.internal.ads.o41
            @Override // android.os.IBinder.DeathRecipient
            public final /* synthetic */ void binderDied() {
                uj0 uj0Var = this.f11179a;
                ((wb1) uj0Var.f13599d).a("%s : Binder has died.", (String) uj0Var.f13600e);
                ArrayList arrayList = (ArrayList) uj0Var.f13601f;
                synchronized (arrayList) {
                    arrayList.clear();
                }
            }
        };
    }

    public uj0(te.f fVar, se.k kVar, Handler handler) {
        this.f13596a = false;
        this.D = new Object();
        this.E = new se.n(this, 0);
        this.F = new oj.a(this, 8);
        cf.g1.t();
        this.f13597b = fVar;
        this.f13600e = kVar;
        this.f13601f = handler;
    }

    public uj0(HttpURLConnection httpURLConnection, zc.e eVar, zc.b bVar, LinkedHashSet linkedHashSet, zc.g gVar, ScheduledExecutorService scheduledExecutorService, zc.j jVar) {
        this.f13598c = httpURLConnection;
        this.f13599d = eVar;
        this.f13600e = bVar;
        this.f13597b = linkedHashSet;
        this.f13601f = gVar;
        this.C = scheduledExecutorService;
        this.D = new Random();
        this.f13596a = false;
        this.F = jVar;
        this.E = b9.a.f2197a;
    }
}
