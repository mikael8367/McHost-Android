package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ph {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f17556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ph f17557e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17560c;

    static {
        long jCharAt = 0;
        for (int i4 = 0; i4 < 7; i4++) {
            jCharAt |= (((long) i4) + 1) << ((int) (((long) (" #(+,-0".charAt(i4) - ' ')) * 3));
        }
        f17556d = jCharAt;
        f17557e = new ph(0, -1, -1);
    }

    public ph(int i4, int i10, int i11) {
        this.f17558a = i4;
        this.f17559b = i10;
        this.f17560c = i11;
    }

    public static int e(int i4, int i10, String str) {
        if (i4 == i10) {
            throw bb.m.b("missing precision", i4 - 1, str);
        }
        int i11 = 0;
        for (int i12 = i4; i12 < i10; i12++) {
            char cCharAt = (char) (str.charAt(i12) - '0');
            if (cCharAt >= '\n') {
                throw bb.m.b("invalid precision character", i12, str);
            }
            i11 = (i11 * 10) + cCharAt;
            if (i11 > 999999) {
                throw bb.m.a("precision too large", i4, i10, str);
            }
        }
        if (i11 != 0) {
            return i11;
        }
        if (i10 == i4 + 1) {
            return 0;
        }
        throw bb.m.a("invalid precision", i4, i10, str);
    }

    public final boolean a() {
        return this == f17557e;
    }

    public final boolean b(int i4, boolean z2) {
        int i10;
        if (a()) {
            return true;
        }
        int i11 = ~i4;
        int i12 = this.f17558a;
        if ((i11 & i12) != 0) {
            return false;
        }
        if ((!z2 && this.f17560c != -1) || (i12 & 9) == 9 || (i10 = i12 & 96) == 96) {
            return false;
        }
        return i10 == 0 || this.f17559b != -1;
    }

    public final boolean c() {
        return (this.f17558a & 128) != 0;
    }

    public final void d(StringBuilder sb2) {
        if (a()) {
            return;
        }
        int i4 = 0;
        while (true) {
            int i10 = this.f17558a & (-129);
            int i11 = 1 << i4;
            if (i11 > i10) {
                break;
            }
            if ((i10 & i11) != 0) {
                sb2.append(" #(+,-0".charAt(i4));
            }
            i4++;
        }
        int i12 = this.f17559b;
        if (i12 != -1) {
            sb2.append(i12);
        }
        int i13 = this.f17560c;
        if (i13 != -1) {
            sb2.append('.');
            sb2.append(i13);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ph) {
            ph phVar = (ph) obj;
            if (phVar.f17558a == this.f17558a && phVar.f17559b == this.f17559b && phVar.f17560c == this.f17560c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f17558a * 31) + this.f17559b) * 31) + this.f17560c;
    }
}
