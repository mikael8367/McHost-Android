package com.unity3d.ads.adplayer;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cf.n5;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AdTaskRemovalDetectionService extends Service {
    public static final Companion Companion = new Companion(null);
    private static final AtomicBoolean taskRemovedDuringShow = new AtomicBoolean(false);

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void arm() {
            AdTaskRemovalDetectionService.taskRemovedDuringShow.set(false);
        }

        public final boolean consumeTaskRemoved() {
            return AdTaskRemovalDetectionService.taskRemovedDuringShow.getAndSet(false);
        }

        public final void markTaskRemoved() {
            AdTaskRemovalDetectionService.taskRemovedDuringShow.set(true);
        }

        public final void start(Context context) {
            m.f(context, "context");
            try {
                context.startService(new Intent(context, (Class<?>) AdTaskRemovalDetectionService.class));
            } catch (Throwable th2) {
                n5.i(th2);
            }
        }

        public final void stop(Context context) {
            m.f(context, "context");
            try {
                context.stopService(new Intent(context, (Class<?>) AdTaskRemovalDetectionService.class));
            } catch (Throwable th2) {
                n5.i(th2);
            }
        }

        private Companion() {
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i4, int i10) {
        Companion.arm();
        return 2;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        Companion.markTaskRemoved();
        stopSelf();
    }
}
