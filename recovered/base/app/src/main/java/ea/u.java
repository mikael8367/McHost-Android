package ea;

import android.os.IBinder;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f20823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IBinder f20824d;

    public u(String str, String str2, HashMap map, IBinder iBinder) {
        this.f20821a = str;
        this.f20822b = str2;
        this.f20823c = map;
        this.f20824d = iBinder;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        IBinder iBinder = uVar.f20824d;
        if (!this.f20821a.equals(uVar.f20821a) || !this.f20822b.equals(uVar.f20822b) || !this.f20823c.equals(uVar.f20823c)) {
            return false;
        }
        IBinder iBinder2 = this.f20824d;
        if (iBinder2 == null) {
            return iBinder == null;
        }
        return iBinder2.equals(iBinder);
    }

    public final int hashCode() {
        int iHashCode = ((((this.f20821a.hashCode() ^ 1000003) * 1000003) ^ this.f20822b.hashCode()) * 1000003) ^ this.f20823c.hashCode();
        IBinder iBinder = this.f20824d;
        return (iHashCode * 1000003) ^ (iBinder == null ? 0 : iBinder.hashCode());
    }

    public final String toString() {
        String string = this.f20823c.toString();
        String strValueOf = String.valueOf(this.f20824d);
        StringBuilder sb2 = new StringBuilder("HsdpPrewarmRequest{targetAppPackageName=");
        sb2.append(this.f20821a);
        sb2.append(", referrer=");
        a4.a.u(sb2, this.f20822b, ", extraQueryParams=", string, ", windowToken=");
        return l.c.n(sb2, strValueOf, "}");
    }
}
