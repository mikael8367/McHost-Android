package af;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f873d;

    public u3(long j, byte[] bArr, int i4, int i10) {
        this.f870a = i4;
        this.f871b = i10;
        this.f872c = j;
        this.f873d = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u3)) {
            return false;
        }
        u3 u3Var = (u3) obj;
        return this.f870a == u3Var.f870a && this.f871b == u3Var.f871b && this.f872c == u3Var.f872c && kotlin.jvm.internal.m.a(this.f873d, u3Var.f873d);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f873d) + s.f0.g(com.google.android.recaptcha.internal.a.u(this.f871b, Integer.hashCode(this.f870a) * 31, 31), this.f872c, 31);
    }

    public final String toString() {
        return "ProviderTile(x=" + this.f870a + ", z=" + this.f871b + ", revision=" + this.f872c + ", bytes=" + Arrays.toString(this.f873d) + ')';
    }
}
