package m2;

import cf.c1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f28110b = c1.a(0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f28111c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28112a;

    public /* synthetic */ i(long j) {
        this.f28112a = j;
    }

    public static final boolean a(long j, long j10) {
        return j == j10;
    }

    public static String b(long j) {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append((int) (j >> 32));
        sb2.append(", ");
        return com.google.android.recaptcha.internal.a.n(sb2, (int) (j & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f28112a == ((i) obj).f28112a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28112a);
    }

    public final String toString() {
        return b(this.f28112a);
    }
}
