package d7;

import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f19456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a7.d f19457c;

    public i(String str, byte[] bArr, a7.d dVar) {
        this.f19455a = str;
        this.f19456b = bArr;
        this.f19457c = dVar;
    }

    public static ze.f a() {
        ze.f fVar = new ze.f(6, false);
        fVar.f37298d = a7.d.f270a;
        return fVar;
    }

    public final i b(a7.d dVar) {
        ze.f fVarA = a();
        fVarA.x(this.f19455a);
        if (dVar == null) {
            throw new NullPointerException("Null priority");
        }
        fVarA.f37298d = dVar;
        fVarA.f37297c = this.f19456b;
        return fVarA.b();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f19455a.equals(iVar.f19455a) && Arrays.equals(this.f19456b, iVar.f19456b) && this.f19457c.equals(iVar.f19457c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f19455a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f19456b)) * 1000003) ^ this.f19457c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.f19456b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb2 = new StringBuilder("TransportContext(");
        sb2.append(this.f19455a);
        sb2.append(", ");
        sb2.append(this.f19457c);
        sb2.append(", ");
        return l.c.n(sb2, strEncodeToString, ")");
    }
}
