package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ew1 implements iv1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7751a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f7753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f7755e;

    public /* synthetic */ ew1() {
    }

    @Override // com.google.android.gms.internal.ads.iv1
    public void a(tb tbVar) {
        if (this.f7752b) {
            b(zzg());
        }
        this.f7755e = tbVar;
    }

    public void b(long j) {
        this.f7753c = j;
        if (this.f7752b) {
            this.f7754d = SystemClock.elapsedRealtime();
        }
    }

    public void c() {
        if (this.f7752b) {
            throw new IllegalStateException("This stopwatch is already running.");
        }
        this.f7752b = true;
        this.f7754d = ((cf.nh) this.f7755e).o();
    }

    public String toString() {
        String str;
        switch (this.f7751a) {
            case 1:
                long jO = this.f7752b ? (((cf.nh) this.f7755e).o() - this.f7754d) + this.f7753c : this.f7753c;
                TimeUnit timeUnit = TimeUnit.DAYS;
                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                if (timeUnit.convert(jO, timeUnit2) <= 0) {
                    timeUnit = TimeUnit.HOURS;
                    if (timeUnit.convert(jO, timeUnit2) <= 0) {
                        timeUnit = TimeUnit.MINUTES;
                        if (timeUnit.convert(jO, timeUnit2) <= 0) {
                            timeUnit = TimeUnit.SECONDS;
                            if (timeUnit.convert(jO, timeUnit2) <= 0) {
                                timeUnit = TimeUnit.MILLISECONDS;
                                if (timeUnit.convert(jO, timeUnit2) <= 0) {
                                    timeUnit = TimeUnit.MICROSECONDS;
                                    if (timeUnit.convert(jO, timeUnit2) <= 0) {
                                        timeUnit = timeUnit2;
                                    }
                                }
                            }
                        }
                    }
                }
                String str2 = String.format(Locale.ROOT, "%.4g", Double.valueOf(jO / timeUnit2.convert(1L, timeUnit)));
                switch (com.google.android.gms.internal.play_billing.q.f18080a[timeUnit.ordinal()]) {
                    case 1:
                        str = "ns";
                        break;
                    case 2:
                        str = "μs";
                        break;
                    case 3:
                        str = "ms";
                        break;
                    case 4:
                        str = "s";
                        break;
                    case 5:
                        str = "min";
                        break;
                    case 6:
                        str = "h";
                        break;
                    case 7:
                        str = "d";
                        break;
                    default:
                        throw new AssertionError();
                }
                return l.c.i(str2, " ", str);
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.ads.iv1
    public long zzg() {
        long j = this.f7753c;
        if (!this.f7752b) {
            return j;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f7754d;
        tb tbVar = (tb) this.f7755e;
        return (tbVar.f13198a == 1.0f ? zr0.u(jElapsedRealtime) : jElapsedRealtime * ((long) tbVar.f13200c)) + j;
    }

    @Override // com.google.android.gms.internal.ads.iv1
    public tb zzj() {
        return (tb) this.f7755e;
    }

    public ew1(cf.nh nhVar) {
        if (nhVar == null) {
            throw new NullPointerException("ticker");
        }
        this.f7755e = nhVar;
    }
}
