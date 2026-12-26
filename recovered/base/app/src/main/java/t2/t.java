package t2;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f32808d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static s f32811g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NotificationManager f32813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f32807c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static HashSet f32809e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f32810f = new Object();

    public t(Context context) {
        this.f32812a = context;
        this.f32813b = (NotificationManager) context.getSystemService("notification");
    }

    public final void a(String str, int i4, Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            this.f32813b.notify(str, i4, notification);
            return;
        }
        p pVar = new p(this.f32812a.getPackageName(), i4, str, notification);
        synchronized (f32810f) {
            try {
                if (f32811g == null) {
                    f32811g = new s(this.f32812a.getApplicationContext());
                }
                f32811g.f32804b.obtainMessage(0, pVar).sendToTarget();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f32813b.cancel(str, i4);
    }
}
