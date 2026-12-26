package d7;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a7.c f19465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f19466b;

    public m(a7.c cVar, byte[] bArr) {
        if (cVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f19465a = cVar;
        this.f19466b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f19465a.equals(mVar.f19465a)) {
            return Arrays.equals(this.f19466b, mVar.f19466b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f19465a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f19466b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f19465a + ", bytes=[...]}";
    }
}
