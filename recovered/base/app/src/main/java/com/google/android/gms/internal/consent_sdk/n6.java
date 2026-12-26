package com.google.android.gms.internal.consent_sdk;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n6 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparable f16041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f16042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m6 f16043c;

    public n6(m6 m6Var, Comparable comparable, Object obj) {
        this.f16043c = m6Var;
        this.f16041a = comparable;
        this.f16042b = obj;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f16041a.compareTo(((n6) obj).f16041a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f16041a;
                if (comparable == null) {
                    zEquals = key == null;
                } else {
                    zEquals = comparable.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.f16042b;
                    Object value = entry.getValue();
                    if (obj2 == null) {
                        zEquals2 = value == null;
                    } else {
                        zEquals2 = obj2.equals(value);
                    }
                    if (zEquals2) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f16041a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f16042b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f16041a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f16042b;
        return (obj != null ? obj.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f16043c.h();
        Object obj2 = this.f16042b;
        this.f16042b = obj;
        return obj2;
    }

    public final String toString() {
        return l.c.i(String.valueOf(this.f16041a), "=", String.valueOf(this.f16042b));
    }
}
