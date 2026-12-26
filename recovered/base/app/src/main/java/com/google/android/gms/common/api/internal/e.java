package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.tx0;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import w8.l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Handler.Callback {
    public static final Status K = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status L = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object M = new Object();
    public static e N;
    public final s1.v C;
    public final AtomicInteger D;
    public final AtomicInteger E;
    public final ConcurrentHashMap F;
    public final q.f G;
    public final q.f H;
    public final tx0 I;
    public volatile boolean J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f5990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public w8.n f5992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y8.d f5993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f5994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v8.e f5995f;

    public e(Context context, Looper looper) {
        v8.e eVar = v8.e.f34207e;
        this.f5990a = 10000L;
        this.f5991b = false;
        this.D = new AtomicInteger(1);
        this.E = new AtomicInteger(0);
        this.F = new ConcurrentHashMap(5, 0.75f, 1);
        this.G = new q.f(0);
        this.H = new q.f(0);
        this.J = true;
        this.f5994e = context;
        tx0 tx0Var = new tx0(looper, this, 3);
        Looper.getMainLooper();
        this.I = tx0Var;
        this.f5995f = eVar;
        this.C = new s1.v(10);
        PackageManager packageManager = context.getPackageManager();
        if (b9.b.f2204g == null) {
            b9.b.f2204g = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (b9.b.f2204g.booleanValue()) {
            this.J = false;
        }
        tx0Var.sendMessage(tx0Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (M) {
            try {
                e eVar = N;
                if (eVar != null) {
                    eVar.E.incrementAndGet();
                    tx0 tx0Var = eVar.I;
                    tx0Var.sendMessageAtFrontOfQueue(tx0Var.obtainMessage(10));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static Status d(a aVar, v8.b bVar) {
        String str = (String) aVar.f5970b.f15779b;
        String strValueOf = String.valueOf(bVar);
        return new Status(17, s.f0.q(new StringBuilder(String.valueOf(str).length() + 63 + strValueOf.length()), "API: ", str, " is not available on this device. Connection failed with: ", strValueOf), bVar.f34196c, bVar);
    }

    public static e e(Context context) {
        e eVar;
        HandlerThread handlerThread;
        synchronized (M) {
            if (N == null) {
                synchronized (l0.f34811g) {
                    try {
                        handlerThread = l0.f34813i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            l0.f34813i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = l0.f34813i;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = v8.e.f34206d;
                N = new e(applicationContext, looper);
            }
            eVar = N;
        }
        return eVar;
    }

    public final p b(com.google.android.gms.common.api.i iVar) {
        a aVar = iVar.f5959f;
        ConcurrentHashMap concurrentHashMap = this.F;
        p pVar = (p) concurrentHashMap.get(aVar);
        if (pVar == null) {
            pVar = new p(this, iVar);
            concurrentHashMap.put(aVar, pVar);
        }
        if (pVar.f6025b.b()) {
            this.H.add(aVar);
        }
        pVar.p();
        return pVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    public final void c(TaskCompletionSource taskCompletionSource, int i4, com.google.android.gms.common.api.i iVar) {
        u uVar;
        e eVar;
        if (i4 != 0) {
            a aVar = iVar.f5959f;
            if (f()) {
                w8.m mVar = (w8.m) w8.l.b().f34810a;
                boolean z2 = true;
                if (mVar != null) {
                    if (mVar.f34821b) {
                        boolean z8 = mVar.f34822c;
                        p pVar = (p) this.F.get(aVar);
                        if (pVar != null) {
                            Object obj = pVar.f6025b;
                            if (obj instanceof w8.e) {
                                w8.e eVar2 = (w8.e) obj;
                                if (eVar2.f34765w == null || eVar2.r()) {
                                    z2 = z8;
                                } else {
                                    w8.f fVarA = u.a(pVar, eVar2, i4);
                                    if (fVarA != null) {
                                        pVar.H++;
                                        z2 = fVarA.f34771c;
                                    }
                                }
                            }
                        } else {
                            z2 = z8;
                        }
                    }
                    uVar = null;
                    eVar = this;
                }
                eVar = this;
                uVar = new u(eVar, i4, aVar, z2 ? System.currentTimeMillis() : 0L, z2 ? SystemClock.elapsedRealtime() : 0L);
            } else {
                uVar = null;
                eVar = this;
            }
            if (uVar != null) {
                Task task = taskCompletionSource.getTask();
                tx0 tx0Var = eVar.I;
                Objects.requireNonNull(tx0Var);
                task.addOnCompleteListener(new b3.l(tx0Var, 1), uVar);
            }
        }
    }

    public final boolean f() {
        int i4;
        if (this.f5991b) {
            return false;
        }
        w8.m mVar = (w8.m) w8.l.b().f34810a;
        if (mVar != null && !mVar.f34821b) {
            return false;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.C.f31915b;
        synchronized (sparseIntArray) {
            i4 = sparseIntArray.get(203400000, -1);
        }
        return i4 == -1 || i4 == 0;
    }

    public final boolean g(v8.b bVar, int i4) {
        v8.e eVar = this.f5995f;
        eVar.getClass();
        Context context = this.f5994e;
        if (!d9.a.n(context)) {
            int i10 = bVar.f34195b;
            PendingIntent activity = bVar.f34196c;
            if (!((i10 == 0 || activity == null) ? false : true)) {
                activity = null;
                Intent intentB = eVar.b(i10, context, null);
                if (intentB != null) {
                    activity = PendingIntent.getActivity(context, 0, intentB, 201326592);
                }
            }
            if (activity != null) {
                int i11 = GoogleApiActivity.f5932b;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", activity);
                intent.putExtra("failing_client_id", i4);
                intent.putExtra("notify_manager", true);
                eVar.i(context, i10, PendingIntent.getActivity(context, 0, intent, n9.c.f28422a | 134217728));
                eVar.getClass();
                Integer num = bVar.f34198e;
                int iIntValue = num == null ? -1 : num.intValue();
                w8.p pVar = new w8.p(iIntValue, bVar.f34195b, System.currentTimeMillis(), context.getPackageName(), false);
                if (eVar.f34208c == null) {
                    eVar.f34208c = new y8.d(context, y8.d.H, com.google.android.gms.common.api.b.f5942l, com.google.android.gms.common.api.h.f5951c);
                }
                y8.d dVar = eVar.f34208c;
                dVar.getClass();
                m mVarD = m.d();
                mVarD.f6018a = new v8.d[]{n9.b.f28420b};
                mVarD.f6019b = false;
                mVarD.f6021d = new oj.a(pVar, 21);
                dVar.c(2, mVarD.c());
                return true;
            }
        }
        return false;
    }

    public final void h(v8.b bVar, int i4) {
        if (g(bVar, i4)) {
            return;
        }
        tx0 tx0Var = this.I;
        tx0Var.sendMessage(tx0Var.obtainMessage(5, i4, 0, bVar));
    }

    /* JADX WARN: Code duplicated, block: B:168:0x0353  */
    /* JADX WARN: Code duplicated, block: B:170:0x0359  */
    /* JADX WARN: Code duplicated, block: B:172:0x038f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0399  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v12 com.google.android.gms.common.api.internal.p, still in use, count: 2, list:
          (r4v12 com.google.android.gms.common.api.internal.p) from 0x034b: IGET (r4v12 com.google.android.gms.common.api.internal.p) A[WRAPPED] (LINE:844) com.google.android.gms.common.api.internal.p.C int
          (r4v12 com.google.android.gms.common.api.internal.p) from 0x0351: PHI (r4 I:??) = (r4v8 com.google.android.gms.common.api.internal.p), (r4v12 com.google.android.gms.common.api.internal.p) binds: [B:166:0x0350, B:221:0x0351] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r18) {
        /*
            Method dump skipped, instruction units count: 1140
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.e.handleMessage(android.os.Message):boolean");
    }
}
