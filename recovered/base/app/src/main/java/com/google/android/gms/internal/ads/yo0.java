package com.google.android.gms.internal.ads;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackStateEvent;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Parcel;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yo0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f15345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f15346c;

    public /* synthetic */ yo0(int i4, Object obj, Object obj2) {
        this.f15344a = i4;
        this.f15346c = obj;
        this.f15345b = obj2;
    }

    private final void a() {
        ky1 ky1Var = (ky1) this.f15346c;
        cr0 cr0Var = (cr0) this.f15345b;
        ((sy1) ky1Var.f9980e).zzg();
        oy1 oy1Var = (oy1) ky1Var.f9979d;
        synchronized (oy1Var.f11430a) {
            oy1Var.b();
            cr0Var.run();
        }
    }

    private final void b() {
        ea.t tVar = (ea.t) this.f15346c;
        Runnable runnable = (Runnable) this.f15345b;
        if (tVar.f20820k != null || tVar.f20816f) {
            if (!tVar.f20816f) {
                runnable.run();
                return;
            }
            if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                Log.i("ServiceConnMgrImpl", "Waiting to bind to the service.");
            }
            ArrayList arrayList = tVar.f20814d;
            synchronized (arrayList) {
                arrayList.add(runnable);
            }
            return;
        }
        if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
            Log.i("ServiceConnMgrImpl", "Initiate binding to the service.");
        }
        ArrayList arrayList2 = tVar.f20814d;
        synchronized (arrayList2) {
            arrayList2.add(runnable);
        }
        androidx.room.o oVar = new androidx.room.o(tVar, 1);
        tVar.j = oVar;
        tVar.f20816f = true;
        if (tVar.f20812b.bindService(tVar.f20817g, oVar, 65)) {
            return;
        }
        if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
            Log.i("ServiceConnMgrImpl", "Failed to bind to the service.");
        }
        tVar.f20816f = false;
        ArrayList arrayList3 = tVar.f20814d;
        synchronized (arrayList3) {
            arrayList3.clear();
        }
    }

    private final void c() {
        try {
            d();
        } catch (Error e10) {
            synchronized (((pa.w0) this.f15345b).f29889b) {
                ((pa.w0) this.f15345b).f29890c = 1;
                throw e10;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if (r1 == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        ((java.lang.Runnable) r10.f15346c).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005c, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005d, code lost:
    
        r4 = pa.w0.f29887f;
        r5 = java.util.logging.Level.SEVERE;
        r6 = java.lang.String.valueOf((java.lang.Runnable) r10.f15346c);
        r8 = new java.lang.StringBuilder(r6.length() + 35);
        r8.append("Exception while executing runnable ");
        r8.append(r6);
        r4.log(r5, r8.toString(), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0084, code lost:
    
        r10.f15346c = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.f15345b     // Catch: java.lang.Throwable -> L58
            pa.w0 r2 = (pa.w0) r2     // Catch: java.lang.Throwable -> L58
            java.util.ArrayDeque r2 = r2.f29889b     // Catch: java.lang.Throwable -> L58
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L58
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.f15345b     // Catch: java.lang.Throwable -> L20
            pa.w0 r0 = (pa.w0) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.f29890c     // Catch: java.lang.Throwable -> L20
            r5 = 4
            if (r4 != r5) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L46
        L18:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            goto L46
        L20:
            r0 = move-exception
            goto L87
        L22:
            long r6 = r0.f29891d     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.f29891d = r6     // Catch: java.lang.Throwable -> L20
            r0.f29890c = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.f15345b     // Catch: java.lang.Throwable -> L20
            pa.w0 r4 = (pa.w0) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.f29889b     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            r10.f15346c = r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L47
            java.lang.Object r0 = r10.f15345b     // Catch: java.lang.Throwable -> L20
            pa.w0 r0 = (pa.w0) r0     // Catch: java.lang.Throwable -> L20
            r0.f29890c = r3     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L46
            goto L18
        L46:
            return
        L47:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L58
            r1 = r1 | r2
            r2 = 0
            java.lang.Object r3 = r10.f15346c     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
            r3.run()     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
        L55:
            r10.f15346c = r2     // Catch: java.lang.Throwable -> L58
            goto L2
        L58:
            r0 = move-exception
            goto L89
        L5a:
            r0 = move-exception
            goto L84
        L5c:
            r3 = move-exception
            java.util.logging.Logger r4 = pa.w0.f29887f     // Catch: java.lang.Throwable -> L5a
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r6 = r10.f15346c     // Catch: java.lang.Throwable -> L5a
            java.lang.Runnable r6 = (java.lang.Runnable) r6     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> L5a
            int r7 = r6.length()     // Catch: java.lang.Throwable -> L5a
            int r7 = r7 + 35
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r7 = "Exception while executing runnable "
            r8.append(r7)     // Catch: java.lang.Throwable -> L5a
            r8.append(r6)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r8.toString()     // Catch: java.lang.Throwable -> L5a
            r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L5a
            goto L55
        L84:
            r10.f15346c = r2     // Catch: java.lang.Throwable -> L58
            throw r0     // Catch: java.lang.Throwable -> L58
        L87:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r0     // Catch: java.lang.Throwable -> L58
        L89:
            if (r1 == 0) goto L92
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
        L92:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.yo0.d():void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        PowerManager.WakeLock wakeLock;
        int i4;
        long j;
        boolean z2;
        tq0 tq0Var;
        boolean z8 = false;
        boolean z10 = true;
        switch (this.f15344a) {
            case 0:
                ((cp0) ((n8) this.f15346c).f10805f).f6957d.m((v7.z1) this.f15345b);
                return;
            case 1:
                ((wp0) ((n8) this.f15346c).f10805f).f14281d.m((v7.z1) this.f15345b);
                return;
            case 2:
                ((cq0) ((n8) this.f15346c).f10805f).f6970d.m((v7.z1) this.f15345b);
                return;
            case 3:
                ((es0) ((fj) this.f15346c).f8026f).f7712c.v1(new ry0((bs0) this.f15345b, 29));
                return;
            case 4:
                ru0 ru0Var = (ru0) this.f15346c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f15345b;
                if (atomicBoolean.get()) {
                    new Thread(new yo0(5, (u50) ru0Var.f12521d, atomicBoolean), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 5:
                u50 u50Var = (u50) this.f15346c;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.f15345b;
                synchronized (u50Var) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) u50Var.f13492c) != null) {
                        wakeLock.release();
                    }
                    break;
                }
                return;
            case 6:
                du0 du0Var = (du0) this.f15345b;
                v7.w1 w1Var = (v7.w1) this.f15346c;
                v7.p0 p0Var = du0Var.f7388h;
                if (p0Var != null) {
                    try {
                        p0Var.b3((v7.v2) du0Var.f7385e.get());
                    } catch (RemoteException unused) {
                        int i10 = z7.z.f37050b;
                        a8.m.f("Failed to call onAdsAvailable");
                    }
                    break;
                }
                v7.q0 q0Var = du0Var.f7389i;
                if (q0Var != null) {
                    try {
                        String str = du0Var.f7391l;
                        Parcel parcelG1 = q0Var.g1();
                        parcelG1.writeString(str);
                        vh.e(parcelG1, w1Var);
                        q0Var.G1(parcelG1, 1);
                        return;
                    } catch (RemoteException unused2) {
                        int i11 = z7.z.f37050b;
                        a8.m.f("Failed to call onAdPreloaded");
                        return;
                    }
                }
                return;
            case 7:
                p21 p21Var = (p21) this.f15346c;
                ex0 ex0Var = (ex0) this.f15345b;
                if (!p21Var.f11503a.a(ex0Var)) {
                    throw new bb.m(2);
                }
                p21Var.f11510h.set("2.960507516.".concat(String.valueOf(ex0Var.f7757a.z())));
                return;
            case 8:
                t31 t31Var = (t31) this.f15346c;
                t31Var.f13089c.execute(new s31(t31Var, (za1) this.f15345b, 1, 0L, 1));
                return;
            case 9:
                uj0 uj0Var = (uj0) this.f15346c;
                Runnable runnable = (Runnable) this.f15345b;
                if (((e41) uj0Var.F) != null || uj0Var.f13596a) {
                    if (!uj0Var.f13596a) {
                        runnable.run();
                        return;
                    }
                    ((wb1) uj0Var.f13599d).a("Waiting to bind to the service.", new Object[0]);
                    ArrayList arrayList = (ArrayList) uj0Var.f13601f;
                    synchronized (arrayList) {
                        arrayList.add(runnable);
                        break;
                    }
                    return;
                }
                ((wb1) uj0Var.f13599d).a("Initiate binding to the service.", new Object[0]);
                ArrayList arrayList2 = (ArrayList) uj0Var.f13601f;
                synchronized (arrayList2) {
                    arrayList2.add(runnable);
                    break;
                }
                n41 n41Var = new n41(uj0Var);
                uj0Var.E = n41Var;
                uj0Var.f13596a = true;
                if (((Context) uj0Var.f13597b).bindService((Intent) uj0Var.C, n41Var, 65)) {
                    return;
                }
                ((wb1) uj0Var.f13599d).a("Failed to bind to the service.", new Object[0]);
                uj0Var.f13596a = false;
                ArrayList arrayList3 = (ArrayList) uj0Var.f13601f;
                synchronized (arrayList3) {
                    arrayList3.clear();
                    break;
                }
                return;
            case 10:
                ((t91) this.f15346c).v((q61) this.f15345b);
                return;
            case 11:
                wu1 wu1Var = (wu1) this.f15346c;
                v9 v9Var = (v9) this.f15345b;
                int i12 = wu1Var.f14303a0 - v9Var.f13829b;
                wu1Var.f14303a0 = i12;
                if (v9Var.f13830c) {
                    wu1Var.f14305b0 = v9Var.f13831d;
                    wu1Var.f14307c0 = true;
                }
                if (i12 == 0) {
                    oh ohVar = ((tv1) v9Var.f13832e).f13339a;
                    int iT1 = -1;
                    if (!wu1Var.f14324s0.f13339a.g() && ohVar.g()) {
                        wu1Var.f14325t0 = -1;
                        wu1Var.f14326u0 = 0L;
                    }
                    if (!ohVar.g()) {
                        List listAsList = Arrays.asList(((yv1) ohVar).f15418h);
                        int size = listAsList.size();
                        ArrayList arrayList4 = wu1Var.K;
                        iz.N(size == arrayList4.size());
                        for (int i13 = 0; i13 < listAsList.size(); i13++) {
                            ((uu1) arrayList4.get(i13)).f13695b = (oh) listAsList.get(i13);
                        }
                    }
                    long j10 = -9223372036854775807L;
                    if (wu1Var.f14307c0) {
                        boolean z11 = ((tv1) v9Var.f13832e).f13339a.g() && wu1Var.f14324s0.f13339a.g();
                        boolean zC = ((tv1) v9Var.f13832e).f13340b.c(wu1Var.f14324s0.f13340b);
                        long j11 = ((tv1) v9Var.f13832e).f13342d;
                        long j12 = wu1Var.f14324s0.f13356s;
                        if (z11 || (zC && j11 == j12)) {
                            z10 = false;
                        }
                        if (z10) {
                            iT1 = wu1Var.t1();
                            if (ohVar.g() || ((tv1) v9Var.f13832e).f13340b.b()) {
                                j10 = ((tv1) v9Var.f13832e).f13342d;
                            } else {
                                tv1 tv1Var = (tv1) v9Var.f13832e;
                                vz1 vz1Var = tv1Var.f13340b;
                                long j13 = tv1Var.f13342d;
                                ohVar.o(vz1Var.f14018a, wu1Var.J);
                                j10 = j13;
                            }
                        }
                        i4 = iT1;
                        j = j10;
                        z2 = z10;
                    } else {
                        i4 = -1;
                        j = -9223372036854775807L;
                        z2 = false;
                    }
                    wu1Var.f14307c0 = false;
                    wu1Var.I1((tv1) v9Var.f13832e, 1, z2, wu1Var.f14305b0, j, i4);
                    return;
                }
                return;
            case 12:
                ((pw1) this.f15346c).f11761d.reportPlaybackStateEvent((PlaybackStateEvent) this.f15345b);
                return;
            case 13:
                ((pw1) this.f15346c).f11761d.reportPlaybackMetrics((PlaybackMetrics) this.f15345b);
                return;
            case 14:
                bc0 bc0Var = (bc0) this.f15346c;
                du1 du1Var = (du1) this.f15345b;
                bc0Var.getClass();
                String str2 = zr0.f15760a;
                ((pu1) bc0Var.f6536c).f11749a.Y.o(du1Var);
                return;
            case 15:
                qc1 qc1Var = (qc1) this.f15346c;
                AudioDeviceInfo routedDevice = ((AudioRouting) this.f15345b).getRoutedDevice();
                if (routedDevice != null) {
                    ((Handler) qc1Var.f11991d).post(new cr0(11, qc1Var, routedDevice));
                    return;
                }
                return;
            case 16:
                a();
                return;
            case 17:
                ((nc0) this.f15346c).mo33zza(this.f15345b);
                return;
            case 18:
                e3.j0.g((View) this.f15346c);
                ((ValueAnimator) this.f15345b).start();
                return;
            case 19:
                ((ea.e) this.f15346c).f20771c.f20774c.remove((String) this.f15345b);
                return;
            case 20:
                b();
                return;
            case 21:
                ea.x xVar = (ea.x) this.f15346c;
                Bundle bundle = (Bundle) this.f15345b;
                try {
                    ea.t tVar = xVar.f20830a;
                    if (tVar == null) {
                        throw null;
                    }
                    da.d dVar = (da.d) tVar.f20820k;
                    if (dVar == null) {
                        return;
                    }
                    da.b bVar = (da.b) dVar;
                    Parcel parcelU0 = bVar.u0();
                    int i14 = s9.a.f32076a;
                    parcelU0.writeInt(1);
                    bundle.writeToParcel(parcelU0, 0);
                    bVar.B0(parcelU0, 2);
                    return;
                } catch (RemoteException e10) {
                    Log.e("HpoaClientImpl", "Failed to call hpoaService.show", e10);
                    return;
                }
            case 22:
                ea.f fVar = (ea.f) this.f15346c;
                Bundle bundle2 = (Bundle) this.f15345b;
                try {
                    da.g gVar = (da.g) fVar.f20773b.f20820k;
                    if (gVar == null) {
                        return;
                    }
                    ea.e eVar = fVar.f20775d;
                    da.e eVar2 = (da.e) gVar;
                    Parcel parcelU1 = eVar2.u0();
                    int i15 = s9.a.f32076a;
                    parcelU1.writeInt(1);
                    bundle2.writeToParcel(parcelU1, 0);
                    if (eVar == null) {
                        parcelU1.writeStrongBinder(null);
                    } else {
                        parcelU1.writeStrongBinder(eVar);
                    }
                    eVar2.B0(parcelU1, 4);
                    return;
                } catch (DeadObjectException e11) {
                    Log.e("HsdpClientImpl", "hsdpService is dead", e11);
                    return;
                } catch (RemoteException e12) {
                    Log.e("HsdpClientImpl", "Failed to call hsdpService.endSession", e12);
                    return;
                }
            case 23:
                ((h8.a) ((km) this.f15346c).f9861c).f23128b.evaluateJavascript((String) this.f15345b, null);
                return;
            case 24:
                h8.a aVar = (h8.a) this.f15346c;
                String str3 = (String) this.f15345b;
                WebView webView = aVar.f23128b;
                Context context = aVar.f23127a;
                Uri uriB = Uri.parse(str3);
                try {
                    uriB = (!((Boolean) v7.r.f34166e.f34169c.a(yl.Qd)).booleanValue() || (tq0Var = aVar.f23130d) == null) ? aVar.f23129c.b(uriB, context, webView, null) : tq0Var.a(uriB, context, webView, null);
                    break;
                } catch (rf e13) {
                    int i16 = z7.z.f37050b;
                    a8.m.b("Failed to append the click signal to URL: ", e13);
                    u7.k.C.f33314h.d("TaggingLibraryJsInterface.recordClick", e13);
                }
                aVar.f23135i.b(uriB.toString(), null, null, null);
                return;
            case 25:
                ((p.f) this.f15345b).f29536b.d((Bundle) this.f15346c);
                return;
            case 26:
                p7.d dVar2 = (p7.d) this.f15346c;
                try {
                    dVar2.f29737b.m1(v7.d3.a(dVar2.f29736a, (v7.e2) this.f15345b));
                    return;
                } catch (RemoteException e14) {
                    a8.m.d("Failed to load ad.", e14);
                    return;
                }
            case 27:
                c();
                return;
            case 28:
                ug.m mVar = (ug.m) this.f15345b;
                ListenableFuture listenableFuture = (ListenableFuture) this.f15346c;
                if (listenableFuture.isCancelled()) {
                    mVar.h(null);
                    return;
                }
                while (true) {
                    try {
                        try {
                            Object obj = listenableFuture.get();
                            if (z8) {
                                Thread.currentThread().interrupt();
                            }
                            mVar.resumeWith(obj);
                            return;
                        } catch (ExecutionException e15) {
                            Throwable cause = e15.getCause();
                            kotlin.jvm.internal.m.c(cause);
                            mVar.resumeWith(cf.n5.i(cause));
                            return;
                        }
                    } catch (InterruptedException unused3) {
                        z8 = true;
                    } catch (Throwable th2) {
                        if (z8) {
                            Thread.currentThread().interrupt();
                        }
                        throw th2;
                    }
                }
                break;
            default:
                se0 se0Var = (se0) this.f15346c;
                Long l10 = (Long) this.f15345b;
                u7.k.C.f33316k.getClass();
                h3.n(se0Var, "cld_r", SystemClock.elapsedRealtime() - l10.longValue());
                return;
        }
    }

    public String toString() {
        String str;
        switch (this.f15344a) {
            case 27:
                Runnable runnable = (Runnable) this.f15346c;
                if (runnable != null) {
                    String strValueOf = String.valueOf(runnable);
                    return a4.a.h("SequentialExecutorWorker{running=", strValueOf, strValueOf.length() + 34, "}");
                }
                int i4 = ((pa.w0) this.f15345b).f29890c;
                if (i4 == 1) {
                    str = "IDLE";
                } else if (i4 == 2) {
                    str = "QUEUING";
                } else if (i4 != 3) {
                    str = i4 != 4 ? "null" : "RUNNING";
                } else {
                    str = "QUEUED";
                }
                return a4.a.h("SequentialExecutorWorker{state=", str, str.length() + 32, "}");
            default:
                return super.toString();
        }
    }

    public yo0(du0 du0Var, v7.w1 w1Var) {
        this.f15344a = 6;
        this.f15346c = w1Var;
        Objects.requireNonNull(du0Var);
        this.f15345b = du0Var;
    }

    public yo0(pa.w0 w0Var) {
        this.f15344a = 27;
        this.f15345b = w0Var;
    }

    public yo0(p.f fVar, Bundle bundle) {
        this.f15344a = 25;
        this.f15345b = fVar;
        this.f15346c = bundle;
    }

    public yo0(View view, e3.n0 n0Var, com.google.android.gms.internal.p000firebaseauthapi.f fVar, ValueAnimator valueAnimator) {
        this.f15344a = 18;
        this.f15346c = view;
        this.f15345b = valueAnimator;
    }
}
