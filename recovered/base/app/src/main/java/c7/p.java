package c7;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f3042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f3043b;

    public p(byte[] bArr, byte[] bArr2) {
        this.f3042a = bArr;
        this.f3043b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            boolean z2 = b0Var instanceof p;
            p pVar = (p) b0Var;
            if (Arrays.equals(this.f3042a, z2 ? pVar.f3042a : pVar.f3042a)) {
                p pVar2 = (p) b0Var;
                if (Arrays.equals(this.f3043b, z2 ? pVar2.f3043b : pVar2.f3043b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.f3042a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f3043b);
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f3042a) + ", encryptedBlob=" + Arrays.toString(this.f3043b) + "}";
    }
}
