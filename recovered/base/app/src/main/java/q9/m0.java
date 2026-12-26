package q9;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m0 extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f30422a;

    public m0(boolean z2) {
        this.f30422a = z2;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        t0 t0Var = (t0) obj;
        int iZza = t0Var.zza();
        int iC = t0.c((byte) -32);
        if (iC != iZza) {
            return iC - t0Var.zza();
        }
        return (true != this.f30422a ? 20 : 21) - (true != ((m0) t0Var).f30422a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && m0.class == obj.getClass() && this.f30422a == ((m0) obj).f30422a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(t0.c((byte) -32)), Boolean.valueOf(this.f30422a)});
    }

    public final String toString() {
        return Boolean.toString(this.f30422a);
    }

    @Override // q9.t0
    public final int zza() {
        return t0.c((byte) -32);
    }
}
