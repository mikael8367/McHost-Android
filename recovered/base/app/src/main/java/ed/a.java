package ed;

import hb.i;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CountDownLatch f20864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f20865b = null;

    public a(CountDownLatch countDownLatch) {
        this.f20864a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return m.a(this.f20864a, aVar.f20864a) && m.a(this.f20865b, aVar.f20865b);
    }

    public final int hashCode() {
        int iHashCode = this.f20864a.hashCode() * 31;
        i iVar = this.f20865b;
        return iHashCode + (iVar == null ? 0 : iVar.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.f20864a + ", subscriber=" + this.f20865b + ')';
    }
}
