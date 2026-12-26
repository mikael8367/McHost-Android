package r5;

import android.app.Notification;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Notification f31475c;

    public m(int i4, Notification notification, int i10) {
        this.f31473a = i4;
        this.f31475c = notification;
        this.f31474b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f31473a == mVar.f31473a && this.f31474b == mVar.f31474b) {
            return this.f31475c.equals(mVar.f31475c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f31475c.hashCode() + (((this.f31473a * 31) + this.f31474b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f31473a + ", mForegroundServiceType=" + this.f31474b + ", mNotification=" + this.f31475c + '}';
    }
}
