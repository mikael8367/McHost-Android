package jb;

import java.util.Map;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f24923c;

    public c(String str, long j, Map additionalCustomKeys) {
        kotlin.jvm.internal.m.f(additionalCustomKeys, "additionalCustomKeys");
        this.f24921a = str;
        this.f24922b = j;
        this.f24923c = additionalCustomKeys;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.m.a(this.f24921a, cVar.f24921a) && this.f24922b == cVar.f24922b && kotlin.jvm.internal.m.a(this.f24923c, cVar.f24923c);
    }

    public final int hashCode() {
        return this.f24923c.hashCode() + f0.g(this.f24921a.hashCode() * 31, this.f24922b, 31);
    }

    public final String toString() {
        return "EventMetadata(sessionId=" + this.f24921a + ", timestamp=" + this.f24922b + ", additionalCustomKeys=" + this.f24923c + ')';
    }
}
