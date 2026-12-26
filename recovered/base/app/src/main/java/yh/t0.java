package yh;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t0 implements Cloneable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36761a;

    public t0(byte[] bArr, int i4) {
        this.f36761a = ci.d.b(bArr, i4, 4);
    }

    public static byte[] b(long j) {
        byte[] bArr = new byte[4];
        ci.d.i(bArr, j, 4);
        return bArr;
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new UnsupportedOperationException(e10);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t0) {
            return this.f36761a == ((t0) obj).f36761a;
        }
        return false;
    }

    public final int hashCode() {
        return (int) this.f36761a;
    }

    public final String toString() {
        return "ZipLong value: " + this.f36761a;
    }

    public t0(long j) {
        this.f36761a = j;
    }
}
