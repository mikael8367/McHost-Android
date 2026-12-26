package t2;

import android.app.Notification;
import ic.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends ea.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f32772b;

    @Override // ea.l
    public final void m(v vVar) {
        new Notification.BigTextStyle((Notification.Builder) vVar.f23814c).setBigContentTitle(null).bigText(this.f32772b);
    }

    @Override // ea.l
    public final String o() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }
}
