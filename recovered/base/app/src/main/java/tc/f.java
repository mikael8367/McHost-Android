package tc;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import s.f0;
import vc.h;
import vc.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final oc.a f32904f = oc.a.d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f32905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f32906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runtime f32907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ScheduledFuture f32908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f32909e;

    public f() {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        Runtime runtime = Runtime.getRuntime();
        this.f32908d = null;
        this.f32909e = -1L;
        this.f32905a = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        this.f32906b = new ConcurrentLinkedQueue();
        this.f32907c = runtime;
    }

    public final synchronized void a(long j, h hVar) {
        this.f32909e = j;
        try {
            this.f32908d = this.f32905a.scheduleAtFixedRate(new e(this, hVar, 0), 0L, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            f32904f.f("Unable to start collecting Memory Metrics: " + e10.getMessage());
        }
    }

    public final wc.f b(h hVar) {
        if (hVar == null) {
            return null;
        }
        long jB = hVar.b() + hVar.f34281a;
        wc.e eVarJ = wc.f.j();
        eVarJ.h(jB);
        Runtime runtime = this.f32907c;
        eVarJ.i(i.b((f0.b(5) * (runtime.totalMemory() - runtime.freeMemory())) / 1024));
        return (wc.f) eVarJ.build();
    }
}
