package q9;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r0 extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30438a;

    public r0(String str) {
        this.f30438a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        t0 t0Var = (t0) obj;
        int iZza = t0Var.zza();
        int iC = t0.c((byte) 96);
        if (iC != iZza) {
            return iC - t0Var.zza();
        }
        String str = ((r0) t0Var).f30438a;
        int length = str.length();
        String str2 = this.f30438a;
        if (str2.length() == length) {
            return str2.compareTo(str);
        }
        return str2.length() - str.length();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r0.class == obj.getClass()) {
            return this.f30438a.equals(((r0) obj).f30438a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(t0.c((byte) 96)), this.f30438a});
    }

    public final String toString() {
        return l.c.n(new StringBuilder("\""), this.f30438a, "\"");
    }

    @Override // q9.t0
    public final int zza() {
        return t0.c((byte) 96);
    }
}
