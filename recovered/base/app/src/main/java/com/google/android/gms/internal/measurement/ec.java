package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ec implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f17151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RuntimeException f17152f;

    public ec(long j, String str, int i4, long j10, Object obj) {
        cf.th.i(((j > 0L ? 1 : (j == 0L ? 0 : -1)) == 0) == (str != null));
        this.f17147a = j;
        this.f17148b = str;
        this.f17149c = i4;
        this.f17150d = j10;
        this.f17151e = obj;
        if (i4 != 5) {
            this.f17152f = null;
            return;
        }
        if (obj == null) {
            this.f17152f = new NullPointerException("Null stringOrBytes");
        } else if ((obj instanceof byte[]) || (obj instanceof r0)) {
            this.f17152f = null;
        } else {
            this.f17152f = new RuntimeException("Wrong stringOrBytes type: ".concat(String.valueOf(obj.getClass())));
        }
    }

    public final Object a() {
        int i4 = this.f17149c;
        if (i4 == 0) {
            return Boolean.FALSE;
        }
        if (i4 == 1) {
            return Boolean.TRUE;
        }
        long j = this.f17150d;
        if (i4 == 2) {
            return Long.valueOf(j);
        }
        if (i4 == 3) {
            return Double.valueOf(Double.longBitsToDouble(j));
        }
        Object obj = this.f17151e;
        if (i4 == 4) {
            obj.getClass();
            return obj;
        }
        if (i4 != 5) {
            throw new AssertionError("Impossible, this was validated when parsed or created");
        }
        obj.getClass();
        try {
            return obj instanceof byte[] ? (byte[]) obj : ((r0) obj).k();
        } catch (Throwable th2) {
            RuntimeException runtimeException = this.f17152f;
            if (runtimeException != null) {
                th2.addSuppressed(runtimeException);
            }
            throw th2;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ec ecVar = (ec) obj;
        long j = ecVar.f17147a;
        long j10 = this.f17147a;
        int iCompare = Long.compare(j10, j);
        if (iCompare != 0) {
            return iCompare;
        }
        if (j10 != 0) {
            return 0;
        }
        String str = this.f17148b;
        str.getClass();
        String str2 = ecVar.f17148b;
        str2.getClass();
        return str.compareTo(str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ec)) {
            return false;
        }
        ec ecVar = (ec) obj;
        return this.f17147a == ecVar.f17147a && Objects.equals(this.f17148b, ecVar.f17148b);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f17147a), this.f17148b);
    }

    public final String toString() {
        String string = this.f17148b;
        if (string == null) {
            string = Long.toString(this.f17147a);
        }
        String strValueOf = String.valueOf(a());
        return a4.a.j(new StringBuilder(String.valueOf(string).length() + 1 + strValueOf.length()), string, ":", strValueOf);
    }
}
