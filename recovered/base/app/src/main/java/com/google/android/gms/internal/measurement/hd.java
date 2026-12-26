package com.google.android.gms.internal.measurement;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hd implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ld f17283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pa.t f17284c;

    public /* synthetic */ hd(ld ldVar, pa.t tVar, int i4) {
        this.f17282a = i4;
        this.f17283b = ldVar;
        this.f17284c = tVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[Catch: CancellationException -> 0x0025, ExecutionException -> 0x0028, TryCatch #4 {CancellationException -> 0x0025, ExecutionException -> 0x0028, blocks: (B:5:0x0009, B:7:0x0020, B:20:0x0034, B:22:0x0042, B:24:0x004e, B:30:0x0060, B:32:0x0064, B:14:0x002b, B:35:0x009e), top: B:49:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x004e A[Catch: CancellationException -> 0x0025, ExecutionException -> 0x0028, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0025, ExecutionException -> 0x0028, blocks: (B:5:0x0009, B:7:0x0020, B:20:0x0034, B:22:0x0042, B:24:0x004e, B:30:0x0060, B:32:0x0064, B:14:0x002b, B:35:0x009e), top: B:49:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.common.api.internal.j jVar;
        yd ydVar;
        switch (this.f17282a) {
            case 0:
                ld ldVar = this.f17283b;
                try {
                    pa.m0.b(this.f17284c);
                    return;
                } catch (Exception e10) {
                    String str = ldVar.f17420c;
                    Log.w("FlagStore", a4.a.j(new StringBuilder(String.valueOf(str).length() + 73), "Failed to store account on flag read for: ", str, " which may lead to stale flags."), e10);
                    return;
                }
            default:
                ld ldVar2 = this.f17283b;
                try {
                    ce ceVar = (ce) pa.m0.b(this.f17284c);
                    com.google.android.gms.common.api.internal.j jVar2 = new com.google.android.gms.common.api.internal.j(ceVar, new com.google.android.gms.internal.ads.q3(6, 2, 4));
                    boolean z2 = ldVar2.f17422e;
                    if (z2 || (jVar = ldVar2.f17418a) == null) {
                        synchronized (ldVar2) {
                            if (!z2) {
                                jVar = ldVar2.f17418a;
                                if (jVar != null) {
                                    if (!((la.x) jVar.f6010d).equals((la.x) jVar2.f6010d)) {
                                        ydVar = (yd) ldVar2.f17419b.f17328e.get();
                                        if (ydVar != null) {
                                            ydVar.zza();
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                            ldVar2.f17418a = jVar2;
                            ((AtomicInteger) ldVar2.f17424g.f17458b).incrementAndGet();
                        }
                    } else if (!((la.x) jVar.f6010d).equals((la.x) jVar2.f6010d)) {
                        ydVar = (yd) ldVar2.f17419b.f17328e.get();
                        if (ydVar != null) {
                            ydVar.zza();
                            return;
                        }
                        return;
                    }
                    if (ldVar2.f17422e) {
                        ib ibVar = ldVar2.f17419b;
                        zb zbVar = (zb) ibVar.f17327d.get();
                        String strT = ceVar.t();
                        zbVar.getClass();
                        strT.getClass();
                        pa.a aVarB = zb.b(zbVar.f17861a.d(strT));
                        jd jdVar = new jd(ldVar2, 0);
                        pa.s0 s0VarA = ibVar.a();
                        int i4 = pa.c.H;
                        pa.b bVar = new pa.b(aVarB, Throwable.class, jdVar);
                        aVarB.a(bVar, cf.c1.n(s0VarA, bVar));
                        return;
                    }
                    return;
                } catch (CancellationException e11) {
                    e = e11;
                    if (e.getCause() instanceof SecurityException) {
                        return;
                    }
                    String str2 = ldVar2.f17420c;
                    Log.w("FlagStore", a4.a.j(new StringBuilder(String.valueOf(str2).length() + 64), "Unable to update local snapshot for ", str2, ", may result in stale flags."), e);
                    return;
                } catch (ExecutionException e12) {
                    e = e12;
                    if (e.getCause() instanceof SecurityException) {
                        String str3 = ldVar2.f17420c;
                        Log.w("FlagStore", a4.a.j(new StringBuilder(String.valueOf(str3).length() + 64), "Unable to update local snapshot for ", str3, ", may result in stale flags."), e);
                        return;
                    }
                    return;
                }
        }
    }
}
