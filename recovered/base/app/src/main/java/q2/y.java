package q2;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f30307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f30308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30309c;

    public y(int i4, boolean z2) {
        z2 = (i4 & 1) != 0 ? false : z2;
        boolean z8 = (i4 & 32) != 0;
        this.f30307a = z2;
        this.f30308b = true;
        this.f30309c = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f30307a == yVar.f30307a && this.f30308b == yVar.f30308b && this.f30309c == yVar.f30309c;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + f0.f(f0.f((z.f30310a.hashCode() + f0.f(f0.f(f0.f(Boolean.hashCode(true) * 31, 31, this.f30307a), 31, true), 31, true)) * 31, 31, this.f30308b), 31, this.f30309c);
    }
}
