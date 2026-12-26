package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class u5 implements x5, t5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f17683a = new HashMap();

    @Override // com.google.android.gms.internal.measurement.t5
    public final void a(String str, x5 x5Var) {
        HashMap map = this.f17683a;
        if (x5Var == null) {
            map.remove(str);
        } else {
            map.put(str, x5Var);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t5
    public final boolean b(String str) {
        return this.f17683a.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public x5 d(String str, w7 w7Var, ArrayList arrayList) {
        return "toString".equals(str) ? new a6(toString()) : t5.e(this, new a6(str), w7Var, arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u5) {
            return this.f17683a.equals(((u5) obj).f17683a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f17683a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final x5 i() {
        u5 u5Var = new u5();
        for (Map.Entry entry : this.f17683a.entrySet()) {
            boolean z2 = entry.getValue() instanceof t5;
            HashMap map = u5Var.f17683a;
            if (z2) {
                map.put((String) entry.getKey(), (x5) entry.getValue());
            } else {
                map.put((String) entry.getKey(), ((x5) entry.getValue()).i());
            }
        }
        return u5Var;
    }

    @Override // com.google.android.gms.internal.measurement.t5
    public final x5 m(String str) {
        HashMap map = this.f17683a;
        return map.containsKey(str) ? (x5) map.get(str) : x5.f17787p;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        HashMap map = this.f17683a;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                sb2.append(String.format("%s: %s,", str, map.get(str)));
            }
            sb2.deleteCharAt(sb2.lastIndexOf(","));
        }
        sb2.append("}");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final String zzc() {
        return "[object Object]";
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
        return new m5(this.f17683a.keySet().iterator());
    }
}
