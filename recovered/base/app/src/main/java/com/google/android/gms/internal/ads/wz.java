package com.google.android.gms.internal.ads;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wz implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f14361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f14362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f14363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f14364e;

    public /* synthetic */ wz(hx hxVar, long j, ho0 ho0Var, Bundle bundle) {
        this.f14360a = 1;
        this.f14362c = hxVar;
        this.f14361b = j;
        this.f14363d = ho0Var;
        this.f14364e = bundle;
    }

    public boolean a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) ((FirebaseMessaging) this.f14363d).f18360b.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public boolean b() throws IOException {
        try {
            if (((FirebaseMessaging) this.f14363d).a() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e10) {
            String message = e10.getMessage();
            if (!"SERVICE_NOT_AVAILABLE".equals(message) && !"INTERNAL_SERVER_ERROR".equals(message) && !"InternalServerError".equals(message)) {
                if (e10.getMessage() != null) {
                    throw e10;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e10.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14360a) {
            case 0:
                HashMap map = new HashMap();
                map.put("event", "precacheComplete");
                map.put("src", (String) this.f14362c);
                map.put("cachedSrc", (String) this.f14363d);
                map.put("totalDuration", Long.toString(this.f14361b));
                ((yz) this.f14364e).r(map);
                return;
            case 1:
                u7.k.C.f33316k.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f14361b;
                boolean zBooleanValue = ((Boolean) en.f7677a.o()).booleanValue();
                Bundle bundle = (Bundle) this.f14364e;
                ho0 ho0Var = (ho0) this.f14363d;
                if (zBooleanValue) {
                    String canonicalName = ho0Var.getClass().getCanonicalName();
                    if (canonicalName == null) {
                        canonicalName = "";
                    }
                    StringBuilder sb2 = new StringBuilder(canonicalName.length() + 25 + String.valueOf(jElapsedRealtime).length());
                    sb2.append("Signal runtime (ms) : ");
                    sb2.append(canonicalName);
                    sb2.append(" = ");
                    sb2.append(jElapsedRealtime);
                    z7.z.k(sb2.toString());
                }
                ul ulVar = yl.V2;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    if (((Boolean) rVar.f34169c.a(yl.f14910b3)).booleanValue()) {
                        synchronized (((hx) this.f14362c)) {
                            int iZzb = ho0Var.zzb();
                            StringBuilder sb3 = new StringBuilder(String.valueOf(iZzb).length() + 3);
                            sb3.append("sig");
                            sb3.append(iZzb);
                            bundle.putLong(sb3.toString(), jElapsedRealtime);
                            break;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.f14362c;
                ic.v vVarB = ic.v.b();
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f14363d;
                if (vVarB.d(firebaseMessaging.f18360b)) {
                    wakeLock.acquire();
                }
                try {
                    try {
                        synchronized (firebaseMessaging) {
                            firebaseMessaging.f18368k = true;
                        }
                        if (!firebaseMessaging.f18367i.s()) {
                            synchronized (firebaseMessaging) {
                                firebaseMessaging.f18368k = false;
                            }
                            if (!ic.v.b().d(firebaseMessaging.f18360b)) {
                                return;
                            }
                        } else if (!ic.v.b().c(firebaseMessaging.f18360b) || a()) {
                            if (b()) {
                                synchronized (firebaseMessaging) {
                                    firebaseMessaging.f18368k = false;
                                }
                            } else {
                                firebaseMessaging.h(this.f14361b);
                            }
                            if (!ic.v.b().d(firebaseMessaging.f18360b)) {
                                return;
                            }
                        } else {
                            com.google.android.gms.common.api.internal.t tVar = new com.google.android.gms.common.api.internal.t();
                            tVar.f6041c = this;
                            tVar.a();
                            if (!ic.v.b().d(firebaseMessaging.f18360b)) {
                                return;
                            }
                        }
                    } catch (IOException e10) {
                        Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e10.getMessage() + ". Won't retry the operation.");
                        synchronized (firebaseMessaging) {
                            firebaseMessaging.f18368k = false;
                            if (!ic.v.b().d(firebaseMessaging.f18360b)) {
                                return;
                            }
                        }
                    }
                    wakeLock.release();
                    return;
                } catch (Throwable th2) {
                    if (ic.v.b().d(firebaseMessaging.f18360b)) {
                        wakeLock.release();
                    }
                    throw th2;
                }
        }
    }

    public wz(yz yzVar, String str, String str2, long j) {
        this.f14360a = 0;
        this.f14362c = str;
        this.f14363d = str2;
        this.f14361b = j;
        this.f14364e = yzVar;
    }

    public wz(FirebaseMessaging firebaseMessaging, long j) {
        this.f14360a = 2;
        this.f14364e = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a8.b("firebase-iid-executor", 2));
        this.f14363d = firebaseMessaging;
        this.f14361b = j;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) firebaseMessaging.f18360b.getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f14362c = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }
}
