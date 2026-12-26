package zc;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l implements yc.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37219b;

    public l(String str, int i4) {
        this.f37218a = str;
        this.f37219b = i4;
    }

    public final boolean a() {
        if (this.f37219b == 0) {
            return false;
        }
        String strTrim = d().trim();
        if (f.f37181e.matcher(strTrim).matches()) {
            return true;
        }
        if (f.f37182f.matcher(strTrim).matches()) {
            return false;
        }
        throw new IllegalArgumentException(f0.o("[Value: ", strTrim, "] cannot be converted to a boolean."));
    }

    public final double b() {
        if (this.f37219b == 0) {
            return 0.0d;
        }
        String strTrim = d().trim();
        try {
            return Double.valueOf(strTrim).doubleValue();
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException(f0.o("[Value: ", strTrim, "] cannot be converted to a double."), e10);
        }
    }

    public final long c() {
        if (this.f37219b == 0) {
            return 0L;
        }
        String strTrim = d().trim();
        try {
            return Long.valueOf(strTrim).longValue();
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException(f0.o("[Value: ", strTrim, "] cannot be converted to a long."), e10);
        }
    }

    public final String d() {
        return this.f37219b == 0 ? "" : this.f37218a;
    }
}
