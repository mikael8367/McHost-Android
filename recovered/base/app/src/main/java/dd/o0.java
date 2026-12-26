package dd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0 f19660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f19661b;

    public o0(x0 x0Var, b bVar) {
        n nVar = n.SESSION_START;
        this.f19660a = x0Var;
        this.f19661b = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        n nVar = n.SESSION_START;
        return this.f19660a.equals(o0Var.f19660a) && this.f19661b.equals(o0Var.f19661b);
    }

    public final int hashCode() {
        return this.f19661b.hashCode() + ((this.f19660a.hashCode() + (n.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + n.SESSION_START + ", sessionData=" + this.f19660a + ", applicationInfo=" + this.f19661b + ')';
    }
}
