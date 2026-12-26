package a2;

import cf.e1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f50b = e1.b(0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f51c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f52a;

    public /* synthetic */ a0(long j) {
        this.f52a = j;
    }

    public static final boolean a(long j, long j10) {
        return j == j10;
    }

    public static final boolean b(long j) {
        return ((int) (j >> 32)) == ((int) (j & 4294967295L));
    }

    public static final int c(long j) {
        return d(j) - e(j);
    }

    public static final int d(long j) {
        int i4 = (int) (j >> 32);
        int i10 = (int) (j & 4294967295L);
        return i4 > i10 ? i4 : i10;
    }

    public static final int e(long j) {
        int i4 = (int) (j >> 32);
        int i10 = (int) (j & 4294967295L);
        return i4 > i10 ? i10 : i4;
    }

    public static final boolean f(long j) {
        return ((int) (j >> 32)) > ((int) (j & 4294967295L));
    }

    public static String g(long j) {
        StringBuilder sb2 = new StringBuilder("TextRange(");
        sb2.append((int) (j >> 32));
        sb2.append(", ");
        return com.google.android.recaptcha.internal.a.n(sb2, (int) (j & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a0) {
            return this.f52a == ((a0) obj).f52a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f52a);
    }

    public final String toString() {
        return g(this.f52a);
    }
}
