package pg;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements Iterable, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f29959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f29961c;

    public i(long j, long j10) {
        this.f29959a = j;
        if (j < j10) {
            long j11 = j10 % 1;
            long j12 = j % 1;
            long j13 = ((j11 < 0 ? j11 + 1 : j11) - (j12 < 0 ? j12 + 1 : j12)) % 1;
            j10 -= j13 < 0 ? j13 + 1 : j13;
        }
        this.f29960b = j10;
        this.f29961c = 1L;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        if (isEmpty() && ((i) obj).isEmpty()) {
            return true;
        }
        i iVar = (i) obj;
        return this.f29959a == iVar.f29959a && this.f29960b == iVar.f29960b;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = this.f29959a;
        long j10 = ((long) 31) * (j ^ (j >>> 32));
        long j11 = this.f29960b;
        return (int) (j10 + (j11 ^ (j11 >>> 32)));
    }

    public final boolean isEmpty() {
        return this.f29959a > this.f29960b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new h(this.f29959a, this.f29960b, this.f29961c);
    }

    public final String toString() {
        return this.f29959a + ".." + this.f29960b;
    }
}
