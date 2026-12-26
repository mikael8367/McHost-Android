package yh;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v0 implements Cloneable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36774a;

    public v0(byte[] bArr, int i4) {
        this.f36774a = (int) ci.d.b(bArr, i4, 2);
    }

    public final byte[] b() {
        byte[] bArr = new byte[2];
        ci.d.i(bArr, this.f36774a, 2);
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
        if (obj instanceof v0) {
            return this.f36774a == ((v0) obj).f36774a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f36774a;
    }

    public final String toString() {
        return "ZipShort value: " + this.f36774a;
    }

    public v0(int i4) {
        this.f36774a = i4;
    }
}
