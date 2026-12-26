package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yn1 extends Number implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15343a;

    public yn1(String str) {
        this.f15343a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f15343a.compareTo(((yn1) obj).f15343a);
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f15343a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yn1) {
            return this.f15343a.equals(((yn1) obj).f15343a);
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f15343a);
    }

    public final int hashCode() {
        return this.f15343a.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        String str = this.f15343a;
        try {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(str);
            }
        } catch (NumberFormatException unused2) {
            return xm1.b(str).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        String str = this.f15343a;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return xm1.b(str).longValue();
        }
    }

    public final String toString() {
        return this.f15343a;
    }
}
