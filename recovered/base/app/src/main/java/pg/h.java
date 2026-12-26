package pg;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f29955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f29958d;

    public h(long j, long j10, long j11) {
        this.f29955a = j11;
        this.f29956b = j10;
        boolean z2 = false;
        if (j11 <= 0 ? j >= j10 : j <= j10) {
            z2 = true;
        }
        this.f29957c = z2;
        this.f29958d = z2 ? j : j10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f29957c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        long j = this.f29958d;
        if (j != this.f29956b) {
            this.f29958d = this.f29955a + j;
        } else {
            if (!this.f29957c) {
                throw new NoSuchElementException();
            }
            this.f29957c = false;
        }
        return Long.valueOf(j);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
