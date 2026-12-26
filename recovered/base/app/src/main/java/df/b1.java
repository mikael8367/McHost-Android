package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c1 f19766b;

    public b1(String serverId, c1 c1Var) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        this.f19765a = serverId;
        this.f19766b = c1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return kotlin.jvm.internal.m.a(this.f19765a, b1Var.f19765a) && this.f19766b == b1Var.f19766b;
    }

    public final int hashCode() {
        return this.f19766b.hashCode() + (this.f19765a.hashCode() * 31);
    }

    public final String toString() {
        return "PluginUdpRuntimeStatus(serverId=" + this.f19765a + ", state=" + this.f19766b + ')';
    }
}
