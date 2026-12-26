package we;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35000c;

    public f(String serverId, String payload, boolean z2) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        kotlin.jvm.internal.m.f(payload, "payload");
        this.f34998a = serverId;
        this.f34999b = payload;
        this.f35000c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.m.a(this.f34998a, fVar.f34998a) && kotlin.jvm.internal.m.a(this.f34999b, fVar.f34999b) && this.f35000c == fVar.f35000c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f35000c) + com.google.android.recaptcha.internal.a.d(this.f34998a.hashCode() * 31, 31, this.f34999b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PluginTransaction(serverId=");
        sb2.append(this.f34998a);
        sb2.append(", payload=");
        sb2.append(this.f34999b);
        sb2.append(", committed=");
        return l.c.o(sb2, this.f35000c, ')');
    }
}
