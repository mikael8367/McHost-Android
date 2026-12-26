package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0.r0 f21357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f21358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f21360d;

    public k0(d0.r0 r0Var, long j, int i4, boolean z2) {
        this.f21357a = r0Var;
        this.f21358b = j;
        this.f21359c = i4;
        this.f21360d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f21357a == k0Var.f21357a && c1.c.b(this.f21358b, k0Var.f21358b) && this.f21359c == k0Var.f21359c && this.f21360d == k0Var.f21360d;
    }

    public final int hashCode() {
        int iHashCode = this.f21357a.hashCode() * 31;
        int i4 = c1.c.f2939e;
        return Boolean.hashCode(this.f21360d) + ((t.f.d(this.f21359c) + s.f0.g(iHashCode, this.f21358b, 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("SelectionHandleInfo(handle=");
        sb2.append(this.f21357a);
        sb2.append(", position=");
        sb2.append((Object) c1.c.i(this.f21358b));
        sb2.append(", anchor=");
        int i4 = this.f21359c;
        if (i4 == 1) {
            str = "Left";
        } else if (i4 != 2) {
            str = i4 != 3 ? "null" : "Right";
        } else {
            str = "Middle";
        }
        sb2.append(str);
        sb2.append(", visible=");
        return l.c.o(sb2, this.f21360d, ')');
    }
}
