package pg;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends a {
    static {
        new c((char) 1, (char) 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (isEmpty() && ((c) obj).isEmpty()) {
            return true;
        }
        c cVar = (c) obj;
        return this.f29938a == cVar.f29938a && this.f29939b == cVar.f29939b;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f29938a * 31) + this.f29939b;
    }

    public final boolean isEmpty() {
        return m.g(this.f29938a, this.f29939b) > 0;
    }

    public final String toString() {
        return this.f29938a + ".." + this.f29939b;
    }
}
