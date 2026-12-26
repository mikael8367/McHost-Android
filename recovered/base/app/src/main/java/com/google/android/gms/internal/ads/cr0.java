package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.io.InputStream;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cr0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6980c;

    public /* synthetic */ cr0(int i4, Object obj, Object obj2) {
        this.f6978a = i4;
        this.f6979b = obj;
        this.f6980c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
    
        if (r3 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0048, code lost:
    
        r3 = r3 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004a, code lost:
    
        ((java.lang.Runnable) r12.f6979b).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0051, code lost:
    
        r12.f6979b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0057, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0059, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005b, code lost:
    
        r5 = com.google.android.gms.internal.ads.ya1.f14817f.a();
        r6 = java.util.logging.Level.SEVERE;
        r0 = java.lang.String.valueOf((java.lang.Runnable) r12.f6979b);
        r11 = new java.lang.StringBuilder(r0.length() + 35);
        r11.append("Exception while executing runnable ");
        r11.append(r0);
        r5.logp(r6, "com.google.common.util.concurrent.SequentialExecutor$QueueWorker", "workOnQueue", r11.toString(), (java.lang.Throwable) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0087, code lost:
    
        r12.f6979b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008a, code lost:
    
        r12.f6979b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008c, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a() {
        /*
            r12 = this;
            r1 = 1
            java.lang.String r2 = "Exception while executing runnable "
            r0 = 0
            r3 = r0
        L5:
            java.lang.Object r4 = r12.f6980c     // Catch: java.lang.Throwable -> L55
            com.google.android.gms.internal.ads.ya1 r4 = (com.google.android.gms.internal.ads.ya1) r4     // Catch: java.lang.Throwable -> L55
            java.util.ArrayDeque r5 = r4.f14819b     // Catch: java.lang.Throwable -> L55
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L55
            if (r0 != 0) goto L2c
            int r0 = r4.f14822e     // Catch: java.lang.Throwable -> L21
            r6 = 4
            if (r0 != r6) goto L23
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L21
            if (r3 == 0) goto L42
        L16:
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Error -> L1e
            r0.interrupt()     // Catch: java.lang.Error -> L1e
            goto L42
        L1e:
            r0 = move-exception
            goto L99
        L21:
            r0 = move-exception
            goto L8d
        L23:
            long r7 = r4.f14820c     // Catch: java.lang.Throwable -> L21
            r9 = 1
            long r7 = r7 + r9
            r4.f14820c = r7     // Catch: java.lang.Throwable -> L21
            r4.f14822e = r6     // Catch: java.lang.Throwable -> L21
        L2c:
            java.util.ArrayDeque r0 = r4.f14819b     // Catch: java.lang.Throwable -> L21
            java.lang.Object r0 = r0.poll()     // Catch: java.lang.Throwable -> L21
            java.lang.Runnable r0 = (java.lang.Runnable) r0     // Catch: java.lang.Throwable -> L21
            r12.f6979b = r0     // Catch: java.lang.Throwable -> L21
            if (r0 != 0) goto L43
            java.lang.Object r0 = r12.f6980c     // Catch: java.lang.Throwable -> L21
            com.google.android.gms.internal.ads.ya1 r0 = (com.google.android.gms.internal.ads.ya1) r0     // Catch: java.lang.Throwable -> L21
            r0.f14822e = r1     // Catch: java.lang.Throwable -> L21
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L21
            if (r3 == 0) goto L42
            goto L16
        L42:
            return
        L43:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L21
            boolean r0 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L55
            r3 = r3 | r0
            r4 = 0
            java.lang.Object r0 = r12.f6979b     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            java.lang.Runnable r0 = (java.lang.Runnable) r0     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            r0.run()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            r12.f6979b = r4     // Catch: java.lang.Throwable -> L55
        L53:
            r0 = r1
            goto L5
        L55:
            r0 = move-exception
            goto L8f
        L57:
            r0 = move-exception
            goto L8a
        L59:
            r0 = move-exception
            r10 = r0
            com.google.android.gms.internal.ads.qa1 r0 = com.google.android.gms.internal.ads.ya1.f14817f     // Catch: java.lang.Throwable -> L57
            java.util.logging.Logger r5 = r0.a()     // Catch: java.lang.Throwable -> L57
            java.util.logging.Level r6 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L57
            java.lang.String r7 = "com.google.common.util.concurrent.SequentialExecutor$QueueWorker"
            java.lang.String r8 = "workOnQueue"
            java.lang.Object r0 = r12.f6979b     // Catch: java.lang.Throwable -> L57
            java.lang.Runnable r0 = (java.lang.Runnable) r0     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L57
            int r9 = r0.length()     // Catch: java.lang.Throwable -> L57
            int r9 = r9 + 35
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L57
            r11.<init>(r9)     // Catch: java.lang.Throwable -> L57
            r11.append(r2)     // Catch: java.lang.Throwable -> L57
            r11.append(r0)     // Catch: java.lang.Throwable -> L57
            java.lang.String r9 = r11.toString()     // Catch: java.lang.Throwable -> L57
            r5.logp(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L57
            r12.f6979b = r4     // Catch: java.lang.Throwable -> L55
            goto L53
        L8a:
            r12.f6979b = r4     // Catch: java.lang.Throwable -> L55
            throw r0     // Catch: java.lang.Throwable -> L55
        L8d:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L21
            throw r0     // Catch: java.lang.Throwable -> L55
        L8f:
            if (r3 == 0) goto L98
            java.lang.Thread r2 = java.lang.Thread.currentThread()     // Catch: java.lang.Error -> L1e
            r2.interrupt()     // Catch: java.lang.Error -> L1e
        L98:
            throw r0     // Catch: java.lang.Error -> L1e
        L99:
            java.lang.Object r2 = r12.f6980c
            com.google.android.gms.internal.ads.ya1 r2 = (com.google.android.gms.internal.ads.ya1) r2
            java.util.ArrayDeque r3 = r2.f14819b
            monitor-enter(r3)
            r2.f14822e = r1     // Catch: java.lang.Throwable -> La4
            monitor-exit(r3)     // Catch: java.lang.Throwable -> La4
            throw r0
        La4:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> La4
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.cr0.a():void");
    }

    private final void b() {
        androidx.room.o oVar = (androidx.room.o) this.f6979b;
        ea.t tVar = (ea.t) oVar.f1707b;
        tVar.f20820k = (IInterface) tVar.f20818h.d((IBinder) this.f6980c);
        Log.i("ServiceConnMgrImpl", "notifyOnConnected");
        Iterator it = tVar.f20815e.iterator();
        while (it.hasNext()) {
            ((ea.f) it.next()).getClass();
            Log.i("HsdpClientImpl", "HSDP bound service connected");
        }
        if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
            Log.i("ServiceConnMgrImpl", "linkToDeath");
        }
        int i4 = 0;
        try {
            IInterface iInterface = tVar.f20820k;
            if (iInterface == null) {
                throw null;
            }
            iInterface.asBinder().linkToDeath(tVar.f20819i, 0);
            ea.t tVar2 = (ea.t) oVar.f1707b;
            tVar2.f20816f = false;
            synchronized (tVar2.f20814d) {
                try {
                    ArrayList arrayList = tVar2.f20814d;
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        ((Runnable) obj).run();
                    }
                    tVar2.f20814d.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (RemoteException e10) {
            Log.e("ServiceConnMgrImpl", "linkToDeath failed", e10);
        }
    }

    private final void c() {
        h8.i iVar = (h8.i) this.f6979b;
        kd0 kd0Var = ((kd0[]) this.f6980c)[0];
        if (kd0Var != null) {
            br0 br0Var = iVar.f23168f;
            na1 na1VarF = r41.f(kd0Var);
            synchronized (br0Var) {
                br0Var.f6660a.addFirst(na1VarF);
            }
        }
    }

    private final void d() {
        p4.a aVar = (p4.a) this.f6980c;
        Object obj = this.f6979b;
        if (aVar.f29630c.get()) {
            r8.d dVar = aVar.f29632e;
            if (dVar.f31505h == aVar) {
                SystemClock.uptimeMillis();
                dVar.f31505h = null;
                dVar.b();
            }
        } else {
            r8.d dVar2 = aVar.f29632e;
            if (dVar2.f31504g != aVar) {
                if (dVar2.f31505h == aVar) {
                    SystemClock.uptimeMillis();
                    dVar2.f31505h = null;
                    dVar2.b();
                }
            } else if (!dVar2.f31500c) {
                SystemClock.uptimeMillis();
                dVar2.f31504g = null;
                o4.a aVar2 = dVar2.f31498a;
                if (aVar2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        aVar2.i(obj);
                    } else {
                        aVar2.g(obj);
                    }
                }
            }
        }
        aVar.f29629b = 3;
    }

    private final /* synthetic */ void e() {
        p7.f fVar = (p7.f) this.f6980c;
        p7.j jVar = (p7.j) this.f6979b;
        try {
            jVar.f29753a.b(fVar.f29738a);
        } catch (IllegalStateException e10) {
            dv.a(jVar.getContext()).b("BaseAdView.loadAd", e10);
        }
    }

    private final void f() {
        ug.m mVar = (ug.m) this.f6980c;
        ListenableFuture listenableFuture = (ListenableFuture) this.f6979b;
        if (listenableFuture.isCancelled()) {
            mVar.h(null);
            return;
        }
        try {
            mVar.resumeWith(r2.g.h(listenableFuture));
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause != null) {
                mVar.resumeWith(cf.n5.i(cause));
            } else {
                vf.b bVar = new vf.b();
                kotlin.jvm.internal.m.j(bVar, kotlin.jvm.internal.m.class.getName());
                throw bVar;
            }
        }
    }

    private final void g() {
        r5.v vVarE = r5.v.e();
        String str = t5.a.f32818e;
        StringBuilder sb2 = new StringBuilder("Scheduling work ");
        a6.r rVar = (a6.r) this.f6979b;
        sb2.append(rVar.f222a);
        vVarE.a(str, sb2.toString());
        ((t5.a) this.f6980c).f32819a.a(rVar);
    }

    private final void h() {
        IBinder iBinder = (IBinder) this.f6980c;
        u8.k kVar = (u8.k) this.f6979b;
        synchronized (kVar) {
            if (iBinder == null) {
                kVar.b("Null service connection");
                return;
            }
            try {
                kVar.f33363c = new s1.v(iBinder);
                kVar.f33361a = 2;
                ((ScheduledExecutorService) kVar.f33366f.f33376d).execute(new u8.i(kVar, 1));
            } catch (RemoteException e10) {
                kVar.b(e10.getMessage());
            }
        }
    }

    private final void i() {
        x9.r1 r1Var = (x9.r1) this.f6979b;
        r1Var.b();
        if (kj.d.l()) {
            r1Var.h().H(this);
            return;
        }
        x9.n nVar = (x9.n) this.f6980c;
        boolean z2 = nVar.f35643c != 0;
        nVar.f35643c = 0L;
        if (z2) {
            nVar.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        wt wtVar;
        Object c41Var;
        dv dvVar;
        q5.j jVar;
        r8.i iVar;
        m.g gVar;
        int i4 = 0;
        z = false;
        boolean z2 = false;
        switch (this.f6978a) {
            case 0:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) this.f6980c;
                InputStream inputStream = (InputStream) this.f6979b;
                try {
                    try {
                        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptor);
                        try {
                            b9.b.e(inputStream, autoCloseOutputStream, false);
                            autoCloseOutputStream.close();
                            inputStream.close();
                            return;
                        } catch (Throwable th2) {
                            try {
                                autoCloseOutputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (Throwable th4) {
                        if (inputStream == null) {
                            throw th4;
                        }
                        try {
                            inputStream.close();
                            throw th4;
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                            throw th4;
                        }
                    }
                } catch (IOException unused) {
                    return;
                }
            case 1:
                rs0 rs0Var = (rs0) this.f6979b;
                os0 os0Var = (os0) this.f6980c;
                synchronized (rs0.H) {
                    try {
                        if (!rs0Var.E) {
                            rs0Var.E = true;
                            if (rs0.a()) {
                                try {
                                    z7.d0 d0Var = u7.k.C.f33309c;
                                    rs0Var.f12515d = z7.d0.M(rs0Var.f12512a);
                                } catch (RemoteException | RuntimeException e10) {
                                    u7.k.C.f33314h.d("CuiMonitor.gettingAppIdFromManifest", e10);
                                }
                                v8.f fVar = v8.f.f34210b;
                                Context context = rs0Var.f12512a;
                                fVar.getClass();
                                rs0Var.f12516e = v8.f.a(context);
                                ul ulVar = yl.f15103ma;
                                v7.r rVar = v7.r.f34166e;
                                int iIntValue = ((Integer) rVar.f34169c.a(ulVar)).intValue();
                                if (((Boolean) rVar.f34169c.a(yl.Kd)).booleanValue()) {
                                    long j = iIntValue;
                                    ky.f9966d.scheduleWithFixedDelay(rs0Var, j, j, TimeUnit.MILLISECONDS);
                                } else {
                                    long j10 = iIntValue;
                                    ky.f9966d.scheduleAtFixedRate(rs0Var, j10, j10, TimeUnit.MILLISECONDS);
                                }
                                if (((Boolean) rVar.f34169c.a(yl.f15202sa)).booleanValue()) {
                                    rs0Var.D.a();
                                }
                                break;
                            }
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
                if (rs0.a() && os0Var != null) {
                    synchronized (rs0.G) {
                        try {
                            vs0 vs0Var = rs0Var.f12514c;
                            int iZ = ((ys0) vs0Var.f6964b).z();
                            ul ulVar2 = yl.f15119na;
                            v7.r rVar2 = v7.r.f34166e;
                            if (iZ >= ((Integer) rVar2.f34169c.a(ulVar2)).intValue()) {
                                return;
                            }
                            ss0 ss0VarB = ts0.B();
                            int i10 = os0Var.f11401m;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).X(i10);
                            boolean z8 = os0Var.f11391b;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).C(z8);
                            long j11 = os0Var.f11390a;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).D(j11);
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).Y();
                            String str = rs0Var.f12513b.f274a;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).F(str);
                            String str2 = rs0Var.f12515d;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).G(str2);
                            String str3 = Build.VERSION.RELEASE;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).H(str3);
                            int i11 = Build.VERSION.SDK_INT;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).I(i11);
                            int i12 = os0Var.f11403o;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).z(i12);
                            int i13 = os0Var.f11392c;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).K(i13);
                            long j12 = rs0Var.f12516e;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).L(j12);
                            int i14 = os0Var.f11402n;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).A(i14);
                            String str4 = os0Var.f11393d;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).M(str4);
                            String str5 = os0Var.f11394e;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).N(str5);
                            String str6 = os0Var.f11395f;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).O(str6);
                            ee0 ee0VarB = rs0Var.f12517f.b(os0Var.f11395f);
                            String string = (ee0VarB == null || (wtVar = ee0VarB.f7631b) == null) ? "" : wtVar.toString();
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).P(string);
                            String str7 = os0Var.f11396g;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).Q(str7);
                            int i15 = os0Var.f11397h;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).U(i15);
                            String str8 = os0Var.f11399k;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).T(str8);
                            String str9 = os0Var.f11398i;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).R(str9);
                            String str10 = os0Var.j;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).S(str10);
                            long j13 = os0Var.f11400l;
                            ss0VarB.c();
                            ((ts0) ss0VarB.f6964b).E(j13);
                            if (((Boolean) rVar2.f34169c.a(yl.f15186ra)).booleanValue()) {
                                AbstractCollection abstractCollection = rs0Var.C;
                                ss0VarB.c();
                                ((ts0) ss0VarB.f6964b).J(abstractCollection);
                            }
                            if (((Boolean) rVar2.f34169c.a(yl.f15202sa)).booleanValue()) {
                                y10 y10Var = rs0Var.D;
                                br1 br1Var = y10Var.f14701b;
                                String str11 = y10Var.f14700a;
                                if (br1Var != null) {
                                    ss0VarB.c();
                                    ((ts0) ss0VarB.f6964b).V(br1Var);
                                }
                                if (str11 != null) {
                                    ss0VarB.c();
                                    ((ts0) ss0VarB.f6964b).W(str11);
                                }
                            }
                            ws0 ws0VarZ = xs0.z();
                            ws0VarZ.c();
                            ((xs0) ws0VarZ.f6964b).A((ts0) ss0VarB.e());
                            vs0Var.c();
                            ((ys0) vs0Var.f6964b).B((xs0) ws0VarZ.e());
                            return;
                        } catch (Throwable th7) {
                            throw th7;
                        }
                    }
                }
                return;
            case 2:
                du0 du0Var = (du0) this.f6980c;
                v7.z1 z1Var = (v7.z1) this.f6979b;
                v7.q0 q0Var = du0Var.f7389i;
                if (q0Var != null) {
                    try {
                        String str12 = du0Var.f7391l;
                        Parcel parcelG1 = q0Var.g1();
                        parcelG1.writeString(str12);
                        vh.c(parcelG1, z1Var);
                        q0Var.G1(parcelG1, 3);
                        return;
                    } catch (RemoteException unused2) {
                        int i16 = z7.z.f37050b;
                        a8.m.f("Failed to call onAdFailedToPreload");
                        return;
                    }
                }
                return;
            case 3:
                t21 t21Var = (t21) this.f6979b;
                InputEvent inputEvent = (InputEvent) this.f6980c;
                t21Var.getClass();
                try {
                    t21Var.f(inputEvent);
                    if (inputEvent instanceof MotionEvent) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (inputEvent instanceof MotionEvent) {
                        ((MotionEvent) inputEvent).recycle();
                    }
                }
            case 4:
                IBinder iBinder = (IBinder) this.f6980c;
                int i17 = d41.f7139a;
                if (iBinder == null) {
                    c41Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.lmd.protocol.ILmdOverlayService");
                    c41Var = iInterfaceQueryLocalInterface instanceof e41 ? (e41) iInterfaceQueryLocalInterface : new c41(iBinder, "com.google.android.play.core.lmd.protocol.ILmdOverlayService", 0);
                }
                n41 n41Var = (n41) this.f6979b;
                uj0 uj0Var = n41Var.f10770a;
                uj0Var.F = c41Var;
                ((wb1) uj0Var.f13599d).a("linkToDeath", new Object[0]);
                try {
                    e41 e41Var = (e41) uj0Var.F;
                    if (e41Var == null) {
                        throw null;
                    }
                    ((th) e41Var).f13255b.linkToDeath((o41) uj0Var.D, 0);
                    uj0 uj0Var2 = n41Var.f10770a;
                    uj0Var2.f13596a = false;
                    synchronized (((ArrayList) uj0Var2.f13601f)) {
                        try {
                            ArrayList arrayList = (ArrayList) uj0Var2.f13601f;
                            int size = arrayList.size();
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                ((Runnable) obj).run();
                            }
                            ((ArrayList) uj0Var2.f13601f).clear();
                        } catch (Throwable th8) {
                            throw th8;
                        }
                        break;
                    }
                    return;
                } catch (RemoteException e11) {
                    ((wb1) n41Var.f10770a.f13599d).d(e11, "linkToDeath failed", new Object[0]);
                }
                break;
            case 5:
                uj0 uj0Var3 = (uj0) this.f6979b;
                try {
                    ((Runnable) this.f6980c).run();
                    return;
                } catch (RuntimeException e12) {
                    ((wb1) uj0Var3.f13599d).c("error caused by ", e12);
                    return;
                }
            case 6:
                a();
                return;
            case 7:
                ((pw1) this.f6979b).f11761d.reportNetworkEvent((NetworkEvent) this.f6980c);
                return;
            case 8:
                ((pw1) this.f6979b).f11761d.reportTrackChangeEvent((TrackChangeEvent) this.f6980c);
                return;
            case 9:
                ((pw1) this.f6979b).f11761d.reportPlaybackErrorEvent((PlaybackErrorEvent) this.f6980c);
                return;
            case 10:
                bc0 bc0Var = (bc0) this.f6979b;
                synchronized (((eu1) this.f6980c)) {
                }
                String str13 = zr0.f15760a;
                jw1 jw1Var = ((pu1) bc0Var.f6536c).f11749a.M;
                jw1Var.h(jw1Var.k((vz1) jw1Var.f9520d.f8025e), 1013, new hw1(23));
                return;
            case 11:
                qc1 qc1Var = (qc1) this.f6979b;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.f6980c;
                if (((mx1) qc1Var.f11992e) == null || (dvVar = ((rx1) ((ps0) qc1Var.f11990c).f11737b).f12559f) == null || audioDeviceInfo.equals((AudioDeviceInfo) dvVar.F)) {
                    return;
                }
                dvVar.F = audioDeviceInfo;
                Context context2 = dvVar.f7402a;
                a60 a60Var = (a60) dvVar.G;
                List listJ = dvVar.j();
                r71 r71Var = sw1.f12954e;
                dvVar.k(sw1.a(context2, context2.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), a60Var, audioDeviceInfo, listJ));
                return;
            case 12:
                yy1 yy1Var = (yy1) this.f6979b;
                yy1Var.Z.set(yy1Var.l((u50) this.f6980c, yy1Var.T, 0));
                return;
            case 13:
                m02 m02Var = (m02) this.f6979b;
                c3 c3Var = (c3) this.f6980c;
                m02Var.X = m02Var.O == null ? c3Var : new t2(-9223372036854775807L, 0L);
                m02Var.Y = c3Var.zza();
                if (!m02Var.f10420c0 && c3Var.zza() == -9223372036854775807L) {
                    z2 = true;
                }
                m02Var.Z = z2;
                m02Var.f10416a0 = true == z2 ? 7 : 1;
                if (m02Var.T) {
                    m02Var.f10424f.s(m02Var.Y, c3Var, z2);
                    return;
                } else {
                    m02Var.n();
                    return;
                }
            case 14:
                ((ea.e) this.f6979b).f20771c.f20774c.remove((String) this.f6980c);
                return;
            case 15:
                k9.e eVar = (k9.e) this.f6979b;
                View view = (View) this.f6980c;
                Log.i("HsdpLoadingPanel", "hideLoading");
                try {
                    if (view.getParent() != null) {
                        ((WindowManager) eVar.f25507c).removeView(view);
                    }
                    break;
                } catch (RuntimeException e13) {
                    Log.e("HsdpLoadingPanel", "Error removing view from WindowManager", e13);
                }
                eVar.f25508d = null;
                return;
            case 16:
                b();
                return;
            case 17:
                ea.x xVar = (ea.x) this.f6979b;
                Bundle bundle = (Bundle) this.f6980c;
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
                    int i18 = s9.a.f32076a;
                    parcelU0.writeInt(1);
                    bundle.writeToParcel(parcelU0, 0);
                    bVar.B0(parcelU0, 3);
                    return;
                } catch (RemoteException e14) {
                    Log.e("HpoaClientImpl", "Failed to call hpoaService.endSession", e14);
                    return;
                }
            case 18:
                c();
                return;
            case 19:
                ((h8.a) ((km) this.f6979b).f9861c).f23128b.evaluateJavascript((String) this.f6980c, null);
                return;
            case 20:
                k9.e eVar2 = (k9.e) this.f6979b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f6980c;
                Context context3 = (Context) eVar2.f25506b;
                String string2 = k9.e.w(context3).getString("app_set_id", null);
                long j14 = k9.e.w(context3).getLong("app_set_id_last_used_time", -1L);
                long j15 = j14 != -1 ? j14 + 33696000000L : -1L;
                if (string2 != null && System.currentTimeMillis() <= j15) {
                    try {
                        k9.e.x(context3);
                    } catch (k9.d e15) {
                        taskCompletionSource.setException(e15);
                        return;
                    }
                    break;
                } else {
                    string2 = UUID.randomUUID().toString();
                    try {
                        if (!context3.getSharedPreferences("app_set_id_storage", 0).edit().putString("app_set_id", string2).commit()) {
                            String strValueOf = String.valueOf(context3.getPackageName());
                            Log.e("AppSet", strValueOf.length() != 0 ? "Failed to store app set ID generated for App ".concat(strValueOf) : new String("Failed to store app set ID generated for App "));
                            throw new k9.d("Failed to store the app set ID.");
                        }
                        k9.e.x(context3);
                        if (!context3.getSharedPreferences("app_set_id_storage", 0).edit().putLong("app_set_id_creation_time", System.currentTimeMillis()).commit()) {
                            String strValueOf2 = String.valueOf(context3.getPackageName());
                            Log.e("AppSet", strValueOf2.length() != 0 ? "Failed to store app set ID creation time for App ".concat(strValueOf2) : new String("Failed to store app set ID creation time for App "));
                            throw new k9.d("Failed to store the app set ID creation time.");
                        }
                    } catch (k9.d e16) {
                        taskCompletionSource.setException(e16);
                        return;
                    }
                }
                taskCompletionSource.setResult(new n8.b(string2, 1));
                return;
            case 21:
                m.g gVar2 = (m.g) this.f6979b;
                m.j jVar2 = (m.j) this.f6980c;
                l.j jVar3 = jVar2.f27903c;
                if (jVar3 != null && (jVar = jVar3.f26164e) != null && (iVar = ((ActionMenuView) jVar.f30337b).P) != null) {
                    Toolbar toolbar = (Toolbar) iVar.f31512a;
                    m.j jVar4 = toolbar.f1057a.O;
                    if (jVar4 == null || (gVar = jVar4.N) == null || !gVar.b()) {
                        Iterator it = toolbar.f1068f0.f20559b.iterator();
                        while (it.hasNext()) {
                            ((g4.u) ((e3.i) it.next())).f22051a.s();
                        }
                    }
                }
                ActionMenuView actionMenuView = jVar2.C;
                if (actionMenuView != null && actionMenuView.getWindowToken() != null) {
                    if (gVar2.b()) {
                        jVar2.N = gVar2;
                    } else if (gVar2.f26211e != null) {
                        gVar2.d(0, 0, false, false);
                        jVar2.N = gVar2;
                    }
                }
                jVar2.P = null;
                return;
            case 22:
                d();
                return;
            case 23:
                e();
                return;
            case 24:
                f();
                return;
            case 25:
                g();
                return;
            case 26:
                h();
                return;
            case 27:
                ((ug.m) this.f6980c).B((ug.b1) this.f6979b);
                return;
            case 28:
                i();
                return;
            default:
                x9.z3 z3Var = ((x9.p1) this.f6980c).f35676a;
                z3Var.V();
                x9.e eVar3 = (x9.e) this.f6979b;
                if (eVar3.f35445c.e() == null) {
                    z3Var.getClass();
                    String str14 = eVar3.f35443a;
                    w8.z.h(str14);
                    x9.g4 g4VarQ = z3Var.Q(str14);
                    if (g4VarQ != null) {
                        z3Var.a0(eVar3, g4VarQ);
                        return;
                    }
                    return;
                }
                z3Var.getClass();
                String str15 = eVar3.f35443a;
                w8.z.h(str15);
                x9.g4 g4VarQ2 = z3Var.Q(str15);
                if (g4VarQ2 != null) {
                    z3Var.Z(eVar3, g4VarQ2);
                    return;
                }
                return;
        }
    }

    public String toString() {
        String str;
        switch (this.f6978a) {
            case 6:
                Runnable runnable = (Runnable) this.f6979b;
                if (runnable != null) {
                    String string = runnable.toString();
                    return a4.a.j(new StringBuilder(string.length() + 34), "SequentialExecutorWorker{running=", string, "}");
                }
                int i4 = ((ya1) this.f6980c).f14822e;
                if (i4 == 1) {
                    str = "IDLE";
                } else if (i4 == 2) {
                    str = "QUEUING";
                } else if (i4 != 3) {
                    str = i4 != 4 ? "null" : "RUNNING";
                } else {
                    str = "QUEUED";
                }
                return a4.a.j(new StringBuilder(str.length() + 32), "SequentialExecutorWorker{state=", str, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ cr0(int i4, Object obj, Object obj2, boolean z2) {
        this.f6978a = i4;
        this.f6980c = obj;
        this.f6979b = obj2;
    }

    public cr0(du0 du0Var, v7.z1 z1Var) {
        this.f6978a = 2;
        this.f6979b = z1Var;
        Objects.requireNonNull(du0Var);
        this.f6980c = du0Var;
    }

    public /* synthetic */ cr0(ya1 ya1Var) {
        this.f6978a = 6;
        this.f6980c = ya1Var;
    }
}
