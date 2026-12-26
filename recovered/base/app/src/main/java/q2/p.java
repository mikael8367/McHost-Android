package q2;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f30293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f30294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f30295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30297e;

    public p(boolean z2, boolean z8) {
        this.f30293a = true;
        this.f30294b = true;
        this.f30295c = z.f30310a;
        this.f30296d = z2;
        this.f30297e = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f30293a == pVar.f30293a && this.f30294b == pVar.f30294b && this.f30295c == pVar.f30295c && this.f30296d == pVar.f30296d && this.f30297e == pVar.f30297e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f30297e) + f0.f((this.f30295c.hashCode() + f0.f(Boolean.hashCode(this.f30293a) * 31, 31, this.f30294b)) * 31, 31, this.f30296d);
    }

    public /* synthetic */ p(int i4) {
        this(false, (i4 & 16) != 0);
    }
}
