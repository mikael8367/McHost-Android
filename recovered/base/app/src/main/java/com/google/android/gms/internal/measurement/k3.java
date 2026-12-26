package com.google.android.gms.internal.measurement;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k3 implements x5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Double f17378a;

    public k3(Double d10) {
        if (d10 == null) {
            this.f17378a = Double.valueOf(Double.NaN);
        } else {
            this.f17378a = d10;
        }
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final x5 d(String str, w7 w7Var, ArrayList arrayList) {
        if ("toString".equals(str)) {
            return new a6(zzc());
        }
        throw new IllegalArgumentException(zzc() + "." + str + " is not a function.");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k3) {
            return this.f17378a.equals(((k3) obj).f17378a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f17378a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final x5 i() {
        return new k3(this.f17378a);
    }

    public final String toString() {
        return zzc();
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final String zzc() {
        Double d10 = this.f17378a;
        if (Double.isNaN(d10.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(d10.doubleValue())) {
            return d10.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(d10.doubleValue());
        BigDecimal bigDecimal = bigDecimalValueOf.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimalValueOf.stripTrailingZeros();
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimal.scale() > 0 ? bigDecimal.precision() : bigDecimal.scale()) - 1);
        String str = decimalFormat.format(bigDecimal);
        int iIndexOf = str.indexOf("E");
        if (iIndexOf <= 0) {
            return str;
        }
        int i4 = Integer.parseInt(str.substring(iIndexOf + 1));
        return ((i4 >= 0 || i4 <= -7) && (i4 < 0 || i4 >= 21)) ? str.replace("E-", "e-").replace("E", "e+") : bigDecimal.toPlainString();
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Double zzd() {
        return this.f17378a;
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Boolean zze() {
        Double d10 = this.f17378a;
        boolean z2 = false;
        if (!Double.isNaN(d10.doubleValue()) && d10.doubleValue() != 0.0d) {
            z2 = true;
        }
        return Boolean.valueOf(z2);
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Iterator zzf() {
        return null;
    }
}
