package okhttp3;

import java.util.Iterator;
import lg.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Cache$urls$1 implements Iterator<String>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f28858a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        this.f28858a = false;
        throw null;
    }

    @Override // java.util.Iterator
    public final String next() {
        this.f28858a = false;
        throw null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f28858a) {
            throw new IllegalStateException("remove() before next()");
        }
        throw null;
    }
}
