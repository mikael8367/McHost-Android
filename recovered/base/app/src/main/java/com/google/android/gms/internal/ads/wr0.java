package com.google.android.gms.internal.ads;

import android.app.AppOpsManager;
import android.content.Context;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import android.util.Log;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.services.UnityAdsConstants;
import java.net.HttpURLConnection;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wr0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f14290b;

    public /* synthetic */ wr0() {
        this.f14289a = 14;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture;
        Object obj;
        boolean z2 = true;
        byte b10 = 0;
        switch (this.f14289a) {
            case 0:
                yr0 yr0Var = (yr0) this.f14290b;
                synchronized (yr0Var) {
                    HashMap map = yr0Var.f15369c;
                    ArrayList arrayList = new ArrayList(map.keySet());
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        ScheduledFuture scheduledFuture = (ScheduledFuture) arrayList.get(i4);
                        xr0 xr0Var = (xr0) map.get(scheduledFuture);
                        if (xr0Var != null && scheduledFuture != null && !scheduledFuture.isDone()) {
                            scheduledFuture.cancel(false);
                            map.remove(scheduledFuture);
                            u7.k.C.f33316k.getClass();
                            long jCurrentTimeMillis = xr0Var.f14631b - System.currentTimeMillis();
                            Runnable runnable = xr0Var.f14630a;
                            long jMax = Math.max(0L, jCurrentTimeMillis);
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            yr0Var.a(runnable, jMax);
                        }
                    }
                }
                return;
            case 1:
                try {
                    WebSettings.getDefaultUserAgent((Context) this.f14290b);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 2:
                hv0 hv0Var = (hv0) this.f14290b;
                AtomicBoolean atomicBoolean = hv0Var.f8805e;
                AudioManager audioManager = hv0Var.f8803c;
                int streamVolume = audioManager.getStreamVolume(3);
                int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                float f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                if (streamMaxVolume > 0 && streamVolume > 0) {
                    f10 = streamVolume / streamMaxVolume;
                    if (f10 > 1.0f) {
                        f10 = 1.0f;
                    }
                }
                atomicBoolean.set(false);
                if (((Float) hv0Var.f8804d.getAndSet(Float.valueOf(f10))).floatValue() != f10) {
                    hv0Var.f8801a.post(new gv0(this, f10));
                    return;
                }
                return;
            case 3:
                ((WebView) this.f14290b).destroy();
                return;
            case 4:
                bc0 bc0Var = ((cw0) this.f14290b).f7026e;
                bc0Var.getClass();
                ew0 ew0Var = new ew0(bc0Var);
                ju0 ju0Var = (ju0) bc0Var.f6536c;
                ew0Var.f7442a = ju0Var;
                ArrayDeque arrayDeque = (ArrayDeque) ju0Var.f9495c;
                arrayDeque.add(ew0Var);
                if (((dw0) ju0Var.f9496d) == null) {
                    dw0 dw0Var = (dw0) arrayDeque.poll();
                    ju0Var.f9496d = dw0Var;
                    if (dw0Var != null) {
                        dw0Var.executeOnExecutor((ThreadPoolExecutor) ju0Var.f9494b, new Object[0]);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f14290b;
                ox0 ox0Var = new ox0();
                Log.d("GASS", "Clearcut logging disabled");
                taskCompletionSource.setResult(new lx0(ox0Var));
                return;
            case 6:
                ((HttpURLConnection) this.f14290b).disconnect();
                return;
            case 7:
                z11 z11Var = (z11) this.f14290b;
                i21 i21Var = (i21) z11Var.f15513a.zzb();
                long j = z11Var.f15517e;
                if (j > 0) {
                    i21Var.f8889e.a(new wr0(i21Var, 8), j);
                    return;
                } else {
                    i21Var.a();
                    return;
                }
            case 8:
                ((i21) this.f14290b).a();
                return;
            case 9:
                u31 u31Var = (u31) this.f14290b;
                uf ufVar = new uf(u31Var, 4);
                try {
                    Object systemService = u31Var.f13469a.getSystemService("connectivity");
                    if (systemService == null) {
                        throw null;
                    }
                    ((ConnectivityManager) systemService).registerDefaultNetworkCallback(ufVar);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 10:
                y31 y31Var = (y31) this.f14290b;
                ng ngVar = new ng(y31Var, 1);
                try {
                    Object systemService2 = y31Var.f14752a.getSystemService("appops");
                    if (systemService2 == null) {
                        throw null;
                    }
                    ((AppOpsManager) systemService2).startWatchingActive(y31.f14751g, y31Var.f14753b, ngVar);
                    return;
                } catch (Throwable unused3) {
                    return;
                }
            case 11:
                uj0 uj0Var = ((n41) this.f14290b).f10770a;
                ((wb1) uj0Var.f13599d).a("unlinkToDeath", new Object[0]);
                IInterface iInterface = (e41) uj0Var.F;
                iInterface.getClass();
                ((th) iInterface).f13255b.unlinkToDeath((o41) uj0Var.D, 0);
                uj0Var.F = null;
                uj0Var.f13596a = false;
                return;
            case 12:
                uj0 uj0Var2 = (uj0) this.f14290b;
                if (((e41) uj0Var2.F) != null) {
                    ((wb1) uj0Var2.f13599d).a("Unbind from service.", new Object[0]);
                    Context context = (Context) uj0Var2.f13597b;
                    n41 n41Var = (n41) uj0Var2.E;
                    n41Var.getClass();
                    context.unbindService(n41Var);
                    uj0Var2.f13596a = false;
                    uj0Var2.F = null;
                    uj0Var2.E = null;
                    ArrayList arrayList2 = (ArrayList) uj0Var2.f13601f;
                    synchronized (arrayList2) {
                        arrayList2.clear();
                        break;
                    }
                    return;
                }
                return;
            case 13:
                ((Runnable) this.f14290b).run();
                return;
            case 14:
                bb1 bb1Var = (bb1) this.f14290b;
                if (bb1Var == null || (listenableFuture = bb1Var.D) == null) {
                    return;
                }
                this.f14290b = null;
                if (listenableFuture.isDone()) {
                    bb1Var.n(listenableFuture);
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture2 = bb1Var.E;
                    bb1Var.E = null;
                    String string = "Timed out";
                    if (scheduledFuture2 != null) {
                        try {
                            long jAbs = Math.abs(scheduledFuture2.getDelay(TimeUnit.MILLISECONDS));
                            if (jAbs > 10) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(jAbs).length() + 55);
                                sb2.append("Timed out (timeout delayed by ");
                                sb2.append(jAbs);
                                sb2.append(" ms after scheduled time)");
                                string = sb2.toString();
                            }
                        } catch (Throwable th2) {
                            bb1Var.f(new ab1(string, 0));
                            throw th2;
                        }
                    }
                    String string2 = listenableFuture.toString();
                    StringBuilder sb3 = new StringBuilder(string.length() + 2 + string2.length());
                    sb3.append(string);
                    sb3.append(": ");
                    sb3.append(string2);
                    bb1Var.f(new ab1(sb3.toString(), 0));
                    listenableFuture.cancel(true);
                    return;
                } catch (Throwable th3) {
                    listenableFuture.cancel(true);
                    throw th3;
                }
            case 15:
                wu1 wu1Var = (wu1) this.f14290b;
                String str = zr0.f15760a;
                int iGenerateAudioSessionId = iz.f(wu1Var.f14310e).generateAudioSessionId();
                if (iGenerateAudioSessionId == -1) {
                    iGenerateAudioSessionId = 0;
                }
                ba0 ba0Var = wu1Var.V;
                aq0 aq0Var = (aq0) ba0Var.f6522c;
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == aq0Var.f6314a.getLooper()) {
                    obj = ba0Var.f6524e;
                } else {
                    iz.N(looperMyLooper == ((aq0) ba0Var.f6521b).f6314a.getLooper());
                    obj = ba0Var.f6525f;
                }
                if (((Integer) obj).intValue() != iGenerateAudioSessionId) {
                    Integer numValueOf = Integer.valueOf(iGenerateAudioSessionId);
                    ba0Var.f6525f = numValueOf;
                    pa.k0 k0Var = new pa.k0(17, ba0Var, numValueOf);
                    aq0 aq0Var2 = (aq0) ba0Var.f6522c;
                    if (aq0Var2.f6314a.getLooper().getThread().isAlive()) {
                        aq0Var2.g(k0Var);
                    }
                    aq0 aq0Var3 = wu1Var.H.C;
                    Handler handler = aq0Var3.f6314a;
                    xp0 xp0VarI = aq0.i();
                    xp0VarI.f14615a = handler.obtainMessage(40, iGenerateAudioSessionId, 0);
                    aq0Var3.d(xp0VarI);
                    return;
                }
                return;
            case 16:
                jw1 jw1Var = ((dv1) this.f14290b).R;
                jw1Var.h(jw1Var.i(), 1034, new en1(27, b10));
                return;
            case 17:
                wv1 wv1Var = (wv1) this.f14290b;
                try {
                    synchronized (wv1Var) {
                    }
                    try {
                        wv1Var.f14332a.b(wv1Var.f14334c, wv1Var.f14335d);
                        return;
                    } finally {
                        wv1Var.b(true);
                    }
                } catch (ku1 e10) {
                    yv0.I("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e10);
                    throw new RuntimeException(e10);
                }
            case 18:
                jw1 jw1Var2 = (jw1) this.f14290b;
                jw1Var2.h(jw1Var2.i(), 1028, new hw1(19));
                jw1Var2.f9522f.e();
                return;
            case 19:
                ((dv) this.f14290b).l();
                return;
            case 20:
                zx1 zx1Var = (zx1) this.f14290b;
                if (zx1Var.X >= 300000) {
                    ((by1) zx1Var.f15838l.f8039b).f6703h1 = true;
                    zx1Var.X = 0L;
                    return;
                }
                return;
            default:
                oy1 oy1Var = (oy1) this.f14290b;
                Object obj2 = oy1Var.f11430a;
                synchronized (obj2) {
                    try {
                        if (oy1Var.f11441m) {
                            return;
                        }
                        long j10 = oy1Var.f11440l - 1;
                        oy1Var.f11440l = j10;
                        if (j10 > 0) {
                            return;
                        }
                        if (j10 >= 0) {
                            oy1Var.a();
                            return;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException();
                        synchronized (obj2) {
                            oy1Var.f11442n = illegalStateException;
                        }
                        return;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
        }
    }

    public String toString() {
        switch (this.f14289a) {
            case 13:
                return ((Runnable) this.f14290b).toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ wr0(dv1 dv1Var, int i4) {
        this.f14289a = 16;
        this.f14290b = dv1Var;
    }

    public /* synthetic */ wr0(Object obj, int i4) {
        this.f14289a = i4;
        this.f14290b = obj;
    }

    public wr0(xv0 xv0Var) {
        this.f14289a = 3;
        this.f14290b = xv0Var.f14649e;
    }

    public wr0(cw0 cw0Var) {
        this.f14289a = 4;
        Objects.requireNonNull(cw0Var);
        this.f14290b = cw0Var;
    }

    public wr0(ya1 ya1Var, Runnable runnable) {
        this.f14289a = 13;
        this.f14290b = runnable;
    }
}
