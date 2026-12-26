package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b6 implements x5 {
    @Override // com.google.android.gms.internal.measurement.x5
    public final x5 d(String str, w7 w7Var, ArrayList arrayList) {
        throw new IllegalStateException("Undefined has no function ".concat(str));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof b6;
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final x5 i() {
        return x5.f17787p;
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final String zzc() {
        return "undefined";
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Double zzd() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Boolean zze() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Iterator zzf() {
        return null;
    }
}
