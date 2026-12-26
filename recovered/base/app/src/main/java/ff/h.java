package ff;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f21768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f21769b;

    public h(boolean z2, boolean z8) {
        this.f21768a = z2;
        this.f21769b = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f21768a == hVar.f21768a && this.f21769b == hVar.f21769b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f21769b) + (Boolean.hashCode(this.f21768a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TelemetryChoices(usage=");
        sb2.append(this.f21768a);
        sb2.append(", diagnostics=");
        return l.c.o(sb2, this.f21769b, ')');
    }
}
