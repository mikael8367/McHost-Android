package we;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f34996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f34997c;

    public e(String serverId, long j, long j10) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        this.f34995a = serverId;
        this.f34996b = j;
        this.f34997c = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.m.a(this.f34995a, eVar.f34995a) && this.f34996b == eVar.f34996b && this.f34997c == eVar.f34997c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f34997c) + f0.g(this.f34995a.hashCode() * 31, this.f34996b, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PluginState(serverId=");
        sb2.append(this.f34995a);
        sb2.append(", revision=");
        sb2.append(this.f34996b);
        sb2.append(", appliedRevision=");
        return f0.p(sb2, this.f34997c, ')');
    }
}
