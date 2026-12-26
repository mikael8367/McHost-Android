package cf;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class kc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f4148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4150d;

    public kc(String str, byte[] bArr, long j, boolean z2) {
        this.f4147a = str;
        this.f4148b = bArr;
        this.f4149c = j;
        this.f4150d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kc)) {
            return false;
        }
        kc kcVar = (kc) obj;
        return kotlin.jvm.internal.m.a(this.f4147a, kcVar.f4147a) && kotlin.jvm.internal.m.a(this.f4148b, kcVar.f4148b) && this.f4149c == kcVar.f4149c && this.f4150d == kcVar.f4150d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4150d) + s.f0.g((Arrays.hashCode(this.f4148b) + (this.f4147a.hashCode() * 31)) * 31, this.f4149c, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Entry(name=");
        sb2.append(this.f4147a);
        sb2.append(", bytes=");
        sb2.append(Arrays.toString(this.f4148b));
        sb2.append(", time=");
        sb2.append(this.f4149c);
        sb2.append(", directory=");
        return l.c.o(sb2, this.f4150d, ')');
    }
}
