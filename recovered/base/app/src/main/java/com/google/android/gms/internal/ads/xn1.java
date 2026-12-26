package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xn1 extends tn1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Serializable f14607a;

    public xn1(ve1 ve1Var) {
        this.f14607a = ve1Var;
    }

    public static boolean g(xn1 xn1Var) {
        Serializable serializable = xn1Var.f14607a;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // com.google.android.gms.internal.ads.tn1
    public final String a() {
        Serializable serializable = this.f14607a;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return e().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: ".concat(String.valueOf(serializable.getClass())));
    }

    public final Number e() {
        Serializable serializable = this.f14607a;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new yn1((String) serializable);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xn1.class != obj.getClass()) {
            return false;
        }
        xn1 xn1Var = (xn1) obj;
        Serializable serializable = xn1Var.f14607a;
        Serializable serializable2 = this.f14607a;
        if (serializable2 == null) {
            return serializable == null;
        }
        if (g(this) && g(xn1Var)) {
            if ((serializable2 instanceof BigInteger) || (serializable instanceof BigInteger)) {
                return f().equals(xn1Var.f());
            }
            return e().longValue() == xn1Var.e().longValue();
        }
        if (!(serializable2 instanceof Number) || !(serializable instanceof Number)) {
            return serializable2.equals(serializable);
        }
        if ((serializable2 instanceof BigDecimal) && (serializable instanceof BigDecimal)) {
            return (serializable2 instanceof BigDecimal ? (BigDecimal) serializable2 : xm1.b(a())).compareTo(serializable instanceof BigDecimal ? (BigDecimal) serializable : xm1.b(xn1Var.a())) == 0;
        }
        double dDoubleValue = serializable2 instanceof Number ? e().doubleValue() : Double.parseDouble(a());
        double dDoubleValue2 = serializable instanceof Number ? xn1Var.e().doubleValue() : Double.parseDouble(xn1Var.a());
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    public final BigInteger f() {
        Serializable serializable = this.f14607a;
        if (serializable instanceof BigInteger) {
            return (BigInteger) serializable;
        }
        if (g(this)) {
            return BigInteger.valueOf(e().longValue());
        }
        String strA = a();
        xm1.f(strA);
        return new BigInteger(strA);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d A[PHI: r3
      0x001d: PHI (r3v1 long) = (r3v0 long), (r3v2 long) binds: [B:18:0x003a, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    public final int hashCode() {
        long j;
        long jDoubleToLongBits;
        long j10;
        Serializable serializable = this.f14607a;
        if (serializable == null) {
            return 31;
        }
        if (g(this)) {
            double dDoubleValue = e().doubleValue();
            j = (long) dDoubleValue;
            if (dDoubleValue == j) {
                j10 = (j >>> 32) ^ j;
            } else {
                jDoubleToLongBits = Double.doubleToLongBits(dDoubleValue);
                j10 = jDoubleToLongBits ^ (jDoubleToLongBits >>> 32);
            }
        } else {
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            double dDoubleValue2 = e().doubleValue();
            j = (long) dDoubleValue2;
            if (dDoubleValue2 == j) {
                j10 = (j >>> 32) ^ j;
            } else {
                jDoubleToLongBits = Double.doubleToLongBits(dDoubleValue2);
                j10 = jDoubleToLongBits ^ (jDoubleToLongBits >>> 32);
            }
        }
        return (int) j10;
    }

    public xn1(Boolean bool) {
        this.f14607a = bool;
    }

    public xn1(String str) {
        this.f14607a = str;
    }
}
