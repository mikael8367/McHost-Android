package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ib {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f8976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f8977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f8978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f8979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f8980i;
    public Object j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f8981k;

    public ib(nq0 nq0Var, hq0 hq0Var, w70 w70Var, a80 a80Var, bp0 bp0Var, h70 h70Var, t80 t80Var, c80 c80Var, q90 q90Var, u60 u60Var, df0 df0Var) {
        this.f8972a = nq0Var;
        this.f8973b = hq0Var;
        this.f8974c = w70Var;
        this.f8975d = a80Var;
        this.f8976e = bp0Var;
        this.f8977f = h70Var;
        this.f8978g = t80Var;
        this.f8979h = c80Var;
        this.f8980i = q90Var;
        this.j = u60Var;
        this.f8981k = df0Var;
    }

    public void a() {
        za zaVar = (za) this.f8979h;
        if (zaVar != null) {
            zaVar.f15611d = true;
            zaVar.interrupt();
        }
        db[] dbVarArr = (db[]) this.f8978g;
        for (int i4 = 0; i4 < 4; i4++) {
            db dbVar = dbVarArr[i4];
            if (dbVar != null) {
                dbVar.f7232d = true;
                dbVar.interrupt();
            }
        }
        PriorityBlockingQueue priorityBlockingQueue = (PriorityBlockingQueue) this.f8974c;
        PriorityBlockingQueue priorityBlockingQueue2 = (PriorityBlockingQueue) this.f8975d;
        sb sbVar = (sb) this.f8976e;
        wy0 wy0Var = (wy0) this.f8981k;
        za zaVar2 = new za(priorityBlockingQueue, priorityBlockingQueue2, sbVar, wy0Var);
        this.f8979h = zaVar2;
        zaVar2.start();
        for (int i10 = 0; i10 < 4; i10++) {
            db dbVar2 = new db(priorityBlockingQueue2, (zu) this.f8977f, sbVar, wy0Var);
            dbVarArr[i10] = dbVar2;
            dbVar2.start();
        }
    }

    public void b(hb hbVar) {
        hbVar.D = this;
        HashSet hashSet = (HashSet) this.f8973b;
        synchronized (hashSet) {
            hashSet.add(hbVar);
        }
        hbVar.C = Integer.valueOf(((AtomicInteger) this.f8972a).incrementAndGet());
        hbVar.a("add-to-queue");
        c();
        ((PriorityBlockingQueue) this.f8974c).add(hbVar);
    }

    public void c() {
        ArrayList arrayList = (ArrayList) this.j;
        synchronized (arrayList) {
            try {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(hq0 hq0Var) {
        ListenableFuture listenableFutureZ;
        synchronized (this) {
            Iterator it = hq0Var.f8729a.iterator();
            while (it.hasNext()) {
                vi0 vi0VarA = ((s50) this.f8976e).a(hq0Var.f8731b, (String) it.next());
                if (vi0VarA != null && vi0VarA.b((nq0) this.f8981k, hq0Var)) {
                    listenableFutureZ = r41.R(vi0VarA.a((nq0) this.f8981k, hq0Var), hq0Var.R, TimeUnit.MILLISECONDS, (ScheduledExecutorService) this.f8975d);
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15300ya)).booleanValue()) {
                        ms0 ms0VarC = ms0.c((Context) this.f8972a, 12);
                        ms0VarC.i(hq0Var.E);
                        ms0VarC.zza();
                        yv0.N(listenableFutureZ, (qs0) this.f8973b, ms0VarC, false);
                    }
                }
            }
            listenableFutureZ = r41.z(new ug0(3));
        }
        ((jk0) this.f8977f).b((nq0) this.f8981k, hq0Var, listenableFutureZ, (vt0) this.f8978g);
        listenableFutureZ.a(new ka1(0 == true ? 1 : 0, listenableFutureZ, new bc0(6, this, hq0Var, false)), (Executor) this.f8974c);
    }

    public ib(Context context, qs0 qs0Var, jy jyVar, ScheduledExecutorService scheduledExecutorService, s50 s50Var, jk0 jk0Var, vt0 vt0Var) {
        this.f8979h = new za1();
        this.f8980i = new AtomicBoolean();
        this.f8972a = context;
        this.f8973b = qs0Var;
        this.f8974c = jyVar;
        this.f8975d = scheduledExecutorService;
        this.f8976e = s50Var;
        this.f8977f = jk0Var;
        this.f8978g = vt0Var;
    }

    public ib(sb sbVar, zu zuVar) {
        wy0 wy0Var = new wy0(new Handler(Looper.getMainLooper()));
        this.f8972a = new AtomicInteger();
        this.f8973b = new HashSet();
        this.f8974c = new PriorityBlockingQueue();
        this.f8975d = new PriorityBlockingQueue();
        this.f8980i = new ArrayList();
        this.j = new ArrayList();
        this.f8976e = sbVar;
        this.f8977f = zuVar;
        this.f8978g = new db[4];
        this.f8981k = wy0Var;
    }
}
