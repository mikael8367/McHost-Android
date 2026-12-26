package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f21415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f21416b;

    public o1(long j, long j10) {
        this.f21415a = j;
        this.f21416b = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        return d1.u.d(this.f21415a, o1Var.f21415a) && d1.u.d(this.f21416b, o1Var.f21416b);
    }

    public final int hashCode() {
        int i4 = d1.u.f19350h;
        return Long.hashCode(this.f21416b) + (Long.hashCode(this.f21415a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionColors(selectionHandleColor=");
        s.f0.w(this.f21415a, ", selectionBackgroundColor=", sb2);
        sb2.append((Object) d1.u.j(this.f21416b));
        sb2.append(')');
        return sb2.toString();
    }
}
