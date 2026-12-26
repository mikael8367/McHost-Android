package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class l4 implements x5, t5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f17405b = new HashMap();

    public l4(String str) {
        this.f17404a = str;
    }

    @Override // com.google.android.gms.internal.measurement.t5
    public final void a(String str, x5 x5Var) {
        HashMap map = this.f17405b;
        if (x5Var == null) {
            map.remove(str);
        } else {
            map.put(str, x5Var);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t5
    public final boolean b(String str) {
        return this.f17405b.containsKey(str);
    }

    public abstract x5 c(w7 w7Var, List list);

    @Override // com.google.android.gms.internal.measurement.x5
    public final x5 d(String str, w7 w7Var, ArrayList arrayList) {
        return "toString".equals(str) ? new a6(this.f17404a) : t5.e(this, new a6(str), w7Var, arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l4)) {
            return false;
        }
        l4 l4Var = (l4) obj;
        String str = this.f17404a;
        if (str != null) {
            return str.equals(l4Var.f17404a);
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f17404a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.t5
    public final x5 m(String str) {
        HashMap map = this.f17405b;
        return map.containsKey(str) ? (x5) map.get(str) : x5.f17787p;
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final String zzc() {
        return this.f17404a;
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Double zzd() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Boolean zze() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Iterator zzf() {
        return new m5(this.f17405b.keySet().iterator());
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public x5 i() {
        return this;
    }
}
