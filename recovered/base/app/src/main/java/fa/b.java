package fa;

import android.app.PendingIntent;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingIntent f21693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f21694b;

    public b(PendingIntent pendingIntent, boolean z2) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f21693a = pendingIntent;
        this.f21694b = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            b bVar = (b) ((a) obj);
            if (this.f21693a.equals(bVar.f21693a) && this.f21694b == bVar.f21694b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f21693a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f21694b ? 1237 : 1231);
    }

    public final String toString() {
        StringBuilder sbO = com.google.android.recaptcha.internal.a.o("ReviewInfo{pendingIntent=", this.f21693a.toString(), ", isNoOp=");
        sbO.append(this.f21694b);
        sbO.append("}");
        return sbO.toString();
    }
}
