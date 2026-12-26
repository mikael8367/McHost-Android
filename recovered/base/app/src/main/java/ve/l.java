package ve;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34376b;

    public l(boolean z2, long j) {
        this.f34375a = j;
        this.f34376b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f34375a == lVar.f34375a && this.f34376b == lVar.f34376b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f34376b) + f0.f(Long.hashCode(this.f34375a) * 31, 31, false);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RemoteAccountSync(availableTimeSeconds=");
        sb2.append(this.f34375a);
        sb2.append(", isPremium=false, bonusGranted=");
        return l.c.o(sb2, this.f34376b, ')');
    }
}
