package ea;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f20830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Activity f20831b;

    public x(Intent intent, Activity activity) {
        this.f20831b = activity;
        if (s9.b.a(activity)) {
            this.f20830a = new t(activity.getApplicationContext(), "HpoaService", intent, new oc.b(13));
        } else {
            this.f20830a = null;
        }
    }
}
