package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y5 implements x5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f17821b;

    public y5(String str, ArrayList arrayList) {
        this.f17820a = str;
        ArrayList arrayList2 = new ArrayList();
        this.f17821b = arrayList2;
        arrayList2.addAll(arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final x5 d(String str, w7 w7Var, ArrayList arrayList) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y5)) {
            return false;
        }
        y5 y5Var = (y5) obj;
        String str = y5Var.f17820a;
        String str2 = this.f17820a;
        if (str2 == null ? str == null : str2.equals(str)) {
            return this.f17821b.equals(y5Var.f17821b);
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f17820a;
        return this.f17821b.hashCode() + ((str != null ? str.hashCode() : 0) * 31);
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final String zzc() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Double zzd() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Boolean zze() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Iterator zzf() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final x5 i() {
        return this;
    }
}
