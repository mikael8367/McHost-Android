package y4;

import java.util.Arrays;
import java.util.Objects;
import sg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f36483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f36485c;

    public a(byte[] bArr, String str, byte[] bArr2) {
        this.f36483a = bArr;
        this.f36484b = str;
        this.f36485c = bArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Arrays.equals(this.f36483a, aVar.f36483a) && this.f36484b.contentEquals(aVar.f36484b) && Arrays.equals(this.f36485c, aVar.f36485c);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(Arrays.hashCode(this.f36483a)), this.f36484b, Integer.valueOf(Arrays.hashCode(this.f36485c)));
    }

    public final String toString() {
        return l.c.h("EncryptedTopic { ", "EncryptedTopic=" + r.O(this.f36483a) + ", KeyIdentifier=" + this.f36484b + ", EncapsulatedKey=" + r.O(this.f36485c) + " }");
    }
}
