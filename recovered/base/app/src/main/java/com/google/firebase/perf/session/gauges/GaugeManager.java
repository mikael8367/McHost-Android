package com.google.firebase.perf.session.gauges;

import android.content.Context;
import bb.p;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import mc.a;
import mc.n;
import mc.o;
import s.f0;
import tc.b;
import tc.c;
import tc.d;
import tc.e;
import uc.f;
import vc.h;
import vc.i;
import wc.l;
import wc.q;
import wc.r;
import wc.t;
import wc.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class GaugeManager {
    private static final long APPROX_NUMBER_OF_DATA_POINTS_PER_GAUGE_METRIC = 20;
    private static final long INVALID_GAUGE_COLLECTION_FREQUENCY = -1;
    private static final long TIME_TO_WAIT_BEFORE_FLUSHING_GAUGES_QUEUE_MS = 20;
    private l applicationProcessState;
    private final a configResolver;
    private final p cpuGaugeCollector;
    private ScheduledFuture gaugeManagerDataCollectionJob;
    private final p gaugeManagerExecutor;
    private d gaugeMetadataManager;
    private final p memoryGaugeCollector;
    private String sessionId;
    private final f transportManager;
    private static final oc.a logger = oc.a.d();
    private static final GaugeManager instance = new GaugeManager();

    private GaugeManager() {
        this(new p(new bb.f(7)), f.O, a.e(), null, new p(new bb.f(8)), new p(new bb.f(9)));
    }

    private static void collectGaugeMetricOnce(b bVar, tc.f fVar, h hVar) {
        synchronized (bVar) {
            try {
                bVar.f32889b.schedule(new tc.a(bVar, hVar, 1), 0L, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e10) {
                b.f32886g.f("Unable to collect Cpu Metric: " + e10.getMessage());
            }
        }
        synchronized (fVar) {
            try {
                fVar.f32905a.schedule(new e(fVar, hVar, 1), 0L, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e11) {
                tc.f.f32904f.f("Unable to collect Memory Metric: " + e11.getMessage());
            }
        }
    }

    private long getCpuGaugeCollectionFrequencyMs(l lVar) {
        o oVar;
        long jLongValue;
        n nVar;
        int iOrdinal = lVar.ordinal();
        if (iOrdinal == 1) {
            a aVar = this.configResolver;
            aVar.getClass();
            synchronized (o.class) {
                try {
                    if (o.f28157h == null) {
                        o.f28157h = new o();
                    }
                    oVar = o.f28157h;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            vc.d dVarJ = aVar.j(oVar);
            if (dVarJ.b() && a.n(((Long) dVarJ.a()).longValue())) {
                jLongValue = ((Long) dVarJ.a()).longValue();
            } else {
                vc.d dVar = aVar.f28141a.getLong("fpr_session_gauge_cpu_capture_frequency_fg_ms");
                if (dVar.b() && a.n(((Long) dVar.a()).longValue())) {
                    aVar.f28143c.d(((Long) dVar.a()).longValue(), "com.google.firebase.perf.SessionsCpuCaptureFrequencyForegroundMs");
                    jLongValue = ((Long) dVar.a()).longValue();
                } else {
                    vc.d dVarC = aVar.c(oVar);
                    if (dVarC.b() && a.n(((Long) dVarC.a()).longValue())) {
                        jLongValue = ((Long) dVarC.a()).longValue();
                    } else {
                        jLongValue = aVar.f28141a.isLastFetchFailed() ? 300L : 100L;
                    }
                }
            }
        } else if (iOrdinal != 2) {
            jLongValue = -1;
        } else {
            a aVar2 = this.configResolver;
            aVar2.getClass();
            synchronized (n.class) {
                try {
                    if (n.f28156h == null) {
                        n.f28156h = new n();
                    }
                    nVar = n.f28156h;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            vc.d dVarJ2 = aVar2.j(nVar);
            if (dVarJ2.b() && a.n(((Long) dVarJ2.a()).longValue())) {
                jLongValue = ((Long) dVarJ2.a()).longValue();
            } else {
                vc.d dVar2 = aVar2.f28141a.getLong("fpr_session_gauge_cpu_capture_frequency_bg_ms");
                if (dVar2.b() && a.n(((Long) dVar2.a()).longValue())) {
                    aVar2.f28143c.d(((Long) dVar2.a()).longValue(), "com.google.firebase.perf.SessionsCpuCaptureFrequencyBackgroundMs");
                    jLongValue = ((Long) dVar2.a()).longValue();
                } else {
                    vc.d dVarC2 = aVar2.c(nVar);
                    jLongValue = (dVarC2.b() && a.n(((Long) dVarC2.a()).longValue())) ? ((Long) dVarC2.a()).longValue() : 0L;
                }
            }
        }
        oc.a aVar3 = b.f32886g;
        return jLongValue <= 0 ? INVALID_GAUGE_COLLECTION_FREQUENCY : jLongValue;
    }

    private r getGaugeMetadata() {
        q qVarM = r.m();
        qVarM.h(i.b((f0.b(5) * this.gaugeMetadataManager.f32900c.totalMem) / 1024));
        qVarM.i(i.b((f0.b(5) * this.gaugeMetadataManager.f32898a.maxMemory()) / 1024));
        qVarM.j(i.b((f0.b(3) * ((long) this.gaugeMetadataManager.f32899b.getMemoryClass())) / 1024));
        return (r) qVarM.build();
    }

    public static synchronized GaugeManager getInstance() {
        return instance;
    }

    private long getMemoryGaugeCollectionFrequencyMs(l lVar) {
        mc.r rVar;
        long jLongValue;
        mc.q qVar;
        int iOrdinal = lVar.ordinal();
        if (iOrdinal == 1) {
            a aVar = this.configResolver;
            aVar.getClass();
            synchronized (mc.r.class) {
                try {
                    if (mc.r.f28160h == null) {
                        mc.r.f28160h = new mc.r();
                    }
                    rVar = mc.r.f28160h;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            vc.d dVarJ = aVar.j(rVar);
            if (dVarJ.b() && a.n(((Long) dVarJ.a()).longValue())) {
                jLongValue = ((Long) dVarJ.a()).longValue();
            } else {
                vc.d dVar = aVar.f28141a.getLong("fpr_session_gauge_memory_capture_frequency_fg_ms");
                if (dVar.b() && a.n(((Long) dVar.a()).longValue())) {
                    aVar.f28143c.d(((Long) dVar.a()).longValue(), "com.google.firebase.perf.SessionsMemoryCaptureFrequencyForegroundMs");
                    jLongValue = ((Long) dVar.a()).longValue();
                } else {
                    vc.d dVarC = aVar.c(rVar);
                    if (dVarC.b() && a.n(((Long) dVarC.a()).longValue())) {
                        jLongValue = ((Long) dVarC.a()).longValue();
                    } else {
                        jLongValue = aVar.f28141a.isLastFetchFailed() ? 300L : 100L;
                    }
                }
            }
        } else if (iOrdinal != 2) {
            jLongValue = -1;
        } else {
            a aVar2 = this.configResolver;
            aVar2.getClass();
            synchronized (mc.q.class) {
                try {
                    if (mc.q.f28159h == null) {
                        mc.q.f28159h = new mc.q();
                    }
                    qVar = mc.q.f28159h;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            vc.d dVarJ2 = aVar2.j(qVar);
            if (dVarJ2.b() && a.n(((Long) dVarJ2.a()).longValue())) {
                jLongValue = ((Long) dVarJ2.a()).longValue();
            } else {
                vc.d dVar2 = aVar2.f28141a.getLong("fpr_session_gauge_memory_capture_frequency_bg_ms");
                if (dVar2.b() && a.n(((Long) dVar2.a()).longValue())) {
                    aVar2.f28143c.d(((Long) dVar2.a()).longValue(), "com.google.firebase.perf.SessionsMemoryCaptureFrequencyBackgroundMs");
                    jLongValue = ((Long) dVar2.a()).longValue();
                } else {
                    vc.d dVarC2 = aVar2.c(qVar);
                    jLongValue = (dVarC2.b() && a.n(((Long) dVarC2.a()).longValue())) ? ((Long) dVarC2.a()).longValue() : 0L;
                }
            }
        }
        oc.a aVar3 = tc.f.f32904f;
        return jLongValue <= 0 ? INVALID_GAUGE_COLLECTION_FREQUENCY : jLongValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ b lambda$new$0() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ tc.f lambda$new$1() {
        return new tc.f();
    }

    private boolean startCollectingCpuMetrics(long j, h hVar) {
        if (j == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.a("Invalid Cpu Metrics collection frequency. Did not collect Cpu Metrics.");
            return false;
        }
        b bVar = (b) this.cpuGaugeCollector.get();
        long j10 = bVar.f32891d;
        if (j10 == INVALID_GAUGE_COLLECTION_FREQUENCY || j10 == 0 || j <= 0) {
            return true;
        }
        ScheduledFuture scheduledFuture = bVar.f32892e;
        if (scheduledFuture == null) {
            bVar.a(j, hVar);
            return true;
        }
        if (bVar.f32893f == j) {
            return true;
        }
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            bVar.f32892e = null;
            bVar.f32893f = INVALID_GAUGE_COLLECTION_FREQUENCY;
        }
        bVar.a(j, hVar);
        return true;
    }

    private boolean startCollectingMemoryMetrics(long j, h hVar) {
        if (j == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.a("Invalid Memory Metrics collection frequency. Did not collect Memory Metrics.");
            return false;
        }
        tc.f fVar = (tc.f) this.memoryGaugeCollector.get();
        oc.a aVar = tc.f.f32904f;
        if (j <= 0) {
            fVar.getClass();
            return true;
        }
        ScheduledFuture scheduledFuture = fVar.f32908d;
        if (scheduledFuture == null) {
            fVar.a(j, hVar);
            return true;
        }
        if (fVar.f32909e == j) {
            return true;
        }
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            fVar.f32908d = null;
            fVar.f32909e = INVALID_GAUGE_COLLECTION_FREQUENCY;
        }
        fVar.a(j, hVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: syncFlush, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$stopCollectingGauges$3(String str, l lVar) {
        t tVarQ = u.q();
        while (!((b) this.cpuGaugeCollector.get()).f32888a.isEmpty()) {
            tVarQ.i((wc.o) ((b) this.cpuGaugeCollector.get()).f32888a.poll());
        }
        while (!((tc.f) this.memoryGaugeCollector.get()).f32906b.isEmpty()) {
            tVarQ.h((wc.f) ((tc.f) this.memoryGaugeCollector.get()).f32906b.poll());
        }
        tVarQ.l(str);
        f fVar = this.transportManager;
        fVar.E.execute(new b4.l(11, fVar, (u) tVarQ.build(), lVar));
    }

    public void initializeGaugeMetadataManager(Context context) {
        this.gaugeMetadataManager = new d(context);
    }

    public boolean logGaugeMetadata(String str, l lVar) {
        if (this.gaugeMetadataManager == null) {
            return false;
        }
        t tVarQ = u.q();
        tVarQ.l(str);
        tVarQ.j(getGaugeMetadata());
        u uVar = (u) tVarQ.build();
        f fVar = this.transportManager;
        fVar.E.execute(new b4.l(11, fVar, uVar, lVar));
        return true;
    }

    public void startCollectingGauges(sc.a aVar, l lVar) {
        if (this.sessionId != null) {
            stopCollectingGauges();
        }
        long jStartCollectingGauges = startCollectingGauges(lVar, aVar.f32096b);
        if (jStartCollectingGauges == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.f("Invalid gauge collection frequency. Unable to start collecting Gauges.");
            return;
        }
        String str = aVar.f32095a;
        this.sessionId = str;
        this.applicationProcessState = lVar;
        try {
            long j = jStartCollectingGauges * 20;
            this.gaugeManagerDataCollectionJob = ((ScheduledExecutorService) this.gaugeManagerExecutor.get()).scheduleAtFixedRate(new c(this, str, lVar, 1), j, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            logger.f("Unable to start collecting Gauges: " + e10.getMessage());
        }
    }

    public void stopCollectingGauges() {
        String str = this.sessionId;
        if (str == null) {
            return;
        }
        l lVar = this.applicationProcessState;
        b bVar = (b) this.cpuGaugeCollector.get();
        ScheduledFuture scheduledFuture = bVar.f32892e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            bVar.f32892e = null;
            bVar.f32893f = INVALID_GAUGE_COLLECTION_FREQUENCY;
        }
        tc.f fVar = (tc.f) this.memoryGaugeCollector.get();
        ScheduledFuture scheduledFuture2 = fVar.f32908d;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(false);
            fVar.f32908d = null;
            fVar.f32909e = INVALID_GAUGE_COLLECTION_FREQUENCY;
        }
        ScheduledFuture scheduledFuture3 = this.gaugeManagerDataCollectionJob;
        if (scheduledFuture3 != null) {
            scheduledFuture3.cancel(false);
        }
        ((ScheduledExecutorService) this.gaugeManagerExecutor.get()).schedule(new c(this, str, lVar, 0), 20L, TimeUnit.MILLISECONDS);
        this.sessionId = null;
        this.applicationProcessState = l.APPLICATION_PROCESS_STATE_UNKNOWN;
    }

    public GaugeManager(p pVar, f fVar, a aVar, d dVar, p pVar2, p pVar3) {
        this.gaugeManagerDataCollectionJob = null;
        this.sessionId = null;
        this.applicationProcessState = l.APPLICATION_PROCESS_STATE_UNKNOWN;
        this.gaugeManagerExecutor = pVar;
        this.transportManager = fVar;
        this.configResolver = aVar;
        this.gaugeMetadataManager = dVar;
        this.cpuGaugeCollector = pVar2;
        this.memoryGaugeCollector = pVar3;
    }

    private long startCollectingGauges(l lVar, h hVar) {
        long cpuGaugeCollectionFrequencyMs = getCpuGaugeCollectionFrequencyMs(lVar);
        if (!startCollectingCpuMetrics(cpuGaugeCollectionFrequencyMs, hVar)) {
            cpuGaugeCollectionFrequencyMs = -1;
        }
        long memoryGaugeCollectionFrequencyMs = getMemoryGaugeCollectionFrequencyMs(lVar);
        if (startCollectingMemoryMetrics(memoryGaugeCollectionFrequencyMs, hVar)) {
            return cpuGaugeCollectionFrequencyMs == INVALID_GAUGE_COLLECTION_FREQUENCY ? memoryGaugeCollectionFrequencyMs : Math.min(cpuGaugeCollectionFrequencyMs, memoryGaugeCollectionFrequencyMs);
        }
        return cpuGaugeCollectionFrequencyMs;
    }

    public void collectGaugeMetricOnce(h hVar) {
        collectGaugeMetricOnce((b) this.cpuGaugeCollector.get(), (tc.f) this.memoryGaugeCollector.get(), hVar);
    }
}
