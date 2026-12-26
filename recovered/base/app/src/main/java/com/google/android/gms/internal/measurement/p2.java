package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p2 implements x5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x5 f17536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17537b;

    public p2(String str) {
        this.f17536a = x5.f17787p;
        this.f17537b = str;
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final x5 d(String str, w7 w7Var, ArrayList arrayList) {
        throw new IllegalStateException("Control does not have functions");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p2)) {
            return false;
        }
        p2 p2Var = (p2) obj;
        return this.f17537b.equals(p2Var.f17537b) && this.f17536a.equals(p2Var.f17536a);
    }

    public final int hashCode() {
        return this.f17536a.hashCode() + (this.f17537b.hashCode() * 31);
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final x5 i() {
        return new p2(this.f17537b, this.f17536a.i());
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final String zzc() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Double zzd() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Boolean zze() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Iterator zzf() {
        return null;
    }

    public p2(String str, x5 x5Var) {
        this.f17536a = x5Var;
        this.f17537b = str;
    }
}
