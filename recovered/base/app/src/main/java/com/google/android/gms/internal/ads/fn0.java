package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fn0 implements ho0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f8046a = new AtomicReference();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f8047b = new AtomicReference(Boolean.FALSE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b9.a f8048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f8049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ho0 f8050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f8051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final se0 f8052g;

    public fn0(ho0 ho0Var, long j, b9.a aVar, jy jyVar, se0 se0Var) {
        this.f8048c = aVar;
        this.f8050e = ho0Var;
        this.f8051f = j;
        this.f8049d = jyVar;
        this.f8052g = se0Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0106  */
    /* JADX WARN: Code duplicated, block: B:8:0x002b  */
    @Override // com.google.android.gms.internal.ads.ho0
    public final ListenableFuture zza() {
        dn0 dn0Var;
        ul ulVar = yl.Fd;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            if (((Boolean) rVar.f34169c.a(yl.Ed)).booleanValue() && !((Boolean) this.f8047b.getAndSet(Boolean.TRUE)).booleanValue()) {
                iy iyVar = ky.f9966d;
                en0 en0Var = new en0(this, 1);
                long j = this.f8051f;
                iyVar.scheduleWithFixedDelay(en0Var, j, j, TimeUnit.MILLISECONDS);
            }
            synchronized (this) {
                try {
                    AtomicReference atomicReference = this.f8046a;
                    dn0 dn0Var2 = (dn0) atomicReference.get();
                    if (dn0Var2 == null) {
                        ListenableFuture listenableFutureZza = this.f8050e.zza();
                        atomicReference.set(new dn0(listenableFutureZza, this.f8051f, this.f8048c));
                        return listenableFutureZza;
                    }
                    if (((Boolean) this.f8047b.get()).booleanValue()) {
                        dn0Var = dn0Var2;
                    } else {
                        b9.a aVar = dn0Var2.f7339c;
                        long j10 = dn0Var2.f7338b;
                        aVar.getClass();
                        if (j10 < SystemClock.elapsedRealtime()) {
                            ListenableFuture listenableFuture = dn0Var2.f7337a;
                            ho0 ho0Var = this.f8050e;
                            dn0 dn0Var3 = new dn0(ho0Var.zza(), this.f8051f, this.f8048c);
                            this.f8046a.set(dn0Var3);
                            if (((Boolean) rVar.f34169c.a(yl.Gd)).booleanValue()) {
                                if (((Boolean) rVar.f34169c.a(yl.Hd)).booleanValue()) {
                                    bc0 bc0VarA = this.f8052g.a();
                                    bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "scs");
                                    bc0VarA.v("sid", String.valueOf(ho0Var.zzb()));
                                    bc0VarA.w();
                                }
                                return listenableFuture;
                            }
                            dn0Var = dn0Var3;
                        } else {
                            dn0Var = dn0Var2;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            AtomicReference atomicReference2 = this.f8046a;
            dn0Var = (dn0) atomicReference2.get();
            if (dn0Var != null) {
                b9.a aVar2 = dn0Var.f7339c;
                long j11 = dn0Var.f7338b;
                aVar2.getClass();
                if (j11 < SystemClock.elapsedRealtime()) {
                    ho0 ho0Var2 = this.f8050e;
                    dn0 dn0Var4 = new dn0(ho0Var2.zza(), this.f8051f, this.f8048c);
                    atomicReference2.set(dn0Var4);
                    dn0Var = dn0Var4;
                }
            } else {
                ho0 ho0Var3 = this.f8050e;
                dn0 dn0Var5 = new dn0(ho0Var3.zza(), this.f8051f, this.f8048c);
                atomicReference2.set(dn0Var5);
                dn0Var = dn0Var5;
            }
        }
        return dn0Var.f7337a;
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final int zzb() {
        return this.f8050e.zzb();
    }
}
