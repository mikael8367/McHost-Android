package yh;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends ci.a {
    public final long Q(int i4) throws IOException {
        if (i4 < 0 || i4 > 8) {
            throw new IOException(s.f0.n("Trying to read ", i4, " bits, at most 8 are allowed"));
        }
        return k(i4);
    }
}
