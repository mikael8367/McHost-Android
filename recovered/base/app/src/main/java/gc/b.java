package gc;

import java.util.Arrays;
import s1.v;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22231a;

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return z.l(this.f22231a, ((b) obj).f22231a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f22231a});
    }

    public final String toString() {
        v vVar = new v(this);
        vVar.a(this.f22231a, "token");
        return vVar.toString();
    }
}
