package com.mchost.compat.packanalytics;

import com.unity3d.ads.adplayer.DisplayRecoverer;
import com.unity3d.services.UnityAdsConstants;
import java.net.HttpURLConnection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: base.apk:mchost-compat/pack-scheduler-1211.jar:com/mchost/compat/packanalytics/ScheduledTaskLifecycle.class */
public final class ScheduledTaskLifecycle {
    private static final Set<ScheduledThreadPoolExecutor> owned = Collections.newSetFromMap(new IdentityHashMap());
    private static boolean stopping;

    private ScheduledTaskLifecycle() {
    }

    public static ScheduledExecutorService track(ScheduledExecutorService scheduledExecutorService) {
        if (scheduledExecutorService == null || scheduledExecutorService.getClass() != ScheduledThreadPoolExecutor.class) {
            throw new IllegalStateException("Reviewed scheduler factory shape changed");
        }
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) scheduledExecutorService;
        synchronized (owned) {
            if (stopping || scheduledThreadPoolExecutor.getCorePoolSize() != 1 || (!owned.contains(scheduledThreadPoolExecutor) && !owned.isEmpty())) {
                throw new IllegalStateException("Reviewed scheduler lifecycle shape changed");
            }
            owned.add(scheduledThreadPoolExecutor);
        }
        return scheduledExecutorService;
    }

    public static HttpURLConnection boundedConnection(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            throw new IllegalArgumentException("Missing connection");
        }
        if (httpURLConnection.getConnectTimeout() == 0) {
            httpURLConnection.setConnectTimeout(UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
        }
        if (httpURLConnection.getReadTimeout() == 0) {
            httpURLConnection.setReadTimeout(UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
        }
        return httpURLConnection;
    }

    public static boolean shutdownOwned(long j) throws InterruptedException {
        ScheduledThreadPoolExecutor[] scheduledThreadPoolExecutorArr;
        if (j < 0 || j > DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS) {
            throw new IllegalArgumentException("Invalid bounded grace");
        }
        synchronized (owned) {
            stopping = true;
            scheduledThreadPoolExecutorArr = (ScheduledThreadPoolExecutor[]) owned.toArray(new ScheduledThreadPoolExecutor[0]);
        }
        for (ScheduledThreadPoolExecutor scheduledThreadPoolExecutor : scheduledThreadPoolExecutorArr) {
            scheduledThreadPoolExecutor.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
            scheduledThreadPoolExecutor.setContinueExistingPeriodicTasksAfterShutdownPolicy(false);
            scheduledThreadPoolExecutor.shutdown();
        }
        long jNanoTime = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(j);
        boolean zAwaitTermination = scheduledThreadPoolExecutorArr.length == 1;
        for (ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 : scheduledThreadPoolExecutorArr) {
            zAwaitTermination &= scheduledThreadPoolExecutor2.awaitTermination(Math.max(0L, jNanoTime - System.nanoTime()), TimeUnit.NANOSECONDS);
        }
        return zAwaitTermination;
    }
}
