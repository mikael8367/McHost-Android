package p6;

import java.util.Map;
import wf.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f29726b = new p(u.f35061a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f29727a;

    public p(Map map) {
        this.f29727a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            return kotlin.jvm.internal.m.a(this.f29727a, ((p) obj).f29727a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f29727a.hashCode();
    }

    public final String toString() {
        return "Tags(tags=" + this.f29727a + ')';
    }
}
