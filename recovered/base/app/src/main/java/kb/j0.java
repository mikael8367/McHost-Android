package kb;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f25680b;

    public j0(String str, byte[] bArr) {
        this.f25679a = str;
        this.f25680b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w1) {
            w1 w1Var = (w1) obj;
            j0 j0Var = (j0) w1Var;
            if (this.f25679a.equals(j0Var.f25679a)) {
                if (Arrays.equals(this.f25680b, w1Var instanceof j0 ? ((j0) w1Var).f25680b : j0Var.f25680b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f25679a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f25680b);
    }

    public final String toString() {
        return "File{filename=" + this.f25679a + ", contents=" + Arrays.toString(this.f25680b) + "}";
    }
}
