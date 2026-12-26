package ed;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20877a;

    public e(String sessionId) {
        m.f(sessionId, "sessionId");
        this.f20877a = sessionId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && m.a(this.f20877a, ((e) obj).f20877a);
    }

    public final int hashCode() {
        return this.f20877a.hashCode();
    }

    public final String toString() {
        return l.c.m(new StringBuilder("SessionDetails(sessionId="), this.f20877a, ')');
    }
}
