package cf;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f4490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4493d;

    public o6(Set set, String str, int i4, long j) {
        this.f4490a = set;
        this.f4491b = str;
        this.f4492c = i4;
        this.f4493d = j;
    }

    public static o6 a(o6 o6Var, long j) {
        Set set = o6Var.f4490a;
        String str = o6Var.f4491b;
        int i4 = o6Var.f4492c;
        o6Var.getClass();
        return new o6(set, str, i4, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o6)) {
            return false;
        }
        o6 o6Var = (o6) obj;
        return kotlin.jvm.internal.m.a(this.f4490a, o6Var.f4490a) && kotlin.jvm.internal.m.a(this.f4491b, o6Var.f4491b) && this.f4492c == o6Var.f4492c && this.f4493d == o6Var.f4493d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4493d) + com.google.android.recaptcha.internal.a.u(this.f4492c, com.google.android.recaptcha.internal.a.d(this.f4490a.hashCode() * 31, 31, this.f4491b), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ModpackDevice(javaRuntimes=");
        sb2.append(this.f4490a);
        sb2.append(", abi=");
        sb2.append(this.f4491b);
        sb2.append(", heapMb=");
        sb2.append(this.f4492c);
        sb2.append(", storageBytes=");
        return s.f0.p(sb2, this.f4493d, ')');
    }
}
