package com.mchost.compat.scoreboard;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-scoreboard-lifecycle-1201.jar:com/mchost/compat/scoreboard/TrackedScoreboardScheduler.class */
public final class TrackedScoreboardScheduler {
    private static final List<ScheduledExecutorService> owned = new ArrayList();
    private static boolean stopped;

    private TrackedScoreboardScheduler() {
    }

    public static synchronized ScheduledExecutorService create(int i4) {
        if (i4 != 1 || stopped || owned.size() >= 16) {
            throw new IllegalStateException("Reviewed scoreboard scheduler lifecycle unavailable");
        }
        ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(i4, runnable -> {
            Thread threadNewThread = threadFactoryDefaultThreadFactory.newThread(runnable);
            System.out.println("[McHost] REVIEWED_SCOREBOARD_THREAD name=" + threadNewThread.getName());
            return threadNewThread;
        });
        owned.add(scheduledExecutorServiceNewScheduledThreadPool);
        return scheduledExecutorServiceNewScheduledThreadPool;
    }

    public static boolean serverStopped() throws InterruptedException {
        ArrayList arrayList;
        synchronized (TrackedScoreboardScheduler.class) {
            stopped = true;
            arrayList = new ArrayList(owned);
            owned.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ScheduledExecutorService) it.next()).shutdown();
        }
        long jNanoTime = System.nanoTime() + TimeUnit.SECONDS.toNanos(5L);
        boolean z2 = true;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (!((ScheduledExecutorService) it2.next()).awaitTermination(Math.max(0L, jNanoTime - System.nanoTime()), TimeUnit.NANOSECONDS)) {
                z2 = false;
            }
        }
        System.out.println("[McHost] REVIEWED_SCOREBOARD_STOP captured=" + arrayList.size() + " terminated=" + z2);
        return z2;
    }
}
