package com.mchost.compat.timer;

import java.util.Timer;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-tps-timer-120.jar:com/mchost/compat/timer/TrackedTimer.class */
public final class TrackedTimer {
    private static Timer timer;

    private TrackedTimer() {
    }

    public static synchronized Timer create() {
        if (timer != null) {
            throw new IllegalStateException("Reviewed Timer already active");
        }
        timer = new Timer();
        return timer;
    }

    public static synchronized boolean stop() {
        if (timer == null) {
            return false;
        }
        timer.cancel();
        timer.purge();
        timer = null;
        return true;
    }
}
