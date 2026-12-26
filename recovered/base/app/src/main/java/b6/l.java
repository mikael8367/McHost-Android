package b6;

import android.content.Context;
import android.os.PowerManager;
import r5.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2156a;

    static {
        String strG = v.g("WakeLocks");
        kotlin.jvm.internal.m.e(strG, "tagWithPrefix(\"WakeLocks\")");
        f2156a = strG;
    }

    public static final PowerManager.WakeLock a(Context context, String tag) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(tag, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String strConcat = "WorkManager: ".concat(tag);
        PowerManager.WakeLock wakeLock = ((PowerManager) systemService).newWakeLock(1, strConcat);
        synchronized (m.f2157a) {
        }
        kotlin.jvm.internal.m.e(wakeLock, "wakeLock");
        return wakeLock;
    }
}
