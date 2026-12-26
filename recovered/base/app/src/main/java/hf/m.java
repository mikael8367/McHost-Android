package hf;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23427c;

    public m(long j, long j10, boolean z2) {
        this.f23425a = z2;
        this.f23426b = j;
        this.f23427c = j10;
    }

    public static m a(m mVar, long j, int i4) {
        if ((i4 & 2) != 0) {
            j = mVar.f23426b;
        }
        return new m(j, mVar.f23427c, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f23425a == mVar.f23425a && this.f23426b == mVar.f23426b && this.f23427c == mVar.f23427c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f23427c) + f0.g(Boolean.hashCode(this.f23425a) * 31, this.f23426b, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Signals(friendsPlayed=");
        sb2.append(this.f23425a);
        sb2.append(", momentAt=");
        sb2.append(this.f23426b);
        sb2.append(", problemAt=");
        return f0.p(sb2, this.f23427c, ')');
    }
}
