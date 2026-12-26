package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.iid.FirebaseInstanceIdReceiver;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.SoftReference;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nu1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f11004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11006e;

    public /* synthetic */ nu1(Context context, boolean z2, wu1 wu1Var, qw1 qw1Var) {
        this.f11002a = 0;
        this.f11003b = context;
        this.f11004c = z2;
        this.f11005d = wu1Var;
        this.f11006e = qw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Executor executorUnconfigurableExecutorService;
        int iA;
        switch (this.f11002a) {
            case 0:
                Context context = (Context) this.f11003b;
                MediaMetricsManager mediaMetricsManagerE = b2.v.e(context.getSystemService("media_metrics"));
                pw1 pw1Var = mediaMetricsManagerE == null ? null : new pw1(context, mediaMetricsManagerE.createPlaybackSession());
                if (pw1Var == null) {
                    yv0.A("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (this.f11004c) {
                    ((wu1) this.f11005d).B1(pw1Var);
                }
                qw1 qw1Var = (qw1) this.f11006e;
                LogSessionId sessionId = pw1Var.f11761d.getSessionId();
                synchronized (qw1Var) {
                    fl0 fl0Var = qw1Var.f12186b;
                    if (fl0Var == null) {
                        throw null;
                    }
                    LogSessionId logSessionId = (LogSessionId) fl0Var.f8039b;
                    LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
                    iz.N(logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE));
                    fl0Var.f8039b = sessionId;
                }
                return;
            case 1:
                Intent intent = (Intent) this.f11005d;
                Context context2 = (Context) this.f11003b;
                boolean z2 = this.f11004c;
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.f11006e;
                try {
                    Parcelable parcelableExtra = intent.getParcelableExtra("wrapped_intent");
                    Intent intent2 = parcelableExtra instanceof Intent ? (Intent) parcelableExtra : null;
                    if (intent2 == null) {
                        Bundle extras = intent.getExtras();
                        int iIntValue = UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
                        if (extras != null) {
                            u8.a aVar = new u8.a(intent);
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            synchronized (FirebaseInstanceIdReceiver.class) {
                                try {
                                    SoftReference softReference = FirebaseInstanceIdReceiver.f18354b;
                                    executorUnconfigurableExecutorService = softReference != null ? (Executor) softReference.get() : null;
                                    if (executorUnconfigurableExecutorService == null) {
                                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a8.b("pscm-ack-executor", 2));
                                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                                        executorUnconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
                                        FirebaseInstanceIdReceiver.f18354b = new SoftReference(executorUnconfigurableExecutorService);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                                break;
                            }
                            executorUnconfigurableExecutorService.execute(new androidx.room.n0(15, context2, aVar, countDownLatch));
                            try {
                                iIntValue = ((Integer) Tasks.await(new ic.h(context2).b(intent))).intValue();
                            } catch (InterruptedException | ExecutionException e10) {
                                Log.e("FirebaseMessaging", "Failed to send message to service.", e10);
                            }
                            try {
                                if (!countDownLatch.await(TimeUnit.SECONDS.toMillis(1L), TimeUnit.MILLISECONDS)) {
                                    Log.w("CloudMessagingReceiver", "Message ack timed out");
                                }
                            } catch (InterruptedException e11) {
                                Log.w("CloudMessagingReceiver", "Message ack failed: ".concat(e11.toString()));
                            }
                        }
                        iA = iIntValue;
                        break;
                    } else {
                        iA = FirebaseInstanceIdReceiver.a(intent2);
                    }
                    if (z2 && pendingResult != null) {
                        pendingResult.setResultCode(iA);
                    }
                    if (pendingResult != null) {
                        pendingResult.finish();
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    throw th3;
                }
            case 2:
                x9.c3 c3Var = (x9.c3) this.f11006e;
                x9.h0 h0Var = c3Var.f35411d;
                if (h0Var != null) {
                    c3Var.R(h0Var, this.f11004c ? null : (x9.c4) this.f11005d, (x9.g4) this.f11003b);
                    c3Var.M();
                    return;
                } else {
                    x9.t0 t0Var = ((x9.j1) c3Var.f20791a).f35599f;
                    x9.j1.l(t0Var);
                    t0Var.f35750f.e("Discarding data. Failed to set user property");
                    return;
                }
            case 3:
                x9.c3 c3Var2 = (x9.c3) this.f11006e;
                x9.h0 h0Var2 = c3Var2.f35411d;
                if (h0Var2 != null) {
                    c3Var2.R(h0Var2, this.f11004c ? null : (x9.u) this.f11005d, (x9.g4) this.f11003b);
                    c3Var2.M();
                    return;
                } else {
                    x9.t0 t0Var2 = ((x9.j1) c3Var2.f20791a).f35599f;
                    x9.j1.l(t0Var2);
                    t0Var2.f35750f.e("Discarding data. Failed to send event to service");
                    return;
                }
            default:
                x9.c3 c3Var3 = (x9.c3) this.f11006e;
                x9.h0 h0Var3 = c3Var3.f35411d;
                if (h0Var3 != null) {
                    c3Var3.R(h0Var3, this.f11004c ? null : (x9.e) this.f11005d, (x9.g4) this.f11003b);
                    c3Var3.M();
                    return;
                } else {
                    x9.t0 t0Var3 = ((x9.j1) c3Var3.f20791a).f35599f;
                    x9.j1.l(t0Var3);
                    t0Var3.f35750f.e("Discarding data. Failed to send conditional user property to service");
                    return;
                }
        }
    }

    public /* synthetic */ nu1(FirebaseInstanceIdReceiver firebaseInstanceIdReceiver, Intent intent, Context context, boolean z2, BroadcastReceiver.PendingResult pendingResult) {
        this.f11002a = 1;
        this.f11005d = intent;
        this.f11003b = context;
        this.f11004c = z2;
        this.f11006e = pendingResult;
    }

    public /* synthetic */ nu1(x9.c3 c3Var, x9.g4 g4Var, boolean z2, x8.a aVar, int i4) {
        this.f11002a = i4;
        this.f11003b = g4Var;
        this.f11004c = z2;
        this.f11005d = aVar;
        this.f11006e = c3Var;
    }

    public nu1(x9.c3 c3Var, x9.g4 g4Var, boolean z2, x9.e eVar) {
        this.f11002a = 4;
        this.f11003b = g4Var;
        this.f11004c = z2;
        this.f11005d = eVar;
        Objects.requireNonNull(c3Var);
        this.f11006e = c3Var;
    }
}
