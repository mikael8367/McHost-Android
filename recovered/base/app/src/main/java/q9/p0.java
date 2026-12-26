package q9;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p0 extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f30432a;

    public p0(long j) {
        this.f30432a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        t0 t0Var = (t0) obj;
        if (zza() != t0Var.zza()) {
            return zza() - t0Var.zza();
        }
        long jAbs = Math.abs(this.f30432a);
        long jAbs2 = Math.abs(((p0) t0Var).f30432a);
        if (jAbs < jAbs2) {
            return -1;
        }
        return jAbs > jAbs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && p0.class == obj.getClass() && this.f30432a == ((p0) obj).f30432a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.f30432a)});
    }

    public final String toString() {
        return Long.toString(this.f30432a);
    }

    @Override // q9.t0
    public final int zza() {
        return t0.c(this.f30432a >= 0 ? (byte) 0 : (byte) 32);
    }
}
