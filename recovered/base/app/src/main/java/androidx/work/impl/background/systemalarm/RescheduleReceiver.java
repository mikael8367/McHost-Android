package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import r5.v;
import s5.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f1784a = v.g("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        v.e().a(f1784a, "Received intent " + intent);
        try {
            p pVarD = p.d(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            synchronized (p.f32023m) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = pVarD.f32032i;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    pVarD.f32032i = pendingResultGoAsync;
                    if (pVarD.f32031h) {
                        pendingResultGoAsync.finish();
                        pVarD.f32032i = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (IllegalStateException e10) {
            v.e().d(f1784a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
        }
    }
}
