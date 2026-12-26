package cf;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class zj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f5456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f5460g;

    public zj(long j, long j10, byte[] bArr, int i4, long j11, long j12, long j13) {
        this.f5454a = j;
        this.f5455b = j10;
        this.f5456c = bArr;
        this.f5457d = i4;
        this.f5458e = j11;
        this.f5459f = j12;
        this.f5460g = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zj)) {
            return false;
        }
        zj zjVar = (zj) obj;
        return this.f5454a == zjVar.f5454a && this.f5455b == zjVar.f5455b && kotlin.jvm.internal.m.a(this.f5456c, zjVar.f5456c) && this.f5457d == zjVar.f5457d && this.f5458e == zjVar.f5458e && this.f5459f == zjVar.f5459f && this.f5460g == zjVar.f5460g;
    }

    public final int hashCode() {
        return Long.hashCode(this.f5460g) + s.f0.g(s.f0.g(com.google.android.recaptcha.internal.a.u(this.f5457d, (Arrays.hashCode(this.f5456c) + s.f0.g(Long.hashCode(this.f5454a) * 31, this.f5455b, 31)) * 31, 31), this.f5458e, 31), this.f5459f, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Entry(central=");
        sb2.append(this.f5454a);
        sb2.append(", local=");
        sb2.append(this.f5455b);
        sb2.append(", name=");
        sb2.append(Arrays.toString(this.f5456c));
        sb2.append(", flags=");
        sb2.append(this.f5457d);
        sb2.append(", crc=");
        sb2.append(this.f5458e);
        sb2.append(", compressed=");
        sb2.append(this.f5459f);
        sb2.append(", expanded=");
        return s.f0.p(sb2, this.f5460g, ')');
    }
}
