package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o80 extends xo1 {
    public long C;
    public long D;
    public boolean E;
    public ScheduledFuture F;
    public ScheduledFuture G;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f11223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b9.a f11224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final se0 f11225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f11227f;

    public o80(ScheduledExecutorService scheduledExecutorService, b9.a aVar, se0 se0Var) {
        super(Collections.EMPTY_SET);
        this.f11226e = -1L;
        this.f11227f = -1L;
        this.C = -1L;
        this.D = -1L;
        this.E = false;
        this.f11223b = scheduledExecutorService;
        this.f11224c = aVar;
        this.f11225d = se0Var;
    }

    public final synchronized void A1(int i4) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 20);
        sb2.append("In scheduleRefresh: ");
        sb2.append(i4);
        z7.z.k(sb2.toString());
        if (i4 > 0) {
            long millis = TimeUnit.SECONDS.toMillis(i4);
            if (this.E) {
                long j = this.C;
                if (j <= 0 || millis >= j) {
                    millis = j;
                }
                this.C = millis;
                return;
            }
            this.f11224c.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ul ulVar = yl.f15123nf;
            v7.r rVar = v7.r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                long j10 = this.f11226e;
                if (jElapsedRealtime >= j10 || j10 - jElapsedRealtime > millis) {
                    C1(millis);
                    if (((Boolean) rVar.f34169c.a(yl.Kf)).booleanValue()) {
                        bc0 bc0VarA = this.f11225d.a();
                        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "rtnc");
                        bc0VarA.y();
                    }
                }
            } else {
                long j11 = this.f11226e;
                if (jElapsedRealtime > j11 || j11 - jElapsedRealtime > millis) {
                    C1(millis);
                }
            }
        }
    }

    public final synchronized void B1(int i4) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 28);
        sb2.append("In scheduleShowRefreshedAd: ");
        sb2.append(i4);
        z7.z.k(sb2.toString());
        if (i4 > 0) {
            long millis = TimeUnit.SECONDS.toMillis(i4);
            if (this.E) {
                long j = this.D;
                if (j <= 0 || millis >= j) {
                    millis = j;
                }
                this.D = millis;
                return;
            }
            this.f11224c.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15123nf)).booleanValue()) {
                if (jElapsedRealtime == this.f11227f) {
                    z7.z.k("In scheduleShowRefreshedAd: currentTimeMs = scheduledShowTimeMs");
                }
                long j10 = this.f11227f;
                if (jElapsedRealtime >= j10 || j10 - jElapsedRealtime > millis) {
                    D1(millis);
                }
            } else {
                long j11 = this.f11227f;
                if (jElapsedRealtime > j11 || j11 - jElapsedRealtime > millis) {
                    D1(millis);
                }
            }
        }
    }

    public final synchronized void C1(long j) {
        try {
            ScheduledFuture scheduledFuture = this.F;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                this.F.cancel(false);
            }
            this.f11224c.getClass();
            this.f11226e = SystemClock.elapsedRealtime() + j;
            this.F = this.f11223b.schedule(new j10(this, 1), j, TimeUnit.MILLISECONDS);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void D1(long j) {
        try {
            ScheduledFuture scheduledFuture = this.G;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                this.G.cancel(false);
            }
            this.f11224c.getClass();
            this.f11227f = SystemClock.elapsedRealtime() + j;
            this.G = this.f11223b.schedule(new j10(this, 2), j, TimeUnit.MILLISECONDS);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void l() {
        this.E = false;
        C1(0L);
    }
}
