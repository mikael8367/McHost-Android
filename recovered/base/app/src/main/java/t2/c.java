package t2;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.content.Context;
import android.graphics.Insets;
import android.util.Log;
import androidx.work.impl.foreground.SystemForegroundService;
import r5.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static String a(Context context) {
        return context.getOpPackageName();
    }

    public static Insets b(int i4, int i10, int i11, int i12) {
        return Insets.of(i4, i10, i11, i12);
    }

    public static void c(Notification.Builder builder, boolean z2) {
        builder.setAllowSystemGeneratedContextualActions(z2);
    }

    public static void d(Notification.Builder builder) {
        builder.setBubbleMetadata(null);
    }

    public static void e(Notification.Action.Builder builder) {
        builder.setContextual(false);
    }

    public static void f(SystemForegroundService systemForegroundService, int i4, Notification notification, int i10) {
        systemForegroundService.startForeground(i4, notification, i10);
    }

    public static void g(SystemForegroundService systemForegroundService, int i4, Notification notification, int i10) {
        try {
            systemForegroundService.startForeground(i4, notification, i10);
        } catch (ForegroundServiceStartNotAllowedException e10) {
            v vVarE = v.e();
            String str = SystemForegroundService.f1794e;
            if (vVarE.f31483a <= 5) {
                Log.w(str, "Unable to start foreground service", e10);
            }
        } catch (SecurityException e11) {
            v vVarE2 = v.e();
            String str2 = SystemForegroundService.f1794e;
            if (vVarE2.f31483a <= 5) {
                Log.w(str2, "Unable to start foreground service", e11);
            }
        }
    }
}
