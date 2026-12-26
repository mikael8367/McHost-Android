package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z1 implements x5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f17843a;

    public z1(Boolean bool) {
        this.f17843a = bool == null ? false : bool.booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final x5 d(String str, w7 w7Var, ArrayList arrayList) {
        boolean zEquals = "toString".equals(str);
        boolean z2 = this.f17843a;
        if (zEquals) {
            return new a6(Boolean.toString(z2));
        }
        throw new IllegalArgumentException(Boolean.toString(z2) + "." + str + " is not a function.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z1) && this.f17843a == ((z1) obj).f17843a;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f17843a).hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final x5 i() {
        return new z1(Boolean.valueOf(this.f17843a));
    }

    public final String toString() {
        return String.valueOf(this.f17843a);
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final String zzc() {
        return Boolean.toString(this.f17843a);
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Double zzd() {
        return Double.valueOf(true != this.f17843a ? 0.0d : 1.0d);
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Boolean zze() {
        return Boolean.valueOf(this.f17843a);
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Iterator zzf() {
        return null;
    }
}
