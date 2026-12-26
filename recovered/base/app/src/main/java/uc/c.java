package uc;

import com.google.android.gms.internal.ads.ta;
import com.google.firebase.perf.config.RemoteConfigManager;
import java.util.concurrent.TimeUnit;
import mc.i;
import mc.t;
import mc.u;
import vc.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f33396i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ta f33398b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ta f33401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ta f33402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f33403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f33404h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f33399c = 500;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f33400d = 500;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f33397a = new h();

    static {
        oc.a.d();
        f33396i = TimeUnit.SECONDS.toMicros(1L);
    }

    public c(ta taVar, kj.d dVar, mc.a aVar, String str) {
        i iVar;
        long jLongValue;
        mc.h hVar;
        long jLongValue2;
        t tVar;
        u uVar;
        this.f33398b = taVar;
        long jK = str == "Trace" ? aVar.k() : aVar.k();
        if (str == "Trace") {
            synchronized (u.class) {
                try {
                    if (u.f28163h == null) {
                        u.f28163h = new u();
                    }
                    uVar = u.f28163h;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            RemoteConfigManager remoteConfigManager = aVar.f28141a;
            uVar.getClass();
            vc.d dVar2 = remoteConfigManager.getLong("fpr_rl_trace_event_count_fg");
            if (dVar2.b() && mc.a.l(((Long) dVar2.a()).longValue())) {
                aVar.f28143c.d(((Long) dVar2.a()).longValue(), "com.google.firebase.perf.TraceEventCountForeground");
                jLongValue = ((Long) dVar2.a()).longValue();
            } else {
                vc.d dVarC = aVar.c(uVar);
                jLongValue = (dVarC.b() && mc.a.l(((Long) dVarC.a()).longValue())) ? ((Long) dVarC.a()).longValue() : 300L;
            }
        } else {
            synchronized (i.class) {
                try {
                    if (i.f28151h == null) {
                        i.f28151h = new i();
                    }
                    iVar = i.f28151h;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            RemoteConfigManager remoteConfigManager2 = aVar.f28141a;
            iVar.getClass();
            vc.d dVar3 = remoteConfigManager2.getLong("fpr_rl_network_event_count_fg");
            if (dVar3.b() && mc.a.l(((Long) dVar3.a()).longValue())) {
                aVar.f28143c.d(((Long) dVar3.a()).longValue(), "com.google.firebase.perf.NetworkEventCountForeground");
                jLongValue = ((Long) dVar3.a()).longValue();
            } else {
                vc.d dVarC2 = aVar.c(iVar);
                jLongValue = (dVarC2.b() && mc.a.l(((Long) dVarC2.a()).longValue())) ? ((Long) dVarC2.a()).longValue() : 700L;
            }
        }
        long j = jLongValue;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f33401e = new ta(j, jK, timeUnit);
        this.f33403g = j;
        long jK2 = str == "Trace" ? aVar.k() : aVar.k();
        if (str == "Trace") {
            synchronized (t.class) {
                try {
                    if (t.f28162h == null) {
                        t.f28162h = new t();
                    }
                    tVar = t.f28162h;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            RemoteConfigManager remoteConfigManager3 = aVar.f28141a;
            tVar.getClass();
            vc.d dVar4 = remoteConfigManager3.getLong("fpr_rl_trace_event_count_bg");
            if (dVar4.b() && mc.a.l(((Long) dVar4.a()).longValue())) {
                aVar.f28143c.d(((Long) dVar4.a()).longValue(), "com.google.firebase.perf.TraceEventCountBackground");
                jLongValue2 = ((Long) dVar4.a()).longValue();
            } else {
                vc.d dVarC3 = aVar.c(tVar);
                jLongValue2 = (dVarC3.b() && mc.a.l(((Long) dVarC3.a()).longValue())) ? ((Long) dVarC3.a()).longValue() : 30L;
            }
        } else {
            synchronized (mc.h.class) {
                try {
                    if (mc.h.f28150h == null) {
                        mc.h.f28150h = new mc.h();
                    }
                    hVar = mc.h.f28150h;
                } catch (Throwable th5) {
                    throw th5;
                }
            }
            RemoteConfigManager remoteConfigManager4 = aVar.f28141a;
            hVar.getClass();
            vc.d dVar5 = remoteConfigManager4.getLong("fpr_rl_network_event_count_bg");
            if (dVar5.b() && mc.a.l(((Long) dVar5.a()).longValue())) {
                aVar.f28143c.d(((Long) dVar5.a()).longValue(), "com.google.firebase.perf.NetworkEventCountBackground");
                jLongValue2 = ((Long) dVar5.a()).longValue();
            } else {
                vc.d dVarC4 = aVar.c(hVar);
                jLongValue2 = (dVarC4.b() && mc.a.l(((Long) dVarC4.a()).longValue())) ? ((Long) dVarC4.a()).longValue() : 70L;
            }
        }
        long j10 = jLongValue2;
        this.f33402f = new ta(j10, jK2, timeUnit);
        this.f33404h = j10;
    }

    public final synchronized void a(boolean z2) {
        try {
            this.f33398b = z2 ? this.f33401e : this.f33402f;
            this.f33399c = z2 ? this.f33403g : this.f33404h;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0061 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:3:0x0001, B:9:0x002e, B:14:0x0056, B:16:0x0061, B:19:0x0072, B:21:0x007a, B:10:0x0036, B:11:0x003f, B:12:0x0042, B:13:0x004c), top: B:29:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x007a A[Catch: all -> 0x0070, TRY_LEAVE, TryCatch #0 {all -> 0x0070, blocks: (B:3:0x0001, B:9:0x002e, B:14:0x0056, B:16:0x0061, B:19:0x0072, B:21:0x007a, B:10:0x0036, B:11:0x003f, B:12:0x0042, B:13:0x004c), top: B:29:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x007f A[DONT_GENERATE] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x007f, please report this as an issue */
    public final synchronized boolean b() {
        double d10;
        long nanos;
        double seconds;
        double d11;
        double d12;
        try {
            h hVar = new h();
            h hVar2 = this.f33397a;
            hVar2.getClass();
            double d13 = hVar.f34282b - hVar2.f34282b;
            ta taVar = this.f33398b;
            long j = taVar.f13183b;
            long j10 = taVar.f13182a;
            int[] iArr = vc.f.f34279a;
            TimeUnit timeUnit = (TimeUnit) taVar.f13184c;
            int i4 = iArr[timeUnit.ordinal()];
            if (i4 == 1) {
                d10 = j10 / j;
                nanos = TimeUnit.SECONDS.toNanos(1L);
            } else {
                if (i4 != 2) {
                    if (i4 != 3) {
                        seconds = j10 / timeUnit.toSeconds(j);
                    } else {
                        d10 = j10 / j;
                        nanos = TimeUnit.SECONDS.toMillis(1L);
                    }
                    d11 = (d13 * seconds) / f33396i;
                    if (d11 > 0.0d) {
                        this.f33400d = Math.min(this.f33400d + d11, this.f33399c);
                        this.f33397a = hVar;
                    }
                    d12 = this.f33400d;
                    if (d12 >= 1.0d) {
                        return false;
                    }
                    this.f33400d = d12 - 1.0d;
                    return true;
                }
                d10 = j10 / j;
                nanos = TimeUnit.SECONDS.toMicros(1L);
            }
            seconds = d10 * nanos;
            d11 = (d13 * seconds) / f33396i;
            if (d11 > 0.0d) {
                this.f33400d = Math.min(this.f33400d + d11, this.f33399c);
                this.f33397a = hVar;
            }
            d12 = this.f33400d;
            if (d12 >= 1.0d) {
                return false;
            }
            this.f33400d = d12 - 1.0d;
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
