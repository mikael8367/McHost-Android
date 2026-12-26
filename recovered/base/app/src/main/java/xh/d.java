package xh;

import java.util.Objects;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f36243b;

    public d(long j, long j10) {
        if (j < 0) {
            throw new IllegalArgumentException("offset must not be negative");
        }
        if (j10 < 0) {
            throw new IllegalArgumentException("numbytes must not be negative");
        }
        this.f36242a = j;
        this.f36243b = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f36242a == dVar.f36242a && this.f36243b == dVar.f36243b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f36242a), Long.valueOf(this.f36243b));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TarArchiveStructSparse{offset=");
        sb2.append(this.f36242a);
        sb2.append(", numbytes=");
        return f0.p(sb2, this.f36243b, '}');
    }
}
