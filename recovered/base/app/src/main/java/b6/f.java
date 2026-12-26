package b6;

import android.net.NetworkRequest;
import r5.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f2145b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2146a;

    static {
        String strG = v.g("NetworkRequestCompat");
        kotlin.jvm.internal.m.e(strG, "tagWithPrefix(\"NetworkRequestCompat\")");
        f2145b = strG;
    }

    public f(NetworkRequest networkRequest) {
        this.f2146a = networkRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && kotlin.jvm.internal.m.a(this.f2146a, ((f) obj).f2146a);
    }

    public final int hashCode() {
        Object obj = this.f2146a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "NetworkRequestCompat(wrapped=" + this.f2146a + ')';
    }
}
